# Fund Transfer Engine (Motor de Transferencias Financieras Distribuidas)

Este repositorio contiene la implementación de un **Motor de Transferencias Financieras Distribuidas**, diseñado bajo los más altos estándares de arquitectura de software para entornos Cloud-Native y de alta concurrencia. El sistema coordina transacciones monetarias distribuidas garantizando consistencia, resiliencia y baja latencia mediante el patrón Saga Orquestado.

## 1. Descripción del Proyecto y Arquitectura General

El sistema se compone de dos microservicios principales construidos con **Arquitectura Hexagonal**:
1. **`transaction-orchestrator` (BFF / Edge Gateway):** El único punto de entrada expuesto al exterior. Orquesta la máquina de estados de las transferencias y expone APIs REST e hilos de eventos en tiempo real (SSE).
2. **`account-ledger` (Core Contable):** El motor transaccional interno encargado de bloquear, confirmar y compensar fondos de cuentas de manera segura e idempotente. No expone APIs públicas, se comunica exclusivamente vía gRPC en la red interna.

### Diagrama de Flujo Transaccional (Saga Pattern)

```text
  [Cliente HTTP]                  [transaction-orchestrator]                     [account-ledger]
       |                                      |                                         |
       |--- POST /api/v1/transactions ------->|                                         |
       |                                      |--- [1] gRPC: ReserveFunds (PENDING) --->|
       |                                      |<-- STATUS_RESERVED (o FAILED) ----------|
       |                                      |                                         |
       |                                      |--- [2] gRPC: ConfirmTransaction ------->|
       |                                      |<-- STATUS_CONFIRMED --------------------|
       |<-- 200 OK / 202 Accepted ------------|                                         |
       |                                      |                                         |
       |  << Si falla en el paso [2] >>       |                                         |
       |                                      |--- [3] gRPC: CompensateTransaction ---->| (Rollback)
       |<-- 422 Unprocessable Entity ---------|                                         |
       |                                      |                                         |
```

### Stack Tecnológico

| Componente | Tecnología / Framework | Propósito / Justificación |
| :--- | :--- | :--- |
| **Lenguaje Base** | Java 21 / 25 | Desempeño top-tier, Project Loom (Virtual Threads), Pattern Matching. |
| **Framework Core** | Quarkus 3.x | Inicio ultra-rápido (Subatomic Java), CDI, configuración unificada y Cloud-Native ready. |
| **RPC & Contratos** | gRPC / Protocol Buffers | Comunicación inter-servicio de ultra-baja latencia sobre HTTP/2 y contratos fuertemente tipados. |
| **Concurrencia (Gateway)** | Virtual Threads (`@RunOnVirtualThread`) | I/O asíncrono bloqueante pero escalable a millones de conexiones. |
| **Concurrencia (Ledger)** | SmallRye Mutiny (Reactive) | Programación reactiva no bloqueante orientada a flujos de datos. |
| **Resiliencia** | MicroProfile Fault Tolerance | `@CircuitBreaker`, `@Retry`, `@Timeout` para blindar fallos de red. |
| **Persistencia** | PostgreSQL / Hibernate Reactive | Persistencia asíncrona optimizada para operaciones CRUD sin bloqueo. |
| **Infraestructura Cloud**| Docker / Kubernetes | Orquestación mediante Manifiestos, Probes y escalado elástico. |

---

## 2. Architecture Decision Records (ADR)

### ADR 001: Adopción de Java 21 Virtual Threads en el Edge Gateway
- **Contexto:** El servicio `transaction-orchestrator` actúa como Gateway. Por su naturaleza, maneja operaciones intensivas en I/O (llamadas REST entrantes de los usuarios y múltiples invocaciones gRPC salientes hacia el Ledger).
- **Decisión:** Utilizar Hilos Virtuales (Project Loom) mediante la anotación `@RunOnVirtualThread` en lugar de la programación reactiva tradicional (callbacks) o un Thread Pool pesado del Sistema Operativo.
- **Justificación de Rendimiento (Performance):** 
  Permite escribir código imperativo, limpio y secuencial para la máquina de estados de la Saga, eliminando el infierno de callbacks. Cuando el hilo virtual ejecuta I/O bloqueante (ej. esperando respuesta del gRPC), este despaqueta instantáneamente su pila de ejecución (unmount) y libera el hilo portador del Sistema Operativo (Carrier Thread). Esto permite al servicio escalar a miles de peticiones simultáneas sin el abismal costo del *context switching* ni el agotamiento rápido de memoria provocado por hilos convencionales.
- **Optimización de Costos (Cloud / AWS EKS):** 
  Al no requerir un Thread Pool gigante (ej. Tomcat con 200 hilos bloqueantes), la huella de memoria RAM por contenedor se reduce drásticamente. En Kubernetes, esto permite configurar *Resource Requests/Limits* mucho más ajustados, maximizando la densidad de Pods por cada nodo *worker*. Disminuye la dependencia de escalados horizontales agresivos (HPA) y, en consecuencia, reduce sustancialmente la factura mensual en el Cloud.

### ADR 002: Modelo de Concurrencia Híbrido (Virtual Threads vs. Reactive Mutiny)
- **Contexto:** Diferentes tipos de carga entre el orquestador y el sistema contable.
- **Decisión:** Implementar un modelo híbrido: `transaction-orchestrator` (I/O intensivo + lógica secuencial Saga) utiliza **Virtual Threads**, mientras que `account-ledger` (procesamiento interno y bases de datos) utiliza **SmallRye Mutiny (Reactivo)**.
- **Justificación:** La reactividad pura no bloqueante en el Ledger maximiza el *throughput* absoluto de la base de datos (Hibernate Reactive) y el event-loop, siendo ideal para un core bancario donde las latencias deben ser mínimas y las operaciones son altamente estructuradas. Los Hilos Virtuales en el Orquestador simplifican la complejidad de coordinar múltiples llamadas distribuidas en un modelo de Saga, extrayendo lo mejor de ambos mundos arquitectónicos.

### ADR 003: Comunicación gRPC / Protocol Buffers sobre HTTP/2
- **Contexto:** Comunicación crítica entre microservicios del ecosistema.
- **Decisión:** Utilizar un enfoque Contract-First (archivos `.proto`) sobre gRPC en lugar de REST/JSON inter-servicios.
- **Justificación:** JSON sobre HTTP/1.1 es verboso y lento de serializar. Protocol Buffers permite una serialización binaria extremadamente ligera. Junto al multiplexado nativo de HTTP/2 que ofrece gRPC, logramos reducir la latencia de red, bajar el consumo de CPU para (de)serialización y asegurar la compatibilidad estricta de contratos en evolución.

---

## 3. Patrón Saga & Estrategia de Resiliencia

El motor transaccional implementa un patrón **Saga Orquestado** centralizado en el Gateway.
- **Estados de la Máquina:** `PENDING`, `RESERVED`, `CONFIRMED`, `COMPLETED`, `COMPENSATING`, `CANCELLED_COMPENSATED`, `FAILED`.
- **Rollback Distribuido:** Si la transacción falla luego de que los fondos hayan sido reservados (por un timeout en red, rechazo o fallo del sistema contable), el orquestador intercepta el error e invoca automáticamente la operación de compensación (`CompensateTransaction`) pasando el `transaction_id`. Esto garantiza que no queden fondos bloqueados por error.

### MicroProfile Fault Tolerance
El adaptador gRPC del orquestador actúa como un escudo protector del sistema ante degradaciones, aplicando los siguientes patrones:
- **`@Timeout(1500)`**: Interrumpe agresivamente (Fail-Fast) las peticiones que tarden más de 1.5 segundos en el Ledger.
- **`@Retry`**: Reintenta de manera transparente, pero de forma selectiva. Aplica únicamente ante errores transitorios de red (ej. `UNAVAILABLE`, `DEADLINE_EXCEEDED`) y nunca ante rechazos explícitos de negocio (ej. `INSUFFICIENT_FUNDS`).
- **`@CircuitBreaker`**: Abre el circuito cortando la comunicación si la tasa de error supera un umbral consecutivo (ej. 50%), evitando cascadas de fallos en toda la red y protegiendo al Ledger de picos de carga durante su recuperación.
- **`@Bulkhead`**: Limita el número de peticiones concurrentes simultáneas enviadas a un mismo servicio, aislando posibles cuellos de botella para proteger la memoria local del orquestador.
- **`@Fallback`**: Si todos los escudos anteriores ceden, dirige el error a un controlador de degradación que registra una alerta en un _Dead Letter Log_ de auditoría, retornando una respuesta estándar controlada.

---

## 4. Guía de Ejecución Local y Despliegue

### Requisitos Previos
- Docker Desktop / Podman instalado y en ejecución.
- Java 21 / Maven 3.9.x instalado (para compilación local manual).

### Levantar el Ecosistema Completo
```bash
# Iniciar la base de datos PostgreSQL, Ledger y el Orchestrator
docker-compose up -d --build
```

### Probar el Sistema (APIs REST)

**1. Transferencia Exitosa (Happy Path):**
```bash
curl -X POST http://localhost:8080/api/v1/transactions \
  -H "Content-Type: application/json" \
  -H "X-Trace-Id: req-98765" \
  -d '{
    "sourceAccountId": "ACC-100",
    "destinationAccountId": "ACC-200",
    "amountCents": 15000,
    "currencyCode": "USD"
  }'
```

**2. Transacción Fallida (Fondos Insuficientes / Rollback Automático):**
```bash
curl -X POST http://localhost:8080/api/v1/transactions \
  -H "Content-Type: application/json" \
  -d '{
    "sourceAccountId": "ACC-100",
    "destinationAccountId": "ACC-200",
    "amountCents": 999999900,
    "currencyCode": "USD"
  }'
```

**3. Consumir el Flujo SSE (Server-Sent Events) en Tiempo Real:**
Observa cómo fluyen los estados de la máquina (`PENDING` -> `RESERVED` -> `COMPLETED`) al hacer transacciones simultáneas:
```bash
curl -N -H "Accept:text/event-stream" http://localhost:8080/api/v1/transactions/stream
```


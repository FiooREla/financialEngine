package com.bank.financialengine.ledger.domain.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;

@Entity
@Table(name = "account")
public class Account {

    @Id
    private String id;
    private long availableBalanceCents;
    private long reservedBalanceCents;
    private String currencyCode;

    @Version
    private Long version;

    public Account() {
    }

    public Account(String id, long availableBalanceCents, String currencyCode) {
        this.id = id;
        this.availableBalanceCents = availableBalanceCents;
        this.currencyCode = currencyCode;
        this.reservedBalanceCents = 0L;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public long getAvailableBalanceCents() {
        return availableBalanceCents;
    }

    public void setAvailableBalanceCents(long availableBalanceCents) {
        this.availableBalanceCents = availableBalanceCents;
    }

    public long getReservedBalanceCents() {
        return reservedBalanceCents;
    }

    public void setReservedBalanceCents(long reservedBalanceCents) {
        this.reservedBalanceCents = reservedBalanceCents;
    }

    public String getCurrencyCode() {
        return currencyCode;
    }

    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }

    public Long getVersion() {
        return version;
    }

    public void setVersion(Long version) {
        this.version = version;
    }

    public long getTotalBalanceCents() {
        return availableBalanceCents + reservedBalanceCents;
    }
}

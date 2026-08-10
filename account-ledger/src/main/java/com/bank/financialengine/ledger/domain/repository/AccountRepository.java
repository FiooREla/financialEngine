package com.bank.financialengine.ledger.domain.repository;

import com.bank.financialengine.ledger.domain.model.Account;
import io.quarkus.hibernate.reactive.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class AccountRepository implements PanacheRepositoryBase<Account, String> {
}

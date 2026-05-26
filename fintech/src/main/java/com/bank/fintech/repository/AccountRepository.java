package com.bank.fintech.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.bank.fintech.model.Account;

public interface AccountRepository extends JpaRepository<Account, Long> {
}
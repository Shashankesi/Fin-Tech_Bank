package com.bank.fintech.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.bank.fintech.model.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
}
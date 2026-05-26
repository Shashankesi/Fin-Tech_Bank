package com.bank.fintech.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bank.fintech.model.Account;
import com.bank.fintech.model.Transaction;
import com.bank.fintech.repository.TransactionRepository;

import java.time.LocalDateTime;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository repo;

    public void saveTransaction(Account acc, String type, double amount) {

        Transaction t = new Transaction();
        t.setAccount(acc);
        t.setType(type);
        t.setAmount(amount);
        t.setDate(LocalDateTime.now());

        repo.save(t);
    }
}
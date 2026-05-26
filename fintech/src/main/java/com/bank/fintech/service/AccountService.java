package com.bank.fintech.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bank.fintech.model.Account;
import com.bank.fintech.model.User;
import com.bank.fintech.repository.AccountRepository;
import com.bank.fintech.repository.UserRepository;

@Service
public class AccountService {

    @Autowired
    private AccountRepository repo;

    @Autowired
    private UserRepository userRepo;

    
    public Account createAccount(Long userId) {
        User user = userRepo.findById(userId).orElseThrow();

        Account acc = new Account();
        acc.setBalance(0);
        acc.setUser(user);

        return repo.save(acc);
    }

   
    public Account deposit(Long id, double amount) {
        Account acc = repo.findById(id).orElseThrow();

        acc.setBalance(acc.getBalance() + amount);

        return repo.save(acc);
    }

  
    public Account withdraw(Long id, double amount) {
        Account acc = repo.findById(id).orElseThrow();

        if (acc.getBalance() < amount) {
            throw new RuntimeException("Insufficient Balance");
        }

        acc.setBalance(acc.getBalance() - amount);

        return repo.save(acc);
    }

    
    public void transfer(Long fromId, Long toId, double amount) {

        Account from = repo.findById(fromId).orElseThrow();
        Account to = repo.findById(toId).orElseThrow();

        if (from.getBalance() < amount) {
            throw new RuntimeException("Insufficient Balance");
        }

        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);

        repo.save(from);
        repo.save(to);
    }
}
package com.bank.fintech.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.bank.fintech.model.Account;
import com.bank.fintech.service.AccountService;

@RestController
@RequestMapping("/account")
public class AccountController {

    @Autowired
    private AccountService service;

   
    @PostMapping("/create")
    public Account createAccount(@RequestParam Long userId) {
        return service.createAccount(userId);
    }

   
    @PostMapping("/deposit")
    public Account deposit(@RequestParam Long id, @RequestParam double amount) { //@RequestParam  data from url and@RequestBody: data from json
        return service.deposit(id, amount);
    }

        @PostMapping("/withdraw")
    public Account withdraw(@RequestParam Long id, @RequestParam double amount) {
        return service.withdraw(id, amount);
    }

  
    @PostMapping("/transfer")
    public String transfer(@RequestParam Long fromId,
                           @RequestParam Long toId,
                           @RequestParam double amount) {

        service.transfer(fromId, toId, amount);
        return "Transfer Successful";
    }
}
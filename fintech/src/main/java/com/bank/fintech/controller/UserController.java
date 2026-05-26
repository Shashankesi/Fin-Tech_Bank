package com.bank.fintech.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.bank.fintech.model.User;
import com.bank.fintech.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService service;

    
    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return service.register(user);
    }
}
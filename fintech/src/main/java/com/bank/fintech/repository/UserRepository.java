package com.bank.fintech.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.bank.fintech.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
}
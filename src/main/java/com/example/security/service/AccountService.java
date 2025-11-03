package com.example.security.service;

import com.example.security.entity.Account;

import java.util.List;

public interface AccountService {
    List<Account> findAll();

    Account save(Account account);
}

package com.example.bank.service;

import com.example.bank.model.Account;
import java.util.List;

public interface AccountService {
    Account getAccountById(int id);
    java.util.List<Account> getAllAccounts();
    void deposit(int id, double amount);
    void withdraw(int id, double amount);
}

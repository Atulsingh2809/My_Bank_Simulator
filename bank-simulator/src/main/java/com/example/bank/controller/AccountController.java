package com.example.bank.controller;

import com.example.bank.model.Account;
import com.example.bank.service.AccountService;
import com.example.bank.service.impl.AccountServiceImpl;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;

public class AccountController {
    private static final Logger logger = LogManager.getLogger(AccountController.class);
    private final AccountService accountService = new AccountServiceImpl();

    public void showAllAccounts() {
        logger.debug("Controller: showAllAccounts");
        List<Account> accounts = accountService.getAllAccounts();
        accounts.forEach(System.out::println);
    }

    public void showAccount(int id) {
        logger.debug("Controller: showAccount {}", id);
        Account acc = accountService.getAccountById(id);
        if (acc != null) {
            System.out.println(acc);
        } else {
            System.out.println("Account not found!");
        }
    }

    public void deposit(int id, double amount) {
        logger.debug("Controller: deposit id={}, amount={}", id, amount);
        accountService.deposit(id, amount);
        System.out.println("Deposited " + amount + " into account " + id);
    }

    public void withdraw(int id, double amount) {
        logger.debug("Controller: withdraw id={}, amount={}", id, amount);
        accountService.withdraw(id, amount);
        System.out.println("Withdrew " + amount + " from account " + id);
    }
}

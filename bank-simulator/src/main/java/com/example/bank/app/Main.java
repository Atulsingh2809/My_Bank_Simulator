package com.example.bank.app;

import com.example.bank.controller.AccountController;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Main {
    private static final Logger logger = LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        logger.info("Starting Bank Simulator");
        AccountController controller = new AccountController();

        controller.showAllAccounts();
        controller.deposit(1, 1);
        controller.withdraw(1, 1600);
        controller.showAccount(1);
        logger.info("Finished demo run");
    }
}

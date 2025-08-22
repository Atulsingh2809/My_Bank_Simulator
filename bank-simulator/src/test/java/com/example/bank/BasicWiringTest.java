package com.example.bank;

import com.example.bank.service.AccountService;
import com.example.bank.service.impl.AccountServiceImpl;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class BasicWiringTest {
    @Test
    void serviceLoads() {
        AccountService svc = new AccountServiceImpl();
        assertNotNull(svc);
    }
}

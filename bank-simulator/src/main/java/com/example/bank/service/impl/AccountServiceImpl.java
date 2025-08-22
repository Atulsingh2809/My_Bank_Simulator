package com.example.bank.service.impl;

import com.example.bank.exception.BankException;
import com.example.bank.model.Account;
import com.example.bank.service.AccountService;
import com.example.bank.storage.DBConnection;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AccountServiceImpl implements AccountService {

    private static final Logger logger = LogManager.getLogger(AccountServiceImpl.class);

    @Override
    public Account getAccountById(int id) {
        String sql = "SELECT id, name, balance FROM accounts WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Account a = new Account(rs.getInt("id"), rs.getString("name"), rs.getDouble("balance"));
                    logger.debug("Fetched account: {}", a);
                    return a;
                } else {
                    logger.warn("Account not found for id={}", id);
                    return null;
                }
            }
        } catch (SQLException e) {
            logger.error("Error fetching account id={}", id, e);
            throw new BankException("DB error while fetching account", e);
        }
    }

    @Override
    public List<Account> getAllAccounts() {
        String sql = "SELECT id, name, balance FROM accounts ORDER BY id";
        List<Account> list = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Account(rs.getInt("id"), rs.getString("name"), rs.getDouble("balance")));
            }
            logger.info("Loaded {} accounts", list.size());
            return list;
        } catch (SQLException e) {
            logger.error("Error listing accounts", e);
            throw new BankException("DB error while listing accounts", e);
        }
    }

    @Override
    public void deposit(int id, double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
        String sql = "UPDATE accounts SET balance = balance + ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, amount);
            ps.setInt(2, id);
            int updated = ps.executeUpdate();
            if (updated == 0) {
                logger.warn("Deposit failed: account not found id={}", id);
                throw new BankException("Account not found");
            }
            logger.info("Deposited {} into account {}", amount, id);
        } catch (SQLException e) {
            logger.error("Error depositing into account id={}", id, e);
            throw new BankException("DB error while depositing", e);
        }
    }

    @Override
    public void withdraw(int id, double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
        String checkSql = "SELECT balance FROM accounts WHERE id = ? FOR UPDATE";
        String updateSql = "UPDATE accounts SET balance = balance - ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement check = conn.prepareStatement(checkSql)) {
                check.setInt(1, id);
                try (ResultSet rs = check.executeQuery()) {
                    if (!rs.next()) {
                        conn.rollback();
                        logger.warn("Withdraw failed: account not found id={}", id);
                        throw new BankException("Account not found");
                    }
                    double current = rs.getDouble("balance");
                    if (current < amount) {
                        conn.rollback();
                        logger.warn("Insufficient funds: id={}, balance={}, request={}", id, current, amount);
                        throw new BankException("Insufficient funds");
                    }
                }
            }
            try (PreparedStatement upd = conn.prepareStatement(updateSql)) {
                upd.setDouble(1, amount);
                upd.setInt(2, id);
                upd.executeUpdate();
            }
            conn.commit();
            logger.info("Withdrew {} from account {}", amount, id);
        } catch (SQLException e) {
            logger.error("Error withdrawing from account id={}", id, e);
            throw new BankException("DB error while withdrawing", e);
        }
    }
}

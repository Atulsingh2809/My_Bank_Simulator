package com.example.bank.storage;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {
    private static final Logger logger = LogManager.getLogger(DBConnection.class);

    private static Connection connection;

    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            try (InputStream is = DBConnection.class.getClassLoader().getResourceAsStream("application.properties")) {
                Properties props = new Properties();
                if (is == null) {
                    throw new IllegalStateException("application.properties not found on classpath");
                }
                props.load(is);
                String url = props.getProperty("db.url");
                String username = props.getProperty("db.username");
                String password = props.getProperty("db.password");
                String driver = props.getProperty("db.driver", "com.mysql.cj.jdbc.Driver");

                Class.forName(driver);
                logger.info("Connecting to database: {}", url);
                connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/bankSystem", "root", "12345");
                logger.info("Connected to database");
            } catch (Exception e) {
                logger.error("Failed to connect to DB", e);
                throw new SQLException("Failed to connect to DB", e);
            }
        }
        return connection;
    }
}

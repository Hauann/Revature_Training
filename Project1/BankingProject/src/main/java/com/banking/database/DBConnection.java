package com.banking.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;
import java.io.InputStream;

public class DBConnection {

    private static final String CONFIG_FILE = "/db.properties";

    public static Connection getConnection() {

        try {
            Properties properties = new Properties();

            InputStream input = DBConnection.class
                    .getResourceAsStream(CONFIG_FILE);

            if (input == null) {
                throw new RuntimeException(
                    "Database configuration file not found."
                );
            }

            try (InputStream stream = input) {
                properties.load(stream);
            }

            String url = properties.getProperty("db.url");
            String username = properties.getProperty("db.username");
            String password = properties.getProperty("db.password");

            return DriverManager.getConnection(
                    url, username, password
            );

        } catch (Exception e) {
            throw new RuntimeException(
                "Database connection failed: " + e.getMessage(), e
            );
        }
    }
}
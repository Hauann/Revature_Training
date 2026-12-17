package com.banking;

import java.sql.Connection;

import com.banking.database.DBConnection;

public class TestDBConnection {

    public static void main(String[] args) {

        try {
            Connection conn = DBConnection.getConnection();

            if (conn != null && !conn.isClosed()) {

                System.out.println(
                    "Database connected successfully!"
                );

                System.out.println(
                    "Database Name: "
                    + conn.getCatalog()
                );

                System.out.println(
                    "Connection Status: "
                    + !conn.isClosed()
                );

                conn.close();

                System.out.println(
                    "Connection closed successfully!"
                );
            }

        } catch (Exception e) {

            System.out.println(
                "Database connection failed!"
            );

            e.printStackTrace();
        }
    }
}
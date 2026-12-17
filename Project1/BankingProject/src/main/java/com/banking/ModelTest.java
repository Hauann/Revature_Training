package com.banking;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.banking.model.Customer;
import com.banking.model.SavingsAccount;
import com.banking.model.CurrentAccount;
import com.banking.model.Transaction;

public class ModelTest {

    public static void main(String[] args) {

        // Test Customer
        Customer customer = new Customer(
            101,
            "John Smith",
            "john@gmail.com",
            "9876543210"
        );

        System.out.println("===== CUSTOMER DETAILS =====");
        System.out.println(customer);

        // Test Savings Account
        SavingsAccount savings = new SavingsAccount(
            101,
            new BigDecimal("5000.00"),
            LocalDate.now()
        );

        savings.setAccountNumber(100001L);

        System.out.println("\n===== SAVINGS ACCOUNT =====");
        System.out.println(savings);

        // Test Current Account
        CurrentAccount current = new CurrentAccount(
            101,
            BigDecimal.ZERO,
            LocalDate.now()
        );

        current.setAccountNumber(100002L);

        System.out.println("\n===== CURRENT ACCOUNT =====");
        System.out.println(current);

        // Test Transaction
        Transaction transaction = new Transaction(
            100001L,
            "DEPOSIT",
            new BigDecimal("1000.00"),
            "DEP001",
            "CREDIT"
        );

        System.out.println("\n===== TRANSACTION DETAILS =====");
        System.out.println(transaction);
    }
}
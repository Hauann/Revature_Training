package com.banking;

import java.math.BigDecimal;

import java.sql.SQLException;

import com.banking.model.Customer;
import com.banking.model.Account;

import com.banking.operations.BankingOperations;

import com.banking.exception.InvalidAccountException;
import com.banking.exception.InsufficientBalanceException;

public class Phase4Test {

    public static void main(String[] args) {

        BankingOperations operations = new BankingOperations();

        try {

            // STEP 1: Create Customer
            Customer customer = operations.createCustomer(
                "John Smith",
                "john" + System.currentTimeMillis() + "@gmail.com",
                "9876543210"
            );

            System.out.println("\nCUSTOMER CREATED");
            System.out.println(customer);

            // STEP 2: Create Savings Account
            Account account = operations.createAccount(
                customer.getCustomerId(),
                "Savings"
            );

            System.out.println("\nACCOUNT CREATED");
            System.out.println(account);

            long accountNumber = account.getAccountNumber();

            // STEP 3: Deposit Money
            operations.deposit(
                accountNumber,
                new BigDecimal("5000.00")
            );

            System.out.println("\nDeposit successful: 5000.00");

            // STEP 4: Withdraw Money
            operations.withdraw(
                accountNumber,
                new BigDecimal("1500.00")
            );

            System.out.println("\nWithdrawal successful: 1500.00");

            System.out.println("\nAll Phase 4 operations completed!");

        } catch (InvalidAccountException
                | InsufficientBalanceException
                | SQLException
                | IllegalArgumentException e) {

            System.out.println("Operation failed: " + e.getMessage());
        }
    }
}
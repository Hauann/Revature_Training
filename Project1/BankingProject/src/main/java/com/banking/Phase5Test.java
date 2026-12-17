package com.banking;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

import com.banking.model.Customer;
import com.banking.model.Account;
import com.banking.model.Transaction;

import com.banking.operations.BankingOperations;

import com.banking.exception.InvalidAccountException;
import com.banking.exception.InsufficientBalanceException;

public class Phase5Test {

    public static void main(String[] args) {

        BankingOperations operations = new BankingOperations();

        try {

            // STEP 1: Create customer
            Customer customer = operations.createCustomer(
                "Alice Johnson",
                "alice" + System.currentTimeMillis() + "@gmail.com",
                "9876543210"
            );

            System.out.println("Customer created successfully.");

            // STEP 2: Create sender account
            Account sender = operations.createAccount(
                customer.getCustomerId(),
                "Savings"
            );

            // STEP 3: Create receiver account
            Account receiver = operations.createAccount(
                customer.getCustomerId(),
                "Current"
            );

            long senderAccount = sender.getAccountNumber();
            long receiverAccount = receiver.getAccountNumber();

            System.out.println("\nSender Account: " + senderAccount);
            System.out.println("Receiver Account: " + receiverAccount);

            // STEP 4: Deposit money into sender account
            operations.deposit(
                senderAccount,
                new BigDecimal("5000.00")
            );

            System.out.println("\nDeposit successful: 5000.00");

            // STEP 5: Check initial balances
            System.out.println("\n===== INITIAL BALANCES =====");

            System.out.println(
                "Sender: " + operations.checkBalance(senderAccount)
            );

            System.out.println(
                "Receiver: " + operations.checkBalance(receiverAccount)
            );

            // STEP 6: Transfer money
            operations.transfer(
                senderAccount,
                receiverAccount,
                new BigDecimal("1500.00")
            );

            System.out.println("\nTransfer successful: 1500.00");

            // STEP 7: Check final balances
            System.out.println("\n===== FINAL BALANCES =====");

            System.out.println(
                "Sender: " + operations.checkBalance(senderAccount)
            );

            System.out.println(
                "Receiver: " + operations.checkBalance(receiverAccount)
            );

            // STEP 8: Retrieve transaction history
            System.out.println("\n===== SENDER TRANSACTION HISTORY =====");

            List<Transaction> transactions =
                operations.getTransactionHistory(senderAccount);

            for (Transaction transaction : transactions) {
                System.out.println(transaction);
                System.out.println("----------------------------");
            }

            // STEP 9: Test insufficient balance
            System.out.println("\n===== TEST INSUFFICIENT BALANCE =====");

            operations.transfer(
                senderAccount,
                receiverAccount,
                new BigDecimal("10000.00")
            );

        } catch (InvalidAccountException
                | InsufficientBalanceException
                | SQLException
                | IllegalArgumentException e) {

            System.out.println("Operation failed: " + e.getMessage());
        }
    }
}
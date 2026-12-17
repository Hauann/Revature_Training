package com.banking;

import java.math.BigDecimal;

import com.banking.utility.InputUtility;
import com.banking.utility.AccountNumberGenerator;
import com.banking.exception.InvalidAccountException;
import com.banking.exception.InsufficientBalanceException;

public class UtilityTest {

    public static void main(String[] args) {

        // Test custom exceptions
        try {

            throw new InvalidAccountException(
                "Invalid bank account."
            );

        } catch (InvalidAccountException e) {

            System.out.println(e.getMessage());
        }

        try {

            BigDecimal balance = new BigDecimal("500.00");
            BigDecimal withdrawal = new BigDecimal("800.00");

            if (withdrawal.compareTo(balance) > 0) {

                throw new InsufficientBalanceException(
                    "Insufficient account balance."
                );
            }

        } catch (InsufficientBalanceException e) {

            System.out.println(e.getMessage());
        }

        // Test account number generator
        long accountNumber =
            AccountNumberGenerator.generateAccountNumber();

        System.out.println("Generated Account: " + accountNumber);

        // Test console input
        String name = InputUtility.getString("Enter customer name: ");

        int choice = InputUtility.getInt("Enter menu choice: ");

        BigDecimal amount =
            InputUtility.getAmount("Enter deposit amount: ");

        System.out.println("\n===== INPUT DETAILS =====");
        System.out.println("Name: " + name);
        System.out.println("Choice: " + choice);
        System.out.println("Amount: " + amount);
    }
}
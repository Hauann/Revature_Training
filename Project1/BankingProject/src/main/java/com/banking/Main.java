package com.banking;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

import com.banking.model.Customer;
import com.banking.model.Account;
import com.banking.model.Transaction;
import com.banking.exception.InvalidAccountException;
import com.banking.exception.InsufficientBalanceException;
import com.banking.operations.BankingOperations;
import com.banking.utility.InputUtility;

public class Main {

    private static final BankOperations operations =
            new BankingOperations();

    public static void main(String[] args) {

        boolean running = true;

        System.out.println("==================================");
        System.out.println("     BANKING MANAGEMENT SYSTEM");
        System.out.println("==================================");

        while (running) {

            displayMenu();

            int choice = InputUtility.getInt("Enter your choice: ");

            try {

                switch (choice) {

                    case 1:
                        createCustomer();
                        break;

                    case 2:
                        createAccount();
                        break;

                    case 3:
                        viewCustomerDetails();
                        break;

                    case 4:
                        depositMoney();
                        break;

                    case 5:
                        withdrawMoney();
                        break;

                    case 6:
                        checkBalance();
                        break;

                    case 7:
                        transferMoney();
                        break;

                    case 8:
                        viewTransactionHistory();
                        break;

                    case 9:
                        running = false;
                        System.out.println(
                            "Thank you for using our Banking System!"
                        );
                        break;

                    default:
                        System.out.println(
                            "Invalid choice. Please select 1-9."
                        );
                }

            } catch (InvalidAccountException e) {

                System.out.println("Account Error: " + e.getMessage());

            } catch (InsufficientBalanceException e) {

                System.out.println("Transaction Error: " + e.getMessage());

            } catch (SQLException e) {

                System.out.println(
                    "Database Error: " + e.getMessage()
                );

            } catch (IllegalArgumentException e) {

                System.out.println("Input Error: " + e.getMessage());
            }

            System.out.println();
        }
    }

    private static void displayMenu() {

        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("1. Create Customer");
        System.out.println("2. Create Bank Account");
        System.out.println("3. View Customer Details");
        System.out.println("4. Deposit Money");
        System.out.println("5. Withdraw Money");
        System.out.println("6. Check Account Balance");
        System.out.println("7. Transfer Money");
        System.out.println("8. View Transaction History");
        System.out.println("9. Exit");
        System.out.println("===============================");
    }

    // 1. Create Customer
    private static void createCustomer() throws SQLException {

        System.out.println("\n--- Create Customer ---");

        String name = InputUtility.getString("Enter customer name: ");
        String email = InputUtility.getEmail("Enter email address: ");
        String phone = InputUtility.getPhone("Enter phone number: ");

        Customer customer = operations.createCustomer(
            name, email, phone
        );

        System.out.println("\nCustomer created successfully!");
        System.out.println(customer);
    }

    // 2. Create Bank Account
    private static void createAccount() throws SQLException {

        System.out.println("\n--- Create Bank Account ---");

        int customerId = InputUtility.getPositiveInt(
            "Enter customer ID: "
        );

        String accountType = InputUtility.getString(
            "Enter account type (Savings/Current): "
        );

        Account account = operations.createAccount(
            customerId, accountType
        );

        System.out.println("\nAccount created successfully!");
        System.out.println(account);
    }

    // 3. View Customer Details
    private static void viewCustomerDetails() throws SQLException {

        System.out.println("\n--- View Customer Details ---");

        int customerId = InputUtility.getPositiveInt(
            "Enter customer ID: "
        );

        Customer customer = operations.getCustomerDetails(customerId);

        if (customer == null) {
            System.out.println("Customer not found.");
        } else {
            System.out.println("\nCustomer Details:");
            System.out.println(customer);
        }
    }

    // 4. Deposit Money
    private static void depositMoney()
            throws SQLException, InvalidAccountException {

        System.out.println("\n--- Deposit Money ---");

        long accountNumber = InputUtility.getAccountNumber(
            "Enter account number: "
        );

        BigDecimal amount = InputUtility.getAmount(
            "Enter deposit amount: "
        );

        operations.deposit(accountNumber, amount);

        System.out.println("\nDeposit completed successfully!");
    }

    // 5. Withdraw Money
    private static void withdrawMoney()
            throws SQLException, InvalidAccountException,
                   InsufficientBalanceException {

        System.out.println("\n--- Withdraw Money ---");

        long accountNumber = InputUtility.getAccountNumber(
            "Enter account number: "
        );

        BigDecimal amount = InputUtility.getAmount(
            "Enter withdrawal amount: "
        );

        operations.withdraw(accountNumber, amount);

        System.out.println("\nWithdrawal completed successfully!");
    }

    // 6. Check Account Balance
    private static void checkBalance()
            throws SQLException, InvalidAccountException {

        System.out.println("\n--- Check Account Balance ---");

        long accountNumber = InputUtility.getAccountNumber(
            "Enter account number: "
        );

        BigDecimal balance = operations.checkBalance(accountNumber);

        System.out.println("\nAccount Number: " + accountNumber);
        System.out.println("Available Balance: $" + balance);
    }

    // 7. Transfer Money
    private static void transferMoney()
            throws SQLException, InvalidAccountException,
                   InsufficientBalanceException {

        System.out.println("\n--- Transfer Money ---");

        long senderAccount = InputUtility.getAccountNumber(
            "Enter sender account number: "
        );

        long receiverAccount = InputUtility.getAccountNumber(
            "Enter receiver account number: "
        );

        BigDecimal amount = InputUtility.getAmount(
            "Enter transfer amount: "
        );

        operations.transfer(senderAccount, receiverAccount, amount);

        System.out.println("\nTransfer completed successfully!");
    }

    // 8. View Transaction History
    private static void viewTransactionHistory()
            throws SQLException, InvalidAccountException {

        System.out.println("\n--- Transaction History ---");

        long accountNumber = InputUtility.getAccountNumber(
            "Enter account number: "
        );

        List<Transaction> transactions =
                operations.getTransactionHistory(accountNumber);

        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        System.out.println("\nTransactions for Account: " + accountNumber);
        System.out.println("-----------------------------------------------");

        for (Transaction transaction : transactions) {
            System.out.println(transaction);
            System.out.println("-----------------------------------------------");
        }
    }
}
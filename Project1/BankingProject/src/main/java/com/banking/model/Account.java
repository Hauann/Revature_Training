package com.banking.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public abstract class Account {

    private long accountNumber;
    private int customerId;
    private BigDecimal balance;
    private LocalDate createdDate;

    // Default constructor
    public Account() {
    }

    // Constructor for creating a new account
    public Account(int customerId, BigDecimal balance,
                   LocalDate createdDate) {
        this.customerId = customerId;
        this.balance = balance;
        this.createdDate = createdDate;
    }

    // Constructor for retrieving an existing account
    public Account(long accountNumber, int customerId,
                   BigDecimal balance, LocalDate createdDate) {
        this.accountNumber = accountNumber;
        this.customerId = customerId;
        this.balance = balance;
        this.createdDate = createdDate;
    }

    // Getters and Setters
    public long getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(long accountNumber) {
        this.accountNumber = accountNumber;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
    }

    // Abstract method implemented by child classes
    public abstract String getAccountType();

    @Override
    public String toString() {
        return "Account Number: " + accountNumber
                + "\nCustomer ID: " + customerId
                + "\nAccount Type: " + getAccountType()
                + "\nBalance: " + balance
                + "\nCreated Date: " + createdDate;
    }
}
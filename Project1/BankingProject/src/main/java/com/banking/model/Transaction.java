package com.banking.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Transaction {

    private int transactionId;
    private long accountNumber;
    private String transactionType;
    private BigDecimal amount;
    private String transactionReference;
    private LocalDateTime transactionDate;
    private String transactionDirection;

    // Default constructor
    public Transaction() {
    }

    // Constructor for creating a new transaction
    public Transaction(long accountNumber, String transactionType,
                       BigDecimal amount, String transactionReference,
                       String transactionDirection) {

        this.accountNumber = accountNumber;
        this.transactionType = transactionType;
        this.amount = amount;
        this.transactionReference = transactionReference;
        this.transactionDirection = transactionDirection;
    }

    // Constructor for retrieving an existing transaction
    public Transaction(int transactionId, long accountNumber,
                       String transactionType, BigDecimal amount,
                       String transactionReference,
                       LocalDateTime transactionDate,
                       String transactionDirection) {

        this.transactionId = transactionId;
        this.accountNumber = accountNumber;
        this.transactionType = transactionType;
        this.amount = amount;
        this.transactionReference = transactionReference;
        this.transactionDate = transactionDate;
        this.transactionDirection = transactionDirection;
    }

    // Getters and Setters
    public int getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(int transactionId) {
        this.transactionId = transactionId;
    }

    public long getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(long accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getTransactionReference() {
        return transactionReference;
    }

    public void setTransactionReference(String transactionReference) {
        this.transactionReference = transactionReference;
    }

    public LocalDateTime getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(LocalDateTime transactionDate) {
        this.transactionDate = transactionDate;
    }

    public String getTransactionDirection() {
        return transactionDirection;
    }

    public void setTransactionDirection(String transactionDirection) {
        this.transactionDirection = transactionDirection;
    }

    @Override
    public String toString() {
        return "Transaction ID: " + transactionId
                + "\nAccount Number: " + accountNumber
                + "\nTransaction Type: " + transactionType
                + "\nDirection: " + transactionDirection
                + "\nAmount: " + amount
                + "\nReference: " + transactionReference
                + "\nTransaction Date: " + transactionDate;
    }
}
package com.banking;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

import com.banking.model.Customer;
import com.banking.model.Account;
import com.banking.model.Transaction;
import com.banking.exception.InvalidAccountException;
import com.banking.exception.InsufficientBalanceException;

public interface BankOperations {

    Customer createCustomer(
            String customerName, String email, String phone)
            throws SQLException;

    Account createAccount(int customerId, String accountType)
            throws SQLException;

    Customer getCustomerDetails(int customerId)
            throws SQLException;

    void deposit(long accountNumber, BigDecimal amount)
            throws SQLException, InvalidAccountException;

    void withdraw(long accountNumber, BigDecimal amount)
            throws SQLException, InvalidAccountException,
            InsufficientBalanceException;

    BigDecimal checkBalance(long accountNumber)
            throws SQLException, InvalidAccountException;

    void transfer(long senderAccount, long receiverAccount,
                  BigDecimal amount)
            throws SQLException, InvalidAccountException,
            InsufficientBalanceException;

    List<Transaction> getTransactionHistory(long accountNumber)
            throws SQLException, InvalidAccountException;
}
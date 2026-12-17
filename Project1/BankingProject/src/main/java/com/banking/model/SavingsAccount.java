package com.banking.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class SavingsAccount extends Account {

    public SavingsAccount() {
        super();
    }

    // Constructor for creating a new savings account
    public SavingsAccount(int customerId, BigDecimal balance,
                          LocalDate createdDate) {
        super(customerId, balance, createdDate);
    }

    // Constructor for retrieving an existing savings account
    public SavingsAccount(long accountNumber, int customerId,
                          BigDecimal balance, LocalDate createdDate) {
        super(accountNumber, customerId, balance, createdDate);
    }

    @Override
    public String getAccountType() {
        return "Savings";
    }
}
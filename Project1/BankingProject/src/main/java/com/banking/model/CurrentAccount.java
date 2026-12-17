package com.banking.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class CurrentAccount extends Account {

    public CurrentAccount() {
        super();
    }

    // Constructor for creating a new current account
    public CurrentAccount(int customerId, BigDecimal balance,
                          LocalDate createdDate) {
        super(customerId, balance, createdDate);
    }

    // Constructor for retrieving an existing current account
    public CurrentAccount(long accountNumber, int customerId,
                          BigDecimal balance, LocalDate createdDate) {
        super(accountNumber, customerId, balance, createdDate);
    }

    @Override
    public String getAccountType() {
        return "Current";
    }
}
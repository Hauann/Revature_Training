package com.banking.exception;

public class InsufficientBalanceException extends Exception {
	
	private static final long serialVersionUID = 1L;

    // Parameterized constructor
    public InsufficientBalanceException(String message) {
        super(message);
    }
}
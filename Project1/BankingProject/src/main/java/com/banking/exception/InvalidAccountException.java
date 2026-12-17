package com.banking.exception;

public class InvalidAccountException extends Exception {
	
	private static final long serialVersionUID = 1L;

    // Parameterized constructor
    public InvalidAccountException(String message) {
        super(message);
    }
}
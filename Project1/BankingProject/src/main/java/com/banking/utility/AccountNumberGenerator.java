package com.banking.utility;

import java.security.SecureRandom;

public class AccountNumberGenerator {

    private static final SecureRandom random = new SecureRandom();

    private AccountNumberGenerator() {
    }

    // Generate a 10-digit account number
    public static long generateAccountNumber() {

        long minimum = 1000000000L;
        long maximum = 9999999999L;

        return minimum + (long) (
            random.nextDouble() * (maximum - minimum + 1)
        );
    }
}
package com.banking.utility;

import java.math.BigDecimal;
import java.util.Scanner;

public class InputUtility {

    private static final Scanner scanner = new Scanner(System.in);

    // Private constructor prevents unnecessary objects
    private InputUtility() {
    }

    // Read a non-empty string
    public static String getString(String message) {

        while (true) {

            System.out.print(message);

            String input = scanner.nextLine().trim();

            if (!input.isEmpty()) {
                return input;
            }

            System.out.println("Input cannot be empty. Try again.");
        }
    }

    // Read an integer
    public static int getInt(String message) {

        while (true) {

            System.out.print(message);

            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);

            } catch (NumberFormatException e) {

                System.out.println("Invalid input. Enter a valid integer.");
            }
        }
    }

    // Read a positive integer
    public static int getPositiveInt(String message) {

        while (true) {

            int number = getInt(message);

            if (number > 0) {
                return number;
            }

            System.out.println("Value must be greater than zero.");
        }
    }

    // Read a positive account number
    public static long getAccountNumber(String message) {

        while (true) {

            System.out.print(message);

            String input = scanner.nextLine().trim();

            try {

                long accountNumber = Long.parseLong(input);

                if (accountNumber > 0) {
                    return accountNumber;
                }

                System.out.println(
                    "Account number must be positive."
                );

            } catch (NumberFormatException e) {

                System.out.println(
                    "Invalid account number. Try again."
                );
            }
        }
    }

    // Read a monetary amount
    public static BigDecimal getAmount(String message) {

        while (true) {

            System.out.print(message);

            String input = scanner.nextLine().trim();

            try {

                BigDecimal amount = new BigDecimal(input);

                if (amount.compareTo(BigDecimal.ZERO) > 0
                        && amount.scale() <= 2
                        && amount.precision() <= 12) {

                    return amount;
                }

                System.out.println(
                    "Enter an amount greater than zero "
                    + "with a maximum of two decimal places."
                );

            } catch (NumberFormatException e) {

                System.out.println(
                    "Invalid amount. Enter a valid monetary value."
                );
            }
        }
    }

    // Read an email address
    public static String getEmail(String message) {

        while (true) {

            String email = getString(message);

            if (email.matches(
                    "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {

                return email;
            }

            System.out.println("Please enter a valid email address.");
        }
    }

    // Read a phone number
    public static String getPhone(String message) {

        while (true) {

            String phone = getString(message);

            if (phone.matches("^\\+?[0-9]{7,15}$")) {
                return phone;
            }

            System.out.println("Please enter a valid phone number.");
        }
    }
}
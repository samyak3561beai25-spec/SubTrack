
package com.subtrack.Utility;

import java.util.Scanner;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;

public class InputValidator {

    // Read a valid integer within a range
    public static int readInt(
            Scanner sc, String message, int min, int max) {

        while (true) {
            try {
                System.out.print(message);

                int value = Integer.parseInt(sc.nextLine());

                if (value >= min && value <= max) {
                    return value;
                }

                System.out.println(
                    "Enter a number between " + min + " and " + max
                );

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    // Read non-empty text
    public static String readText(
            Scanner sc, String message) {

        while (true) {
            System.out.print(message);

            String value = sc.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("This field cannot be empty.");
        }
    }

    // Validate email format
    public static boolean isValidEmail(String email) {

        return email != null &&
               email.matches(
                   "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
               );
    }

    // Validate password length
    public static boolean isValidPassword(String password) {

        return password != null &&
               password.length() >= 8;
    }

    // Validate positive amount
    public static boolean isValidAmount(BigDecimal amount) {

        return amount != null &&
               amount.compareTo(BigDecimal.ZERO) > 0;
    }

    // Validate date format and prevent invalid dates
    public static LocalDate readDate(
            Scanner sc, String message) {

        while (true) {
            try {
                System.out.print(message);
                return LocalDate.parse(sc.nextLine());

            } catch (Exception e) {
                System.out.println(
                    "Invalid date! Use YYYY-MM-DD."
                );
            }
        }
    }

    // Validate month format
    public static YearMonth readMonth(
            Scanner sc, String message) {

        while (true) {
            try {
                System.out.print(message);
                return YearMonth.parse(sc.nextLine());

            } catch (Exception e) {
                System.out.println(
                    "Invalid month! Use YYYY-MM."
                );
            }
        }
    }
}

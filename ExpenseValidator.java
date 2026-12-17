
package com.subtrack.utility;

import java.time.LocalDate;

public class ExpenseValidator {

    public static boolean validName(String name) {
        return name != null && !name.trim().isEmpty();
    }

    public static boolean validAmount(double amount) {
        return amount > 0 && Double.isFinite(amount);
    }

    public static boolean validDate(LocalDate date) {
        return date != null;
    }

    public static boolean validMethod(String method) {

        if (method == null || method.trim().isEmpty()) {
            return true;
        }

        return method.equalsIgnoreCase("UPI")
                || method.equalsIgnoreCase("CARD")
                || method.equalsIgnoreCase("CASH");
    }
}

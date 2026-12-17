
package com.subtrack.utility;

public class PaymentValidator {

    public static boolean validAmount(double amount) {
        return amount > 0 && Double.isFinite(amount);
    }

    public static boolean validMethod(String method) {

        if (method == null) {
            return false;
        }

        return method.equalsIgnoreCase("UPI")
                || method.equalsIgnoreCase("CARD")
                || method.equalsIgnoreCase("CASH");
    }

    public static boolean validStatus(String status) {

        if (status == null) {
            return false;
        }

        return status.equalsIgnoreCase("SUCCESS")
                || status.equalsIgnoreCase("FAILED")
                || status.equalsIgnoreCase("PENDING");
    }
}

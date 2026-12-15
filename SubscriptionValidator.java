package com.subtrack.utility;

import java.time.LocalDate;

public class SubscriptionValidator {

    public static boolean validateServiceName(String name) {
        return name != null && !name.trim().isEmpty();
    }

    public static boolean validateAmount(double amount) {
        return Double.isFinite(amount) && amount > 0;
    }

    public static boolean validateBillingCycle(String cycle) {

        return cycle != null &&
                (cycle.equalsIgnoreCase("Monthly") ||
                 cycle.equalsIgnoreCase("Yearly"));
    }

    public static boolean validateStatus(String status) {

        return status != null &&
                (status.equalsIgnoreCase("ACTIVE") ||
                 status.equalsIgnoreCase("INACTIVE"));
    }

    public static boolean validateDate(LocalDate date) {
        return date != null;
    }

    public static LocalDate calculateRenewalDate(
            LocalDate startDate, String cycle) {

        if (startDate == null || !validateBillingCycle(cycle)) {
            throw new IllegalArgumentException(
                    "Invalid start date or billing cycle."
            );
        }

        if (cycle.equalsIgnoreCase("Monthly")) {
            return startDate.plusMonths(1);
        }

        return startDate.plusYears(1);
    }
}
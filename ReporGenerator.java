
package com.subtrack.utility;

import com.subtrack.model.Payment;
import com.subtrack.model.Expense;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class ReportGenerator {

    public static void exportPayments(
            List<Payment> payments, int userId) {

        File folder = new File("reports");
        folder.mkdirs();

        String fileName =
                "reports/payments_user_" + userId + ".csv";

        try (FileWriter writer = new FileWriter(fileName)) {

            writer.write(
                "Payment ID,Subscription ID,Amount,Date,Method,Status\n"
            );

            for (Payment p : payments) {

                writer.write(
                    p.getPaymentId() + ","
                    + p.getSubscriptionId() + ","
                    + p.getAmount() + ","
                    + p.getPaymentDate() + ","
                    + csv(p.getPaymentMethod()) + ","
                    + csv(p.getPaymentStatus()) + "\n"
                );
            }

            System.out.println(
                "Payment report exported: " + fileName
            );

        } catch (IOException e) {
            System.out.println("Payment export error: " + e.getMessage());
        }
    }

    public static void exportExpenses(
            List<Expense> expenses, int userId) {

        File folder = new File("reports");
        folder.mkdirs();

        String fileName =
                "reports/expenses_user_" + userId + ".csv";

        try (FileWriter writer = new FileWriter(fileName)) {

            writer.write(
                "Expense ID,Name,Category,Amount,Date,Payment Method,Description\n"
            );

            for (Expense e : expenses) {

                writer.write(
                    e.getExpenseId() + ","
                    + csv(e.getExpenseName()) + ","
                    + csv(e.getCategory()) + ","
                    + e.getAmount() + ","
                    + e.getExpenseDate() + ","
                    + csv(e.getPaymentMethod()) + ","
                    + csv(e.getDescription()) + "\n"
                );
            }

            System.out.println(
                "Expense report exported: " + fileName
            );

        } catch (IOException e) {
            System.out.println("Expense export error: " + e.getMessage());
        }
    }

    private static String csv(String value) {

        if (value == null) {
            return "";
        }

        return "\"" + value.replace("\"", "\"\"") + "\"";
    }
}

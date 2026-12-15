
package com.subtrack.threading;

import com.subtrack.dao.SubscriptionDAO;
import com.subtrack.model.Subscription;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class SubscriptionReminderTask implements Runnable {

    private final int userId;
    private final SubscriptionDAO dao = new SubscriptionDAO();

    public SubscriptionReminderTask(int userId) {
        this.userId = userId;
    }

    @Override
    public void run() {

        System.out.println(
                "\n[Background Thread] Checking subscription renewals..."
        );

        try {

            List<Subscription> subscriptions =
                    dao.getSubscriptions(userId);

            LocalDate today = LocalDate.now();

            for (Subscription s : subscriptions) {

                if (!s.getStatus().equalsIgnoreCase("ACTIVE")) {
                    continue;
                }

                long days = ChronoUnit.DAYS.between(
                        today, s.getRenewalDate()
                );

                if (days >= 0 && days <= 7) {

                    System.out.println(
                            "\n========== RENEWAL REMINDER =========="
                    );

                    System.out.println(
                            "Service: " + s.getServiceName()
                    );

                    System.out.println(
                            "Amount: Rs. " + s.getAmount()
                    );

                    System.out.println(
                            "Renewal Date: " + s.getRenewalDate()
                    );

                    System.out.println(
                            days == 0
                                    ? "Reminder: Renewal is due today!"
                                    : "Reminder: Renewal in " + days + " days!"
                    );
                }
            }

            System.out.println(
                    "[Background Thread] Renewal check completed."
            );

        } catch (Exception e) {

            System.out.println(
                    "Reminder task error: " + e.getMessage()
            );
        }
    }
}

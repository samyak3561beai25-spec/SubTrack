
package com.subtrack;

import java.util.Scanner;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeParseException;
import java.util.List;

import com.subtrack.model.User;
import com.subtrack.model.Payment;
import com.subtrack.model.Budget;
import com.subtrack.model.Expense;

import com.subtrack.service.UserService;
import com.subtrack.service.SubscriptionService;
import com.subtrack.service.PaymentService;
import com.subtrack.service.BudgetService;
import com.subtrack.service.ExpenseService;

import com.subtrack.threading.BackgroundTaskManager;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static UserService userService = new UserService();

    static SubscriptionService subscriptionService =
            new SubscriptionService();

    static PaymentService paymentService =
            new PaymentService();

    static BudgetService budgetService =
            new BudgetService();

    static ExpenseService expenseService =
            new ExpenseService();


    // =================================================
    // MAIN METHOD
    // =================================================

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== WELCOME TO SUBTRACK =====");
            System.out.println("1. Login");
            System.out.println("2. Sign Up");
            System.out.println("3. Exit");

            int choice = readInt("Enter your choice: ", 1, 3);

            switch (choice) {

                case 1: {

                    User loggedInUser = userService.login(sc);

                    if (loggedInUser != null) {
                        dashboard(loggedInUser);
                    }

                    break;
                }

                case 2:
                    userService.signup(sc);
                    break;

                case 3:
                    System.out.println(
                            "Thank you for using SubTrack!"
                    );

                    sc.close();
                    return;
            }
        }
    }


    // =================================================
    // USER DASHBOARD
    // =================================================

    public static void dashboard(User loggedInUser) {

        int userId = loggedInUser.getUserId();

        BackgroundTaskManager taskManager =
                new BackgroundTaskManager();

        try {

            /*
             * BACKGROUND TASK INTEGRATION
             *
             * Dhruv will add:
             * Subscription reminder task.
             *
             * Namish will add:
             * Background report task.
             *
             * Chakson will add:
             * Budget monitoring task.
             *
             * Their tasks will be registered here
             * after their classes are completed.
             */

            while (true) {

                System.out.println(
                        "\n========== SUBTRACK DASHBOARD =========="
                );

                System.out.println(
                        "Welcome, " + loggedInUser.getName()
                );

                System.out.println("1. Subscription Management");
                System.out.println("2. Payment Management");
                System.out.println("3. Budget Management");
                System.out.println("4. Expense Management");
                System.out.println("5. Logout");

                int choice = readInt(
                        "Enter your choice: ", 1, 5
                );

                switch (choice) {

                    case 1:
                        subscriptionMenu(userId);
                        break;

                    case 2:
                        paymentMenu(userId);
                        break;

                    case 3:
                        budgetMenu(userId);
                        break;

                    case 4:
                        expenseMenu(userId);
                        break;

                    case 5:
                        System.out.println(
                                "Logged out successfully!"
                        );
                        return;
                }
            }

        } finally {

            // Stop background tasks when the user logs out.
            taskManager.stopAllTasks();
        }
    }


    // =================================================
    // SUBSCRIPTION MANAGEMENT
    // =================================================

    public static void subscriptionMenu(int userId) {

        while (true) {

            System.out.println(
                    "\n===== SUBSCRIPTION MANAGEMENT ====="
            );

            System.out.println("1. Add Subscription");
            System.out.println("2. View Subscriptions");
            System.out.println("3. Update Subscription");
            System.out.println("4. Delete Subscription");
            System.out.println("5. Back to Dashboard");

            int choice = readInt(
                    "Enter your choice: ", 1, 5
            );

            switch (choice) {

                case 1:
                    subscriptionService.addSubscription(sc, userId);
                    break;

                case 2:
                    subscriptionService.viewSubscriptions(userId);
                    break;

                case 3:
                    subscriptionService.updateSubscription(sc, userId);
                    break;

                case 4:
                    subscriptionService.deleteSubscription(sc, userId);
                    break;

                case 5:
                    return;
            }
        }
    }


    // =================================================
    // PAYMENT MANAGEMENT
    // =================================================

    public static void paymentMenu(int userId) {

        while (true) {

            System.out.println(
                    "\n===== PAYMENT MANAGEMENT ====="
            );

            System.out.println("1. Record Payment");
            System.out.println("2. View Payment History");
            System.out.println("3. View Total Payments");
            System.out.println("4. Back to Dashboard");

            int choice = readInt(
                    "Enter your choice: ", 1, 4
            );

            switch (choice) {

                case 1:
                    recordPayment(userId);
                    break;

                case 2:
                    viewPaymentHistory(userId);
                    break;

                case 3:
                    viewTotalPayments(userId);
                    break;

                case 4:
                    return;
            }
        }
    }


    public static void recordPayment(int userId) {

        System.out.println("\n===== RECORD PAYMENT =====");

        int subscriptionId = readInt(
                "Enter Subscription ID: ", 1, Integer.MAX_VALUE
        );

        BigDecimal amount = readAmount(
                "Enter Amount: "
        );

        LocalDate paymentDate = readDate(
                "Enter Payment Date (YYYY-MM-DD): "
        );

        String method = readNonEmpty(
                "Enter Payment Method (UPI/Card/Cash): "
        );

        String status = readNonEmpty(
                "Enter Payment Status (SUCCESS/FAILED/PENDING): "
        ).toUpperCase();

        String reference = readOptional(
                "Enter Transaction Reference: "
        );

        Payment payment = new Payment(
                userId,
                subscriptionId,
                null,
                amount,
                paymentDate,
                method,
                status,
                reference
        );

        paymentService.recordPayment(payment);
    }


    public static void viewPaymentHistory(int userId) {

        System.out.println("\n===== PAYMENT HISTORY =====");

        List<Payment> payments =
                paymentService.getPaymentHistory(userId);

        if (payments == null || payments.isEmpty()) {

            System.out.println("No payment history found.");
            return;
        }

        for (Payment p : payments) {

            System.out.println("----------------------------");

            System.out.println(
                    "Payment ID: " + p.getPaymentId()
            );

            System.out.println(
                    "Subscription: " + p.getServiceName()
            );

            System.out.println(
                    "Amount: Rs. " + p.getAmount()
            );

            System.out.println(
                    "Date: " + p.getPaymentDate()
            );

            System.out.println(
                    "Method: " + p.getPaymentMethod()
            );

            System.out.println(
                    "Status: " + p.getPaymentStatus()
            );

            System.out.println(
                    "Reference: " + p.getTransactionReference()
            );
        }
    }


    public static void viewTotalPayments(int userId) {

        BigDecimal total =
                paymentService.getTotalPayments(userId);

        System.out.println("\n===== TOTAL PAYMENTS =====");

        System.out.println(
                "Total Successfully Paid: Rs. " + total
        );
    }


    // =================================================
    // BUDGET MANAGEMENT
    // =================================================

    public static void budgetMenu(int userId) {

        while (true) {

            System.out.println(
                    "\n===== BUDGET MANAGEMENT ====="
            );

            System.out.println("1. Set Monthly Budget");
            System.out.println("2. View Budgets");
            System.out.println("3. Delete Budget");
            System.out.println("4. Back to Dashboard");

            int choice = readInt(
                    "Enter your choice: ", 1, 4
            );

            switch (choice) {

                case 1:
                    setBudget(userId);
                    break;

                case 2:
                    viewBudgets(userId);
                    break;

                case 3:
                    deleteBudget(userId);
                    break;

                case 4:
                    return;
            }
        }
    }


    public static void setBudget(int userId) {

        System.out.println("\n===== SET MONTHLY BUDGET =====");

        String category = readNonEmpty(
                "Enter Category: "
        );

        BigDecimal amount = readAmount(
                "Enter Budget Amount: "
        );

        YearMonth month = readMonth(
                "Enter Month (YYYY-MM): "
        );

        Budget budget = new Budget(
                userId,
                category,
                amount,
                month.atDay(1)
        );

        budgetService.setBudget(budget);
    }


    public static void viewBudgets(int userId) {

        System.out.println("\n===== YOUR BUDGETS =====");

        List<Budget> budgets =
                budgetService.viewBudgets(userId);

        if (budgets == null || budgets.isEmpty()) {

            System.out.println("No budgets found.");
            return;
        }

        for (Budget b : budgets) {

            BigDecimal spent =
                    budgetService.getBudgetSpending(b);

            BigDecimal remaining =
                    budgetService.getRemainingBudget(b, spent);

            System.out.println("----------------------------");

            System.out.println(
                    "Budget ID: " + b.getBudgetId()
            );

            System.out.println(
                    "Category: " + b.getCategory()
            );

            System.out.println(
                    "Month: " + b.getBudgetMonth()
            );

            System.out.println(
                    "Budget: Rs. " + b.getBudgetAmount()
            );

            System.out.println(
                    "Spent: Rs. " + spent
            );

            System.out.println(
                    "Remaining: Rs. " + remaining
            );

            if (remaining.compareTo(BigDecimal.ZERO) < 0) {

                System.out.println(
                        "Warning: Budget exceeded!"
                );
            }
        }
    }


    public static void deleteBudget(int userId) {

        int budgetId = readInt(
                "Enter Budget ID to delete: ",
                1,
                Integer.MAX_VALUE
        );

        budgetService.deleteBudget(budgetId, userId);
    }


    // =================================================
    // EXPENSE MANAGEMENT
    // =================================================

    public static void expenseMenu(int userId) {

        while (true) {

            System.out.println(
                    "\n===== EXPENSE MANAGEMENT ====="
            );

            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Update Expense");
            System.out.println("4. Delete Expense");
            System.out.println("5. Monthly Expense Report");
            System.out.println("6. Back to Dashboard");

            int choice = readInt(
                    "Enter your choice: ", 1, 6
            );

            switch (choice) {

                case 1:
                    addExpense(userId);
                    break;

                case 2:
                    viewExpenses(userId);
                    break;

                case 3:
                    updateExpense(userId);
                    break;

                case 4:
                    deleteExpense(userId);
                    break;

                case 5:
                    monthlyExpenseReport(userId);
                    break;

                case 6:
                    return;
            }
        }
    }


    public static void addExpense(int userId) {

        System.out.println("\n===== ADD EXPENSE =====");

        String name = readNonEmpty(
                "Enter Expense Name: "
        );

        String category = readNonEmpty(
                "Enter Category: "
        );

        BigDecimal amount = readAmount(
                "Enter Amount: "
        );

        LocalDate date = readDate(
                "Enter Date (YYYY-MM-DD): "
        );

        String method = readNonEmpty(
                "Enter Payment Method: "
        );

        String description = readOptional(
                "Enter Description: "
        );

        Expense expense = new Expense(
                userId,
                name,
                category,
                amount,
                date,
                method,
                description
        );

        expenseService.addExpense(expense);
    }


    public static void viewExpenses(int userId) {

        System.out.println("\n===== YOUR EXPENSES =====");

        List<Expense> expenses =
                expenseService.viewExpenses(userId);

        if (expenses == null || expenses.isEmpty()) {

            System.out.println("No expenses found.");
            return;
        }

        for (Expense e : expenses) {

            System.out.println("----------------------------");

            System.out.println(
                    "Expense ID: " + e.getExpenseId()
            );

            System.out.println(
                    "Name: " + e.getExpenseName()
            );

            System.out.println(
                    "Category: " + e.getCategory()
            );

            System.out.println(
                    "Amount: Rs. " + e.getAmount()
            );

            System.out.println(
                    "Date: " + e.getExpenseDate()
            );

            System.out.println(
                    "Payment Method: " + e.getPaymentMethod()
            );

            System.out.println(
                    "Description: " + e.getDescription()
            );
        }
    }


    public static void updateExpense(int userId) {

        System.out.println("\n===== UPDATE EXPENSE =====");

        int id = readInt(
                "Enter Expense ID: ",
                1,
                Integer.MAX_VALUE
        );

        String name = readNonEmpty(
                "Enter New Expense Name: "
        );

        String category = readNonEmpty(
                "Enter New Category: "
        );

        BigDecimal amount = readAmount(
                "Enter New Amount: "
        );

        LocalDate date = readDate(
                "Enter New Date (YYYY-MM-DD): "
        );

        String method = readNonEmpty(
                "Enter New Payment Method: "
        );

        String description = readOptional(
                "Enter New Description: "
        );

        Expense expense = new Expense(
                userId,
                name,
                category,
                amount,
                date,
                method,
                description
        );

        expense.setExpenseId(id);

        expenseService.updateExpense(expense);
    }


    public static void deleteExpense(int userId) {

        int id = readInt(
                "Enter Expense ID to delete: ",
                1,
                Integer.MAX_VALUE
        );

        expenseService.deleteExpense(id, userId);
    }


    public static void monthlyExpenseReport(int userId) {

        YearMonth month = readMonth(
                "Enter Month (YYYY-MM): "
        );

        BigDecimal total =
                expenseService.getMonthlyExpenses(
                        userId,
                        month.atDay(1)
                );

        System.out.println(
                "\n===== MONTHLY EXPENSE REPORT ====="
        );

        System.out.println("Month: " + month);

        System.out.println(
                "Total Expenses: Rs. " + total
        );
    }


    // =================================================
    // INPUT VALIDATION METHODS
    // =================================================

    public static int readInt(
            String message, int min, int max) {

        while (true) {

            System.out.print(message);

            try {

                int value = Integer.parseInt(sc.nextLine().trim());

                if (value >= min && value <= max) {
                    return value;
                }

                System.out.println(
                        "Please enter a number between "
                                + min + " and " + max
                );

            } catch (NumberFormatException e) {

                System.out.println(
                        "Invalid input! Please enter a number."
                );
            }
        }
    }


    public static String readNonEmpty(String message) {

        while (true) {

            System.out.print(message);

            String value = sc.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println(
                    "This field cannot be empty."
            );
        }
    }


    public static String readOptional(String message) {

        System.out.print(message);

        return sc.nextLine().trim();
    }


    public static BigDecimal readAmount(String message) {

        while (true) {

            System.out.print(message);

            try {

                BigDecimal amount =
                        new BigDecimal(sc.nextLine().trim());

                if (amount.compareTo(BigDecimal.ZERO) > 0) {
                    return amount;
                }

                System.out.println(
                        "Amount must be greater than zero."
                );

            } catch (NumberFormatException e) {

                System.out.println(
                        "Invalid amount! Enter a valid number."
                );
            }
        }
    }


    public static LocalDate readDate(String message) {

        while (true) {

            System.out.print(message);

            try {

                return LocalDate.parse(
                        sc.nextLine().trim()
                );

            } catch (DateTimeParseException e) {

                System.out.println(
                        "Invalid date! Use YYYY-MM-DD."
                );
            }
        }
    }


    public static YearMonth readMonth(String message) {

        while (true) {

            System.out.print(message);

            try {

                return YearMonth.parse(
                        sc.nextLine().trim()
                );

            } catch (DateTimeParseException e) {

                System.out.println(
                        "Invalid month! Use YYYY-MM."
                );
            }
        }
    }
}

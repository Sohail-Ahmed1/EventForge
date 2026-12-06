
import java.util.Scanner;

public class project6 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String again;

        System.out.println("================================");
        System.out.println("       EVENTFORGE");
        System.out.println("   EVENT BUDGET ANALYZER");
        System.out.println("================================");

        do {

            // Step 1: Enter available budget
            System.out.print("\nEnter available budget: ");
            double budget = sc.nextDouble();

            // Step 2: Enter expenses
            System.out.print("Enter venue cost: ");
            double venue = sc.nextDouble();

            System.out.print("Enter refreshments cost: ");
            double refreshments = sc.nextDouble();

            System.out.print("Enter materials cost: ");
            double materials = sc.nextDouble();

            System.out.print("Enter miscellaneous cost: ");
            double miscellaneous = sc.nextDouble();

            // Step 3: Enter minimum reserve
            System.out.print("Enter minimum reserve: ");
            double reserve = sc.nextDouble();

            // Step 4: Calculate total expenditure
            double totalCost = venue + refreshments
                    + materials + miscellaneous;

            // Step 5: Calculate remaining budget
            double remaining = budget - totalCost;

            // Step 6: Display report
            System.out.println("\n======= EVENT REPORT =======");

            System.out.println("Available Budget: " + budget);
            System.out.println("Total Expenses: " + totalCost);

            if (remaining >= 0) {
                System.out.println("Remaining Budget: " + remaining);
            } else {
                System.out.println("Budget Deficit: " + (-remaining));
            }

            // Step 7: Check conditions
            boolean withinBudget = totalCost <= budget;
            boolean reserveMet = remaining >= reserve;

            System.out.println("\n======= RESULT =======");

            if (!withinBudget) {

                System.out.println("Recommendation: NO-GO");
                System.out.println("Reason: Expenses exceed budget.");

            } else if (!reserveMet) {

                System.out.println("Recommendation: MODIFY");
                System.out.println("Reason: Minimum reserve not available.");

            } else {

                System.out.println("Recommendation: GO");
                System.out.println("Reason: Budget and reserve conditions passed.");

            }

            // Step 8: Ask user to continue
            System.out.print("\nEvaluate another event? (yes/no): ");
            again = sc.next();

        } while (again.equalsIgnoreCase("yes"));

        System.out.println("\nThank you for using EventForge!");

        sc.close();
    }
}

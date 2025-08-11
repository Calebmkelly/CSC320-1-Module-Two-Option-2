import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        System.out.println("Testing Java in Progress..");
        Scanner scanner = new Scanner(System.in);

        // Prompt for coupon amount
        System.out.print("Enter coupon amount as a decimal (e.g., 0.10 for 10%): ");
        double coupon = scanner.nextDouble();

        // Validate coupon amount
        if (coupon > 1.0 || coupon <= 0.0) {
            System.out.println("Invalid coupon value. Setting coupon to 10% (0.10).");
            coupon = 0.10;
        }

        // Prompt for weekly grocery bills
        System.out.print("Enter grocery bill for week 1: ");
        double week1 = scanner.nextDouble();
        System.out.print("Enter grocery bill for week 2: ");
        double week2 = scanner.nextDouble();
        System.out.print("Enter grocery bill for week 3: ");
        double week3 = scanner.nextDouble();
        System.out.print("Enter grocery bill for week 4: ");
        double week4 = scanner.nextDouble();

        double monthlyTotal = week1 + week2 + week3 + week4;
        double weeklyAverage = monthlyTotal / 4.0;

        // Calculate with coupon
        double monthlyTotalWithCoupon = monthlyTotal * (1 - coupon);
        double weeklyAverageWithCoupon = monthlyTotalWithCoupon / 4.0;

        // Display results
        System.out.printf("Monthly total without coupon: $%.2f%n", monthlyTotal);
        System.out.printf("Weekly average without coupon: $%.2f%n", weeklyAverage);
        System.out.printf("Monthly total with coupon: $%.2f%n", monthlyTotalWithCoupon);
        System.out.printf("Weekly average with coupon: $%.2f%n", weeklyAverageWithCoupon);

        scanner.close();
    }
}

import java.util.Scanner;

public class EmployeeBonus {
    public static void main(String[] args) {
        // Create a Scanner object to read input from the user
        Scanner scanner = new Scanner(System.in);

        // Prompt the user to enter the employee's salary
        System.out.print("Enter the employee's salary: ");
        double salary = scanner.nextDouble();

        // Prompt the user to enter the employee's years of service
        System.out.print("Enter the employee's years of service: ");
        int yearsOfService = scanner.nextInt();

        // Initialize bonus percentage
        double bonusPercentage = 0.0;

        // Check if the employee is eligible for a bonus
        if (yearsOfService > 5) {
            bonusPercentage = 0.05; // 5% bonus
        }

        // Calculate the bonus amount
        double bonusAmount = salary * bonusPercentage;

        // Print the bonus amount
        if (bonusAmount > 0) {
            System.out.println("The employee is eligible for a bonus.");
            System.out.println("Bonus Amount: " + bonusAmount);
        } else {
            System.out.println("The employee is not eligible for a bonus.");
        }

        // Close the scanner
        scanner.close();
    }
}
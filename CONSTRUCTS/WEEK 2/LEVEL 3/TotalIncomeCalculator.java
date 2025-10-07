import java.util.Scanner;

public class TotalIncomeCalculator {
    public static void main(String[] args) {
        // Step 1: Create a Scanner object to take user input
        Scanner scanner = new Scanner(System.in);

        // Step 2: Prompt the user to enter the salary
        System.out.print("Enter the salary: ");
        double salary = scanner.nextDouble();

        // Step 3: Prompt the user to enter the bonus
        System.out.print("Enter the bonus: ");
        double bonus = scanner.nextDouble();

        // Step 4: Calculate the total income
        double totalIncome = salary + bonus;

        // Step 5: Print the result
        System.out.printf("The salary is INR %.2f and bonus is INR %.2f. Hence, Total Income is INR %.2f%n", salary, bonus, totalIncome);

        // Step 6: Close the scanner to avoid resource leak
        scanner.close();
    }
}
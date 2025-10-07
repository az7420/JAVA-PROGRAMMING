import java.util.Scanner;

public class SumUntilZero {
    public static void main(String[] args) {
        // Create a Scanner object to read input from the user
        Scanner scanner = new Scanner(System.in);

        // Initialize the total sum to 0.0
        double total = 0.0;

        // Prompt the user to enter a number
        System.out.print("Enter a number (enter 0 to stop): ");
        double number = scanner.nextDouble();

        // Use a while loop to keep adding numbers until the user enters 0
        while (number != 0) {
            total += number; // Add the entered number to the total
            System.out.print("Enter another number (enter 0 to stop): ");
            number = scanner.nextDouble(); // Ask the user to input again
        }

        // Display the total sum
        System.out.println("The total sum is: " + total);

        // Close the scanner
        scanner.close();
    }
}
import java.util.Scanner;

public class GreatestFactor {
    public static void main(String[] args) {
        // Create a Scanner object to read input from the user
        Scanner scanner = new Scanner(System.in);

        // Prompt the user to enter a number
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        // Check if the number is a positive integer
        if (number <= 1) {
            System.out.println("Please enter a valid number greater than 1.");
        } else {
            // Initialize the greatestFactor variable
            int greatestFactor = 1;

            // Loop from the last but one number down to 1
            for (int i = number - 1; i >= 1; i--) {
                // Check if the number is divisible by i
                if (number % i == 0) {
                    greatestFactor = i; // Assign i to greatestFactor
                    break; // Exit the loop
                }
            }

            // Display the greatest factor
            System.out.println("The greatest factor of " + number + " (besides itself) is: " + greatestFactor);
        }

        // Close the scanner
        scanner.close();
    }
}
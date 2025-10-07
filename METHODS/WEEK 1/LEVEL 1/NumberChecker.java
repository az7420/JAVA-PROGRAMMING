import java.util.Scanner;

public class NumberChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Get user input
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        // Check the number using the method
        int result = checkNumber(number);

        // Display the result
        if (result == 1) {
            System.out.println(number + " is positive.");
        } else if (result == -1) {
            System.out.println(number + " is negative.");
        } else {
            System.out.println(number + " is zero.");
        }

        scanner.close();
    }

    // Method to check if a number is positive, negative, or zero
    public static int checkNumber(int num) {
        if (num > 0) {
            return 1;   // Positive
        } else if (num < 0) {
            return -1;  // Negative
        } else {
            return 0;   // Zero
        }
    }
}
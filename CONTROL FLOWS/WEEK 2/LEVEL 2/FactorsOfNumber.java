import java.util.Scanner;

public class FactorsOfNumber {
    public static void main(String[] args) {
        // Create a Scanner object to read input from the user
        Scanner scanner = new Scanner(System.in);

        // Prompt the user to enter a number
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        // Check if the number is a positive integer
        if (number <= 0) {
            System.out.println("Please enter a valid positive integer.");
        } else {
            System.out.println("The factors of " + number + " are:");

            // Loop from 1 to the number
            for (int i = 1; i <= number; i++) {
                // Check if the number is divisible by i
                if (number % i == 0) {
                    System.out.println(i);
                }
            }
        }

        // Close the scanner
        scanner.close();
    }
}
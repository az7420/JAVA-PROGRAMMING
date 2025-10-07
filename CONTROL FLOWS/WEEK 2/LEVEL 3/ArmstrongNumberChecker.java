import java.util.Scanner;

public class ArmstrongNumberChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        // Step 1: Initialize variables
        int originalNumber = number; // Store the original number
        int sum = 0; // Initialize sum to store the sum of cubes of digits

        // Step 2: Loop through the number to calculate the sum of cubes of its digits
        while (originalNumber != 0) {
            // Step 3: Extract the last digit using modulus operator
            int remainder = originalNumber % 10;

            // Step 4: Calculate the cube of the digit and add it to the sum
            sum += Math.pow(remainder, 3);

            // Step 5: Remove the last digit from the original number
            originalNumber = originalNumber / 10;
        }

        // Step 6: Check if the sum of cubes is equal to the original number
        if (number == sum) {
            System.out.println(number + " is an Armstrong number.");
        } else {
            System.out.println(number + " is not an Armstrong number.");
        }
    }
}
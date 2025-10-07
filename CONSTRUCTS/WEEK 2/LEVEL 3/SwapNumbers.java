import java.util.Scanner;

public class SwapNumbers {
    public static void main(String[] args) {
        // Step 1: Create a Scanner object to take user input
        Scanner scanner = new Scanner(System.in);

        // Step 2: Prompt the user to enter the first number
        System.out.print("Enter the first number (number1): ");
        int number1 = scanner.nextInt();

        // Step 3: Prompt the user to enter the second number
        System.out.print("Enter the second number (number2): ");
        int number2 = scanner.nextInt();

        // Step 4: Swap the numbers using a temporary variable
        int temp = number1; // Store the value of number1 in a temporary variable
        number1 = number2; // Assign the value of number2 to number1
        number2 = temp;    // Assign the value of the temporary variable to number2

        // Step 5: Print the swapped numbers
        System.out.println("The swapped numbers are " + number1 + " and " + number2);

        // Step 6: Close the scanner to avoid resource leak
        scanner.close();
    }
}
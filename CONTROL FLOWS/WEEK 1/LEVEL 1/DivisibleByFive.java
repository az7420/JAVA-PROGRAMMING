import java.util.Scanner;

public class DivisibleByFive {
    public static void main(String[] args) {
        // Create a Scanner object to read input
        Scanner scanner = new Scanner(System.in);

        // Prompt the user to enter a number
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        // Check if the number is divisible by 5
        boolean isDivisibleByFive = (number % 5 == 0);

        // Output the result
        System.out.println("Is the number " + number + " divisible by 5? " + isDivisibleByFive);

        // Close the scanner
        scanner.close();
    }
}

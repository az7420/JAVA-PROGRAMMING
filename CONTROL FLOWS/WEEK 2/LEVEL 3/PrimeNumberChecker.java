import java.util.Scanner;

public class PrimeNumberChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number greater than 1: ");
        int number = scanner.nextInt();

        // Check if the number is greater than 1
        if (number <= 1) {
            System.out.println(number + " is not a prime number.");
            return;
        }

        // Assume the number is prime initially
        boolean isPrime = true;

        // Loop through numbers from 2 to the square root of the number
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                // If the number is divisible by any other number, it's not prime
                isPrime = false;
                break;
            }
        }

        // Display the result
        if (isPrime) {
            System.out.println(number + " is a prime number.");
        } else {
            System.out.println(number + " is not a prime number.");
        }
    }
}
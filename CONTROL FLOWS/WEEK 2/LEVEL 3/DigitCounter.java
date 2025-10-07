import java.util.Scanner;

public class DigitCounter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int number = scanner.nextInt();

        // Step 1: Initialize a counter variable
        int count = 0;

        // Step 2: Handle the case for 0 explicitly
        if (number == 0) {
            count = 1;
        } else {
            // Step 3: Loop to count the digits
            while (number != 0) {
                // Step 4: Remove the last digit from the number
                number = number / 10;

                // Step 5: Increment the counter
                count++;
            }
        }

        // Step 6: Display the count of digits
        System.out.println("Number of digits: " + count);
    }
}

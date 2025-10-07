import java.util.Scanner;

public class NumberReverser {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Take user input for the number
        System.out.print("Enter a number: ");
        long number = scanner.nextLong();
        
        // Handle negative numbers
        boolean isNegative = false;
        if (number < 0) {
            isNegative = true;
            number = Math.abs(number);
        }
        
        // Special case: if number is 0
        if (number == 0) {
            System.out.println("Reversed number: 0");
            scanner.close();
            return;
        }
        
        // Count the number of digits
        int digitCount = 0;
        long temp = number;
        while (temp != 0) {
            temp /= 10;
            digitCount++;
        }
        
        // Create array to store digits
        int[] digits = new int[digitCount];
        
        // Extract digits and store in array
        temp = number;
        for (int i = 0; i < digitCount; i++) {
            digits[i] = (int)(temp % 10);
            temp /= 10;
        }
        
        // Create reversed number from array
        long reversedNumber = 0;
        for (int i = 0; i < digitCount; i++) {
            reversedNumber = reversedNumber * 10 + digits[i];
        }
        
        // Apply negative sign if original number was negative
        if (isNegative) {
            reversedNumber *= -1;
        }
        
        // Display results
        System.out.println("\nOriginal number: " + number);
        System.out.print("Digits in reverse order: ");
        for (int digit : digits) {
            System.out.print(digit + " ");
        }
        System.out.println("\nReversed number: " + reversedNumber);
        
        scanner.close();
    }
}
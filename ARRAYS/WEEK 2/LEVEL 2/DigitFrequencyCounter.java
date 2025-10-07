import java.util.Scanner;

public class DigitFrequencyCounter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a number: ");
        long number = scanner.nextLong();
        
        // Handle negative numbers
        number = Math.abs(number);
        
        // Special case for 0
        if (number == 0) {
            System.out.println("Digit 0 occurs 1 time");
            scanner.close();
            return;
        }
        
        // Count number of digits
        int digitCount = 0;
        long temp = number;
        while (temp != 0) {
            temp /= 10;
            digitCount++;
        }
        
        // Array to store digits
        int[] digits = new int[digitCount];
        
        // Extract digits and store in array
        temp = number;
        for (int i = digitCount - 1; i >= 0; i--) {
            digits[i] = (int)(temp % 10);
            temp /= 10;
        }
        
        // Array to store frequency of each digit (0-9)
        int[] frequency = new int[10];
        
        // Calculate frequency of each digit
        for (int digit : digits) {
            frequency[digit]++;
        }
        
        // Display results
        System.out.println("\nDigit Frequency:");
        for (int i = 0; i < 10; i++) {
            if (frequency[i] > 0) {
                System.out.printf("Digit %d occurs %d %s%n", 
                                i, frequency[i], 
                                frequency[i] == 1 ? "time" : "times");
            }
        }
        
        scanner.close();
    }
}
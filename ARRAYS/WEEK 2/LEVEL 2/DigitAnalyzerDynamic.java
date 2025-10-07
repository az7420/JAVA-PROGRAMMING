import java.util.Scanner;
import java.util.Arrays;

public class DigitAnalyzerDynamic {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int maxDigit = 10; // Initial size
        int[] digits = new int[maxDigit];
        int index = 0;
        
        // Take user input for the number
        System.out.print("Enter a number: ");
        long number = scanner.nextLong();
        
        // Handle negative numbers by converting to positive
        number = Math.abs(number);
        
        // Extract digits and store in array
        while (number != 0) {
            // If array is full, expand it
            if (index == maxDigit) {
                maxDigit += 10; // Increase size by 10
                int[] temp = new int[maxDigit];
                // Copy existing digits to new array
                System.arraycopy(digits, 0, temp, 0, digits.length);
                digits = temp; // Replace old array with expanded one
            }
            
            digits[index] = (int)(number % 10);
            number /= 10;
            index++;
        }
        
        // If no digits were extracted (input was 0)
        if (index == 0) {
            digits[0] = 0;
            index = 1;
        }
        
        // Find largest and second largest digits
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        
        for (int i = 0; i < index; i++) {
            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];
            } else if (digits[i] > secondLargest && digits[i] != largest) {
                secondLargest = digits[i];
            }
        }
        
        // Handle case where all digits are the same
        if (secondLargest == Integer.MIN_VALUE) {
            secondLargest = largest;
        }
        
        // Display results
        System.out.println("\nDigits in the number:");
        for (int i = 0; i < index; i++) {
            System.out.print(digits[i] + " ");
        }
        
        System.out.println("\nNumber of digits: " + index);
        System.out.println("Largest digit: " + largest);
        System.out.println("Second largest digit: " + secondLargest);
        
        scanner.close();
    }
}
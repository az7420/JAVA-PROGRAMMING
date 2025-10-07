import java.util.Arrays;

public class NumberChecker2 {
    public static void main(String[] args) {
        int number = 12321;
        
        System.out.println("Number: " + number);
        System.out.println("Digit count: " + countDigits(number));
        
        int[] digits = storeDigits(number);
        System.out.println("Original digits: " + Arrays.toString(digits));
        
        int[] reversed = reverseDigitsArray(digits);
        System.out.println("Reversed digits: " + Arrays.toString(reversed));
        
        System.out.println("Is palindrome? " + isPalindrome(digits));
        System.out.println("Is duck number? " + isDuckNumber(digits));
        
        // Compare with another number
        int compareNum = 12345;
        int[] compareDigits = storeDigits(compareNum);
        System.out.println("\nComparison with " + compareNum + ":");
        System.out.println("Arrays equal? " + areArraysEqual(digits, compareDigits));
    }

    // Count digits in a number (handles negative numbers)
    public static int countDigits(int number) {
        if (number == 0) return 1;
        number = Math.abs(number);
        int count = 0;
        while (number != 0) {
            number /= 10;
            count++;
        }
        return count;
    }

    // Store digits in an array (maintains original order)
    public static int[] storeDigits(int number) {
        int count = countDigits(number);
        int[] digits = new int[count];
        number = Math.abs(number);
        
        for (int i = count - 1; i >= 0; i--) {
            digits[i] = number % 10;
            number /= 10;
        }
        return digits;
    }

    // Reverse the digits array
    public static int[] reverseDigitsArray(int[] digits) {
        int[] reversed = new int[digits.length];
        for (int i = 0; i < digits.length; i++) {
            reversed[i] = digits[digits.length - 1 - i];
        }
        return reversed;
    }

    // Compare two arrays for equality
    public static boolean areArraysEqual(int[] arr1, int[] arr2) {
        if (arr1.length != arr2.length) return false;
        for (int i = 0; i < arr1.length; i++) {
            if (arr1[i] != arr2[i]) return false;
        }
        return true;
    }

    // Check for palindrome number
    public static boolean isPalindrome(int[] digits) {
        int[] reversed = reverseDigitsArray(digits);
        return areArraysEqual(digits, reversed);
    }

    // Check for duck number (has at least one non-leading zero)
    public static boolean isDuckNumber(int[] digits) {
        // Check all digits except first for zero
        for (int i = 1; i < digits.length; i++) {
            if (digits[i] == 0) {
                return true;
            }
        }
        return false;
    }
}

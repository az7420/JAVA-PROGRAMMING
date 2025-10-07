import java.util.Arrays;

public class NumberChecker1 {
    public static void main(String[] args) {
        int number = 21;
        
        System.out.println("Number: " + number);
        System.out.println("Digit count: " + countDigits(number));
        
        int[] digits = storeDigits(number);
        System.out.println("Digits: " + Arrays.toString(digits));
        
        System.out.println("Sum of digits: " + sumOfDigits(digits));
        System.out.println("Sum of squared digits: " + sumOfSquaredDigits(digits));
        System.out.println("Is Harshad number? " + isHarshadNumber(number, digits));
        
        int[][] frequency = digitFrequency(digits);
        System.out.println("Digit frequency:");
        for(int[] entry : frequency) {
            System.out.println(entry[0] + ": " + entry[1]);
        }
    }

    // Count digits in a number
    public static int countDigits(int number) {
        if(number == 0) return 1;
        number = Math.abs(number);
        int count = 0;
        while(number != 0) {
            number /= 10;
            count++;
        }
        return count;
    }

    // Store digits in an array
    public static int[] storeDigits(int number) {
        int count = countDigits(number);
        int[] digits = new int[count];
        number = Math.abs(number);
        
        for(int i = count-1; i >= 0; i--) {
            digits[i] = number % 10;
            number /= 10;
        }
        return digits;
    }

    // Calculate sum of digits
    public static int sumOfDigits(int[] digits) {
        int sum = 0;
        for(int digit : digits) {
            sum += digit;
        }
        return sum;
    }

    // Calculate sum of squared digits
    public static double sumOfSquaredDigits(int[] digits) {
        double sum = 0;
        for(int digit : digits) {
            sum += Math.pow(digit, 2);
        }
        return sum;
    }

    // Check if Harshad number
    public static boolean isHarshadNumber(int number, int[] digits) {
        if(number == 0) return false;
        return number % sumOfDigits(digits) == 0;
    }

    // Calculate digit frequency
    public static int[][] digitFrequency(int[] digits) {
        int[] count = new int[10];
        
        for(int digit : digits) {
            count[digit]++;
        }
        
        int uniqueDigits = 0;
        for(int c : count) {
            if(c > 0) uniqueDigits++;
        }
        
        int[][] frequency = new int[uniqueDigits][2];
        int index = 0;
        
        for(int i = 0; i < 10; i++) {
            if(count[i] > 0) {
                frequency[index][0] = i;
                frequency[index][1] = count[i];
                index++;
            }
        }
        
        return frequency;
    }
}

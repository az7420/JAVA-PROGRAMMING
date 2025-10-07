public class NumberChecker {
    public static void main(String[] args) {
        int number = 153;
        
        System.out.println("Number: " + number);
        System.out.println("Digit count: " + countDigits(number));
        
        int[] digits = storeDigits(number);
        System.out.println("Digits: " + java.util.Arrays.toString(digits));
        
        System.out.println("Is Duck number? " + isDuckNumber(digits));
        System.out.println("Is Armstrong number? " + isArmstrongNumber(digits));
        
        int[] largestTwo = findLargestTwo(digits);
        System.out.println("Largest: " + largestTwo[0] + ", Second largest: " + largestTwo[1]);
        
        int[] smallestTwo = findSmallestTwo(digits);
        System.out.println("Smallest: " + smallestTwo[0] + ", Second smallest: " + smallestTwo[1]);
    }

    public static int countDigits(int number) {
        if(number == 0) return 1;
        int count = 0;
        while(number != 0) {
            number /= 10;
            count++;
        }
        return count;
    }

    public static int[] storeDigits(int number) {
        int count = countDigits(number);
        int[] digits = new int[count];
        
        // Handle 0 explicitly
        if(number == 0) {
            digits[0] = 0;
            return digits;
        }
        
        // Extract digits from end to start
        for(int i = count-1; i >= 0; i--) {
            digits[i] = number % 10;
            number /= 10;
        }
        return digits;
    }

    public static boolean isDuckNumber(int[] digits) {
        // Check all digits except first for 0
        for(int i = 1; i < digits.length; i++) {
            if(digits[i] == 0) {
                return true;
            }
        }
        return false;
    }

    public static boolean isArmstrongNumber(int[] digits) {
        int sum = 0;
        int power = digits.length;
        
        for(int digit : digits) {
            sum += Math.pow(digit, power);
        }
        
        // Reconstruct original number from digits
        int originalNumber = 0;
        for(int digit : digits) {
            originalNumber = originalNumber * 10 + digit;
        }
        
        return sum == originalNumber;
    }

    public static int[] findLargestTwo(int[] digits) {
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        
        for(int digit : digits) {
            if(digit > first) {
                second = first;
                first = digit;
            } else if(digit > second && digit != first) {
                second = digit;
            }
        }
        
        // Handle case where all digits are same
        if(second == Integer.MIN_VALUE) {
            second = first;
        }
        
        return new int[]{first, second};
    }

    public static int[] findSmallestTwo(int[] digits) {
        int first = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;
        
        for(int digit : digits) {
            if(digit < first) {
                second = first;
                first = digit;
            } else if(digit < second && digit != first) {
                second = digit;
            }
        }
        
        // Handle case where all digits are same
        if(second == Integer.MAX_VALUE) {
            second = first;
        }
        
        return new int[]{first, second};
    }
}

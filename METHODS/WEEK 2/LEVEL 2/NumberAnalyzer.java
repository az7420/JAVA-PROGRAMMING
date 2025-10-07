import java.util.Scanner;

public class NumberAnalyzer {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[5];
        
        System.out.println("Enter 5 numbers:");
        
        // Input 5 numbers
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }
        
        System.out.println("\nNumber Analysis:");
        
        // Analyze each number
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Number " + numbers[i] + ": ");
            
            if (isPositive(numbers[i])) {
                System.out.print("Positive, ");
                if (isEven(numbers[i])) {
                    System.out.println("Even");
                } else {
                    System.out.println("Odd");
                }
            } else {
                System.out.println("Negative");
            }
        }
        
        // Compare first and last elements
        int comparison = compare(numbers[0], numbers[numbers.length - 1]);
        System.out.println("\nComparison of first and last elements:");
        System.out.println("First number: " + numbers[0]);
        System.out.println("Last number: " + numbers[numbers.length - 1]);
        
        if (comparison == 1) {
            System.out.println("First number is greater than last number");
        } else if (comparison == 0) {
            System.out.println("First and last numbers are equal");
        } else {
            System.out.println("First number is less than last number");
        }
        
        scanner.close();
    }
    
    /**
     * Checks if a number is positive
     * @param num The number to check
     * @return true if positive, false otherwise
     */
    public static boolean isPositive(int num) {
        return num >= 0;
    }
    
    /**
     * Checks if a number is even
     * @param num The number to check (should be positive)
     * @return true if even, false if odd
     */
    public static boolean isEven(int num) {
        return num % 2 == 0;
    }
    
    /**
     * Compares two numbers
     * @param num1 First number
     * @param num2 Second number
     * @return 1 if num1 > num2, 0 if equal, -1 if num1 < num2
     */
    public static int compare(int num1, int num2) {
        if (num1 > num2) {
            return 1;
        } else if (num1 == num2) {
            return 0;
        } else {
            return -1;
        }
    }
}
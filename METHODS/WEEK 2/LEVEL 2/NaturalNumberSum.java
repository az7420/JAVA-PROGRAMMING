import java.util.Scanner;

public class NaturalNumberSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Take user input
        System.out.print("Enter a natural number (positive integer): ");
        int n = scanner.nextInt();
        
        // Check if input is a natural number
        if (n <= 0) {
            System.out.println("Error: Please enter a positive integer.");
            System.exit(1);
        }
        
        // Calculate sum using recursion
        int recursiveSum = sumUsingRecursion(n);
        
        // Calculate sum using formula
        int formulaSum = sumUsingFormula(n);
        
        // Display results
        System.out.println("Sum using recursion: " + recursiveSum);
        System.out.println("Sum using formula: " + formulaSum);
        
        // Compare results
        if (recursiveSum == formulaSum) {
            System.out.println("Both methods produced the same result: " + recursiveSum);
        } else {
            System.out.println("Error: Results don't match!");
            System.out.println("Recursion result: " + recursiveSum);
            System.out.println("Formula result: " + formulaSum);
        }
        
        scanner.close();
    }
    
    // Recursive method to calculate sum
    public static int sumUsingRecursion(int n) {
        if (n == 1) {
            return 1;
        }
        return n + sumUsingRecursion(n - 1);
    }
    
    // Method using mathematical formula
    public static int sumUsingFormula(int n) {
        return n * (n + 1) / 2;
    }
}
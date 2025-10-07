import java.util.Scanner;

public class SumOfNaturalNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Get input from user
        System.out.print("Enter a positive integer n: ");
        int n = scanner.nextInt();
        
        // Validate input
        if (n < 1) {
            System.out.println("Please enter a positive integer.");
            return;
        }
        
        // Calculate and display the sum
        int sum = calculateSum(n);
        System.out.println("The sum of first " + n + " natural numbers is: " + sum);
    }
    
    // Method to calculate sum of n natural numbers using a loop
    public static int calculateSum(int n) {
        int sum = 0;
        
        // Loop from 1 to n and add each number to sum
        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        
        return sum;
    }
}
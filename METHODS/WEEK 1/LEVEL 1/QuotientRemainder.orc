import java.util.Scanner;

public class QuotientRemainder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Get dividend and divisor from user
        System.out.print("Enter the dividend (number to divide): ");
        int number = scanner.nextInt();
        
        System.out.print("Enter the divisor (number to divide by): ");
        int divisor = scanner.nextInt();
        
        // Validate divisor is not zero
        if (divisor == 0) {
            System.out.println("Error: Division by zero is not allowed.");
            return;
        }
        
        // Call method to find quotient and remainder
        int[] result = findRemainderAndQuotient(number, divisor);
        
        // Display results
        System.out.println("Quotient: " + result[0]);
        System.out.println("Remainder: " + result[1]);
    }
    
    // Method to find quotient and remainder
    public static int[] findRemainderAndQuotient(int number, int divisor) {
        int quotient = number / divisor;
        int remainder = number % divisor;
        return new int[]{quotient, remainder};
    }
}
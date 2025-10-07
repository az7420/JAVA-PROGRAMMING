import java.util.Scanner;

public class MaxHandshakesCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Input number of students
        System.out.print("Enter the number of students (N): ");
        int n = scanner.nextInt();
        
        // Calculate maximum handshakes
        int maxHandshakes = calculateMaxHandshakes(n);
        
        // Output the result
        System.out.println("The maximum number of handshakes among " + n + " students is: " + maxHandshakes);
        
        scanner.close();
    }
    
    // Method to calculate maximum handshakes using combination formula
    public static int calculateMaxHandshakes(int n) {
        return (n * (n - 1)) / 2;
    }
}
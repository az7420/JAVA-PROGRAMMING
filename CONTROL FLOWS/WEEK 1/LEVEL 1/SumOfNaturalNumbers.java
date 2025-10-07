import java.util.Scanner;

public class SumOfNaturalNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Prompt the user to enter a number
        System.out.print("Enter a natural number (n): ");
        int n = scanner.nextInt();
        
        // Check if the input is a natural number
        if (n <= 0) {
            System.out.println("Please enter a valid natural number (n > 0).");
        } else {
            // Calculate the sum using the formula
            int sumFormula = n * (n + 1) / 2;
            
            // Calculate the sum using a for loop
            int sumLoop = 0;
            for (int i = 1; i <= n; i++) {
                sumLoop += i;
            }
            
            // Compare the two results
            if (sumFormula == sumLoop) {
                System.out.println("Both methods agree! The sum of the first " + n + " natural numbers is: " + sumLoop);
            } else {
                System.out.println("There is a discrepancy between the two methods.");
            }
        }
        
        scanner.close();
    }
}
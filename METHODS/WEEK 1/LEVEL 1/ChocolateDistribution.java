import java.util.Scanner;

public class ChocolateDistribution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Get input from user
        System.out.print("Enter the total number of chocolates: ");
        int numberOfChocolates = scanner.nextInt();
        
        System.out.print("Enter the number of children: ");
        int numberOfChildren = scanner.nextInt();
        
        // Validate input
        if (numberOfChildren <= 0) {
            System.out.println("Error: There must be at least 1 child.");
            return;
        }
        
        // Calculate distribution
        int[] result = findRemainderAndQuotient(numberOfChocolates, numberOfChildren);
        int chocolatesPerChild = result[0];
        int remainingChocolates = result[1];
        
        // Display results
        System.out.println("Each child gets: " + chocolatesPerChild + " chocolates");
        System.out.println("Chocolates remaining: " + remainingChocolates);
    }
    
    public static int[] findRemainderAndQuotient(int number, int divisor) {
        int quotient = number / divisor;
        int remainder = number % divisor;
        return new int[]{quotient, remainder};
    }
}
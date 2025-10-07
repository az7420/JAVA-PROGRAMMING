import java.util.Scanner;

public class SimpleInterestCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Input Principal, Rate, and Time from the user
        System.out.print("Enter Principal amount: ");
        double principal = scanner.nextDouble();
        
        System.out.print("Enter Rate of Interest (in %): ");
        double rate = scanner.nextDouble();
        
        System.out.print("Enter Time (in years): ");
        double time = scanner.nextDouble();
        
        // Calculate Simple Interest
        double simpleInterest = calculateSimpleInterest(principal, rate, time);
        
        // Output the result
        System.out.printf("The Simple Interest is %.2f for Principal %.2f, Rate of Interest %.2f%% and Time %.2f years",
                          simpleInterest, principal, rate, time);
        
        scanner.close();
    }
    
    // Method to calculate Simple Interest
    public static double calculateSimpleInterest(double principal, double rate, double time) {
        return (principal * rate * time) / 100;
    }
}
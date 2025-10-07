import java.util.Scanner;

public class BMICalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter number of persons: ");
        int numPersons = scanner.nextInt();
        
        // Arrays to store person data
        double[] heights = new double[numPersons];
        double[] weights = new double[numPersons];
        double[] bmis = new double[numPersons];
        String[] statuses = new String[numPersons];
        
        // Input data for each person
        for (int i = 0; i < numPersons; i++) {
            System.out.println("\nEnter details for person " + (i+1) + ":");
            
            // Input height with validation
            while (true) {
                System.out.print("Enter height in meters: ");
                heights[i] = scanner.nextDouble();
                if (heights[i] <= 0) {
                    System.out.println("Height must be positive. Try again.");
                } else {
                    break;
                }
            }
            
            // Input weight with validation
            while (true) {
                System.out.print("Enter weight in kg: ");
                weights[i] = scanner.nextDouble();
                if (weights[i] <= 0) {
                    System.out.println("Weight must be positive. Try again.");
                } else {
                    break;
                }
            }
            
            // Calculate BMI
            bmis[i] = weights[i] / (heights[i] * heights[i]);
            
            // Determine weight status
            if (bmis[i] < 18.5) {
                statuses[i] = "Underweight";
            } else if (bmis[i] < 25) {
                statuses[i] = "Normal";
            } else if (bmis[i] < 30) {
                statuses[i] = "Overweight";
            } else {
                statuses[i] = "Obese";
            }
        }
        
        // Display results
        System.out.println("\nBMI Results:");
        System.out.println("--------------------------------------------------");
        System.out.printf("%-10s %-10s %-10s %-10s %-15s\n", 
                        "Person", "Height(m)", "Weight(kg)", "BMI", "Status");
        
        for (int i = 0; i < numPersons; i++) {
            System.out.printf("%-10d %-10.2f %-10.2f %-10.2f %-15s\n",
                            (i+1), heights[i], weights[i], bmis[i], statuses[i]);
        }
        
        scanner.close();
    }
}
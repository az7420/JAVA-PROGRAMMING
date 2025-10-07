import java.util.Scanner;

public class BMICalculator2D {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter number of persons: ");
        int numPersons = scanner.nextInt();
        
        // 2D array to store person data: [height, weight, BMI] for each person
        double[][] personData = new double[numPersons][3];
        String[] weightStatus = new String[numPersons];
        
        // Input data for each person
        for (int i = 0; i < numPersons; i++) {
            System.out.println("\nEnter details for person " + (i+1) + ":");
            
            // Input height with validation
            while (true) {
                System.out.print("Enter height in meters: ");
                personData[i][0] = scanner.nextDouble();
                if (personData[i][0] <= 0) {
                    System.out.println("Height must be positive. Try again.");
                } else {
                    break;
                }
            }
            
            // Input weight with validation
            while (true) {
                System.out.print("Enter weight in kg: ");
                personData[i][1] = scanner.nextDouble();
                if (personData[i][1] <= 0) {
                    System.out.println("Weight must be positive. Try again.");
                } else {
                    break;
                }
            }
            
            // Calculate BMI and store in array
            personData[i][2] = personData[i][1] / (personData[i][0] * personData[i][0]);
            
            // Determine weight status
            if (personData[i][2] < 18.5) {
                weightStatus[i] = "Underweight";
            } else if (personData[i][2] < 25) {
                weightStatus[i] = "Normal";
            } else if (personData[i][2] < 30) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }
        
        // Display results
        System.out.println("\nBMI Results:");
        System.out.println("--------------------------------------------------");
        System.out.printf("%-10s %-10s %-10s %-10s %-15s\n", 
                        "Person", "Height(m)", "Weight(kg)", "BMI", "Status");
        
        for (int i = 0; i < numPersons; i++) {
            System.out.printf("%-10d %-10.2f %-10.2f %-10.2f %-15s\n",
                            (i+1), personData[i][0], personData[i][1], 
                            personData[i][2], weightStatus[i]);
        }
        
        scanner.close();
    }
}
import java.util.Scanner;

public class BMICalculator {

    // Method to calculate BMI and return BMI value and Status as String array
    public static String[] calculateBMI(double weight, double heightCm) {
        double heightM = heightCm / 100.0; // Convert cm to meters
        double bmi = weight / (heightM * heightM);
        String status;

        if (bmi < 18.5) {
            status = "Underweight";
        } else if (bmi < 25) {
            status = "Normal weight";
        } else if (bmi < 30) {
            status = "Overweight";
        } else {
            status = "Obese";
        }

        // Format BMI to 2 decimal places
        String bmiFormatted = String.format("%.2f", bmi);

        return new String[]{bmiFormatted, status};
    }

    // Method to compute BMI and status for each person
    public static String[][] computeBMIResults(double[][] heightWeightArray) {
        String[][] results = new String[10][4]; // Columns: Height, Weight, BMI, Status

        for (int i = 0; i < 10; i++) {
            double weight = heightWeightArray[i][0];
            double height = heightWeightArray[i][1];

            String[] bmiAndStatus = calculateBMI(weight, height);

            results[i][0] = String.format("%.2f", height); // Height in cm
            results[i][1] = String.format("%.2f", weight); // Weight in kg
            results[i][2] = bmiAndStatus[0]; // BMI
            results[i][3] = bmiAndStatus[1]; // Status
        }

        return results;
    }

    // Method to display the 2D String array in tabular format
    public static void displayResults(String[][] bmiResults) {
        System.out.printf("%-10s %-10s %-10s %-15s\n", "Height(cm)", "Weight(kg)", "BMI", "Status");
        System.out.println("----------------------------------------------------");
        for (int i = 0; i < 10; i++) {
            System.out.printf("%-10s %-10s %-10s %-15s\n",
                    bmiResults[i][0], bmiResults[i][1], bmiResults[i][2], bmiResults[i][3]);
        }
    }

    // Main method
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[][] heightWeight = new double[10][2]; // 10 persons, 2 values (weight and height)

        System.out.println("Enter weight (kg) and height (cm) for 10 persons:");

        for (int i = 0; i < 10; i++) {
            System.out.println("Person " + (i + 1) + ":");
            System.out.print("Enter weight (kg): ");
            heightWeight[i][0] = scanner.nextDouble();

            System.out.print("Enter height (cm): ");
            heightWeight[i][1] = scanner.nextDouble();
        }

        // Compute BMI and Status
        String[][] bmiResults = computeBMIResults(heightWeight);

        // Display the results
        System.out.println("\nBMI Results for the Team:");
        displayResults(bmiResults);

        scanner.close();
    }
}

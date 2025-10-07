import java.util.Scanner;

public class BMICalculator {
    public static void main(String[] args) {
        // Create a Scanner object to take user input
        Scanner scanner = new Scanner(System.in);

        // Prompt the user to enter their weight in kilograms
        System.out.print("Enter your weight in kilograms (kg): ");
        double weight = scanner.nextDouble();

        // Prompt the user to enter their height in centimeters
        System.out.print("Enter your height in centimeters (cm): ");
        double height = scanner.nextDouble();

        // Convert height from centimeters to meters
        double heightInMeters = height / 100.0;

        // Calculate BMI using the formula: BMI = weight / (height * height)
        double bmi = weight / (heightInMeters * heightInMeters);

        // Display the calculated BMI
        System.out.printf("Your BMI is: %.2f%n", bmi);

        // Determine the weight status based on the BMI
        String weightStatus;
        if (bmi < 18.5) {
            weightStatus = "Underweight";
        } else if (bmi >= 18.5 && bmi < 24.9) {
            weightStatus = "Normal weight";
        } else if (bmi >= 25 && bmi < 29.9) {
            weightStatus = "Overweight";
        } else {
            weightStatus = "Obese";
        }

        // Display the weight status
        System.out.println("Weight Status: " + weightStatus);

        // Close the scanner
        scanner.close();
    }
}
import java.util.Scanner;

public class BMICalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[][] personData = new double[10][4]; // [weight, height(cm), BMI, statusCode]
        String[] statusLabels = {
            "Underweight", 
            "Normal weight", 
            "Overweight", 
            "Obesity class I", 
            "Obesity class II", 
            "Obesity class III"
        };

        // Input data for 10 persons
        for (int i = 0; i < personData.length; i++) {
            System.out.println("\nEnter details for Person " + (i + 1) + ":");
            System.out.print("Weight (kg): ");
            personData[i][0] = scanner.nextDouble();
            
            System.out.print("Height (cm): ");
            personData[i][1] = scanner.nextDouble();
            
            // Calculate BMI and status
            personData[i][2] = calculateBMI(personData[i][0], personData[i][1]);
            personData[i][3] = determineBMIStatus(personData[i][2]);
        }

        // Display results
        System.out.println("\nBMI Results:");
        System.out.println("Person\tWeight(kg)\tHeight(cm)\tBMI\t\tStatus");
        for (int i = 0; i < personData.length; i++) {
            System.out.printf("%d\t%.2f\t\t%.2f\t\t%.2f\t\t%s\n",
                i + 1,
                personData[i][0],
                personData[i][1],
                personData[i][2],
                statusLabels[(int)personData[i][3]]);
        }

        scanner.close();
    }

    /**
     * Calculates BMI from weight (kg) and height (cm)
     * @param weight in kilograms
     * @param height in centimeters
     * @return BMI value
     */
    public static double calculateBMI(double weight, double height) {
        double heightInMeters = height / 100.0;
        return weight / (heightInMeters * heightInMeters);
    }

    /**
     * Determines BMI status category
     * @param bmi BMI value
     * @return status code (0-5)
     */
    public static int determineBMIStatus(double bmi) {
        if (bmi < 18.5) return 0;      // Underweight
        else if (bmi < 25) return 1;    // Normal weight
        else if (bmi < 30) return 2;    // Overweight
        else if (bmi < 35) return 3;    // Obesity class I
        else if (bmi < 40) return 4;    // Obesity class II
        else return 5;                  // Obesity class III
    }
}
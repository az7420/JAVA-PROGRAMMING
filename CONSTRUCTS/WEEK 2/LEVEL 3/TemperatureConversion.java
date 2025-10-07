import java.util.Scanner;

public class TemperatureConversion {
    public static void main(String[] args) {
        // Step 1: Create a Scanner object to take user input
        Scanner scanner = new Scanner(System.in);

        // Step 2: Prompt the user to enter the temperature in Celsius
        System.out.print("Enter the temperature in Celsius: ");
        double celsius = scanner.nextDouble();

        // Step 3: Convert Celsius to Fahrenheit using the formula
        double fahrenheitResult = (celsius * 9 / 5) + 32;

        // Step 4: Print the result
        System.out.printf("The %.2f°C is %.2f°F%n", celsius, fahrenheitResult);

        // Step 5: Close the scanner to avoid resource leak
        scanner.close();
    }
}
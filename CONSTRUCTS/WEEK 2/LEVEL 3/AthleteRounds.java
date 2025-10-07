import java.util.Scanner;

public class AthleteRounds {
    public static void main(String[] args) {
        // Step 1: Create a Scanner object to take user input
        Scanner scanner = new Scanner(System.in);

        // Step 2: Prompt the user to enter the sides of the triangular park
        System.out.print("Enter the length of side 1 (in meters): ");
        double side1 = scanner.nextDouble();

        System.out.print("Enter the length of side 2 (in meters): ");
        double side2 = scanner.nextDouble();

        System.out.print("Enter the length of side 3 (in meters): ");
        double side3 = scanner.nextDouble();

        // Step 3: Calculate the perimeter of the triangle
        double perimeter = side1 + side2 + side3;

        // Step 4: Convert the total distance to meters (5 km = 5000 meters)
        double totalDistance = 5000; // in meters

        // Step 5: Calculate the number of rounds required
        double rounds = totalDistance / perimeter;

        // Step 6: Print the result
        System.out.printf("The total number of rounds the athlete will run is %.2f to complete 5 km%n", rounds);

        // Step 7: Close the scanner to avoid resource leak
        scanner.close();
    }
}
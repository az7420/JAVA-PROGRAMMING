import java.util.Scanner;

public class AthleteRoundsCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input the three sides of the triangular park (in meters)
        System.out.print("Enter side A of the triangle (in meters): ");
        double sideA = scanner.nextDouble();
        
        System.out.print("Enter side B of the triangle (in meters): ");
        double sideB = scanner.nextDouble();
        
        System.out.print("Enter side C of the triangle (in meters): ");
        double sideC = scanner.nextDouble();

        // Calculate perimeter of the triangle
        double perimeter = calculatePerimeter(sideA, sideB, sideC);

        // Convert 5 km to meters (since sides are in meters)
        double totalDistance = 5000; // 5 km = 5000 meters

        // Calculate number of rounds needed
        double rounds = totalDistance / perimeter;

        // Display the result (rounded up since partial rounds aren't practical)
        System.out.printf("The athlete must complete %.2f rounds to run 5 km.%n", rounds);
        System.out.printf("(Approximately %d full rounds.)%n", (int) Math.ceil(rounds));

        scanner.close();
    }

    // Method to compute the perimeter of a triangle
    public static double calculatePerimeter(double a, double b, double c) {
        return a + b + c;
    }
}
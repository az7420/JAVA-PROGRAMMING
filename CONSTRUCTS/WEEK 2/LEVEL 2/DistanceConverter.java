import java.util.Scanner;

public class DistanceConverter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter the distance in feet: ");
        double distanceInFeet = input.nextDouble();
        
        // Convert feet to yards
        double distanceInYards = distanceInFeet / 3;
        
        // Convert yards to miles
        double distanceInMiles = distanceInYards / 1760;
        
        System.out.printf("The distance %.2f feet is %.2f yards and %.2f miles%n", distanceInFeet, distanceInYards, distanceInMiles);
        
        input.close();
    }
}
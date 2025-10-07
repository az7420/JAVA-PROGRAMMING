import java.util.Scanner;

public class TravelDetails {
    public static void main(String[] args) {
        // Create a Scanner object for user input
        Scanner scanner = new Scanner(System.in);

        // Taking user inputs
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter your starting city: ");
        String fromCity = scanner.nextLine();
        
        System.out.print("Enter the via city: ");
        String viaCity = scanner.nextLine();
        
        System.out.print("Enter your destination city: ");
        String toCity = scanner.nextLine();
        
        System.out.print("Enter the distance from starting city to via city (in miles): ");
        int fromToVia = scanner.nextInt();
        
        System.out.print("Enter the distance from via city to final city (in miles): ");
        int viaToFinalCity = scanner.nextInt();
        
        System.out.print("Enter the total time taken (in hours): ");
        int timeTaken = scanner.nextInt();
        
        System.out.print("Enter the fee amount: ");
        int fee = scanner.nextInt();
        
        System.out.print("Enter the discount percentage: ");
        int discountPercent = scanner.nextInt();

        // Calculating total distance
        int totalDistance = fromToVia + viaToFinalCity;
        
        // Calculating discount and final fee
        int discountAmount = (fee * discountPercent) / 100;
        int finalFee = fee - discountAmount;

        // Printing results
        System.out.println("\nTravel Summary:");
        System.out.println("Name: " + name);
        System.out.println("Route: " + fromCity + " -> " + viaCity + " -> " + toCity);
        System.out.println("Total Distance: " + totalDistance + " miles");
        System.out.println("Time Taken: " + timeTaken + " hours");
        System.out.println("Original Fee: $" + fee);
        System.out.println("Discount Amount: $" + discountAmount);
        System.out.println("Final Fee after Discount: $" + finalFee);
        
        System.out.println("\nThe results of Int Operations are " + totalDistance + ", " + discountAmount + ", and " + finalFee);
        
        // Closing the scanner
        scanner.close();
    }
}

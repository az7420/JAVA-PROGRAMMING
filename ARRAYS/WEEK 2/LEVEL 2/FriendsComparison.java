import java.util.Scanner;

public class FriendsComparison {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Friends' names
        String[] friends = {"Amar", "Akbar", "Anthony"};
        
        // Arrays to store age and height
        int[] ages = new int[3];
        double[] heights = new double[3];
        
        // Input loop for age and height
        for (int i = 0; i < 3; i++) {
            System.out.printf("Enter details for %s:\n", friends[i]);
            
            // Input age with validation
            while (true) {
                System.out.print("Enter age: ");
                try {
                    ages[i] = scanner.nextInt();
                    if (ages[i] <= 0) {
                        System.out.println("Age must be a positive number. Please try again.");
                        continue;
                    }
                    break;
                } catch (Exception e) {
                    System.out.println("Invalid input. Please enter a valid age.");
                    scanner.nextLine(); // Clear the input buffer
                }
            }
            
            // Input height with validation
            while (true) {
                System.out.print("Enter height (in cm): ");
                try {
                    heights[i] = scanner.nextDouble();
                    if (heights[i] <= 0) {
                        System.out.println("Height must be a positive number. Please try again.");
                        continue;
                    }
                    break;
                } catch (Exception e) {
                    System.out.println("Invalid input. Please enter a valid height.");
                    scanner.nextLine(); // Clear the input buffer
                }
            }
        }
        
        // Find youngest friend
        int youngestAge = ages[0];
        String youngestFriend = friends[0];
        
        for (int i = 1; i < 3; i++) {
            if (ages[i] < youngestAge) {
                youngestAge = ages[i];
                youngestFriend = friends[i];
            }
        }
        
        // Find tallest friend
        double tallestHeight = heights[0];
        String tallestFriend = friends[0];
        
        for (int i = 1; i < 3; i++) {
            if (heights[i] > tallestHeight) {
                tallestHeight = heights[i];
                tallestFriend = friends[i];
            }
        }
        
        // Display results
        System.out.println("\nResults:");
        System.out.println("Youngest friend: " + youngestFriend + " (Age: " + youngestAge + ")");
        System.out.println("Tallest friend: " + tallestFriend + " (Height: " + tallestHeight + " cm)");
        
        scanner.close();
    }
}
import java.util.Scanner;

public class FriendComparator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Friend names
        String[] friends = {"Amar", "Akbar", "Anthony"};
        
        // Arrays to store ages and heights
        int[] ages = new int[3];
        double[] heights = new double[3];
        
        // Input ages and heights
        for (int i = 0; i < 3; i++) {
            System.out.print("Enter " + friends[i] + "'s age: ");
            ages[i] = scanner.nextInt();
            
            System.out.print("Enter " + friends[i] + "'s height (in cm): ");
            heights[i] = scanner.nextDouble();
        }
        
        // Find and display results
        String youngest = findYoungestFriend(friends, ages);
        String tallest = findTallestFriend(friends, heights);
        
        System.out.println("\nResults:");
        System.out.println("Youngest friend: " + youngest);
        System.out.println("Tallest friend: " + tallest);
        
        scanner.close();
    }
    
    /**
     * Finds the youngest friend
     * @param friends Array of friend names
     * @param ages Array of corresponding ages
     * @return Name of the youngest friend
     */
    public static String findYoungestFriend(String[] friends, int[] ages) {
        int minAge = ages[0];
        String youngest = friends[0];
        
        for (int i = 1; i < ages.length; i++) {
            if (ages[i] < minAge) {
                minAge = ages[i];
                youngest = friends[i];
            }
        }
        return youngest;
    }
    
    /**
     * Finds the tallest friend
     * @param friends Array of friend names
     * @param heights Array of corresponding heights
     * @return Name of the tallest friend
     */
    public static String findTallestFriend(String[] friends, double[] heights) {
        double maxHeight = heights[0];
        String tallest = friends[0];
        
        for (int i = 1; i < heights.length; i++) {
            if (heights[i] > maxHeight) {
                maxHeight = heights[i];
                tallest = friends[i];
            }
        }
        return tallest;
    }
}
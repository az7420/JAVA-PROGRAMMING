import java.util.Scanner;

public class StringLengthFinder {

    // Method to find the length of a string without using length() method
    public static int findLength(String str) {
        int count = 0;
        try {
            while (true) {
                str.charAt(count); // Access character at position 'count'
                count++;           // If no exception, increment count
            }
        } catch (StringIndexOutOfBoundsException e) {
            // Exception caught when count exceeds string length
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Taking input from user
        System.out.print("Enter a string: ");
        String input = scanner.next();

        // Calling custom method to find string length
        int customLength = findLength(input);

        // Using built-in length() for verification
        int builtInLength = input.length();

        // Displaying both results
        System.out.println("Length using custom method: " + customLength);
        System.out.println("Length using built-in method: " + builtInLength);
    }
}

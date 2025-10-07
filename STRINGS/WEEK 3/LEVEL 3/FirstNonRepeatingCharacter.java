import java.util.Scanner;

public class FirstNonRepeatingCharacter {

    // Method to find the first non-repeating character
    public static char findFirstNonRepeatingCharacter(String text) {
        int[] frequency = new int[256]; // Array to store frequency of ASCII characters

        // First loop: Count the frequency of each character
        for (int i = 0; i < getLength(text); i++) {
            char ch = text.charAt(i);
            frequency[ch]++;
        }

        // Second loop: Find the first character with frequency 1
        for (int i = 0; i < getLength(text); i++) {
            char ch = text.charAt(i);
            if (frequency[ch] == 1) {
                return ch; // Return the first non-repeating character
            }
        }

        return '\0'; // Return null character if no unique character found
    }

    // Helper method to find the length without using .length()
    public static int getLength(String text) {
        int count = 0;
        try {
            while (true) {
                text.charAt(count);
                count++;
            }
        } catch (StringIndexOutOfBoundsException e) {
            // When out of bounds, length is found
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Take user input
        System.out.print("Enter a text: ");
        String inputText = scanner.nextLine();

        // Find the first non-repeating character
        char result = findFirstNonRepeatingCharacter(inputText);

        // Display the result
        if (result != '\0') {
            System.out.println("The first non-repeating character is: " + result);
        } else {
            System.out.println("There is no non-repeating character in the text.");
        }

        scanner.close();
    }
}

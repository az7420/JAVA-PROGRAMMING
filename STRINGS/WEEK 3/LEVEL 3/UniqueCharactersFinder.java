import java.util.Scanner;

public class UniqueCharactersFinder {

    // Method to find the length of the string without using .length()
    public static int findLength(String text) {
        int count = 0;
        try {
            while (true) {
                text.charAt(count); // Try accessing each character
                count++;
            }
        } catch (StringIndexOutOfBoundsException e) {
            // When we go out of bounds, we know the length
        }
        return count;
    }

    // Method to find unique characters
    public static char[] findUniqueCharacters(String text) {
        int length = findLength(text);
        char[] uniqueChars = new char[length];
        int uniqueCount = 0;

        for (int i = 0; i < length; i++) {
            char currentChar = text.charAt(i);
            boolean isUnique = true;

            // Check if this character has appeared before
            for (int j = 0; j < i; j++) {
                if (currentChar == text.charAt(j)) {
                    isUnique = false;
                    break;
                }
            }

            if (isUnique) {
                uniqueChars[uniqueCount] = currentChar;
                uniqueCount++;
            }
        }

        // Create a new array of exact size
        char[] result = new char[uniqueCount];
        for (int i = 0; i < uniqueCount; i++) {
            result[i] = uniqueChars[i];
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Take user input
        System.out.print("Enter a text: ");
        String inputText = scanner.nextLine();

        // Find unique characters
        char[] uniqueCharacters = findUniqueCharacters(inputText);

        // Display the result
        System.out.println("\nUnique characters in the text:");
        for (char ch : uniqueCharacters) {
            System.out.print(ch + " ");
        }

        scanner.close();
    }
}

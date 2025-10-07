import java.util.Scanner;

public class CharacterFrequencyFinder {

    // Method to find the frequency of characters and return a 2D array
    public static String[][] findCharacterFrequencies(String text) {
        int[] frequency = new int[256]; // Array to store frequency of ASCII characters

        // Loop to count frequency
        for (int i = 0; i < getLength(text); i++) {
            char ch = text.charAt(i);
            frequency[ch]++;
        }

        // Create a temporary array to store unique characters and their frequencies
        String[][] tempResults = new String[256][2];
        int index = 0;

        // Loop through all possible ASCII characters
        for (int i = 0; i < 256; i++) {
            if (frequency[i] > 0) {
                tempResults[index][0] = Character.toString((char) i); // Store the character
                tempResults[index][1] = Integer.toString(frequency[i]); // Store its frequency
                index++;
            }
        }

        // Now, create an exact-sized array
        String[][] results = new String[index][2];
        for (int i = 0; i < index; i++) {
            results[i][0] = tempResults[i][0];
            results[i][1] = tempResults[i][1];
        }

        return results;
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
            // Reached the end of the string
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Take user input
        System.out.print("Enter a text: ");
        String inputText = scanner.nextLine();

        // Find character frequencies
        String[][] charFrequencies = findCharacterFrequencies(inputText);

        // Display the result
        System.out.println("\nCharacter Frequencies:");
        System.out.printf("%-10s %-10s\n", "Character", "Frequency");
        System.out.println("---------------------------");

        for (int i = 0; i < charFrequencies.length; i++) {
            System.out.printf("%-10s %-10s\n", charFrequencies[i][0], charFrequencies[i][1]);
        }

        scanner.close();
    }
}

import java.util.Scanner;

public class FrequencyWithUniqueCharacters {

    // Method to find the length without using .length()
    public static int getLength(String text) {
        int count = 0;
        try {
            while (true) {
                text.charAt(count);
                count++;
            }
        } catch (StringIndexOutOfBoundsException e) {
            // End of string reached
        }
        return count;
    }

    // Method to find unique characters using nested loops
    public static char[] uniqueCharacters(String text) {
        int length = getLength(text);
        char[] unique = new char[length];
        int index = 0;

        for (int i = 0; i < length; i++) {
            char current = text.charAt(i);
            boolean isUnique = true;

            for (int j = 0; j < i; j++) {
                if (current == text.charAt(j)) {
                    isUnique = false;
                    break;
                }
            }

            if (isUnique) {
                unique[index] = current;
                index++;
            }
        }

        // Create a trimmed array with only unique characters
        char[] result = new char[index];
        for (int i = 0; i < index; i++) {
            result[i] = unique[i];
        }
        return result;
    }

    // Method to find frequency using unique characters
    public static String[][] findFrequencies(String text) {
        int[] frequency = new int[256];

        // Step 1: Count frequency of all characters
        for (int i = 0; i < getLength(text); i++) {
            char ch = text.charAt(i);
            frequency[ch]++;
        }

        // Step 2: Get unique characters
        char[] unique = uniqueCharacters(text);

        // Step 3: Build 2D result array
        String[][] result = new String[unique.length][2];

        for (int i = 0; i < unique.length; i++) {
            result[i][0] = Character.toString(unique[i]);
            result[i][1] = Integer.toString(frequency[unique[i]]);
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // User input
        System.out.print("Enter a text: ");
        String input = scanner.nextLine();

        // Get frequencies
        String[][] frequencies = findFrequencies(input);

        // Display result
        System.out.println("\nCharacter Frequencies:");
        System.out.printf("%-10s %-10s\n", "Character", "Frequency");
        System.out.println("---------------------------");
        for (int i = 0; i < frequencies.length; i++) {
            System.out.printf("%-10s %-10s\n", frequencies[i][0], frequencies[i][1]);
        }

        scanner.close();
    }
}

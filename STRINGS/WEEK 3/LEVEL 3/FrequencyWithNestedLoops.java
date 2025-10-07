import java.util.Scanner;

public class FrequencyWithNestedLoops {

    // Method to find character frequencies using nested loops
    public static String[] findFrequencies(String text) {
        char[] chars = text.toCharArray();
        int[] freq = new int[chars.length];

        for (int i = 0; i < chars.length; i++) {
            freq[i] = 1;

            if (chars[i] == '0') continue; // Skip already counted characters

            for (int j = i + 1; j < chars.length; j++) {
                if (chars[i] == chars[j]) {
                    freq[i]++;
                    chars[j] = '0'; // Mark as counted
                }
            }
        }

        // Count valid entries
        int count = 0;
        for (int i = 0; i < chars.length; i++) {
            if (chars[i] != '0' && chars[i] != ' ') {
                count++;
            }
        }

        // Create result array
        String[] result = new String[count];
        int index = 0;

        for (int i = 0; i < chars.length; i++) {
            if (chars[i] != '0' && chars[i] != ' ') {
                result[index] = chars[i] + " : " + freq[i];
                index++;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input
        System.out.print("Enter a text: ");
        String input = scanner.nextLine();

        // Frequency calculation
        String[] frequencyResult = findFrequencies(input);

        // Output
        System.out.println("\nCharacter Frequencies:");
        for (String entry : frequencyResult) {
            System.out.println(entry);
        }

        scanner.close();
    }
}

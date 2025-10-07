import java.util.Scanner;

public class AnagramCheck {

    // Method to check if two strings are anagrams
    public static boolean areAnagrams(String text1, String text2) {
        // Remove spaces and convert to lowercase
        text1 = text1.replaceAll("\\s+", "").toLowerCase();
        text2 = text2.replaceAll("\\s+", "").toLowerCase();

        // Check lengths
        if (text1.length() != text2.length()) {
            return false;
        }

        // Frequency arrays for ASCII characters (256 total)
        int[] freq1 = new int[256];
        int[] freq2 = new int[256];

        // Count character frequencies
        for (int i = 0; i < text1.length(); i++) {
            freq1[text1.charAt(i)]++;
            freq2[text2.charAt(i)]++;
        }

        // Compare frequency arrays
        for (int i = 0; i < 256; i++) {
            if (freq1[i] != freq2[i]) {
                return false;
            }
        }

        return true;
    }

    // Main method
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Take user input
        System.out.print("Enter first text: ");
        String input1 = scanner.nextLine();

        System.out.print("Enter second text: ");
        String input2 = scanner.nextLine();

        // Check for anagram
        boolean result = areAnagrams(input1, input2);

        // Display result
        System.out.println("\nResult: " + (result ? "The texts are anagrams." : "The texts are not anagrams."));

        scanner.close();
    }
}

import java.util.Scanner;

public class VowelConsonantCounter {

    // Method to convert uppercase character to lowercase using ASCII
    public static char toLowerCase(char ch) {
        if (ch >= 'A' && ch <= 'Z') {
            return (char)(ch + 32); // Convert to lowercase
        }
        return ch;
    }

    // Method to check and return if character is Vowel, Consonant, or Not a Letter
    public static String checkCharType(char ch) {
        ch = toLowerCase(ch);

        if (ch >= 'a' && ch <= 'z') {
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                return "Vowel";
            } else {
                return "Consonant";
            }
        }
        return "Not a Letter";
    }

    // Method to count vowels and consonants in a string
    public static int[] countVowelsAndConsonants(String str) {
        int vowelCount = 0;
        int consonantCount = 0;

        int index = 0;
        try {
            while (true) {
                char ch = str.charAt(index);
                String result = checkCharType(ch);

                if (result.equals("Vowel")) {
                    vowelCount++;
                } else if (result.equals("Consonant")) {
                    consonantCount++;
                }

                index++;
            }
        } catch (StringIndexOutOfBoundsException e) {
            // End of string
        }

        return new int[] {vowelCount, consonantCount};
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Get input
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        // Call method
        int[] counts = countVowelsAndConsonants(input);

        // Display result
        System.out.println("\nResult:");
        System.out.println("Vowels: " + counts[0]);
        System.out.println("Consonants: " + counts[1]);
    }
}

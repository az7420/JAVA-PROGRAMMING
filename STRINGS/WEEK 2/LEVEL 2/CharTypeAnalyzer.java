import java.util.Scanner;

public class CharTypeAnalyzer {

    // Convert uppercase letter to lowercase using ASCII
    public static char toLowerCase(char ch) {
        if (ch >= 'A' && ch <= 'Z') {
            return (char)(ch + 32); // A-Z -> a-z
        }
        return ch;
    }

    // Method to check if character is Vowel, Consonant, or Not a Letter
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

    // Method to return 2D array of characters and their types
    public static String[][] analyzeCharacters(String str) {
        int length = 0;
        try {
            while (true) {
                str.charAt(length);
                length++;
            }
        } catch (StringIndexOutOfBoundsException e) {
            // End of string
        }

        String[][] result = new String[length][2];

        for (int i = 0; i < length; i++) {
            char ch = str.charAt(i);
            result[i][0] = String.valueOf(ch);
            result[i][1] = checkCharType(ch);
        }

        return result;
    }

    // Method to display 2D String array in tabular format
    public static void displayCharTable(String[][] charTable) {
        System.out.printf("%-10s %-15s\n", "Character", "Type");
        System.out.println("-----------------------------");

        for (int i = 0; i < charTable.length; i++) {
            System.out.printf("%-10s %-15s\n", charTable[i][0], charTable[i][1]);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Take input
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        // Analyze characters
        String[][] charInfo = analyzeCharacters(input);

        // Display table
        System.out.println("\nCharacter Analysis:");
        displayCharTable(charInfo);
    }
}

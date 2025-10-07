import java.util.Scanner;

public class UpperCaseConversionAndComparison {

    // Method to manually convert a string to uppercase
    public static String manualToUpperCase(String text) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            // If character is between 'a' and 'z', convert it
            if (ch >= 'a' && ch <= 'z') {
                ch = (char) (ch - 32); // ASCII difference between lower and upper case is 32
            }
            result.append(ch);
        }

        return result.toString();
    }

    // Method to compare two strings character by character
    public static boolean compareStrings(String str1, String str2) {
        if (str1.length() != str2.length()) {
            return false; // lengths not equal
        }

        for (int i = 0; i < str1.length(); i++) {
            if (str1.charAt(i) != str2.charAt(i)) {
                return false; // mismatch found
            }
        }

        return true; // all characters matched
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Taking user input
        System.out.print("Enter the text: ");
        String inputText = scanner.nextLine();

        // Convert using manual method
        String manualUpperCaseText = manualToUpperCase(inputText);

        // Convert using built-in method
        String builtInUpperCaseText = inputText.toUpperCase();

        // Compare the two results
        boolean isSame = compareStrings(manualUpperCaseText, builtInUpperCaseText);

        // Display the results
        System.out.println("\nManual Uppercase Text: " + manualUpperCaseText);
        System.out.println("Built-in Uppercase Text: " + builtInUpperCaseText);
        System.out.println("Are both results the same? " + isSame);

        scanner.close();
    }
}

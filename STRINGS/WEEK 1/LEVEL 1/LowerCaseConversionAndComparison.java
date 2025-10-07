import java.util.Scanner;

public class LowerCaseConversionAndComparison {

    // Method to manually convert a string to lowercase
    public static String manualToLowerCase(String text) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            // If character is between 'A' and 'Z', convert it to lowercase
            if (ch >= 'A' && ch <= 'Z') {
                ch = (char) (ch + 32); // ASCII difference between upper and lower case is 32
            }
            result.append(ch);
        }

        return result.toString();
    }

    // Method to compare two strings character by character
    public static boolean compareStrings(String str1, String str2) {
        if (str1.length() != str2.length()) {
            return false;
        }

        for (int i = 0; i < str1.length(); i++) {
            if (str1.charAt(i) != str2.charAt(i)) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Taking user input
        System.out.print("Enter the text: ");
        String inputText = scanner.nextLine();

        // Convert using manual method
        String manualLowerCaseText = manualToLowerCase(inputText);

        // Convert using built-in method
        String builtInLowerCaseText = inputText.toLowerCase();

        // Compare the two results
        boolean isSame = compareStrings(manualLowerCaseText, builtInLowerCaseText);

        // Display the results
        System.out.println("\nManual Lowercase Text: " + manualLowerCaseText);
        System.out.println("Built-in Lowercase Text: " + builtInLowerCaseText);
        System.out.println("Are both results the same? " + isSame);

        scanner.close();
    }
}

import java.util.Scanner;

public class SubstringCreator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Take user input for string and indices
        System.out.print("Enter a string: ");
        String text = scanner.next();
        
        System.out.print("Enter start index: ");
        int start = scanner.nextInt();
        
        System.out.print("Enter end index: ");
        int end = scanner.nextInt();
        
        // Create substring using custom charAt() method
        String customSubstring = createSubstringUsingCharAt(text, start, end);
        
        // Create substring using built-in substring() method
        String builtInSubstring = text.substring(start, end);
        
        // Compare the two substrings
        boolean areEqual = compareStrings(customSubstring, builtInSubstring);
        
        // Display results
        System.out.println("Custom substring using charAt(): " + customSubstring);
        System.out.println("Built-in substring(): " + builtInSubstring);
        System.out.println("Are the substrings equal? " + areEqual);
        
        scanner.close();
    }
    
    // Method to create substring using charAt()
    public static String createSubstringUsingCharAt(String str, int start, int end) {
        // Validate indices
        if (start < 0 || end > str.length() || start > end) {
            throw new IllegalArgumentException("Invalid indices");
        }
        
        // Build substring character by character
        StringBuilder result = new StringBuilder();
        for (int i = start; i < end; i++) {
            result.append(str.charAt(i));
        }
        
        return result.toString();
    }
    
    // Method to compare two strings using charAt()
    public static boolean compareStrings(String str1, String str2) {
        // If lengths are different, strings can't be equal
        if (str1.length() != str2.length()) {
            return false;
        }
        
        // Compare each character
        for (int i = 0; i < str1.length(); i++) {
            if (str1.charAt(i) != str2.charAt(i)) {
                return false;
            }
        }
        
        // All characters matched
        return true;
    }
}
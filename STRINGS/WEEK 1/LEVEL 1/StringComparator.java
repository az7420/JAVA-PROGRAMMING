import java.util.Scanner;

public class StringComparator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Take user input for two strings
        System.out.print("Enter first string: ");
        String str1 = scanner.next();
        
        System.out.print("Enter second string: ");
        String str2 = scanner.next();
        
        // Compare using custom charAt() method
        boolean customResult = compareUsingCharAt(str1, str2);
        
        // Compare using built-in equals() method
        boolean builtInResult = str1.equals(str2);
        
        // Display results
        System.out.println("Custom comparison using charAt(): " + customResult);
        System.out.println("Built-in equals() method result: " + builtInResult);
        
        // Check if results match
        if (customResult == builtInResult) {
            System.out.println("Both methods produced the same result.");
        } else {
            System.out.println("Warning: The methods produced different results!");
        }
        
        scanner.close();
    }
    
    // Method to compare two strings using charAt()
    public static boolean compareUsingCharAt(String str1, String str2) {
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
import java.util.Scanner;
import java.util.Arrays;

public class CharacterExtractor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Take user input for the string
        System.out.print("Enter a string: ");
        String text = scanner.next();
        
        // Get characters using custom method
        char[] customChars = getCharactersCustom(text);
        
        // Get characters using built-in method
        char[] builtInChars = text.toCharArray();
        
        // Compare the two character arrays
        boolean areEqual = compareCharacterArrays(customChars, builtInChars);
        
        // Display results
        System.out.println("Characters using custom method: " + Arrays.toString(customChars));
        System.out.println("Characters using toCharArray(): " + Arrays.toString(builtInChars));
        System.out.println("Are the character arrays equal? " + areEqual);
        
        scanner.close();
    }
    
    // Custom method to get characters from string (without toCharArray())
    public static char[] getCharactersCustom(String str) {
        char[] characters = new char[str.length()];
        
        for (int i = 0; i < str.length(); i++) {
            characters[i] = str.charAt(i);
        }
        
        return characters;
    }
    
    // Method to compare two character arrays
    public static boolean compareCharacterArrays(char[] arr1, char[] arr2) {
        // If lengths are different, arrays can't be equal
        if (arr1.length != arr2.length) {
            return false;
        }
        
        // Compare each character
        for (int i = 0; i < arr1.length; i++) {
            if (arr1[i] != arr2[i]) {
                return false;
            }
        }
        
        // All characters matched
        return true;
    }
}
import java.util.Scanner;

public class StringIndexExceptionDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a string: ");
        String input = scanner.next();
        
        System.out.println("\nDemonstrating StringIndexOutOfBoundsException generation:");
        generateStringIndexException(input);  // This will crash the program
        
        System.out.println("\nDemonstrating proper exception handling:");
        handleStringIndexException(input);   // This will handle the exception
        
        System.out.println("\nProgram continues after exception handling.");
        scanner.close();
    }
    
    // Method that generates StringIndexOutOfBoundsException
    public static void generateStringIndexException(String str) {
        // Attempt to access an index beyond the string length
        int invalidIndex = str.length();  // This index is out of bounds (0-based)
        System.out.println("Attempting to access index " + invalidIndex + "...");
        
        // This line will throw StringIndexOutOfBoundsException
        char ch = str.charAt(invalidIndex);
        
        // This line won't execute
        System.out.println("Character at index " + invalidIndex + ": " + ch);
    }
    
    // Method that demonstrates handling StringIndexOutOfBoundsException
    public static void handleStringIndexException(String str) {
        int invalidIndex = str.length();  // This index is out of bounds
        
        try {
            System.out.println("Attempting to access index " + invalidIndex + "...");
            char ch = str.charAt(invalidIndex);
            System.out.println("Character at index " + invalidIndex + ": " + ch);
        } catch (StringIndexOutOfBoundsException e) {
            // Handle the exception
            System.out.println("Caught StringIndexOutOfBoundsException!");
            System.out.println("Error message: " + e.getMessage());
            System.out.println("Valid indices for this string are 0 to " + (str.length()-1));
        }
        
        // This line will execute because we caught the exception
        System.out.println("Exception was handled gracefully");
    }
}
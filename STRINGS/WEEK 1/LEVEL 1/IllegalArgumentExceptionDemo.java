import java.util.Scanner;

public class IllegalArgumentExceptionDemo {

    // Method to generate the exception (no try-catch here)
    public static void generateException(String input) {
        // This will throw a Runtime Exception because start > end
        String result = input.substring(5, 2);
        System.out.println("Substring is: " + result);
    }

    // Method to handle the exception using try-catch
    public static void handleException(String input) {
        try {
            // This will throw an exception
            String result = input.substring(5, 2);
            System.out.println("Substring is: " + result);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught an IllegalArgumentException: " + e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("Caught a RuntimeException: " + e.getMessage());
        }
    }

    // Main method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String userInput = sc.nextLine();

        // First, call the method that generates the exception
        // Comment this line after seeing the crash to test the handling method
        generateException(userInput);

        // Then, call the method that handles the exception properly
        handleException(userInput);

        sc.close();
    }
}

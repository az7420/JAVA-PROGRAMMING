import java.util.Scanner;

public class NumberFormatExceptionExample {

    // Method to generate the exception (without handling it)
    public static void generateException(String input) {
        // This will throw NumberFormatException if input is not a valid integer
        int number = Integer.parseInt(input);
        System.out.println("Parsed number: " + number);
    }

    // Method to handle the exception using try-catch
    public static void handleException(String input) {
        try {
            int number = Integer.parseInt(input);
            System.out.println("Parsed number: " + number);
        } catch (NumberFormatException e) {
            System.out.println("Caught NumberFormatException: " + e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("Caught RuntimeException: " + e.getMessage());
        }
    }

    // Main method
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string to parse as an integer: ");
        String userInput = scanner.nextLine();

        // First, call the method that generates the exception
        // It may crash the program if input is not a valid integer
        generateException(userInput);

        // Then, call the method that handles the exception
        handleException(userInput);

        scanner.close();
    }
}

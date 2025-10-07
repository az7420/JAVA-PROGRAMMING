import java.util.Scanner;

public class ArrayIndexOutOfBoundsExceptionDemo {

    // Method to generate the exception (without handling it)
    public static void generateException(String[] names, int index) {
        // Trying to access an invalid index
        System.out.println("Name at index " + index + ": " + names[index]);
    }

    // Method to handle the exception using try-catch
    public static void handleException(String[] names, int index) {
        try {
            System.out.println("Name at index " + index + ": " + names[index]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught ArrayIndexOutOfBoundsException: " + e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("Caught RuntimeException: " + e.getMessage());
        }
    }

    // Main method
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Define a names array
        String[] names = {"Alice", "Bob", "Charlie", "Diana"};

        System.out.print("Enter an index to access (0 to " + (names.length - 1) + "): ");
        int userIndex = scanner.nextInt();

        // First, call the method that generates the exception
        generateException(names, userIndex);

        // Then, call the method that handles the exception properly
        handleException(names, userIndex);

        scanner.close();
    }
}

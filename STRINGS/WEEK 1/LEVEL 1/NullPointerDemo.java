public class NullPointerDemo {
    public static void main(String[] args) {
        System.out.println("Demonstrating NullPointerException generation:");
        generateNullPointerException();  // This will crash the program
        
        System.out.println("\nNow demonstrating proper exception handling:");
        handleNullPointerException();  // This will handle the exception gracefully
        
        System.out.println("\nProgram continues after exception handling.");
    }
    
    // Method that generates NullPointerException
    public static void generateNullPointerException() {
        String text = null;  // text is initialized to null
        
        // This line will throw NullPointerException
        System.out.println("Length of string: " + text.length());
        
        // This line won't execute
        System.out.println("This line won't be reached");
    }
    
    // Method that demonstrates handling NullPointerException
    public static void handleNullPointerException() {
        String text = null;  // text is initialized to null
        
        try {
            // Attempt to call a String method on null reference
            System.out.println("Length of string: " + text.length());
        } catch (NullPointerException e) {
            // Handle the exception
            System.out.println("Caught NullPointerException!");
            System.out.println("Error message: " + e.getMessage());
            System.out.println("Stack trace:");
            e.printStackTrace();
        }
        
        // This line will execute because we caught the exception
        System.out.println("Exception was handled gracefully");
    }
}
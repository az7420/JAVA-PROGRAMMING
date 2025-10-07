import java.util.Scanner;

public class RocketLaunchCountdown {
    public static void main(String[] args) {
        // Create a Scanner object to read input from the user
        Scanner scanner = new Scanner(System.in);

        // Prompt the user to enter the countdown starting value
        System.out.print("Enter the countdown starting value: ");
        int counter = scanner.nextInt();

        // Validate that the input is a positive number
        if (counter <= 0) {
            System.out.println("Please enter a positive number for the countdown.");
        } else {
            // Perform the countdown using a while loop
            System.out.println("Rocket launch countdown starts now!");
            while (counter >= 1) {
                System.out.println(counter);
                counter--; // Decrement the counter
            }
            System.out.println("Liftoff! 🚀");
        }

        // Close the scanner
        scanner.close();
    }
}
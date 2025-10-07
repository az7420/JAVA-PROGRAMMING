import java.util.Random;
import java.util.Scanner;

public class VotingEligibilityChecker {

    // Method to generate random 2-digit ages for 'n' students
    public static int[] generateRandomAges(int n) {
        Random rand = new Random();
        int[] ages = new int[n];

        for (int i = 0; i < n; i++) {
            // Generate a random age between -10 and 99 (to include negatives for testing)
            ages[i] = rand.nextInt(110) - 10;
        }

        return ages;
    }

    // Method to check voting eligibility and return a 2D array
    public static String[][] checkVotingEligibility(int[] ages) {
        String[][] result = new String[ages.length][2];

        for (int i = 0; i < ages.length; i++) {
            int age = ages[i];
            result[i][0] = String.valueOf(age);
            if (age < 0) {
                result[i][1] = "false"; // Invalid age
            } else if (age >= 18) {
                result[i][1] = "true";  // Can vote
            } else {
                result[i][1] = "false"; // Cannot vote
            }
        }

        return result;
    }

    // Method to display the 2D array in a tabular format
    public static void displayResults(String[][] data) {
        System.out.printf("%-10s %-15s\n", "Age", "Can Vote");
        System.out.println("--------------------------");

        for (String[] row : data) {
            System.out.printf("%-10s %-15s\n", row[0], row[1]);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input: Number of students (10 as per question)
        int numberOfStudents = 10;

        // Step 1: Generate random ages
        int[] ages = generateRandomAges(numberOfStudents);

        // Step 2: Check voting eligibility
        String[][] votingData = checkVotingEligibility(ages);

        // Step 3: Display results
        System.out.println("Voting Eligibility for Students:\n");
        displayResults(votingData);
    }
}

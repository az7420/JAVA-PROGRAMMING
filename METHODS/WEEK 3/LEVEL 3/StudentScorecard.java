import java.util.Scanner;
import java.util.Random;

public class StudentScorecard {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter number of students: ");
        int numStudents = scanner.nextInt();
        
        // Generate random scores for all students
        int[][] scores = generateScores(numStudents);
        
        // Calculate totals, averages and percentages
        double[][] results = calculateResults(scores);
        
        // Display the scorecard
        displayScorecard(scores, results);
        
        scanner.close();
    }
    
    /**
     * Generates random 2-digit scores for Physics, Chemistry, and Math
     * @param numStudents Number of students
     * @return 2D array of scores [student][subject]
     */
    public static int[][] generateScores(int numStudents) {
        Random random = new Random();
        int[][] scores = new int[numStudents][3]; // 3 subjects: Physics, Chemistry, Math
        
        for (int i = 0; i < numStudents; i++) {
            scores[i][0] = 50 + random.nextInt(50); // Physics (50-99)
            scores[i][1] = 50 + random.nextInt(50); // Chemistry (50-99)
            scores[i][2] = 50 + random.nextInt(50); // Math (50-99)
        }
        
        return scores;
    }
    
    /**
     * Calculates total, average and percentage for each student
     * @param scores 2D array of student scores
     * @return 2D array with [total, average, percentage] for each student
     */
    public static double[][] calculateResults(int[][] scores) {
        double[][] results = new double[scores.length][3];
        
        for (int i = 0; i < scores.length; i++) {
            // Calculate total
            int total = scores[i][0] + scores[i][1] + scores[i][2];
            
            // Calculate average and percentage (rounded to 2 decimal places)
            double average = Math.round((total / 3.0) * 100.0) / 100.0;
            double percentage = Math.round((total / 300.0 * 100.0) * 100.0) / 100.0;
            
            results[i][0] = total;
            results[i][1] = average;
            results[i][2] = percentage;
        }
        
        return results;
    }
    
    /**
     * Displays the scorecard in tabular format
     * @param scores Student scores
     * @param results Calculated results (total, average, percentage)
     */
    public static void displayScorecard(int[][] scores, double[][] results) {
        System.out.println("\nStudent Scorecard");
        System.out.println("----------------------------------------------------------------");
        System.out.println("Student\tPhysics\tChemistry\tMath\tTotal\tAverage\tPercentage");
        System.out.println("----------------------------------------------------------------");
        
        for (int i = 0; i < scores.length; i++) {
            System.out.printf("%d\t%d\t%d\t\t%d\t%.0f\t%.2f\t%.2f%%%n",
                i + 1,
                scores[i][0],  // Physics
                scores[i][1],  // Chemistry
                scores[i][2],  // Math
                results[i][0], // Total
                results[i][1], // Average
                results[i][2]  // Percentage
            );
        }
        
        System.out.println("----------------------------------------------------------------");
    }
}
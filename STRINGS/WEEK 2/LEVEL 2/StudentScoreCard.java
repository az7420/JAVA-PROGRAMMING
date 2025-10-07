import java.util.Random;

public class StudentScoreCard {

    // Method to generate random scores for PCM subjects
    public static int[][] generateScores(int numberOfStudents) {
        Random rand = new Random();
        int[][] scores = new int[numberOfStudents][3];

        for (int i = 0; i < numberOfStudents; i++) {
            scores[i][0] = 40 + rand.nextInt(61); // Physics: 40 to 100
            scores[i][1] = 40 + rand.nextInt(61); // Chemistry: 40 to 100
            scores[i][2] = 40 + rand.nextInt(61); // Math: 40 to 100
        }

        return scores;
    }

    // Method to calculate total, average and percentage (rounded to 2 decimal places)
    public static double[][] calculatePerformance(int[][] scores) {
        double[][] performance = new double[scores.length][3];

        for (int i = 0; i < scores.length; i++) {
            int total = scores[i][0] + scores[i][1] + scores[i][2];
            double average = total / 3.0;
            double percentage = (total / 300.0) * 100;

            // Round to 2 decimal places
            average = Math.round(average * 100.0) / 100.0;
            percentage = Math.round(percentage * 100.0) / 100.0;

            performance[i][0] = total;
            performance[i][1] = average;
            performance[i][2] = percentage;
        }

        return performance;
    }

    // Method to assign grade based on percentage
    public static String[] calculateGrades(double[][] performance) {
        String[] grades = new String[performance.length];

        for (int i = 0; i < performance.length; i++) {
            double percent = performance[i][2];

            if (percent >= 90) grades[i] = "A";
            else if (percent >= 80) grades[i] = "B";
            else if (percent >= 70) grades[i] = "C";
            else if (percent >= 60) grades[i] = "D";
            else grades[i] = "F";
        }

        return grades;
    }

    // Method to display final scorecard
    public static void displayScoreCard(int[][] scores, double[][] performance, String[] grades) {
        System.out.printf("%-10s %-10s %-10s %-10s %-10s %-10s %-15s %-10s\n",
                "Student", "Physics", "Chemistry", "Maths", "Total", "Average", "Percentage", "Grade");
        System.out.println("----------------------------------------------------------------------------------------------");

        for (int i = 0; i < scores.length; i++) {
            System.out.printf("%-10s %-10d %-10d %-10d %-10.0f %-10.2f %-15.2f %-10s\n",
                    "Student" + (i + 1), scores[i][0], scores[i][1], scores[i][2],
                    performance[i][0], performance[i][1], performance[i][2], grades[i]);
        }
    }

    public static void main(String[] args) {
        int numberOfStudents = 10; // You can also ask user for this input

        // Step 1: Generate random scores
        int[][] scores = generateScores(numberOfStudents);

        // Step 2: Calculate total, average, percentage
        double[][] performance = calculatePerformance(scores);

        // Step 3: Determine grades
        String[] grades = calculateGrades(performance);

        // Step 4: Display result
        displayScoreCard(scores, performance, grades);
    }
}

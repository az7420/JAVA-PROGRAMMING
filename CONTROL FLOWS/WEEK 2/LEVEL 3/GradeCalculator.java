import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input marks for Physics, Chemistry, and Maths
        System.out.print("Enter marks for Physics (out of 100): ");
        int physics = scanner.nextInt();

        System.out.print("Enter marks for Chemistry (out of 100): ");
        int chemistry = scanner.nextInt();

        System.out.print("Enter marks for Maths (out of 100): ");
        int maths = scanner.nextInt();

        // Calculate average percentage
        double average = (physics + chemistry + maths) / 3.0;

        // Determine grade and remarks
        String grade;
        String remarks;

        if (average >= 90) {
            grade = "A+";
            remarks = "Outstanding!";
        } else if (average >= 80) {
            grade = "A";
            remarks = "Excellent!";
        } else if (average >= 70) {
            grade = "B+";
            remarks = "Very Good!";
        } else if (average >= 60) {
            grade = "B";
            remarks = "Good!";
        } else if (average >= 50) {
            grade = "C";
            remarks = "Satisfactory.";
        } else if (average >= 40) {
            grade = "D";
            remarks = "Needs Improvement.";
        } else {
            grade = "F";
            remarks = "Fail. Better luck next time!";
        }

        // Display results
        System.out.println("\nResults:");
        System.out.println("Average Mark: " + String.format("%.2f", average) + "%");
        System.out.println("Grade: " + grade);
        System.out.println("Remarks: " + remarks);
    }
}
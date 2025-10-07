import java.util.Scanner;

public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter number of students: ");
        int numStudents = scanner.nextInt();
        
        // Arrays to store student data
        int[][] marks = new int[numStudents][3]; // [Physics, Chemistry, Maths]
        double[] percentages = new double[numStudents];
        char[] grades = new char[numStudents];
        
        // Input marks for each student
        for (int i = 0; i < numStudents; i++) {
            System.out.println("\nEnter marks for student " + (i+1) + ":");
            boolean validInput = false;
            
            while (!validInput) {
                validInput = true;
                
                System.out.print("Physics marks (out of 100): ");
                marks[i][0] = scanner.nextInt();
                if (marks[i][0] < 0 || marks[i][0] > 100) {
                    System.out.println("Marks must be between 0-100. Please try again.");
                    validInput = false;
                    continue;
                }
                
                System.out.print("Chemistry marks (out of 100): ");
                marks[i][1] = scanner.nextInt();
                if (marks[i][1] < 0 || marks[i][1] > 100) {
                    System.out.println("Marks must be between 0-100. Please try again.");
                    validInput = false;
                    continue;
                }
                
                System.out.print("Maths marks (out of 100): ");
                marks[i][2] = scanner.nextInt();
                if (marks[i][2] < 0 || marks[i][2] > 100) {
                    System.out.println("Marks must be between 0-100. Please try again.");
                    validInput = false;
                }
            }
            
            // Calculate percentage
            percentages[i] = (marks[i][0] + marks[i][1] + marks[i][2]) / 3.0;
            
            // Determine grade
            if (percentages[i] >= 90) {
                grades[i] = 'A';
            } else if (percentages[i] >= 80) {
                grades[i] = 'B';
            } else if (percentages[i] >= 70) {
                grades[i] = 'C';
            } else if (percentages[i] >= 60) {
                grades[i] = 'D';
            } else if (percentages[i] >= 40) {
                grades[i] = 'E';
            } else {
                grades[i] = 'F';
            }
        }
        
        // Display results
        System.out.println("\nStudent Results:");
        System.out.println("------------------------------------------------------------------");
        System.out.printf("%-10s %-10s %-10s %-10s %-15s %-10s\n", 
                        "Student", "Physics", "Chemistry", "Maths", "Percentage", "Grade");
        
        for (int i = 0; i < numStudents; i++) {
            System.out.printf("%-10d %-10d %-10d %-10d %-15.2f %-10c\n",
                            (i+1), marks[i][0], marks[i][1], marks[i][2], 
                            percentages[i], grades[i]);
        }
        
        scanner.close();
    }
}
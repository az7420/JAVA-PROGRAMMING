import java.util.Scanner;

public class StudentGradeCalculator2D {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter number of students: ");
        int numStudents = scanner.nextInt();
        
        // 2D array to store marks [student][subject]
        // subject 0: Physics, 1: Chemistry, 2: Maths
        int[][] marks = new int[numStudents][3];
        double[] percentages = new double[numStudents];
        char[] grades = new char[numStudents];
        
        // Input marks for each student
        for (int i = 0; i < numStudents; i++) {
            System.out.println("\nEnter marks for student " + (i+1) + ":");
            
            boolean validInput = false;
            while (!validInput) {
                validInput = true;
                
                // Input Physics marks
                System.out.print("Physics marks (out of 100): ");
                marks[i][0] = scanner.nextInt();
                if (marks[i][0] < 0 || marks[i][0] > 100) {
                    System.out.println("Invalid marks! Must be between 0-100.");
                    validInput = false;
                    continue;
                }
                
                // Input Chemistry marks
                System.out.print("Chemistry marks (out of 100): ");
                marks[i][1] = scanner.nextInt();
                if (marks[i][1] < 0 || marks[i][1] > 100) {
                    System.out.println("Invalid marks! Must be between 0-100.");
                    validInput = false;
                    continue;
                }
                
                // Input Maths marks
                System.out.print("Maths marks (out of 100): ");
                marks[i][2] = scanner.nextInt();
                if (marks[i][2] < 0 || marks[i][2] > 100) {
                    System.out.println("Invalid marks! Must be between 0-100.");
                    validInput = false;
                }
            }
            
            // Calculate percentage using the 2D array
            percentages[i] = (marks[i][0] + marks[i][1] + marks[i][2]) / 3.0;
            
            // Determine grade based on percentage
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
        System.out.println("\nStudent Report:");
        System.out.println("------------------------------------------------------------");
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
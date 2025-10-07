import java.util.Scanner;

public class StudentVoteChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] studentAges = new int[10];
        
        System.out.println("Enter the ages of 10 students:");
        
        // Input ages for all 10 students
        for (int i = 0; i < studentAges.length; i++) {
            System.out.print("Enter age for student " + (i + 1) + ": ");
            studentAges[i] = scanner.nextInt();
        }
        
        System.out.println("\nVoting Eligibility Results:");
        
        // Check voting eligibility for each student
        for (int i = 0; i < studentAges.length; i++) {
            boolean canVote = canStudentVote(studentAges[i]);
            System.out.print("Student " + (i + 1) + " (Age: " + studentAges[i] + "): ");
            
            if (canVote) {
                System.out.println("Can vote");
            } else {
                System.out.println("Cannot vote");
            }
        }
        
        scanner.close();
    }
    
    /**
     * Checks if a student can vote based on their age
     * @param age The age of the student
     * @return true if the student can vote (age >= 18), false otherwise
     */
    public static boolean canStudentVote(int age) {
        // Validate for negative age
        if (age < 0) {
            System.out.println("Invalid age entered! Age cannot be negative.");
            return false;
        }
        
        // Check voting eligibility
        return age >= 18;
    }
}
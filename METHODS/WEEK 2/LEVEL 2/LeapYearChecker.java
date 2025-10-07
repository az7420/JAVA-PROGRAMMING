import java.util.Scanner;

public class LeapYearChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a year (>= 1582): ");
        int year = scanner.nextInt();
        
        // Check if year is valid (Gregorian calendar started in 1582)
        if (year < 1582) {
            System.out.println("Error: Year must be 1582 or later (Gregorian calendar).");
            System.exit(1);
        }
        
        if (isLeapYear(year)) {
            System.out.println(year + " is a leap year.");
        } else {
            System.out.println(year + " is not a leap year.");
        }
        
        scanner.close();
    }
    
    // Method to check for leap year
    public static boolean isLeapYear(int year) {
        // A year is a leap year if:
        // 1. It's divisible by 4 but not by 100, OR
        // 2. It's divisible by 400
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }
}
import java.util.Scanner;

public class CalendarDisplay {

    // Array of month names
    static String[] months = {
        "", "January", "February", "March", "April", "May", "June",
        "July", "August", "September", "October", "November", "December"
    };

    // Array of days in each month
    static int[] daysInMonth = {
        0, 31, 28, 31, 30, 31, 30,
        31, 31, 30, 31, 30, 31
    };

    // Check if a year is a leap year
    public static boolean isLeapYear(int year) {
        return ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0));
    }

    // Get number of days in the given month and year
    public static int getDaysInMonth(int month, int year) {
        if (month == 2 && isLeapYear(year)) {
            return 29;
        }
        return daysInMonth[month];
    }

    // Get the day of the week the month starts on (0=Sunday, 1=Monday, ..., 6=Saturday)
    public static int getFirstDayOfMonth(int month, int year) {
        int d = 1;
        int y0 = year - (14 - month) / 12;
        int x = y0 + y0 / 4 - y0 / 100 + y0 / 400;
        int m0 = month + 12 * ((14 - month) / 12) - 2;
        int d0 = (d + x + (31 * m0) / 12) % 7;
        return d0;
    }

    // Display the calendar
    public static void displayCalendar(int month, int year) {
        int days = getDaysInMonth(month, year);
        int startDay = getFirstDayOfMonth(month, year);

        // Header
        System.out.printf("     %s %d\n", months[month], year);
        System.out.println("Su Mo Tu We Th Fr Sa");

        // Print initial spaces
        for (int i = 0; i < startDay; i++) {
            System.out.print("   ");
        }

        // Print days
        for (int i = 1; i <= days; i++) {
            System.out.printf("%2d ", i);
            if ((i + startDay) % 7 == 0 || i == days) {
                System.out.println(); // New line after Saturday or end
            }
        }
    }

    // Main method
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter month (1-12): ");
        int month = scanner.nextInt();

        System.out.print("Enter year: ");
        int year = scanner.nextInt();

        System.out.println();
        displayCalendar(month, year);

        scanner.close();
    }
}

import java.util.Scanner;

public class CalendarGenerator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter month (1-12): ");
        int month = scanner.nextInt();
        
        System.out.print("Enter year: ");
        int year = scanner.nextInt();
        
        displayCalendar(month, year);
    }

    public static void displayCalendar(int month, int year) {
        // Get month name
        String monthName = getMonthName(month);
        System.out.printf("\n%12s %d\n", monthName, year);
        System.out.println(" Sun Mon Tue Wed Thu Fri Sat");
        
        // Get starting day (0=Sunday, 6=Saturday)
        int firstDay = getFirstDay(month, year);
        int daysInMonth = getDaysInMonth(month, year);
        
        // Print initial spaces
        for(int i = 0; i < firstDay; i++) {
            System.out.print("    ");
        }
        
        // Print calendar days
        for(int day = 1; day <= daysInMonth; day++) {
            System.out.printf("%4d", day);
            
            // New line after Saturday or end of month
            if((day + firstDay) % 7 == 0 || day == daysInMonth) {
                System.out.println();
            }
        }
    }

    public static String getMonthName(int month) {
        String[] months = {"January", "February", "March", "April", 
                          "May", "June", "July", "August",
                          "September", "October", "November", "December"};
        return months[month - 1];
    }

    public static int getDaysInMonth(int month, int year) {
        int[] days = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        
        // Handle February for leap years
        if(month == 2 && isLeapYear(year)) {
            return 29;
        }
        return days[month - 1];
    }

    public static boolean isLeapYear(int year) {
        return (year % 400 == 0) || (year % 100 != 0 && year % 4 == 0);
    }

    public static int getFirstDay(int month, int year) {
        // Adjust month and year for Zeller's formula
        int m = month;
        int y = year;
        
        if(m < 3) {
            m += 12;
            y -= 1;
        }
        
        // Zeller's Congruence (simplified)
        int k = y % 100;
        int j = y / 100;
        
        // 0=Saturday, 1=Sunday, ..., 6=Friday
        int day = (1 + 13*(m+1)/5 + k + k/4 + j/4 + 5*j) % 7;
        
        // Convert to 0=Sunday, 6=Saturday
        return (day + 6) % 7;
    }
}

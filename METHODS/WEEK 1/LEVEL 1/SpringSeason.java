public class SpringSeason {
    public static void main(String[] args) {
        // Check if exactly 2 arguments (month and day) are provided
        if (args.length != 2) {
            System.out.println("Usage: java SpringSeason <month> <day>");
            return;
        }

        // Parse command-line arguments
        int month = Integer.parseInt(args[0]);
        int day = Integer.parseInt(args[1]);

        // Check if it's Spring season
        boolean isSpring = isSpringSeason(month, day);

        // Print the result
        if (isSpring) {
            System.out.println("It's a Spring Season!");
        } else {
            System.out.println("Not a Spring Season.");
        }
    }

    // Method to check if the given date is in Spring season
    public static boolean isSpringSeason(int month, int day) {
        // Spring season: March 20 (3/20) to June 20 (6/20)
        if (month == 3 && day >= 20) {  // March 20-31
            return true;
        } else if (month == 4 || month == 5) {  // April or May (full months)
            return true;
        } else if (month == 6 && day <= 20) {  // June 1-20
            return true;
        } else {
            return false;
        }
    }
}
public class SpringSeason {
    public static void main(String[] args) {
        // Check if exactly two arguments are provided (month and day)
        if (args.length != 2) {
            System.out.println("Please provide two arguments: month and day.");
            return;
        }

        // Parse the command-line arguments
        int month = Integer.parseInt(args[0]);
        int day = Integer.parseInt(args[1]);

        // Check if the date falls within the Spring season
        if ((month == 3 && day >= 20) || // March 20 or later
            (month == 4) ||               // Entire April
            (month == 5) ||               // Entire May
            (month == 6 && day <= 20)) { // June 20 or earlier
            System.out.println("It's a Spring Season.");
        } else {
            System.out.println("Not a Spring Season.");
        }
    }
}
import java.util.Scanner;

public class RockPaperScissorsGame {

    // Generate computer's choice: "rock", "paper", or "scissors"
    public static String getComputerChoice() {
        double rand = Math.random();
        if (rand < 0.34)
            return "rock";
        else if (rand < 0.67)
            return "paper";
        else
            return "scissors";
    }

    // Determine winner
    public static String getWinner(String user, String computer) {
        if (user.equals(computer)) {
            return "Draw";
        } else if (user.equals("rock") && computer.equals("scissors") ||
                   user.equals("paper") && computer.equals("rock") ||
                   user.equals("scissors") && computer.equals("paper")) {
            return "User";
        } else {
            return "Computer";
        }
    }

    // Calculate statistics and return a 2D string array
    public static String[][] calculateStats(int userWins, int computerWins, int draws, int totalGames) {
        String[][] stats = new String[3][3];

        stats[0][0] = "User";
        stats[0][1] = String.valueOf(userWins);
        stats[0][2] = String.format("%.2f%%", (userWins * 100.0) / totalGames);

        stats[1][0] = "Computer";
        stats[1][1] = String.valueOf(computerWins);
        stats[1][2] = String.format("%.2f%%", (computerWins * 100.0) / totalGames);

        stats[2][0] = "Draws";
        stats[2][1] = String.valueOf(draws);
        stats[2][2] = String.format("%.2f%%", (draws * 100.0) / totalGames);

        return stats;
    }

    // Display game results and final statistics
    public static void displayResults(String[][] gameResults, String[][] stats) {
        System.out.println("\nGame Results:");
        System.out.printf("%-10s %-15s %-15s %-10s\n", "Game", "User Choice", "Computer Choice", "Winner");
        System.out.println("-------------------------------------------------------------");

        for (int i = 0; i < gameResults.length; i++) {
            System.out.printf("%-10s %-15s %-15s %-10s\n", 
                "Game " + (i + 1), gameResults[i][0], gameResults[i][1], gameResults[i][2]);
        }

        System.out.println("\nSummary:");
        System.out.printf("%-10s %-10s %-15s\n", "Player", "Wins", "Win Percentage");
        System.out.println("------------------------------------------");

        for (String[] row : stats) {
            System.out.printf("%-10s %-10s %-15s\n", row[0], row[1], row[2]);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Take number of games
        System.out.print("Enter the number of games: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // consume newline

        String[][] gameResults = new String[n][3];
        int userWins = 0, computerWins = 0, draws = 0;

        // Run each game
        for (int i = 0; i < n; i++) {
            System.out.print("Game " + (i + 1) + " - Enter your choice (rock/paper/scissors): ");
            String userChoice = scanner.nextLine().toLowerCase();
            String computerChoice = getComputerChoice();
            String winner = getWinner(userChoice, computerChoice);

            if (winner.equals("User")) userWins++;
            else if (winner.equals("Computer")) computerWins++;
            else draws++;

            gameResults[i][0] = userChoice;
            gameResults[i][1] = computerChoice;
            gameResults[i][2] = winner;
        }

        // Compute and display stats
        String[][] stats = calculateStats(userWins, computerWins, draws, n);
        displayResults(gameResults, stats);
    }
}

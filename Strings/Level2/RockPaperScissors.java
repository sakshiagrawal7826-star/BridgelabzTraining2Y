import java.util.Scanner;
public class RockPaperScissors {
    static String getComputerChoice() {
        int choice = (int) (Math.random() * 3);

        if (choice == 0) {
            return "Rock";
        } else if (choice == 1) {
            return "Paper";
        } else {
            return "Scissors";
        }
    }
    static String findWinner(String user, String computer) {

        if (user.equals(computer)) {
            return "Draw";
        }

        if (user.equals("Rock") && computer.equals("Scissors")) {
            return "User";
        } else if (user.equals("Paper") && computer.equals("Rock")) {
            return "User";
        } else if (user.equals("Scissors") && computer.equals("Paper")) {
            return "User";
        } else {
            return "Computer";
        }
    }
    static String[][] calculateStats(int userWins,
                                     int computerWins,
                                     int draws,
                                     int totalGames) {

        double userPercentage =
                (userWins * 100.0) / totalGames;

        double computerPercentage =
                (computerWins * 100.0) / totalGames;

        double drawPercentage =
                (draws * 100.0) / totalGames;

        userPercentage =
                Math.round(userPercentage * 100.0) / 100.0;
        computerPercentage =
                Math.round(computerPercentage * 100.0) / 100.0;
        drawPercentage =
                Math.round(drawPercentage * 100.0) / 100.0;
        String[][] stats = new String[3][3];
        stats[0][0] = "User";
        stats[0][1] = String.valueOf(userWins);
        stats[0][2] = String.valueOf(userPercentage);
        stats[1][0] = "Computer";
        stats[1][1] = String.valueOf(computerWins);
        stats[1][2] = String.valueOf(computerPercentage);
        stats[2][0] = "Draw";
        stats[2][1] = String.valueOf(draws);
        stats[2][2] = String.valueOf(drawPercentage);
        return stats;
    }
    static void displayResults(String[][] results) {
        System.out.println("\n----------------------------------------");
        System.out.println("Player\t\tWins\tPercentage");
        System.out.println("----------------------------------------");
        for (int i = 0; i < results.length; i++) {
            System.out.println(
                    results[i][0] + "\t\t" +
                    results[i][1] + "\t" +
                    results[i][2] + "%"
            );
        }
        System.out.println("----------------------------------------");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of games: ");
        int games = sc.nextInt();
        int userWins = 0;
        int computerWins = 0;
        int draws = 0;
        for (int i = 1; i <= games; i++) {
            System.out.println("\nGame " + i);
            System.out.print(
                    "Enter your choice (Rock/Paper/Scissors): ");
            String user = sc.next();
            user = user.substring(0, 1).toUpperCase()
                    + user.substring(1).toLowerCase();
            String computer = getComputerChoice();
            String winner = findWinner(user, computer);
            System.out.println("Your Choice     : " + user);
            System.out.println("Computer Choice : " + computer);
            System.out.println("Winner          : " + winner);
            if (winner.equals("User")) {
                userWins++;
            } else if (winner.equals("Computer")) {
                computerWins++;
            } else {
                draws++;
            }
        }
        String[][] stats =
                calculateStats(userWins,
                        computerWins,
                        draws,
                        games);
        System.out.println("\nFinal Statistics");
        displayResults(stats);
    }
}
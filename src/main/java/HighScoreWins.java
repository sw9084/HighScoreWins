import java.util.Scanner;

public class HighScoreWins {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Please enter a game score: ");
        String gameScore = scanner.nextLine();

        String[] scores = gameScore.split(":");
        if (scores.length < 2) {
            System.out.println("Invalid format! Example: 29:9");
            return;
        }
        int HomeScore = Integer.parseInt(scores[0].trim());
        int GryffindorScore = Integer.parseInt(scores[1].trim());

        if (HomeScore > GryffindorScore) {
            System.out.println("Winner: Home");
        } else if (HomeScore < GryffindorScore) {
            System.out.println("Winner: gryffindor");
        } else {
            System.out.println("It's a tie!");
        }
        scanner.close();

    }
}

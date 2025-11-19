#predicting scores
  import java.util.Scanner;
import java.util.Random;

public class CricketScorePredictor {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); 
        Random random = new Random();             

        System.out.println(" Welcome to the Cricket Score Predictor ");
        System.out.println("------------------------------------------------");

        // Ask user to enter team names
        System.out.print("Enter Team 1 name: ");
        String team1 = scanner.nextLine();

        System.out.print("Enter Team 2 name: ");
        String team2 = scanner.nextLine();

        // Ask user to enter number of overs
        System.out.print("Enter number of overs for the match: ");
        int overs = scanner.nextInt();
        int totalBalls = overs * 6;

        System.out.println("\nPredicting match between " + team1 + " and " + team2 + "...\n");

        // Simulate scores for both teams
        int team1Score = simulateTeamScore(totalBalls, random);
        int team2Score = simulateTeamScore(totalBalls, random);

        // Simulate wickets (0–9)
        int team1Wickets = random.nextInt(10);
        int team2Wickets = random.nextInt(10);

        // Display predicted scores
        System.out.println(team1 + " predicted score: " + team1Score + "/" + team1Wickets);
        System.out.println(team2 + " predicted score: " + team2Score + "/" + team2Wickets);

        // Determine winner
        if (team1Score > team2Score) {
            System.out.println("\n Predicted Winner: " + team1);
        } else if (team2Score > team1Score) {
            System.out.println("\n Predicted Winner: " + team2);
        } else {
            System.out.println("\n Predicted Result: Match Draw");
        }

        System.out.println("------------------------------------------------");
        System.out.println("Thank you for using the Cricket Score Predictor!");
        scanner.close();
    }

    // Function to simulate total score
    public static int simulateTeamScore(int totalBalls, Random random) {
        int score = 0;
        for (int i = 0; i < totalBalls; i++) {
            int runs = random.nextInt(7); // 0 to 6
            score += runs;
        }
        return score;
    }
}

  

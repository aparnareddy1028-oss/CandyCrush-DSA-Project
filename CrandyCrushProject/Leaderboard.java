package CrandyCrushProject;



import java.util.PriorityQueue;

// Class to manage leaderboard
public class Leaderboard {

    PriorityQueue<Player> pq =
            new PriorityQueue<>((a, b) -> b.score - a.score);

    // Add player score
    public void addScore(String name, int score) {

        pq.add(new Player(name, score));
    }

    // Display leaderboard
    public void showLeaderboard() {

        Player p = pq.peek();

        if (p != null) {

            System.out.println("\nLeaderboard");
            System.out.println(p.name + " - " + p.score);
        }
        else {
            System.out.println("No scores yet");
        }
    }
}
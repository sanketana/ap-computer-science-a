// Lesson 25 — The Scoreboard class (provided, for the prediction). It has a bug on purpose.
// Look at addPoints: how many variables called score are there?

public class Scoreboard {
    private int score;

    public Scoreboard() {
        score = 0;
    }

    public int getScore() {
        return score;
    }

    public void addPoints(int points) {
        int score = 0;
        score = score + points;
    }

    public static void main(String[] args) {
        Scoreboard s = new Scoreboard();
        s.addPoints(4);
        System.out.println(s.getScore());
    }
}

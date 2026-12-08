// Lesson 25 — Predict the Output
// Write down the line this program prints BEFORE running it. Then open Scoreboard.java.
// The line to look at: int score = 0;   (inside addPoints)

public class PredictScope {
    public static void main(String[] args) {
        Scoreboard board = new Scoreboard();
        board.addPoints(5);
        board.addPoints(3);
        System.out.println(board.getScore());
    }
}

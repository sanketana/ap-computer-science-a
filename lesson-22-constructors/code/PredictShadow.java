// Lesson 22 — Predict the Output
// Write down both lines BEFORE running it. Then open Player.java and find out why.
// The line to look at: name = name;   (in Player's constructor)

public class PredictShadow {
    public static void main(String[] args) {
        Player p = new Player("Asha", 12);
        System.out.println(p.getName());
        System.out.println(p.getScore());
    }
}

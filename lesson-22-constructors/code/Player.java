// Lesson 22 — The Player class (provided, for the prediction). It has a bug on purpose.
// Read the constructor carefully: which name does each line mean?

public class Player {
    private String name;
    private int score;

    public Player(String name, int score) {
        name = name;
        score = score;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    public static void main(String[] args) {
        Player p = new Player("Ravi", 7);
        System.out.println(p.getName() + " " + p.getScore());
    }
}

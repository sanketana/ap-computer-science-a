// Lesson 15 — Three parts of a for header
// Write down how many lines this prints and the last number, then run it.
// The line to look at: i += 2 — the update runs after each pass.

public class PredictFor {
    public static void main(String[] args) {
        for (int i = 1; i <= 10; i += 2) {
            System.out.println(i);
        }
    }
}

// Lesson 18 — Self-check: a grid of numbers
// Write down all three lines this prints, then run it.
// The line to look at: System.out.println() — inside which loop?

public class PredictGrid {
    public static void main(String[] args) {
        for (int row = 1; row <= 3; row++) {
            for (int col = 1; col <= 4; col++) {
                System.out.print(row * col + " ");
            }
            System.out.println();
        }
    }
}

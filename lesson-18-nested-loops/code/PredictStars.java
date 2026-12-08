// Lesson 18 — How many stars?
// The inner loop's bound is the outer loop's variable. Write down how many
// stars it prints in all, and draw the shape, then run it.
// The line to look at: j <= i.

public class PredictStars {
    public static void main(String[] args) {
        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

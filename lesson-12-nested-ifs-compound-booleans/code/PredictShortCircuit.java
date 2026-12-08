// Lesson 12 — Crash or not?
// x is 0. The same two conditions are joined with && twice, in a different
// order. Predict what each line does — prints, or crashes — then run it.
// The line to look at: which side of && Java works out first.

public class PredictShortCircuit {
    public static void main(String[] args) {
        int x = 0;
        System.out.println("first: " + (x != 0 && 10 / x > 2));
        System.out.println("second: " + (10 / x > 2 && x != 0));
    }
}

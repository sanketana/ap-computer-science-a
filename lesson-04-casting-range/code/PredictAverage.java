// Lesson 4 — Predict the Output
// Four ways to divide the same sum. Write down all four values — decimal
// points included — BEFORE running it.
// The thing to look at: where each cast sits.

public class PredictAverage {
    public static void main(String[] args) {
        int sum = 251;
        int count = 3;
        System.out.println(sum / count);
        System.out.println((double) (sum / count));
        System.out.println((double) sum / count);
        System.out.println((int) ((double) sum / count + 0.5));
    }
}

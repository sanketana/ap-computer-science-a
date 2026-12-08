// Lesson 19 — Self-check: count the passes
// Write down the number this prints before you run it. Trace the first two
// values of i, then look for the pattern.
// The line to look at: int j = i — where the inner loop starts.

public class PredictCount {
    public static void main(String[] args) {
        int count = 0;
        for (int i = 0; i < 10; i += 2) {
            for (int j = i; j < 10; j++) {
                count++;
            }
        }
        System.out.println(count);
    }
}

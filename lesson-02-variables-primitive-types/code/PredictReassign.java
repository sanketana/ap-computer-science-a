// Lesson 2 — Self-check: assignment copies a value
// Trace it, write down the two lines it prints, then run it.
// The line to look at: `int other = count;` — what does `other` hold afterwards?

public class PredictReassign {
    public static void main(String[] args) {
        int count = 10;
        count = count + 5;
        int other = count;
        count = 2;
        System.out.println(count);
        System.out.println(other);
    }
}

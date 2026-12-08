// Lesson 14 — Self-check: where does it stop?
// Write down everything this prints, then run it.
// The line to look at: the last println, after the loop has finished.

public class PredictCountdown {
    public static void main(String[] args) {
        int n = 5;
        while (n > 0) {
            System.out.print(n + " ");
            n -= 2;
        }
        System.out.println();
        System.out.println("n is " + n);
    }
}

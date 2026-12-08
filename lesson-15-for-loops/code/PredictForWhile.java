// Lesson 15 — Self-check: one loop, two ways
// The for loop and the while loop below are meant to print the same thing.
// Write down both lines, then run it. Do they match?
// The line to look at: where k is declared in each version.

public class PredictForWhile {
    public static void main(String[] args) {
        for (int k = 10; k > 0; k -= 3) {
            System.out.print(k + " ");
        }
        System.out.println();

        int k = 10;
        while (k > 0) {
            System.out.print(k + " ");
            k -= 3;
        }
        System.out.println();
        System.out.println("k is " + k);
    }
}

// Lesson 29 — Self-check: a reverse that goes too far
// Every pass swaps an element with its mirror image. Write down what it prints BEFORE running it.
// The line to look at: i < a.length — how many swaps is that?

public class PredictReverse {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4};
        for (int i = 0; i < a.length; i++) {
            int temp = a[i];
            a[i] = a[a.length - 1 - i];
            a[a.length - 1 - i] = temp;
        }
        for (int n : a) {
            System.out.print(n + " ");
        }
        System.out.println();
    }
}

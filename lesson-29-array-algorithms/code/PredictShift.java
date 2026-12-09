// Lesson 29 — Predict the Output
// This loop is meant to shift every element one place to the left. It copies in the wrong order.
// Write down what the array holds afterwards BEFORE running it.
// The line to look at: for (int i = a.length - 2; i >= 0; i--)  — which copy happens first?

public class PredictShift {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5};
        for (int i = a.length - 2; i >= 0; i--) {
            a[i] = a[i + 1];
        }
        for (int n : a) {
            System.out.print(n + " ");
        }
        System.out.println();
    }
}

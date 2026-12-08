// Lesson 13 — Do these two mean the same thing?
// Each row prints a, b, then !(a && b), then !a && !b. Fill in the last two
// columns for all four rows on paper before you run it.
// The line to look at: the row where the two answers differ.

public class PredictDeMorgan {
    public static void row(boolean a, boolean b) {
        System.out.println(a + " " + b + " | " + !(a && b) + " " + (!a && !b));
    }

    public static void main(String[] args) {
        System.out.println("a b | !(a && b) !a && !b");
        row(true, true);
        row(true, false);
        row(false, true);
        row(false, false);
    }
}

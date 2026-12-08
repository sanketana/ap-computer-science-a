// Lesson 2 — Predict the Output
// Somebody wanted to swap x and y. Fill in a trace table — a column for each
// variable, a row for each line — BEFORE you run this.
// The lines to look at: `x = y;` and `y = x;`.

public class PredictTrace {
    public static void main(String[] args) {
        int x = 3;
        int y = 7;
        x = y;
        y = x;
        int total = x + y;
        System.out.println("x = " + x);
        System.out.println("y = " + y);
        System.out.println("total = " + total);
    }
}

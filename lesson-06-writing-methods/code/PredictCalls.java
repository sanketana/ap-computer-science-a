// Lesson 6 — Predict the Output
// One method returns, one prints. Write down all three lines BEFORE running it.
// The line to look at: report(x) — what is x by then?

public class PredictCalls {
    public static int triple(int n) {
        n = n * 3;
        return n;
    }

    public static void report(int n) {
        System.out.println("got " + n);
    }

    public static void main(String[] args) {
        int x = 2;
        int y = triple(x);
        report(y);
        report(x);
        System.out.println(triple(triple(x)) - x);
    }
}

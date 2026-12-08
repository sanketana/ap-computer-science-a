// Lesson 24 — Predict the Output
// A method that returns an object: but which one? Write down all three lines BEFORE running it.
// The line to look at: Wallet y = richer(x, null);

public class PredictRicher {
    /** Returns whichever wallet holds more; the other one if one of them is null. */
    public static Wallet richer(Wallet a, Wallet b) {
        if (a == null) {
            return b;
        }
        if (b == null) {
            return a;
        }
        if (a.getCash() >= b.getCash()) {
            return a;
        }
        return b;
    }

    public static void main(String[] args) {
        Wallet x = new Wallet(10);
        Wallet y = richer(x, null);
        y.add(5);
        System.out.println(x.getCash());
        System.out.println(y == x);

        Wallet z = richer(new Wallet(3), new Wallet(8));
        System.out.println(z.getCash());
    }
}

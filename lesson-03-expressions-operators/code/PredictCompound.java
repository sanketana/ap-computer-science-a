// Lesson 3 — Self-check: compound assignment and digits
// Trace `n` line by line, then write down the three lines this prints.
// The line to look at: `n %= 5;`.

public class PredictCompound {
    public static void main(String[] args) {
        int n = 10;
        n += 4;
        n %= 5;
        n++;
        n *= n;
        System.out.println(n);

        int d = 345;
        System.out.println(d % 10);
        System.out.println(d / 10 % 10);
    }
}

// Lesson 7 — Predict the Output
// Math.random() gives a number from 0.0 up to, but never reaching, 1.0.
// Here its smallest and (almost) largest values are typed in by hand so the
// output is the same every time. Write down all three lines BEFORE running.
// The line to look at: the third. Where does the (int) cast go?

public class PredictRange {
    public static void main(String[] args) {
        double lowest = 0.0;
        double highest = 0.9999999;
        System.out.println((int) (lowest * 6) + 1);
        System.out.println((int) (highest * 6) + 1);
        System.out.println((int) highest * 6 + 1);
    }
}

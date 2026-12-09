// Lesson 28 — Predict the Output
// The first loop adds 1 to every temperature... or does it? Write down both lines BEFORE running it.
// The line to look at: t = t + 1;  — what is t?

public class PredictEnhanced {
    public static void main(String[] args) {
        int[] temps = {30, 32, 29};

        for (int t : temps) {
            t = t + 1;
        }
        System.out.println(temps[0] + " " + temps[1] + " " + temps[2]);

        for (int i = 0; i < temps.length; i++) {
            temps[i] = temps[i] + 1;
        }
        System.out.println(temps[0] + " " + temps[1] + " " + temps[2]);
    }
}

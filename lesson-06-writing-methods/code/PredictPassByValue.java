// Lesson 6 — Predict the Output
// A method is handed `score` and adds 10 to it. Write down both lines this
// prints BEFORE running it.
// The line to look at: the last one. Did the caller's variable change?

public class PredictPassByValue {
    public static void addTen(int n) {
        n = n + 10;
        System.out.println("inside: " + n);
    }

    public static void main(String[] args) {
        int score = 5;
        addTen(score);
        System.out.println("outside: " + score);
    }
}

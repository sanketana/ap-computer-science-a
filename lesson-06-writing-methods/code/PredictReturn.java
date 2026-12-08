// Lesson 6 — Self-check: what comes back
// One method returns a value; the other only prints. Write down both lines
// this prints, then run it.
// The line to look at: half(half(20)) + half(3).

public class PredictReturn {
    public static int half(int n) {
        return n / 2;
    }

    public static void show(int n) {
        System.out.println("n is " + n);
    }

    public static void main(String[] args) {
        int a = half(9);
        show(a);
        System.out.println(half(half(20)) + half(3));
    }
}

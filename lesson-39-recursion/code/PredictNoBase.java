// Lesson 39 — predict before running: a recursive sum with no base case. What happens?

public class PredictNoBase {
    public static int sumTo(int n) {
        return n + sumTo(n - 1);
    }

    public static void main(String[] args) {
        System.out.println(sumTo(4));
    }
}

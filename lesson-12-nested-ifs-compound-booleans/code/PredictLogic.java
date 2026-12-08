// Lesson 12 — Self-check: && before ||
// Four boolean expressions. Write down true or false for each, then run it.
// The line to look at: the third — && is worked out before ||.

public class PredictLogic {
    public static void main(String[] args) {
        int a = 5;
        int b = 12;
        System.out.println(a > 3 && b > 15);
        System.out.println(a > 3 || b > 15);
        System.out.println(a > 3 || b > 15 && a == 4);
        System.out.println(!(a > 3) || b % 2 == 0);
    }
}

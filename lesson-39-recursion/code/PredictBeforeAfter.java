// Lesson 39 — predict before running: mystery prints before its recursive call and again after it.
// What is the whole output of mystery(3)?

public class PredictBeforeAfter {
    public static void mystery(int n) {
        if (n > 0) {
            System.out.print(n + " ");
            mystery(n - 1);
            System.out.print(n + " ");
        }
    }

    public static void main(String[] args) {
        mystery(3);
        System.out.println();
    }
}

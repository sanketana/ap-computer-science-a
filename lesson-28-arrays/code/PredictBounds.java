// Lesson 28 — Self-check: one step too far
// Write down every line this prints, and what happens at the end, BEFORE running it.
// The lines to look at: new int[4] (what is in it?) and i <= marks.length.

public class PredictBounds {
    public static void main(String[] args) {
        int[] marks = new int[4];
        marks[1] = 7;
        marks[3] = 9;

        int total = 0;
        for (int i = 0; i <= marks.length; i++) {
            total += marks[i];
            System.out.println(i + " " + total);
        }
        System.out.println("total " + total);
    }
}

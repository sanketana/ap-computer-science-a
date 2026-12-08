// Lesson 14 — How many times?
// Before running, fill in a trace table with columns i and count, one row per
// pass. Then write down the two lines this prints.
// The line to look at: the condition, i < 10, checked before every pass.

public class PredictWhile {
    public static void main(String[] args) {
        int i = 0;
        int count = 0;
        while (i < 10) {
            i += 3;
            count++;
        }
        System.out.println("passes: " + count);
        System.out.println("i: " + i);
    }
}

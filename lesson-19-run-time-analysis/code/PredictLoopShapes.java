// Lesson 19 — Three loop shapes, n = 6
// Each loop prints one star per pass of its innermost body, all on one line.
// For each line, write down how many stars it prints, then run it and count.
// The line to look at: the third loop's j < i.

public class PredictLoopShapes {
    public static void main(String[] args) {
        int n = 6;

        for (int i = 0; i < n; i++) {
            System.out.print("*");
        }
        System.out.println();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("*");
            }
        }
        System.out.println();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print("*");
            }
        }
        System.out.println();
    }
}

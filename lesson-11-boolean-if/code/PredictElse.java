// Lesson 11 — Self-check: separate ifs or one chain?
// Three separate if statements, then one chain. Write down every line this
// prints, then run it.
// The line to look at: the else — which if does it belong to?

public class PredictElse {
    public static void main(String[] args) {
        int n = 12;
        if (n > 10) {
            System.out.println("big");
        }
        if (n % 2 == 0) {
            System.out.println("even");
        }
        if (n > 20) {
            System.out.println("huge");
        } else {
            System.out.println("not huge");
        }

        if (n > 10) {
            System.out.println("first");
        } else if (n % 2 == 0) {
            System.out.println("second");
        } else {
            System.out.println("third");
        }
    }
}

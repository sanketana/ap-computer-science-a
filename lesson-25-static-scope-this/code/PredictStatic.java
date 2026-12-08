// Lesson 25 — Predict the Output
// Three visitors arrive. Write down all three lines BEFORE running it.
// The line to look at: private static int count = 0;   (in Visitor.java)

public class PredictStatic {
    public static void main(String[] args) {
        Visitor first = new Visitor("Asha");
        Visitor second = new Visitor("Ravi");
        Visitor third = new Visitor("Meera");
        System.out.println(first.getNumber());
        System.out.println(third.getNumber());
        System.out.println(Visitor.getCount());
    }
}

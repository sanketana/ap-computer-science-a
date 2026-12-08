// Lesson 8 — Predict the Output
// Two variables, and the question is how many rectangles there are.
// Write down all four lines BEFORE running it.
// The line to look at: Rectangle r2 = r1;

public class PredictAlias {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(4, 5);
        Rectangle r2 = r1;
        Rectangle r3 = new Rectangle(4, 5);

        r2.setWidth(10);
        r3.setWidth(7);

        System.out.println(r1.getWidth());
        System.out.println(r3.getWidth());
        System.out.println(r1 == r2);
        System.out.println(r1 == r3);
    }
}

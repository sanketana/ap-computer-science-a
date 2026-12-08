// Lesson 8 — Predict the Output
// Three variables, two rectangles. Draw the arrows, then write down both
// lines BEFORE running it. It uses this lesson's Rectangle class.
// The line to look at: y = x; — whose arrow moves?

public class PredictShared {
    public static void main(String[] args) {
        Rectangle x = new Rectangle(2, 5);
        Rectangle y = new Rectangle(2, 5);
        Rectangle z = y;
        z.setWidth(3);
        y = x;
        System.out.println(x.getArea() + " " + y.getArea() + " " + z.getArea());
        System.out.println(z == x);
    }
}

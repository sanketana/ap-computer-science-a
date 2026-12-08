// Lesson 8 — Self-check: one object or two?
// Write down the four lines this prints, then run it.
// The lines to look at: the two uses of ==.

public class PredictObjects {
    public static void main(String[] args) {
        Rectangle a = new Rectangle(2, 3);
        Rectangle b = new Rectangle(3, 2);
        Rectangle c = a;
        c.setHeight(5);

        System.out.println(a.getArea());
        System.out.println(a == b);
        System.out.println(a.getArea() == b.getArea());
        System.out.println(c == a);
    }
}

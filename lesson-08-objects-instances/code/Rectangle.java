// Lesson 8 — The Rectangle class (provided: read it, don't write it).
// A blueprint: every Rectangle object has its own width and height.
// Lesson 21 is where you write classes like this yourself. For now, look at
// the method headers — they're all you need to use it.

public class Rectangle {
    private int width;
    private int height;

    /** Makes a rectangle. Precondition: w > 0 and h > 0 */
    public Rectangle(int w, int h) {
        width = w;
        height = h;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public void setWidth(int w) {
        width = w;
    }

    public void setHeight(int h) {
        height = h;
    }

    public int getArea() {
        return width * height;
    }

    public int getPerimeter() {
        return 2 * (width + height);
    }

    /** Returns true if this rectangle's area is bigger than other's. */
    public boolean isLargerThan(Rectangle other) {
        return getArea() > other.getArea();
    }

    public String toString() {
        return width + " x " + height;
    }

    public static void main(String[] args) {
        Rectangle demo = new Rectangle(3, 4);
        System.out.println(demo + " has area " + demo.getArea());
    }
}

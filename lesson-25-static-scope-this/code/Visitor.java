// Lesson 25 — The Visitor class (provided, for the prediction).
// count is static: there is ONE count for the whole class, shared by every Visitor.
// number is not: every Visitor has its own.

public class Visitor {
    private static int count = 0;

    private String name;
    private int number;

    public Visitor(String name) {
        this.name = name;
        count++;
        number = count;
    }

    public String getName() {
        return name;
    }

    public int getNumber() {
        return number;
    }

    public static int getCount() {
        return count;
    }

    public static void main(String[] args) {
        Visitor v = new Visitor("Test");
        System.out.println(v.getNumber() + " " + Visitor.getCount());
    }
}

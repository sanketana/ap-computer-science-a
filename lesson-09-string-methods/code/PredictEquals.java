// Lesson 9 — Self-check: equals, == and compareTo
// Write down the four lines this prints, then run it. For compareTo, saying
// "negative", "zero" or "positive" is enough.
// The line to look at: a == b. Same letters — same object?

public class PredictEquals {
    public static void main(String[] args) {
        String a = "cat";
        String b = new String("cat");
        System.out.println(a.equals(b));
        System.out.println(a == b);
        System.out.println("car".compareTo("cat"));
        System.out.println(a.substring(1).equals("at"));
    }
}

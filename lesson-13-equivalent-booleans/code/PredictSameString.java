// Lesson 13 — Same letters, same object?
// a and b hold the same letters, but b is built while the program runs.
// Write down all four lines before you run it.
// The line to look at: a == b, against a == c.

public class PredictSameString {
    public static void main(String[] args) {
        String a = "lab";
        String b = "l";
        b = b + "ab";
        String c = a;
        System.out.println(a.equals(b));
        System.out.println(a == b);
        System.out.println(a == c);
        System.out.println(!a.equals(b) || a == c);
    }
}

// Lesson 11 — Comparisons give back true or false
// A comparison is an expression, like 17 + 5, but its value is a boolean.
// Write down all five lines before you run it.
// The line to look at: age == 17 — two equals signs, not one.

public class PredictCompare {
    public static void main(String[] args) {
        int age = 17;
        System.out.println(age >= 18);
        boolean canVote = age >= 18;
        System.out.println(canVote);
        System.out.println(age == 17);
        System.out.println(age != 17);
        System.out.println(18 - age > 0);
    }
}

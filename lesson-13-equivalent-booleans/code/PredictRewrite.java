// Lesson 13 — Self-check: a rewrite that looks right
// outside1 is the original; outside2 is someone's rewrite of it. For each age,
// write down both answers, then run it.
// The line to look at: the age where the two lines disagree.

public class PredictRewrite {
    public static boolean outside1(int age) {
        return !(age >= 13 && age <= 19);
    }

    public static boolean outside2(int age) {
        return age < 13 && age > 19;
    }

    public static void main(String[] args) {
        System.out.println(outside1(15) + " " + outside2(15));
        System.out.println(outside1(25) + " " + outside2(25));
    }
}

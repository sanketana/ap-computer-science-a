// Lesson 9 — Predict the Output
// Five String method calls on one word. Write down all five values BEFORE
// running it. Number the letters of COMPUTER from 0 first.
// The line to look at: substring(2, 5) — where does it stop?

public class PredictSubstring {
    public static void main(String[] args) {
        String word = "COMPUTER";
        System.out.println(word.length());
        System.out.println(word.substring(2, 5));
        System.out.println(word.substring(5));
        System.out.println(word.indexOf("P"));
        System.out.println(word.indexOf("Z"));
    }
}

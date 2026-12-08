// Lesson 17 — One pass too many
// The loop prints a word one letter per line. Write down what it prints, and
// what happens on the last pass, then run it.
// The line to look at: i <= word.length() — what is i on the last pass?

public class PredictLastPass {
    public static void main(String[] args) {
        String word = "code";
        for (int i = 0; i <= word.length(); i++) {
            System.out.println(word.substring(i, i + 1));
        }
        System.out.println("done");
    }
}

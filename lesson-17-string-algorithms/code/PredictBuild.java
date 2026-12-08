// Lesson 17 — Self-check: building a new String
// Write down both lines this prints, then run it.
// The line to look at: result = letter + result; — which side does the letter go on?

public class PredictBuild {
    public static void main(String[] args) {
        String word = "stops";
        String result = "";
        int count = 0;
        for (int i = 0; i < word.length(); i++) {
            String letter = word.substring(i, i + 1);
            result = letter + result;
            if (letter.equals("s")) {
                count++;
            }
        }
        System.out.println(result);
        System.out.println(count);
    }
}

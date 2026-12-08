// Lesson 5 — Self-check: what the compiler skips
// Some of these lines are code and some only look like code. Write down the
// one number this prints, then run it.
// The lines to look at: everything after a // and everything between /* and */.

public class PredictComments {
    public static void main(String[] args) {
        int nights = 3; // nights = 5;
        /* nights = nights * 2; */
        nights = nights + 1;
        System.out.println(nights);
    }
}

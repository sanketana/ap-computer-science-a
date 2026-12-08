// Lesson 11 — Which branch runs?
// One else-if chain, three temperatures. For each call, name the branch that
// runs before you run the program.
// The line to look at: the order of the first two conditions.

public class PredictChain {
    public static String describe(int temp) {
        if (temp > 15) {
            return "warm";
        } else if (temp > 25) {
            return "hot";
        } else if (temp > 0) {
            return "cool";
        } else {
            return "freezing";
        }
    }

    public static void main(String[] args) {
        System.out.println(describe(30));
        System.out.println(describe(20));
        System.out.println(describe(0));
    }
}

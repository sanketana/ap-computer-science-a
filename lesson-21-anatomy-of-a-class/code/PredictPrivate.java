// Lesson 21 — Predict the Output
// Write down the two lines this program prints BEFORE running it.
// Then the real question: if you delete the // at the start of the last line in main,
// does the program still compile? Write your answer, then try it.
// The line to look at: hall.target

public class PredictPrivate {
    public static void main(String[] args) {
        Thermostat hall = new Thermostat("hall", 20);
        Thermostat study = new Thermostat("study", 18);
        study.raise(3);
        System.out.println(hall.getTarget());
        System.out.println(study.getTarget());
        // System.out.println(hall.target);
    }
}

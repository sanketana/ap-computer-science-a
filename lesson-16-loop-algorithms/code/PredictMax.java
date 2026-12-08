// Lesson 16 — A running maximum that starts at 0
// Four nights of temperatures, all below zero. The loop keeps the warmest.
// Write down the temperatures and the line it prints, then run it.
// The line to look at: int warmest = 0; — is 0 one of the temperatures?

public class PredictMax {
    public static void main(String[] args) {
        int warmest = 0;
        for (int night = 1; night <= 4; night++) {
            int temp = 1 - 3 * night;
            if (temp > warmest) {
                warmest = temp;
            }
        }
        System.out.println("warmest: " + warmest);
    }
}

// Lesson 30 — Predict the Output
// numbers.txt holds one line: 12 7 oops 5
// Write down everything this prints, and how it ends, BEFORE running it.
// Run it from this code folder:  javac PredictStray.java   then   java PredictStray
// The line to look at: total += in.nextInt();  — what does nextInt do with "oops"?

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class PredictStray {
    public static void main(String[] args) throws IOException {
        Scanner in = new Scanner(new File("../assets/numbers.txt"));
        int total = 0;
        while (in.hasNext()) {
            total += in.nextInt();
            System.out.println(total);
        }
        in.close();
        System.out.println("done");
    }
}

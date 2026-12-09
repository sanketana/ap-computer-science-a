// Lesson 30 — Self-check: a number, then a name
// count-and-name.txt holds two lines: 3, then Asha.
// Write down the one line this prints BEFORE running it. Run it from this code folder.
// The line to look at: String name = in.nextLine();  — where is the Scanner after nextInt?

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class PredictNextLine {
    public static void main(String[] args) throws IOException {
        Scanner in = new Scanner(new File("../assets/count-and-name.txt"));
        int count = in.nextInt();
        String name = in.nextLine();
        in.close();
        System.out.println("[" + name + "] " + count);
    }
}

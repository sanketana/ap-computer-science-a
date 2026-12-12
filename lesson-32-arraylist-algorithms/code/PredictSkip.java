// Lesson 32 — predict before running: remove every four-letter name with a forward loop.
// Write down the list this prints before you run it.

import java.util.ArrayList;

public class PredictSkip {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<String>();
        names.add("Asha");
        names.add("Ravi");
        names.add("Meera");
        names.add("Neha");
        names.add("Sam");

        for (int i = 0; i < names.size(); i++) {
            if (names.get(i).length() == 4) {
                names.remove(i);
            }
        }
        System.out.println(names);
    }
}

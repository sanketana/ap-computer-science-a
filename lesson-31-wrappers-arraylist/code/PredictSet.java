// Lesson 31 — predict before running: what does set hand back, and what does the list hold after it?
// Write down the one line this prints before you run it.

import java.util.ArrayList;

public class PredictSet {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<String>();
        list.add("milk");
        list.add("eggs");
        list.add(0, "bread");

        String old = list.set(2, "rice");
        System.out.println(old + " " + list);
    }
}

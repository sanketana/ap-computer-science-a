// Lesson 31 — predict before running: remove(1) on [5, 7, 9], then get(1) and size().
// Write down the one line this prints before you run it.

import java.util.ArrayList;

public class PredictRemove {
    public static void main(String[] args) {
        ArrayList<Integer> nums = new ArrayList<Integer>();
        nums.add(5);
        nums.add(7);
        nums.add(9);

        int gone = nums.remove(1);
        System.out.println(gone + " " + nums.get(1) + " " + nums.size());
    }
}

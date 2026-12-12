// Lesson 32 — predict before running: remove every even number from [2, 4, 5, 6]
// with a forward loop that never adjusts i. What is left?

import java.util.ArrayList;

public class PredictRemoveEvens {
    public static void main(String[] args) {
        ArrayList<Integer> nums = new ArrayList<Integer>();
        nums.add(2);
        nums.add(4);
        nums.add(5);
        nums.add(6);

        for (int i = 0; i < nums.size(); i++) {
            if (nums.get(i) % 2 == 0) {
                nums.remove(i);
            }
        }
        System.out.println(nums);
    }
}

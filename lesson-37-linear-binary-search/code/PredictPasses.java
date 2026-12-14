// Lesson 37 — predict before running: binary search for the last value in a sorted array of 16.
// How many times does the while loop run?

public class PredictPasses {
    public static void main(String[] args) {
        int[] data = {2, 4, 6, 8, 10, 12, 14, 16, 18, 20, 22, 24, 26, 28, 30, 32};
        int target = 32;
        int low = 0;
        int high = data.length - 1;
        int passes = 0;
        int found = -1;
        while (low <= high && found == -1) {
            passes++;
            int mid = (low + high) / 2;
            if (data[mid] == target) {
                found = mid;
            } else if (data[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        System.out.println("found at " + found + " after " + passes + " passes");
    }
}

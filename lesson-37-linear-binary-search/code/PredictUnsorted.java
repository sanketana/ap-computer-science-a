// Lesson 37 — predict before running: binary search on an array that isn't sorted.
// 3 is in the array. Does binary search find it?

public class PredictUnsorted {
    public static void main(String[] args) {
        int[] data = {7, 3, 9, 1, 5};
        int target = 3;
        int low = 0;
        int high = data.length - 1;
        int found = -1;
        while (low <= high && found == -1) {
            int mid = (low + high) / 2;
            if (data[mid] == target) {
                found = mid;
            } else if (data[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        System.out.println(found);
    }
}

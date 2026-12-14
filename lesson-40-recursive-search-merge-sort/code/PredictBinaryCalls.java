// Lesson 40 — predict before running: recursive binary search for 50, which isn't in the array.
// How many times is binarySearch called, counting the first call?

public class PredictBinaryCalls {
    private static int calls = 0;

    public static int binarySearch(int[] data, int target, int low, int high) {
        calls++;
        if (low > high) {
            return -1;
        }
        int mid = (low + high) / 2;
        if (data[mid] == target) {
            return mid;
        }
        if (data[mid] < target) {
            return binarySearch(data, target, mid + 1, high);
        }
        return binarySearch(data, target, low, mid - 1);
    }

    public static void main(String[] args) {
        int[] data = {3, 8, 12, 19, 25, 31, 40, 47};
        int result = binarySearch(data, 50, 0, data.length - 1);
        System.out.println(result + " after " + calls + " calls");
    }
}

// Lesson 38 — predict before running: two passes of insertion sort on {6, 4, 2, 9, 1}.
// What does the array hold after pass 2?

public class PredictInsertion {
    public static void main(String[] args) {
        int[] a = {6, 4, 2, 9, 1};
        for (int i = 1; i <= 2; i++) {
            int key = a[i];
            int j = i - 1;
            while (j >= 0 && a[j] > key) {
                a[j + 1] = a[j];
                j--;
            }
            a[j + 1] = key;
        }
        for (int v : a) {
            System.out.print(v + " ");
        }
        System.out.println();
    }
}

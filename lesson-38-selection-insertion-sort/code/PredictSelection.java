// Lesson 38 — predict before running: two passes of selection sort on {6, 4, 2, 9, 1}.
// What does the array hold after pass 2?

public class PredictSelection {
    public static void main(String[] args) {
        int[] a = {6, 4, 2, 9, 1};
        for (int i = 0; i < 2; i++) {
            int minIndex = i;
            for (int j = i + 1; j < a.length; j++) {
                if (a[j] < a[minIndex]) {
                    minIndex = j;
                }
            }
            int temp = a[i];
            a[i] = a[minIndex];
            a[minIndex] = temp;
        }
        for (int v : a) {
            System.out.print(v + " ");
        }
        System.out.println();
    }
}

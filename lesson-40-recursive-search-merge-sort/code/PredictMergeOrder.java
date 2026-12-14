// Lesson 40 — predict before running: merge sort on 8 numbers prints every merge, numbered.
// Which two pieces are joined by the third merge?

public class PredictMergeOrder {
    private static int merges = 0;

    public static void mergeSort(int[] a, int from, int to) {
        if (from < to) {
            int mid = (from + to) / 2;
            mergeSort(a, from, mid);
            mergeSort(a, mid + 1, to);
            merges++;
            System.out.println("merge " + merges + ": " + piece(a, from, mid) + "+ " + piece(a, mid + 1, to));
            merge(a, from, mid, to);
        }
    }

    public static void merge(int[] a, int from, int mid, int to) {
        int[] temp = new int[to - from + 1];
        int i = from;
        int j = mid + 1;
        int k = 0;
        while (i <= mid && j <= to) {
            if (a[i] <= a[j]) {
                temp[k] = a[i];
                i++;
            } else {
                temp[k] = a[j];
                j++;
            }
            k++;
        }
        while (i <= mid) {
            temp[k] = a[i];
            i++;
            k++;
        }
        while (j <= to) {
            temp[k] = a[j];
            j++;
            k++;
        }
        for (k = 0; k < temp.length; k++) {
            a[from + k] = temp[k];
        }
    }

    public static String piece(int[] a, int from, int to) {
        String result = "[ ";
        for (int i = from; i <= to; i++) {
            result += a[i] + " ";
        }
        return result + "] ";
    }

    public static void main(String[] args) {
        int[] data = {38, 27, 43, 3, 9, 82, 10, 5};
        mergeSort(data, 0, data.length - 1);
        System.out.println(piece(data, 0, data.length - 1));
    }
}

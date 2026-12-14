# Solutions — Lesson 40 (teacher only)

## 1. Count the calls

| `n` | 1 | 2 | 3 | 4 | 5 | 8 | 16 | 100 |
|---|---|---|---|---|---|---|---|---|
| `mergeSort` calls | 1 | 3 | 5 | 7 | 9 | 15 | 31 | 199 |
| `merge` calls | 0 | 1 | 2 | 3 | 4 | 7 | 15 | 99 |

**`mergeSort` is called 2n − 1 times; `merge`, n − 1 times**, whatever order the numbers are in. Every merge
turns two pieces into one, and there are `n` one-element pieces to start with, so it takes `n − 1` merges to
end with one. Every call that isn't on a single element makes a merge, and there are `n` calls on single
elements: `(n − 1) + n = 2n − 1`.

The reference below includes the stretch's call counter for binary search.

```java
// Lesson 40 homework — Call Count: how many times mergeSort is called, and merge, for arrays of different
// sizes; and (the stretch) how many calls recursive binary search makes.

public class CallCount {
    private static int sortCalls;
    private static int mergeCalls;
    private static int searchCalls;

    public static void mergeSort(int[] a, int from, int to) {
        sortCalls++;
        if (from < to) {
            int mid = (from + to) / 2;
            mergeSort(a, from, mid);
            mergeSort(a, mid + 1, to);
            merge(a, from, mid, to);
        }
    }

    public static void merge(int[] a, int from, int mid, int to) {
        mergeCalls++;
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

    public static int binarySearch(int[] data, int target, int low, int high) {
        searchCalls++;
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

    public static int[] numbers(int n) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = 2 * (n - i);
        }
        return a;
    }

    public static void main(String[] args) {
        int[] sizes = {1, 2, 3, 4, 5, 8, 16, 100};
        for (int n : sizes) {
            sortCalls = 0;
            mergeCalls = 0;
            int[] a = numbers(n);
            mergeSort(a, 0, a.length - 1);
            System.out.println("n = " + n + ": mergeSort calls " + sortCalls + ", merge calls " + mergeCalls);
        }

        int[] lengths = {7, 15, 31, 1000};
        for (int n : lengths) {
            int[] data = numbers(n);
            mergeSort(data, 0, n - 1);
            searchCalls = 0;
            binarySearch(data, 2 * n + 1, 0, n - 1);
            int bigger = searchCalls;
            searchCalls = 0;
            binarySearch(data, data[(n - 1) / 2], 0, n - 1);
            System.out.println("length " + n + ": " + bigger + " calls for a value bigger than all, " + searchCalls
                    + " for the middle one");
        }
    }
}
```

Output, checked on JDK 21:

```
n = 1: mergeSort calls 1, merge calls 0
n = 2: mergeSort calls 3, merge calls 1
n = 3: mergeSort calls 5, merge calls 2
n = 4: mergeSort calls 7, merge calls 3
n = 5: mergeSort calls 9, merge calls 4
n = 8: mergeSort calls 15, merge calls 7
n = 16: mergeSort calls 31, merge calls 15
n = 100: mergeSort calls 199, merge calls 99
length 7: 4 calls for a value bigger than all, 1 for the middle one
length 15: 5 calls for a value bigger than all, 1 for the middle one
length 31: 6 calls for a value bigger than all, 1 for the middle one
length 1000: 11 calls for a value bigger than all, 1 for the middle one
```

The common wrong prediction for `n = 8` is 7 or 8 calls: the calls on single elements are forgotten.

## 2. Trace merge sort on paper

```
mergeSort [6 2 9 4 1 7]
    mergeSort [6 2 9]
        mergeSort [6 2]
            mergeSort [6]
            mergeSort [2]
            merge 1: [6] + [2]        -> [2 6]
        mergeSort [9]
        merge 2: [2 6] + [9]          -> [2 6 9]
    mergeSort [4 1 7]
        mergeSort [4 1]
            mergeSort [4]
            mergeSort [1]
            merge 3: [4] + [1]        -> [1 4]
        mergeSort [7]
        merge 4: [1 4] + [7]          -> [1 4 7]
    merge 5: [2 6 9] + [1 4 7]        -> [1 2 4 6 7 9]
```

Checked against `MergeSort.java` on JDK 21. Straight after merge 3 the array holds `2 6 9 1 4 7`: the left half
is sorted, and only the first two of the right half have been merged. The first merge to touch the 7 is
**merge 4**. Eleven calls (2 × 6 − 1), five merges.

The usual slip is splitting six elements as two, two and two. The split is always in half: `mid = (0 + 5) / 2`
is 2, so the halves are three and three, and each three splits as two and one.

## 3. Stretch — calls of recursive binary search

For 7, 15 and 31 — each one less than a power of 2 (8, 16, 32) — a value bigger than everything takes 4, 5 and
6 calls: the range halves exactly each time (7 → 3 → 1 → 0), so it's log₂(n + 1) calls with a `mid`, plus one
with an empty range. For 1000 it's 11: ten calls with a `mid` (lesson 37's ten looks) and the empty one. The
middle value, at `(length - 1) / 2`, is the very first `mid`, so it's found in **one** call, whatever the length.

## 4. Classwork — `MergeSort.java` (reference)

```java
// Lesson 40 — Merge Sort: split the array in half, sort each half the same way, merge the two sorted
// halves. Every split and every merge is printed, indented by how deep the call is.

public class MergeSort {

    public static void mergeSort(int[] a) {
        mergeSort(a, 0, a.length - 1, "");
    }

    /** Sorts a[from] to a[to]. A piece of one element (or none) is already sorted: the base case. */
    public static void mergeSort(int[] a, int from, int to, String indent) {
        if (from < to) {
            int mid = (from + to) / 2;
            System.out.println(indent + "split " + piece(a, from, to) + "-> " + piece(a, from, mid) + "and "
                    + piece(a, mid + 1, to));
            mergeSort(a, from, mid, indent + "    ");
            mergeSort(a, mid + 1, to, indent + "    ");
            merge(a, from, mid, to);
            System.out.println(indent + "merged " + piece(a, from, to));
        }
    }

    /** a[from..mid] and a[mid+1..to] are each sorted; combine them into one sorted run. */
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
        String result = "[";
        for (int i = from; i <= to; i++) {
            result += a[i];
            if (i < to) {
                result += " ";
            }
        }
        return result + "] ";
    }

    public static void main(String[] args) {
        int[] data = {38, 27, 43, 3, 9, 82, 10, 5};
        mergeSort(data);
        System.out.println(piece(data, 0, data.length - 1));
        System.out.println();

        int[] odd = {12, 11, 13, 5, 6};
        mergeSort(odd);
        System.out.println(piece(odd, 0, odd.length - 1));

        int[] one = {7};
        mergeSort(one);
        int[] none = {};
        mergeSort(none);
        System.out.println(piece(one, 0, 0) + "and an empty array: done");
    }
}
```

Output, checked on JDK 21:

```
split [38 27 43 3 9 82 10 5] -> [38 27 43 3] and [9 82 10 5] 
    split [38 27 43 3] -> [38 27] and [43 3] 
        split [38 27] -> [38] and [27] 
        merged [27 38] 
        split [43 3] -> [43] and [3] 
        merged [3 43] 
    merged [3 27 38 43] 
    split [9 82 10 5] -> [9 82] and [10 5] 
        split [9 82] -> [9] and [82] 
        merged [9 82] 
        split [10 5] -> [10] and [5] 
        merged [5 10] 
    merged [5 9 10 82] 
merged [3 5 9 10 27 38 43 82] 
[3 5 9 10 27 38 43 82] 

split [12 11 13 5 6] -> [12 11 13] and [5 6] 
    split [12 11 13] -> [12 11] and [13] 
        split [12 11] -> [12] and [11] 
        merged [11 12] 
    merged [11 12 13] 
    split [5 6] -> [5] and [6] 
    merged [5 6] 
merged [5 6 11 12 13] 
[5 6 11 12 13] 
[7] and an empty array: done
```

The one-argument `mergeSort(int[] a)` starts the recursion with `0` and `a.length - 1`, the same way lesson 37's
binary search could be started with a helper. On the empty array, `to` is −1, `from < to` is false, and nothing
happens. On the reflection question: the split lines change nothing in the array; every value moves in a
merge.

**Recursive binary search** (the New concept phase; the concepts page has the same method):

```java
// Lesson 40 — binary search written recursively: the same low, high and mid as lesson 37's loop, but each
// pass is a new call on the half that's left. The base case is an empty range: low > high.

public class RecursiveSearch {

    public static int binarySearch(int[] data, int target) {
        return binarySearch(data, target, 0, data.length - 1);
    }

    /** Precondition: data is sorted. Searches data[low] to data[high]. */
    public static int binarySearch(int[] data, int target, int low, int high) {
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
        System.out.println(binarySearch(data, 31) + " " + binarySearch(data, 3) + " " + binarySearch(data, 47) + " "
                + binarySearch(data, 20) + " " + binarySearch(new int[0], 5));
    }
}
```

Output, checked on JDK 21: `5 0 7 -1 -1`. The calls for 20 are `(0, 7)`, `(4, 7)`, `(4, 4)` and `(4, 3)`: four
calls, the last with an empty range.

## 5. Practice projects

**How Sorted Is It? (with the stretch):**

```java
// Lesson 40 practice — How Sorted Is It? An inversion is a pair of positions i < j where a[i] > a[j]: two
// values in the wrong order. 0 means sorted; n(n - 1)/2 means sorted backwards. countSlow checks every pair;
// countFast counts them during a merge sort: whenever merge takes a value from the right piece, it jumps
// ahead of every value still waiting in the left piece. The stretch counts the comparisons of each.

public class HowSorted {
    private static int comparisons;

    public static int countSlow(int[] a) {
        comparisons = 0;
        int count = 0;
        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                comparisons++;
                if (a[i] > a[j]) {
                    count++;
                }
            }
        }
        return count;
    }

    /** Sorts a copy of a, so a itself is unchanged. */
    public static int countFast(int[] a) {
        comparisons = 0;
        int[] copy = new int[a.length];
        for (int i = 0; i < a.length; i++) {
            copy[i] = a[i];
        }
        return sortAndCount(copy, 0, copy.length - 1);
    }

    public static int sortAndCount(int[] a, int from, int to) {
        if (from >= to) {
            return 0;
        }
        int mid = (from + to) / 2;
        int count = sortAndCount(a, from, mid) + sortAndCount(a, mid + 1, to);
        int[] temp = new int[to - from + 1];
        int i = from;
        int j = mid + 1;
        int k = 0;
        while (i <= mid && j <= to) {
            comparisons++;
            if (a[i] <= a[j]) {
                temp[k] = a[i];
                i++;
            } else {
                temp[k] = a[j];
                j++;
                count += mid - i + 1;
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
        return count;
    }

    public static void main(String[] args) {
        int[] a = {3, 1, 4, 2};
        int[] b = {38, 27, 43, 3, 9, 82, 10, 5};
        int[] sorted = {1, 2, 3, 4, 5};
        int[] backwards = {5, 4, 3, 2, 1};
        System.out.println(countSlow(a) + " " + countFast(a) + " | " + countSlow(b) + " " + countFast(b) + " | "
                + countSlow(sorted) + " " + countFast(sorted) + " | " + countSlow(backwards) + " " + countFast(backwards));
        System.out.println("a is still " + a[0] + " " + a[1] + " " + a[2] + " " + a[3]);

        int[] big = new int[1000];
        for (int i = 0; i < 1000; i++) {
            big[i] = 1000 - i;
        }
        int slow = countSlow(big);
        int slowComparisons = comparisons;
        int fast = countFast(big);
        System.out.println("1000 backwards: " + slow + " inversions, " + slowComparisons + " comparisons; " + fast
                + " inversions, " + comparisons + " comparisons");
    }
}
```

Output, checked on JDK 21:

```
3 3 | 17 17 | 0 0 | 10 10
a is still 3 1 4 2
1000 backwards: 499500 inversions, 499500 comparisons; 499500 inversions, 4932 comparisons
```

The slow method makes `n(n − 1) / 2` comparisons on any data. The fast one makes at most about `n × log₂ n`,
and finds 499,500 inversions with fewer than 5,000 comparisons, because a single comparison in a merge can
count hundreds of them at once: `mid - i + 1`. A student who adds 1 instead of `mid - i + 1` gets the right
answer for `{3, 1, 4, 2}` only by luck — check `{5, 4, 3, 2, 1}`, which must be 10.

**Sort the Roster (with the stretch):**

```java
// Lesson 40 — Student: one record from lesson 32's roster, a name and a mark.

public class Student {
    private String name;
    private int mark;

    public Student(String name, int mark) {
        this.name = name;
        this.mark = mark;
    }

    public String getName() {
        return name;
    }

    public int getMark() {
        return mark;
    }

    public String toString() {
        return name + " (" + mark + ")";
    }

    public static void main(String[] args) {
        Student s = new Student("Asha", 87);
        System.out.println(s + " " + s.getName() + " " + s.getMark());
    }
}
```

```java
// Lesson 40 practice — Sort Roster: merge sort on Student records, alphabetical by name with compareTo.
// The stretch sorts by mark, highest first; because merge takes from the left piece on a tie, students
// with equal marks stay in the order they were in — here, alphabetical.

public class SortRoster {

    /** True if a should go before b: by name, or (byMark) by mark, highest first, with ties staying put. */
    public static boolean takeLeft(Student left, Student right, boolean byMark) {
        if (byMark) {
            return left.getMark() >= right.getMark();
        }
        return left.getName().compareTo(right.getName()) <= 0;
    }

    public static void sort(Student[] list, boolean byMark) {
        sort(list, 0, list.length - 1, byMark);
    }

    public static void sort(Student[] list, int from, int to, boolean byMark) {
        if (from < to) {
            int mid = (from + to) / 2;
            sort(list, from, mid, byMark);
            sort(list, mid + 1, to, byMark);
            merge(list, from, mid, to, byMark);
        }
    }

    public static void merge(Student[] list, int from, int mid, int to, boolean byMark) {
        Student[] temp = new Student[to - from + 1];
        int i = from;
        int j = mid + 1;
        int k = 0;
        while (i <= mid && j <= to) {
            if (takeLeft(list[i], list[j], byMark)) {
                temp[k] = list[i];
                i++;
            } else {
                temp[k] = list[j];
                j++;
            }
            k++;
        }
        while (i <= mid) {
            temp[k] = list[i];
            i++;
            k++;
        }
        while (j <= to) {
            temp[k] = list[j];
            j++;
            k++;
        }
        for (k = 0; k < temp.length; k++) {
            list[from + k] = temp[k];
        }
    }

    public static String show(Student[] list) {
        String result = "";
        for (Student s : list) {
            result += s + " ";
        }
        return result;
    }

    public static void main(String[] args) {
        Student[] roster = {
            new Student("Asha", 87), new Student("Ravi", 62), new Student("Meera", 94), new Student("Kabir", 45),
            new Student("Divya", 78), new Student("Arjun", 94), new Student("Neha", 62), new Student("Sam", 70)
        };
        sort(roster, false);
        System.out.println(show(roster));
        sort(roster, true);
        System.out.println(show(roster));
    }
}
```

Output, checked on JDK 21:

```
Arjun (94) Asha (87) Divya (78) Kabir (45) Meera (94) Neha (62) Ravi (62) Sam (70) 
Arjun (94) Meera (94) Asha (87) Divya (78) Sam (70) Neha (62) Ravi (62) Kabir (45) 
```

Taking from the left on a tie keeps equal marks in the order the earlier sort left them: the left piece holds
the students who came first. If the merge took from the right on a tie (`>` instead of `>=`), Meera would come
before Arjun and Ravi before Neha. This is lesson 38's stability again: merge sort is stable when its merge
prefers the left piece; selection sort isn't stable at all.

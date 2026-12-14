# Solutions — Lesson 38 (teacher only)

## 1. Trace both sorts

Every row was checked by running both sorts on JDK 21 with a print after each pass.

**Selection sort** on `8 3 5 1 9 2`:

| pass | smallest left | swap | array after |
|---|---|---|---|
| 1 | 1, index 3 | 0 and 3 | `1 3 5 8 9 2` |
| 2 | 2, index 5 | 1 and 5 | `1 2 5 8 9 3` |
| 3 | 3, index 5 | 2 and 5 | `1 2 3 8 9 5` |
| 4 | 5, index 5 | 3 and 5 | `1 2 3 5 9 8` |
| 5 | 8, index 5 | 4 and 5 | `1 2 3 5 8 9` |

**Insertion sort** on `8 3 5 1 9 2`:

| pass | `key` | shifted right | array after |
|---|---|---|---|
| 1 | 3 | 8 | `3 8 5 1 9 2` |
| 2 | 5 | 8 | `3 5 8 1 9 2` |
| 3 | 1 | 8, 5, 3 | `1 3 5 8 9 2` |
| 4 | 9 | nothing | `1 3 5 8 9 2` |
| 5 | 2 | 9, 8, 5, 3 | `1 2 3 5 8 9` |

- The array first begins with 1 after **pass 1** of selection sort and **pass 3** of insertion sort — the pass
  where insertion sort first reaches the 1.
- Insertion sort's pass 3 gives `1 3 5 8 9 2`, the same as selection sort's pass 1. (Pass 4 gives it again,
  because 9 doesn't move.)
- Insertion sort's **pass 5** shifts the most — four values — because its key, 2, is smaller than everything
  before it except the 1.

The usual slips: in selection sort, swapping in the first smaller value found rather than the smallest (pass 1
then swaps 8 with 3); in insertion sort, writing the array with the key still in its old place as well as its
new one.

## 2. Name Sorter

```java
// Lesson 38 homework — Name Sorter: insertion sort on an ArrayList of Strings, in alphabetical order,
// using get, set and compareTo.

import java.util.ArrayList;

public class NameSorter {

    public static void sortNames(ArrayList<String> names) {
        for (int i = 1; i < names.size(); i++) {
            String key = names.get(i);
            int j = i - 1;
            while (j >= 0 && names.get(j).compareTo(key) > 0) {
                names.set(j + 1, names.get(j));
                j--;
            }
            names.set(j + 1, key);
        }
    }

    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<String>();
        names.add("Ravi");
        names.add("Asha");
        names.add("Meera");
        names.add("Kabir");
        names.add("Divya");
        names.add("Arjun");
        names.add("Neha");
        names.add("Sam");
        sortNames(names);
        System.out.println(names);

        ArrayList<String> mixed = new ArrayList<String>();
        mixed.add("zoya");
        mixed.add("Zoya");
        mixed.add("aarav");
        mixed.add("Aarav");
        sortNames(mixed);
        System.out.println(mixed);

        ArrayList<String> empty = new ArrayList<String>();
        sortNames(empty);
        System.out.println(empty);
    }
}
```

Output, checked on JDK 21:

```
[Arjun, Asha, Divya, Kabir, Meera, Neha, Ravi, Sam]
[Aarav, Zoya, aarav, zoya]
[]
```

`compareTo` compares character codes, and every capital letter comes before every lower-case one: both
capitalised names come first, then both lower-case ones. The empty list is fine because the `for` loop starts
at `i = 1` and never runs. Watch for `names.get(j) > key` (doesn't compile: `>` isn't defined for Strings) and
for `names.add(j + 1, ...)` in place of `set`, which grows the list on every shift.

## 3. Stretch — sorting what's already sorted

```java
// Lesson 38 homework stretch — Swap Count: how much work each sort does on data that's already sorted,
// and on data sorted the wrong way round.

public class SwapCount {

    /** Returns {comparisons, swaps}. Swaps every pass, even when the smallest is already in place. */
    public static int[] selectionSort(int[] a) {
        int comparisons = 0;
        int swaps = 0;
        for (int i = 0; i < a.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < a.length; j++) {
                comparisons++;
                if (a[j] < a[minIndex]) {
                    minIndex = j;
                }
            }
            int temp = a[i];
            a[i] = a[minIndex];
            a[minIndex] = temp;
            swaps++;
        }
        int[] counts = {comparisons, swaps};
        return counts;
    }

    /** The same, but swaps only when it would change something. */
    public static int[] selectionSortSkip(int[] a) {
        int comparisons = 0;
        int swaps = 0;
        for (int i = 0; i < a.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < a.length; j++) {
                comparisons++;
                if (a[j] < a[minIndex]) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                int temp = a[i];
                a[i] = a[minIndex];
                a[minIndex] = temp;
                swaps++;
            }
        }
        int[] counts = {comparisons, swaps};
        return counts;
    }

    /** Returns {comparisons, shifts}. */
    public static int[] insertionSort(int[] a) {
        int comparisons = 0;
        int shifts = 0;
        for (int i = 1; i < a.length; i++) {
            int key = a[i];
            int j = i - 1;
            while (j >= 0 && a[j] > key) {
                comparisons++;
                a[j + 1] = a[j];
                shifts++;
                j--;
            }
            if (j >= 0) {
                comparisons++;
            }
            a[j + 1] = key;
        }
        int[] counts = {comparisons, shifts};
        return counts;
    }

    public static int[] ascending(int n) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = i + 1;
        }
        return a;
    }

    public static int[] descending(int n) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = n - i;
        }
        return a;
    }

    public static void main(String[] args) {
        int[] s = selectionSort(ascending(10));
        int[] k = selectionSortSkip(ascending(10));
        int[] ins = insertionSort(ascending(10));
        System.out.println("sorted, 10:    selection " + s[0] + " comparisons " + s[1] + " swaps; with the skip "
                + k[1] + " swaps; insertion " + ins[0] + " comparisons " + ins[1] + " shifts");
        s = selectionSort(descending(10));
        k = selectionSortSkip(descending(10));
        ins = insertionSort(descending(10));
        System.out.println("reversed, 10:  selection " + s[0] + " comparisons " + s[1] + " swaps; with the skip "
                + k[1] + " swaps; insertion " + ins[0] + " comparisons " + ins[1] + " shifts");
    }
}
```

Output, checked on JDK 21:

```
sorted, 10:    selection 45 comparisons 9 swaps; with the skip 0 swaps; insertion 9 comparisons 0 shifts
reversed, 10:  selection 45 comparisons 9 swaps; with the skip 5 swaps; insertion 45 comparisons 45 shifts
```

- Selection sort makes 45 comparisons and 9 swaps **whatever** the data. On sorted data every swap exchanges an
  element with itself.
- With `if (minIndex != i)`, sorted data needs no swaps. Reversed data needs **5**, not 9: each swap puts two
  values in their final places at once (1 and 10, then 2 and 9, …), so from pass 6 on the smallest is already
  where it belongs.
- Insertion sort is the opposite: 9 comparisons and no shifts on sorted data, but 45 and 45 on reversed data,
  where every key travels all the way to the front.

A student who predicts 0 comparisons for insertion sort on sorted data has forgotten that each pass still has
to compare once to find out nothing needs to move.

## 4. Classwork — `SortRecords.java` (reference)

```java
// Lesson 38 — Student: one record from lesson 32's roster, a name and a mark.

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
// Lesson 38 — Sort Records: selection sort on Student records by mark, and insertion sort on an int[],
// printed pass by pass, each counting its comparisons and its swaps (or shifts).

public class SortRecords {
    private static int comparisons;
    private static int moves;

    /** Selection sort by mark, lowest first: find the smallest of what's left, swap it into place. */
    public static void selectionSort(Student[] list) {
        comparisons = 0;
        moves = 0;
        for (int i = 0; i < list.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < list.length; j++) {
                comparisons++;
                if (list[j].getMark() < list[minIndex].getMark()) {
                    minIndex = j;
                }
            }
            Student temp = list[i];
            list[i] = list[minIndex];
            list[minIndex] = temp;
            moves++;
        }
    }

    /** Insertion sort, smallest first: shift the bigger ones right, drop the next value into the gap. */
    public static void insertionSort(int[] a) {
        comparisons = 0;
        moves = 0;
        for (int i = 1; i < a.length; i++) {
            int key = a[i];
            int j = i - 1;
            while (j >= 0 && a[j] > key) {
                comparisons++;
                a[j + 1] = a[j];
                moves++;
                j--;
            }
            if (j >= 0) {
                comparisons++;          // the comparison that stopped the loop
            }
            a[j + 1] = key;
            System.out.println("pass " + i + ": " + show(a));
        }
    }

    public static String show(int[] a) {
        String result = "";
        for (int v : a) {
            result += v + " ";
        }
        return result;
    }

    public static void main(String[] args) {
        Student[] roster = {
            new Student("Asha", 87), new Student("Ravi", 62), new Student("Meera", 94), new Student("Kabir", 45),
            new Student("Divya", 78), new Student("Arjun", 94), new Student("Neha", 55), new Student("Sam", 70)
        };
        selectionSort(roster);
        for (Student s : roster) {
            System.out.println(s);
        }
        System.out.println("selection sort: " + comparisons + " comparisons, " + moves + " swaps");
        System.out.println();

        int[] marks = {87, 62, 94, 45, 78, 94, 55, 70};
        System.out.println("start:  " + show(marks));
        insertionSort(marks);
        System.out.println("insertion sort: " + comparisons + " comparisons, " + moves + " shifts");

        int[] sorted = {45, 55, 62, 70, 78, 87, 94, 94};
        insertionSort(sorted);
        System.out.println("already sorted: " + comparisons + " comparisons, " + moves + " shifts");
    }
}
```

Output, checked on JDK 21:

```
Kabir (45)
Neha (55)
Ravi (62)
Sam (70)
Divya (78)
Asha (87)
Meera (94)
Arjun (94)
selection sort: 28 comparisons, 7 swaps

start:  87 62 94 45 78 94 55 70 
pass 1: 62 87 94 45 78 94 55 70 
pass 2: 62 87 94 45 78 94 55 70 
pass 3: 45 62 87 94 78 94 55 70 
pass 4: 45 62 78 87 94 94 55 70 
pass 5: 45 62 78 87 94 94 55 70 
pass 6: 45 55 62 78 87 94 94 70 
pass 7: 45 55 62 70 78 87 94 94 
insertion sort: 20 comparisons, 15 shifts
pass 1: 45 55 62 70 78 87 94 94 
...
pass 7: 45 55 62 70 78 87 94 94 
already sorted: 7 comparisons, 0 shifts
```

(The seven identical lines for the sorted run are shortened here.) Selection sort's 28 comparisons are
7 + 6 + … + 1 for 8 records. On the reflection question: Meera comes before Arjun here, but only because of
where the swaps happened to move them. Sorting just Kabir, Arjun, Meera puts Arjun first; sorting Arjun, Ravi,
Meera, Kabir puts Meera first, although Arjun started first — pass 1 swaps him to the back. (Both checked on
JDK 21.) Selection sort makes no promise about the order of equal marks; that's practice project 1's stretch.

The `if (j >= 0) comparisons++;` line counts the comparison that **ended** the `while` loop: when the loop stops
because `a[j] > key` is false, that comparison still happened. When it stops because `j` reached −1, no
element was compared. If a student counts only inside the loop, their numbers are lower; that's fine, as long
as they say what they're counting.

## 5. Practice projects

**Ranked Results (with the stretch):**

```java
// Lesson 38 practice — Ranked Results: the class list in rank order, highest mark first and, for equal
// marks, alphabetical by name; equal marks share a rank. The stretch compares selection and insertion sort
// on a list already in name order: only insertion sort keeps that order among equal marks.

public class RankedResults {

    /** True if a should come before b: a higher mark, or the same mark and a name earlier in the alphabet. */
    public static boolean comesBefore(Student a, Student b) {
        if (a.getMark() != b.getMark()) {
            return a.getMark() > b.getMark();
        }
        return a.getName().compareTo(b.getName()) < 0;
    }

    /** Selection sort into rank order. */
    public static void rank(Student[] list) {
        for (int i = 0; i < list.length - 1; i++) {
            int best = i;
            for (int j = i + 1; j < list.length; j++) {
                if (comesBefore(list[j], list[best])) {
                    best = j;
                }
            }
            Student temp = list[i];
            list[i] = list[best];
            list[best] = temp;
        }
    }

    /** Prints "1. Arjun 94": a student shares the rank of the one above if their marks are equal. */
    public static void printRanks(Student[] list) {
        int rank = 1;
        for (int i = 0; i < list.length; i++) {
            if (i > 0 && list[i].getMark() != list[i - 1].getMark()) {
                rank = i + 1;
            }
            System.out.println(rank + ". " + list[i].getName() + " " + list[i].getMark());
        }
    }

    /** Stretch: selection sort by mark only, highest first. */
    public static void selectionByMark(Student[] list) {
        for (int i = 0; i < list.length - 1; i++) {
            int best = i;
            for (int j = i + 1; j < list.length; j++) {
                if (list[j].getMark() > list[best].getMark()) {
                    best = j;
                }
            }
            Student temp = list[i];
            list[i] = list[best];
            list[best] = temp;
        }
    }

    /** Stretch: insertion sort by mark only, highest first. */
    public static void insertionByMark(Student[] list) {
        for (int i = 1; i < list.length; i++) {
            Student key = list[i];
            int j = i - 1;
            while (j >= 0 && list[j].getMark() < key.getMark()) {
                list[j + 1] = list[j];
                j--;
            }
            list[j + 1] = key;
        }
    }

    public static String names(Student[] list) {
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
        rank(roster);
        printRanks(roster);

        Student[] a = {new Student("Ana", 60), new Student("Ben", 60), new Student("Cal", 75)};
        Student[] b = {new Student("Ana", 60), new Student("Ben", 60), new Student("Cal", 75)};
        selectionByMark(a);
        insertionByMark(b);
        System.out.println("selection: " + names(a));
        System.out.println("insertion: " + names(b));
    }
}
```

Output, checked on JDK 21:

```
1. Arjun 94
1. Meera 94
3. Asha 87
4. Divya 78
5. Sam 70
6. Neha 62
6. Ravi 62
8. Kabir 45
selection: Cal (75) Ben (60) Ana (60) 
insertion: Cal (75) Ana (60) Ben (60) 
```

**The stretch:** selection sort's first pass finds Cal, the highest, at index 2, and swaps it with Ana at index
0 — which jumps Ana over Ben: `Cal, Ben, Ana`. Pass 2 sees Ben and Ana as equal and leaves them. Insertion
sort moves Cal left past both and never moves Ana past Ben, because it only shifts values strictly smaller
than the key. So insertion sort is stable and selection sort isn't. (Stability isn't tested on the exam; it's
here because it explains why the `comesBefore` rule needs the name tie-break.)

**Binary Insertion Sort (with the stretch):**

```java
// Lesson 38 practice — Binary Insertion Sort: insertion sort that finds each value's place with a binary
// search over the part already sorted, instead of comparing one by one. It still has to shift.
// The stretch counts comparisons for both versions.

public class BinaryInsertionSort {
    private static int comparisons;

    public static void sort(int[] a) {
        comparisons = 0;
        for (int i = 1; i < a.length; i++) {
            int key = a[i];
            int pos = findSlot(a, key, 0, i - 1);
            int j = i - 1;
            while (j >= pos) {
                a[j + 1] = a[j];
                j--;
            }
            a[pos] = key;
        }
    }

    /** Binary search over a[low..high], which is sorted: the index where key belongs, after any equal values. */
    public static int findSlot(int[] a, int key, int low, int high) {
        while (low <= high) {
            int mid = (low + high) / 2;
            comparisons++;
            if (a[mid] <= key) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return low;
    }

    /** Plain insertion sort, counting comparisons the same way, for the stretch. */
    public static void plainSort(int[] a) {
        comparisons = 0;
        for (int i = 1; i < a.length; i++) {
            int key = a[i];
            int j = i - 1;
            while (j >= 0 && a[j] > key) {
                comparisons++;
                a[j + 1] = a[j];
                j--;
            }
            if (j >= 0) {
                comparisons++;
            }
            a[j + 1] = key;
        }
    }

    public static String show(int[] a) {
        String result = "";
        for (int v : a) {
            result += v + " ";
        }
        return result;
    }

    public static void main(String[] args) {
        int[] a = {12, 11, 13, 5, 6};
        sort(a);
        System.out.println(show(a));
        int[] d = {4, 1, 4, 2, 1};
        sort(d);
        System.out.println(show(d));
        int[] e = {};
        sort(e);
        System.out.println("empty: [" + show(e) + "]");

        int[] r1 = new int[100];
        int[] r2 = new int[100];
        for (int i = 0; i < 100; i++) {
            r1[i] = 100 - i;
            r2[i] = 100 - i;
        }
        sort(r1);
        int binary = comparisons;
        plainSort(r2);
        System.out.println("100 reversed: binary " + binary + " comparisons, plain " + comparisons);
    }
}
```

Output, checked on JDK 21:

```
5 6 11 12 13 
1 1 2 4 4 
empty: []
100 reversed: binary 480 comparisons, plain 4950
```

Binary insertion sort cuts the comparisons from 4,950 to 480, but the **shifting** is the same: each key still
has to move past every bigger value, one place at a time — 4,950 shifts for reversed data either way. That's
why it's still a triangle-count sort, and why merge sort (lesson 40) is the real improvement. `findSlot` uses
`a[mid] <= key` to go right on equal values, which puts a new value after its equals and keeps the sort
stable.

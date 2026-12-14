# Practice — Selection and Insertion Sort

Two projects for when Sort Records works and there's time left. Take either one.

## Practice Projects

### 1. Ranked Results

Put the class list in rank order, the way a results board shows it: **highest mark first**, and students with
the same mark in **alphabetical order** of name. Students with equal marks share a rank, and the next rank
skips:

```
1. Arjun 94
1. Meera 94
3. Asha 87
```

Write `RankedResults.java`, using `Student` from class, with:

```java
public static boolean comesBefore(Student a, Student b)   // true if a ranks above b
public static void rank(Student[] list)                   // selection sort, using comesBefore
public static void printRanks(Student[] list)             // "1. Arjun 94", sharing ranks on equal marks
```

`comesBefore` holds the whole ordering rule: compare marks first, and only if they're equal compare names with
`compareTo`. Then `rank` is selection sort with `comesBefore` in place of `<`. In `printRanks`, a student's rank
is their position (counting from 1) — unless their mark equals the one above, in which case they share that
student's rank.

Use the roster from class, but with Neha's mark changed to 62, so that two pairs of students tie.

**The stretch:** a sort is **stable** if items that are equal keep the order they started in. Start from three
students already in name order — Ana 60, Ben 60, Cal 75 — and sort them highest mark first, comparing marks
only, once with selection sort and once with insertion sort. Which one keeps Ana before Ben? Trace the
selection sort by hand to find the exact swap that breaks the order.

**Done when:** `printRanks` gives Arjun and Meera 1, Asha 3, Divya 4, Sam 5, Neha and Ravi 6 (in that order),
and Kabir 8; and for the stretch, selection sort gives `Cal, Ben, Ana` and insertion sort `Cal, Ana, Ben`, with
a sentence on why.

### 2. Binary Insertion Sort

Insertion sort finds each value's place by comparing it with the sorted values one at a time, walking left.
But those values **are sorted** — so lesson 37's binary search can find the place in far fewer comparisons.

Write `BinaryInsertionSort.java` with

```java
public static void sort(int[] a)
public static int findSlot(int[] a, int key, int low, int high)   // binary search over a[low..high]
```

`findSlot` returns the index where `key` belongs among `a[low]` to `a[high]`, **after** any values equal to it,
so equal values stay in the order they came. When the search ends, `low` is that index (lesson 37's worked
example). Then `sort` shifts everything from that index to `i − 1` one place right, and puts the key in.

**The stretch:** count the comparisons. Add a counter to `findSlot`, and to a plain insertion sort (counting the
comparison that stops the `while` loop too). Sort the numbers 100 down to 1 both ways and compare the counts.
Then answer: does binary insertion sort do less **shifting**? Why not?

**Done when:** `{12, 11, 13, 5, 6}` sorts to `5 6 11 12 13`, `{4, 1, 4, 2, 1}` to `1 1 2 4 4`, and an empty
array doesn't crash; and for the stretch, sorting 100 reversed numbers takes 480 comparisons with binary search
and 4,950 without.

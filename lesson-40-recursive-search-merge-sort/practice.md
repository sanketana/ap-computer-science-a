# Practice — Recursive Binary Search and Merge Sort

Two projects for when Merge Sort works and there's time left. Take either one.

## Practice Projects

### 1. How Sorted Is It?

An **inversion** is a pair of positions `i < j` where `a[i] > a[j]`: two values in the wrong order. A sorted
array has 0 inversions; `{3, 1, 4, 2}` has 3 (3 and 1, 3 and 2, 4 and 2); an array sorted backwards has the most
possible. Counting them measures how far from sorted something is — how differently two people ranked the same
ten films, say.

Write `HowSorted.java` with two ways to count them:

```java
public static int countSlow(int[] a)   // check every pair i < j: a nested loop
public static int countFast(int[] a)   // count them during a merge sort of a copy of a
```

`countSlow` is lesson 18's nested loop. `countFast` is your merge sort, changed to return a count. The key fact:
in a merge, whenever the value taken comes from the **right** piece, it's smaller than every value still
waiting in the left piece — and each of those is an inversion. There are `mid - i + 1` of them. So the count for
a piece is the count for its left half, plus the count for its right half, plus what its merge finds.

`countFast` must not change the array it's given: sort a copy.

**The stretch:** count the comparisons each method makes. Run both on the numbers 1000 down to 1, and compare.

**Done when:** both methods give 3 for `{3, 1, 4, 2}`, 17 for `{38, 27, 43, 3, 9, 82, 10, 5}`, 0 for
`{1, 2, 3, 4, 5}` and 10 for `{5, 4, 3, 2, 1}`; the array passed to `countFast` is unchanged afterwards; and for
the stretch, 1000 numbers backwards give 499,500 inversions both ways, from 499,500 comparisons by the slow
method and 4,932 by the fast one.

### 2. Sort the Roster

Sort lesson 32's roster with merge sort. Write `SortRoster.java`, using `Student`, with a merge sort over a
`Student[]` that puts the students in **alphabetical order of name**. The merge compares names with
`compareTo` and takes from the left piece when `left.getName().compareTo(right.getName()) <= 0`; the temporary
array is a `Student[]`.

Use the roster from class, with Neha's mark changed to 62.

**The stretch:** add a `boolean byMark` parameter: when it's `true`, sort by mark, **highest first**, instead. Sort
the roster by name first, then by mark. Because the merge takes from the **left** piece when two marks are equal,
students with the same mark stay in the order they were in — alphabetical. Explain why that wouldn't be true if
the merge took from the right on a tie.

**Done when:** sorting by name gives Arjun, Asha, Divya, Kabir, Meera, Neha, Ravi, Sam; and for the stretch,
sorting that by mark gives Arjun 94, Meera 94, Asha 87, Divya 78, Sam 70, Neha 62, Ravi 62, Kabir 45 — the two
pairs of equal marks still in alphabetical order.

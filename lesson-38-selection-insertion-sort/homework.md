# Homework — Lesson 38

## 1. Trace both sorts

✏️ On paper, with no computer, sort this array both ways:

```
8  3  5  1  9  2
```

For **selection sort**, write one row per pass: the smallest value left and its index, which two indexes are
swapped, and the whole array after the pass. For **insertion sort**, write one row per pass: the `key`, which
values were shifted right, and the whole array after the pass.

Then answer:

- After how many passes of each sort does the array first begin with `1`?
- One pass of insertion sort gives an array that's identical to one of selection sort's. Which passes are they?
- Which pass of insertion sort shifts the most values, and why that one?

When you're done, check every row by running the two sorts with a print after each pass (your `SortRecords.java`
from class has one for insertion sort; add one to selection sort).

## 2. Name Sorter

Write `NameSorter.java` with

```java
public static void sortNames(ArrayList<String> names)
```

which sorts the list into alphabetical order with **insertion sort**. It's the same algorithm as the `int[]`
version from class, with three changes: `get` and `set` instead of `[ ]`, `size()` instead of `length`, and
`compareTo` instead of `>` — `names.get(j).compareTo(key) > 0` means "comes after `key`".

Test it on the eight names from lesson 32's roster, in the roster's order:

```
Ravi, Asha, Meera, Kabir, Divya, Arjun, Neha, Sam
```

which should come out as `[Arjun, Asha, Divya, Kabir, Meera, Neha, Ravi, Sam]`. Then try
`zoya, Zoya, aarav, Aarav` and an empty list. Explain the order the four mixed-case names come out in.

## 3. Stretch — sorting what's already sorted

Write `SwapCount.java`, with versions of both sorts that **return** their counts: selection sort returns its
comparisons and swaps, insertion sort its comparisons and shifts (an `int[]` of two numbers is fine). Count a
comparison every time two elements are compared — in insertion sort, that includes the comparison that stops
the `while` loop.

Run both on `{1, 2, 3, …, 10}`, already sorted, and on `{10, 9, …, 1}`, sorted backwards. Before running,
write down what you expect each count to be.

Then add one `if` to selection sort so it doesn't swap an element with itself. How many swaps does it make on
the sorted array now — and on the reversed one?

# Homework — Lesson 40

## 1. Count the calls

✏️ Before running anything, predict for each array size `n` in this table how many times `mergeSort` is called
(counting the first call, and the calls on single elements) and how many times `merge` is called:

| `n` | 1 | 2 | 3 | 4 | 5 | 8 | 16 | 100 |
|---|---|---|---|---|---|---|---|---|
| `mergeSort` calls | | | | | | | | |
| `merge` calls | | | | | | | | |

Work out the small ones by drawing the call tree; then look for the pattern and use it for 16 and 100.

Then write `CallCount.java`: your `mergeSort` and `merge` from class, without the prints, each adding 1 to its
own `static` counter. In `main`, for each size in the table, make an array of that many numbers in any order,
reset both counters, sort it, and print the two counts. Correct your table, and write the two patterns as
formulas in `n`.

## 2. Trace merge sort on paper

✏️ Trace merge sort on

```
6  2  9  4  1  7
```

Write every `mergeSort` call as a line, indented by its depth (like the worked example on the concepts page),
and number the merges in the order they happen, with the two pieces each one joins and what it makes. Then
answer:

- What does the array hold straight after merge 3?
- Which merge is the first to touch the 7?

Check it against your `MergeSort.java` from class.

## 3. Stretch — calls of recursive binary search

Add the recursive `binarySearch` from the concepts page to `CallCount.java`, with its own call counter. For
sorted arrays of length **7, 15, 31 and 1000**, count the calls it makes when it searches:

- for a value **bigger than every element** (so it isn't there), and
- for the value at index `(length - 1) / 2`.

Predict each count first. Then explain the pattern for 7, 15 and 31 — what do those lengths have in common? —
and why the middle value always takes the same number of calls.

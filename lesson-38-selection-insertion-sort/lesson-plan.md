# Lesson 38 — Selection and Insertion Sort

Unit 4 — Data Collections · Lesson 38 of 43 · 60 minutes

## 1. Lesson Theme

Lesson 37's binary search needs sorted data. Today: the two sorts on the exam, both built from loops the
student already knows, and traced **pass by pass**, which is how the exam asks about them.

- **Selection sort.** On pass 1, find the smallest element and swap it into index 0. On pass 2, find the
  smallest of what's left and swap it into index 1. And so on: after pass `k`, the first `k` places hold the
  `k` smallest values, in order, and they never move again. It's lesson 28's "find the minimum" inside a loop,
  plus a swap.
- **Insertion sort.** Treat the first element as a sorted list of one. On pass 1, take the next element and
  slide it left past every bigger one — shifting each of them one place right — until it reaches its place.
  After pass `k`, the first `k + 1` places are sorted **among themselves**, but a later, smaller value can
  still push them right.

The difference the exam tests is exactly that last sentence. After two passes of selection sort on
`{6, 4, 2, 9, 1}`, the array starts with the two smallest values, 1 and 2. After two passes of insertion sort,
it starts with the first three values sorted: 2, 4, 6 — and the 1 hasn't been touched.

The two sorts also do different amounts of work. Selection sort makes the same number of comparisons whatever
the data — `n(n − 1) / 2` — and at most one swap per pass. Insertion sort's work depends on the data: on an
array that's already sorted it makes one comparison per pass and shifts nothing; on one sorted backwards it
does the most work of all.

The project is **Sort Records**: `SortRecords.java` sorts lesson 32's `Student` records by mark with selection
sort, and the same marks as an `int[]` with insertion sort, printing every pass and counting comparisons and
swaps or shifts.

- **Comes from:** l18 (nested loops), l19 (counting statement executions), l28 (the minimum), l29 (swapping), l32
  (`Student`, lists of objects), l37 (sorted data, counting comparisons).
- **Sets up:** l40 (merge sort, the third sort on the exam, and why it's faster), l42 (the mock's sort-tracing
  questions).
- **Running threads:** **Predict → Observe → Explain** in exam shape: the array after pass 2. **Projects
  grow**: lesson 32's `Student` class, now sorted. **Trace tables**: one row per pass.

## 2. Key Activity

**What does it look like after two passes?** `PredictSelection.java` runs exactly two passes of selection sort
on `{6, 4, 2, 9, 1}` and prints the array. The student chooses from four options (§7) before running. It
prints `1 2 4 9 6`. Then they predict `PredictInsertion.java` — two passes of insertion sort on the same array
— before running it: `2 4 6 9 1`. The two answers side by side are the lesson: selection sort fills the front
with the **smallest values overall**; insertion sort sorts the **front of the array as it stands**.

The protected takeaway: **selection sort: find the smallest of what's left and swap it into the next place —
after pass k, the k smallest are in place for good. Insertion sort: take the next value and shift the bigger
ones right until it fits — after pass k, the first k + 1 are in order among themselves.**

## 3. Tools & Materials

- **Tools:** VS Code and the terminal.
- **Code files:** `code/PredictSelection.java` (the key prediction) and `code/PredictInsertion.java` (the
  second half of it, and the self-check). No starter for `SortRecords.java`; the reference version, with the
  `Student` class, is in `solutions.md`.
- **Concept page:** `concepts.md` — selection sort, insertion sort, what the array looks like after each pass,
  counting the work, and a worked trace of both.
- **Board sketch:**

  ```
   SELECTION  {6, 4, 2, 9, 1}                    INSERTION  {6, 4, 2, 9, 1}
   pass 1: smallest is 1 -> swap with [0]        pass 1: take 4, shift 6 right   -> 4 6 | 2 9 1
           1 | 4 2 9 6                           pass 2: take 2, shift 6 and 4   -> 2 4 6 | 9 1
   pass 2: smallest left is 2 -> swap with [1]   pass 3: take 9, nothing to shift -> 2 4 6 9 | 1
           1 2 | 4 9 6                           pass 4: take 1, shift all four  -> 1 2 4 6 9
   pass 3: 4 is already smallest -> 1 2 4 | 9 6
   pass 4: 6 -> swap with [3]    -> 1 2 4 6 | 9  left of | : sorted among themselves
   left of | : the smallest values, final        (a later value can still push them right)

   for i = 0 .. n-2:                             for i = 1 .. n-1:
     minIndex = i                                  key = a[i];  j = i - 1
     for j = i+1 .. n-1: if a[j] < a[minIndex]     while (j >= 0 && a[j] > key)
                            minIndex = j               a[j + 1] = a[j];  j--
     swap a[i], a[minIndex]                        a[j + 1] = key
  ```

## 4. Learning Outcomes

By the end of the session the student can:

1. Write selection sort and insertion sort on an `int[]`.
2. Sort an array of objects by one of their fields with selection sort, swapping the references.
3. Give the state of an array after any pass of either sort, and tell from a given state which sort made it.
4. Count the comparisons and swaps (or shifts) each sort makes, and say when insertion sort does little work.

## 5. Class Activities

A high-level map of the hour. Protect **the pass-2 prediction** and **both sorts traced by hand**. If time runs
short, sorting the `Student` records gives way: selection sort is written on the `int[]` instead (curriculum
S38 teacher risk).

| Phase | Min | What happens | Purpose |
|---|---|---|---|
| Recap | 5 | Homework back: binary search for 33 — where did `low` end up, and what does that index mean? Then: "Binary search needs sorted data. How would you sort ten cards in your hand?" | From searching to sorting. |
| New concept | 10 | Selection sort on the board's left side: the student finds each pass's smallest and says the swap before it's written. Then insertion sort on the right: one value taken out, the bigger ones shifted, the gap filled. The two code outlines at the bottom. | Two sorts, two ideas. |
| Predict → Observe → Explain | 8 | ✏️ `PredictSelection.java`, as a four-option question (§7). Run it. ✏️ Then `PredictInsertion.java`: the student writes the array after two passes before running. Put the two outputs side by side: "Which one has the smallest values at the front? Which has the front in order?" | The difference the exam tests. |
| Build | 25 | `SortRecords.java` from an empty file. Copy lesson 32's `Student` class into the folder. `selectionSort(Student[])` by `getMark()`, swapping `Student` references; print the roster. Then `insertionSort(int[])` on the same marks, printing the array after every pass. Then the counts: two `static` counters, comparisons and swaps (or shifts), reset at the start of each sort; run insertion sort again on the sorted marks. | The Sort Records project. |
| Reflection | 7 | Explain to me: "Selection sort made 28 comparisons on 8 marks. Would it make fewer if they were already sorted? Would insertion sort?" Then: "Meera and Arjun both have 94. Which comes first after the sort — and could it be the other way round?" | Work depends on the data — for one sort. |
| Homework brief | 5 | Walk `homework.md`: trace both sorts on paper, pass by pass; insertion sort on a list of names; stretch, the counts on data that's already sorted. | They leave knowing exactly what to do. |

## 6. Differentiation Notes

**If the student is flying:**

- Ask for a selection sort that sorts **highest first**. Which single character changes? (The `<` in the
  comparison.)
- Ask: "Selection sort on sorted data still swaps every pass — each element with itself. Add one `if` to stop
  that. Does it change the number of comparisons?" (No: 45 on ten elements either way.)
- Hand them `practice.md` project 1, *Ranked Results* (first choice): the roster in rank order — highest mark
  first, ties alphabetical, equal marks sharing a rank. Project 2 is insertion sort that finds each value's
  place with lesson 37's binary search.

**If the student is struggling:**

- Cut: sorting the `Student` records. Write selection sort on the `int[]` of marks instead, and leave the
  counting to the homework.
- Slow down on: **insertion sort's shifting loop.** Act it out with five numbered cards: lift the key card out,
  slide each bigger card one place right, drop the key into the gap. Then write one line of code per move.
- For selection sort, have them circle the smallest of what's left on paper before each swap.
- **Never cut:** the pass-2 prediction for both sorts, and tracing both by hand.

## 7. Student Templates / Starter Materials

- **Pre-filled:** `PredictSelection.java` and `PredictInsertion.java`, read-only until each prediction is
  written. Show this question before running `PredictSelection.java`:

  > `a` is `{6, 4, 2, 9, 1}`. Selection sort runs for exactly two passes: on each pass, it finds the smallest
  > of the elements not yet in place and swaps it into the next place. What does `a` hold afterwards?
  >
  > A. `{1, 2, 4, 9, 6}`
  > B. `{2, 4, 6, 9, 1}`
  > C. `{1, 4, 2, 9, 6}`
  > D. `{1, 2, 4, 6, 9}`

  Key: **A**, checked on JDK 21. B is insertion sort's answer after two passes — the commonest confusion on the
  exam; C is after one pass; D is the fully sorted array. `PredictInsertion.java` prints `2 4 6 9 1`.
- **Student writes:** ✏️ an answer letter, and the insertion sort array, before running; `SortRecords.java` from
  an empty file, with `Student.java` copied from lesson 32.
- **Convention reminder:** ✏️ marks something written down before running anything.

## 8. Teacher Prep Notes

- **Before class:** run both predict files from `code/` and the reference `SortRecords.java` from
  `solutions.md`. Have the board trace written out.
- **Known gotchas:**
  1. **Swapping inside the inner loop.** Selection sort that swaps every time it finds something smaller is a
     different (and slower) algorithm, and its passes don't match the exam's. Find the index first; swap once,
     after the inner loop.
  2. **The swap without a temporary variable.** `a[i] = a[minIndex]; a[minIndex] = a[i];` copies one value
     over the other. Lesson 29's three-line swap.
  3. **`a[j + 1] = key` inside the `while`.** The key is dropped into the gap once, after the shifting stops.
  4. **`j >= 0` second.** `while (a[j] > key && j >= 0)` throws when `j` reaches −1: the bounds check must
     come first, with `&&` short-circuiting (lesson 35).
  5. **Comparing `Student`s with `<`.** Objects can't be compared with `<`; compare `getMark()`s. Swap the
     `Student` references, not the marks — otherwise names and marks come apart.
- **Likely misconceptions:**
  1. *"After two passes, both sorts have the two smallest at the front."* Only selection sort does.
  2. *"Insertion sort always does fewer comparisons."* On data sorted backwards, it makes as many as
     selection sort — 45 on ten elements — and shifts every time.
  3. *"Sorting changes which object is which."* It moves references; each `Student` keeps its own name and
     mark.
- **Language note:** say **"pass"** for one run of the outer loop, **"swap"** for selection sort's exchange and
  **"shift"** for insertion sort's move one place right, and **"in place"** for "the array is sorted without
  making a new one".
- **From the 2024 course:** two projects feed this lesson; the old bubble sort and quicksort sessions moved to
  the Java DSA course, because neither is on the exam.
  - Custom Class Sort (old L6 S4 classwork, `L6S4C`), **refined** into the Build, Sort Records. Changes: it
    sorted nothing — its `compare` method was a stub that always returned 0; the `Object[]` sorted by a
    property named in a `String` becomes lesson 32's `Student[]` sorted by `getMark()`; the records now go
    through selection sort (selection sort was missing from the old course) and insertion sort moves to an
    `int[]`; each pass is printed and the work is counted.
  - Optimized Sort (old L6 S4 homework, `L6S4H`), **kept** as practice project 2, Binary Insertion Sort.
    Changes: a header comment; its binary search written the way lesson 37 writes it, with
    `(low + high) / 2`, and one test instead of three (equal values still go after the ones already placed);
    a comparison counter for the stretch.

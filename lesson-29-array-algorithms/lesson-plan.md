# Lesson 29 — Array Algorithms

Unit 4 — Data Collections · Lesson 29 of 43 · 60 minutes

## 1. Lesson Theme

Lesson 28 walked an array to read it. Today's algorithms **rearrange** one or **compare elements with each
other**, and they're the ones the exam keeps returning to, as multiple-choice "what does this loop do?"
questions and inside FRQ parts:

- **Duplicates:** compare each element with every element before it — two nested loops.
- **Shifting and rotating:** move every element one place, in place. The **order of copying** decides
  whether it works: copy each value before anything overwrites it.
- **Reversing in place:** swap the outer pair, then the next pair in, and stop at the middle.
- **Adjacent pairs:** compare `a[i]` with `a[i + 1]`, so the loop stops one early.
- **"Are all…?" and "Is any…?":** return as soon as the answer is known — "any" at the first yes, "all" at
  the first no.

The idea underneath most of them: **an assignment overwrites, so the order of assignments matters.** The key
prediction makes it visible. A shift-left loop that runs from the end backwards copies 5 into index 3, then
index 3's new 5 into index 2, and so on: `{1, 2, 3, 4, 5}` becomes `5 5 5 5 5`.

The project is the 2024 course's **Duplicate Eliminator**, rewritten without sorting: report the repeated
values, count the distinct ones, and build a new array with each value once, in the order it first appeared.

- **Comes from:** l16 (count, any/all with a flag), l18 (nested loops), l28 (arrays, indexes, the
  enhanced-for copy).
- **Sets up:** l30 (filling an array from a file), l32 (the same algorithms on an ArrayList, where removing
  shifts for you), l35 (2D array algorithms), l37–l38 (searching, and the swaps inside sorting).
- **Running threads:** **Predict → Observe → Explain** in exam shape: the shift that copies in the wrong
  order. **Returns, doesn't print.** **The error log**: the overwritten value.

## 2. Key Activity

**The shift that smeared.** `PredictShift.java` holds `{1, 2, 3, 4, 5}` and runs
`for (int i = a.length - 2; i >= 0; i--) { a[i] = a[i + 1]; }`, meant to shift every element left. The student
chooses from four options (§7) before running. Most choose `2 3 4 5 5`, the intended result. It prints
`5 5 5 5 5`. Trace it on the board: the first copy puts 5 into index 3, *overwriting the 4 before it was
copied*; the next copy takes that 5 into index 2. Run forwards instead, and each value is copied before
anything overwrites it.

The protected takeaway: **in-place array algorithms depend on the order of assignments: copy a value before
anything overwrites it, swap with a temporary variable, and stop a pairwise loop before the index runs out.**

## 3. Tools & Materials

- **Tools:** VS Code and the terminal; paper for traces.
- **Code files:** `code/PredictShift.java` (the key prediction) and `code/PredictReverse.java` (the
  self-check: a reverse that swaps twice). Write each output *before* running. No starter for
  `DuplicateEliminator.java`. Reference versions in `solutions.md`.
- **Concept page:** `concepts.md` — duplicates, shifting and rotating, reversing, adjacent pairs, all/any
  checks, each with the trap that breaks it.
- **Board sketch:**

  ```
   SHIFT LEFT {1,2,3,4,5}            forwards: a[i] = a[i+1]        backwards (wrong)
   i=0  [2,2,3,4,5]                  copy BEFORE overwrite          i=3 [1,2,3,5,5]
   i=1  [2,3,3,4,5]                                                 i=2 [1,2,5,5,5]
   i=2  [2,3,4,4,5]                                                 ... [5,5,5,5,5]
   i=3  [2,3,4,5,5]

   ROTATE = save a[0]; shift left; put it at the end
   REVERSE = swap a[i] and a[len-1-i] for i < len/2      temp = a[i]; a[i] = a[j]; a[j] = temp;
   PAIRS   = for (i = 0; i < len - 1; i++) compare a[i], a[i+1]
   ANY  -> return true at the first yes; false after the loop
   ALL  -> return false at the first no;  true after the loop
  ```

## 4. Learning Outcomes

By the end of the session the student can:

1. Find duplicates and count distinct values, comparing each element only with the ones before it.
2. Shift and rotate an array in place, and say which way the loop must run.
3. Reverse an array in place by swapping pairs up to the middle.
4. Write "all" and "any" checks that return as soon as the answer is known, and compare adjacent pairs
   without going out of bounds.

## 5. Class Activities

A high-level map of the hour. Too many algorithms for one hour (curriculum S29 teacher risk): protect **the
shift prediction** and the duplicate eliminator; adjacent pairs move to the concept page and
`practice.md` if time runs short.

| Phase | Min | What happens | Purpose |
|---|---|---|---|
| Recap | 5 | Homework back: `secondHighest` on `{5, 9, 9, 3}`, and prediction 1 (`b = a`). Then: "How would you tell whether an array has the same value twice?" | Comparing elements with each other. |
| New concept | 12 | Board sketch, top to bottom. Shift left traced forwards on paper; then rotate (save the first, shift, put it back). Reverse with `temp`, and why it stops at `len / 2`. Then all/any in two lines each, and a pairs loop (`i < len - 1`) that counts how many times a value goes up. | The standard algorithms and their traps. |
| Predict → Observe → Explain | 10 | ✏️ `PredictShift.java`, as a four-option question (§7). Run it; trace the backwards loop on the board until the student says "the 4 was overwritten before it was copied". Then ✏️ `PredictReverse.java`'s one line. Run it; fix the bound to `a.length / 2`. | Order of copying; swap twice and nothing moves. |
| Build | 20 | `DuplicateEliminator.java`: `hasDuplicates` (nested loops, `j = i + 1`); a helper `seenBefore(arr, i)`; `countDistinct` (count the `i`s not seen before); `report` (each repeated value once, with its count); `removeDuplicates` (size the result with `countDistinct`, then fill). Test on `{1, 2, 3, 2, 4, 5, 3, 1, 2}`, on `{7, 8, 9}` and on `{}`. | The 2024 Duplicate Eliminator, without sorting. |
| Reflection | 8 | Explain to me: "Why does `removeDuplicates` need `countDistinct` first?" (An array can't grow.) Then: "Does `removeDuplicates` change the caller's array? Should it?" | Fixed size; who owns the data. |
| Homework brief | 5 | Walk `homework.md`: rotate left by k, the balance point, and the reverse-in-place stretch. | They leave knowing exactly what to do. |

## 6. Differentiation Notes

**If the student is flying:**

- Ask: "How many comparisons does `hasDuplicates` make for an array of `n` elements with no duplicates?"
  (`n(n − 1)/2`, lesson 19's triangle.)
- Give them the **Triplet Finder** (from the 2024 course): `hasTriplet(int[] arr, int target)` — are there
  three *different* elements that add up to the target? — then `hasPythagoreanTriplet(int[] arr)`, without
  sorting or changing the array. `{1, 4, 45, 6, 10, 8}` with target 22 is true (4 + 10 + 8); `{3, 2, 4, 6, 5}`
  has 3, 4, 5. Reference in `solutions.md` §6.
- Hand them `practice.md` project 1, *Letter Counts* (first choice): frequency arrays for anagrams. Project 2,
  *Water Reservation*, needs a running maximum in both directions; project 3 builds and shuffles a deck.

**If the student is struggling:**

- Cut: `report` and `removeDuplicates` (they become extra homework); the reflection's second question. Keep
  `hasDuplicates` and `countDistinct`.
- Slow down on: **one assignment at a time.** Write the array as boxes, and after each assignment cross out
  the old value and write the new one. The shift prediction is only confusing in one's head.
- Put a `println` of the whole array inside the shift loop and run it: the smear appears one step at a time.
- **Never cut:** the shift prediction and `hasDuplicates`.

## 7. Student Templates / Starter Materials

- **Pre-filled:** `PredictShift.java` and `PredictReverse.java`, read-only until each prediction is written.
  Show this question before running `PredictShift.java`:

  > What does `PredictShift.java` print?
  >
  > A. `2 3 4 5 5`
  > B. `2 3 4 5 1`
  > C. `5 5 5 5 5`
  > D. `1 1 1 1 1`

  Key: **C**, checked on JDK 21. A is what a forwards loop gives — the intended shift; B is a rotation; D is
  what a forwards loop gives when it copies *rightwards* (`a[i] = a[i - 1]` from `i = 1`) — the mirror-image
  mistake. `PredictReverse.java` prints `1 2 3 4`.
- **Student writes:** ✏️ an answer letter, and `PredictReverse`'s line, before running;
  `DuplicateEliminator.java` from an empty file.
- **Convention reminder:** ✏️ marks something written down before running anything.

## 8. Teacher Prep Notes

- **Before class:** run both predict files. The reference `DuplicateEliminator`'s `main` prints `true 5`;
  `1 appears 2 times`, `2 appears 3 times`, `3 appears 2 times`; `1 2 3 4 5`; then the original array
  unchanged; then `false 3 0`, `no duplicates` and `0`.
- **Known gotchas:**
  1. **`j = 0` in `hasDuplicates`.** Every element is compared with itself and "duplicates" are always found.
     Start the inner loop at `i + 1`.
  2. **Reporting a value once per copy.** `2 appears 3 times` printed three times: report only at an
     element's first appearance (`!seenBefore(arr, i)`).
  3. **Sizing the result array.** `new int[arr.length]` leaves zeros at the end that look like data. Count the
     distinct values first.
  4. **A swap without `temp`.** `a[i] = a[j]; a[j] = a[i];` copies one value into both places.
  5. **`i < a.length` in a pairs loop.** `a[i + 1]` on the last pass is out of bounds: stop at
     `a.length - 1`.
  6. **"All" that returns `true` inside the loop.** It answers "any" (self-check question 3).
- **Likely misconceptions:**
  1. *"Loops always run forwards."* Shifting right has to run backwards; shifting left, forwards.
  2. *"Reversing means swapping every element."* Swapping every element swaps every pair twice.
  3. *"Removing a duplicate shrinks the array."* Arrays never change size; a new, smaller array is built.
     (Lesson 31's `ArrayList` does shrink — and that brings its own bug, in lesson 32.)
- **Language note:** say **"in place"** for changing the array itself and **"a new array"** for building
  another; **"overwrite"** for an assignment that destroys a value not yet copied.
- **From the 2024 course:** eight projects feed this lesson.
  - Remove Duplicates (old L4 S4 homework, `L4S4H`), **refined** into the Duplicate Eliminator. Changes: it
    didn't compile (`Arrays` not imported); `Arrays.sort` is outside the AP subset, so duplicates are found
    with nested loops, which also keeps the original order and leaves the caller's array unchanged; an empty
    array no longer crashes at `arr[n - 1]`; a report and a distinct count are added.
  - Equilibrium Point (old L5 S3 extra, `L5S3E`), **refined** into homework task 2, the balance point.
    Changes: it returned a 1-based position; it now returns the index; the unused length parameter is gone.
  - Find a Triplet (old L4 S4 extra, `L4S4E1`) and Pythagorean Triplet (old L5 S3, `L5S3C`), **refined**
    together into the Triplet Finder in §6. Changes: the first printed instead of returning and had an unused
    `arr_size`; the second didn't compile (`Arrays` not imported), sorted with `Arrays.sort`, and squared the
    caller's array in place — it now uses nested loops and leaves the array alone.
  - Anagram Check (old L4 S5, `L4S5CN1`) and Can It Be a Palindrome (old L4 S8, `L4S8CN`), **refined**
    together into practice project 1, Letter Counts. Changes: `charAt`, `toCharArray` and `toLowerCase` are
    outside the AP subset, so a letter's slot comes from `"abc…z".indexOf`, in either case; spaces and
    punctuation are ignored instead of crashing; the palindrome check returns a `boolean`, not `"YES"`.
  - Trapping Rain Water (old L4 S5, `L4S5NC`), **refined** into practice project 2 under the old session's
    name, Water Reservation. Changes: an empty array crashed at `heights[0]` and now returns 0; the two-index
    version without extra arrays is the stretch.
  - Card Game (old L6 S7, `L6S7C`), **refined** into practice project 3, Card Shuffle. Changes: the `enum`s
    become `String` arrays of suits and ranks; `@Override` and `final` fields are dropped; the shuffle (an
    array swap) is kept as it was; counting pairs is the stretch.

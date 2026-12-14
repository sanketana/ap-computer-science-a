# Lesson 40 — Recursive Binary Search and Merge Sort

Unit 4 — Data Collections · Lesson 40 of 43 · 60 minutes

## 1. Lesson Theme

The last lesson of new content. Lesson 39 traced recursion on small methods; today it carries the two
algorithms the exam names as recursive.

- **Recursive binary search** is lesson 37's binary search with the loop taken out. Instead of changing `low`
  or `high` and going round again, it **calls itself** on the half that's left. The base case is an empty
  range, `low > high`, which returns −1; finding the target at `mid` is the other way to stop. Each call makes
  at most one more call, so the calls form a line, not a tree, and there are as many of them as the loop had
  passes — plus one for the empty range at the end.
- **Merge sort** is new. To sort a piece of the array: if it has one element, it's sorted already (the base
  case). Otherwise split it in half, **sort each half the same way**, then **merge** the two sorted halves into
  one sorted run. Merging is the only real work: two fingers, one at the front of each half, repeatedly taking
  the smaller of the two values into a temporary array, then copying the rest of whichever half is left.

The exam asks students to trace both, and its favourite merge sort question is **the order of the calls**. Each
call sorts its whole left half — every split and merge inside it — **before** it starts on its right half.
So on eight elements, the third merge joins `[27 38]` and `[3 43]`, the two sorted quarters of the left half; the
right half hasn't been touched yet. Students who picture merge sort working level by level, all the pairs at
once, get this wrong.

Why bother? Selection and insertion sort make about `n²/2` comparisons on large data (lesson 38). Merge sort
makes about `n × log₂ n`: on a thousand elements, under ten thousand instead of half a million.

The project is **Merge Sort**: `MergeSort.java`, printing every split and every merge, indented by how deep the
call is, so the order of the calls can be read straight off the screen.

- **Comes from:** l29 (copying between arrays), l37 (iterative binary search), l38 (the iterative sorts and
  their counts), l39 (recursion, frames, tracing calls).
- **Sets up:** l41 (the summative), l42 (the mock's recursion and sorting questions).
- **Running threads:** **Predict → Observe → Explain** in exam shape: the order of merge calls on 8 elements.
  **Projects grow**: lesson 39's indented trace, now on merge sort.

## 2. Key Activity

**Which merge comes third?** `PredictMergeOrder.java` runs merge sort on `{38, 27, 43, 3, 9, 82, 10, 5}` and
prints each merge as it happens, numbered. The student chooses which two pieces merge 3 joins, from four options
(§7), before running. It's `[27 38]` and `[3 43]`. The common wrong answer is `[9]` and `[82]`: "first all the
pairs, then the fours". The board's call tree shows why not: `mergeSort` on the left half is one call, and it
doesn't return until the left half is completely sorted — three merges, the third of which joins its two
quarters. Only then does the right half start.

The protected takeaway: **merge sort splits until each piece has one element, and merges sorted pieces on the
way back up. Each call finishes its whole left half — every split and merge — before it starts its right half.
Recursive binary search is the loop's binary search, with each pass a new call on half the range.**

## 3. Tools & Materials

- **Tools:** VS Code and the terminal; a set of eight numbered cards for the merge.
- **Code files:** `code/PredictMergeOrder.java` (the key prediction) and `code/PredictBinaryCalls.java` (the
  self-check: the number of calls). No starter for `MergeSort.java`; the reference version, and a recursive
  binary search, are in `solutions.md`.
- **Concept page:** `concepts.md` — recursive binary search, the merge, merge sort, the order of the calls,
  counting the work, and a worked trace.
- **Board sketch:**

  ```
   binarySearch(data, target, low, high)
     if (low > high)            return -1                           base case: nothing left
     mid = (low + high) / 2
     if (data[mid] == target)   return mid                          found
     if (data[mid] < target)    return binarySearch(data, target, mid + 1, high)
     else                       return binarySearch(data, target, low, mid - 1)

   mergeSort [38 27 43 3 9 82 10 5]
   ├─ mergeSort [38 27 43 3]
   │   ├─ mergeSort [38 27]  -> [38] [27]  ................. merge 1 -> [27 38]
   │   ├─ mergeSort [43 3]   -> [43] [3]   ................. merge 2 -> [3 43]
   │   └─ ...................................................... merge 3 -> [3 27 38 43]
   ├─ mergeSort [9 82 10 5]
   │   ├─ mergeSort [9 82]   ................................... merge 4 -> [9 82]
   │   ├─ mergeSort [10 5]   ................................... merge 5 -> [5 10]
   │   └─ ...................................................... merge 6 -> [5 9 10 82]
   └─ .......................................................... merge 7 -> [3 5 9 10 27 38 43 82]

   merge [27 38] + [3 43]:   3? 27? -> 3    27? 43? -> 27    38? 43? -> 38    left empty -> 43
  ```

## 4. Learning Outcomes

By the end of the session the student can:

1. Trace recursive binary search call by call, giving `low`, `high` and `mid` for each call and what it returns.
2. Merge two sorted pieces into one by hand, and write the merge.
3. Trace merge sort on up to eight elements, giving the order of the splits and merges and the pieces each
   merge joins.
4. Count the calls each algorithm makes for a given input, and say why merge sort beats selection and insertion
   sort on large arrays.

## 5. Class Activities

A high-level map of the hour. Protect **the call-order prediction** and **the merge**. If time runs short,
recursive binary search is cut back to its page in `concepts.md` (curriculum S40 teacher risk), and the
indentation in the merge sort trace goes.

| Phase | Min | What happens | Purpose |
|---|---|---|---|
| Recap | 5 | Homework back: the seven Hanoi moves, and what `lcm(50000, 60000)` printed before the fix. Then: "Lesson 37's binary search was a loop. Each pass worked on half the range. Could each pass be a call instead?" | From loop to recursion. |
| New concept | 10 | Recursive binary search on the board's top half: the base case, the two recursive calls. The student traces lesson 37's 8-element array for 31 as calls — `(0, 7)`, `(4, 7)`, found — and for 20, down to `(4, 3)`. Then the merge, with cards: two sorted piles, take the smaller top card each time. | One algorithm rewritten; the merge by hand. |
| Predict → Observe → Explain | 8 | ✏️ `PredictMergeOrder.java`, as a four-option question (§7). Run it. Draw the call tree on the board and number the merges as they print. Ask: "When does the right half's first split happen?" (After merge 3.) | The order of the calls. |
| Build | 25 | `MergeSort.java` from an empty file. First `merge(a, from, mid, to)`: two indexes and a temporary array, then the two "copy what's left" loops, then copy back. Test it alone on `{27, 38, 3, 43}` with `mid = 1`. Then `mergeSort(a, from, to)`: base case `from < to`, split at `mid`, two calls, merge. Then the prints: `split` before the calls, `merged` after the merge, with an indent passed down as in Tile Counter. Run it on the prediction's array and on `{12, 11, 13, 5, 6}`. | The Merge Sort project. |
| Reflection | 7 | Explain to me: "Which line does the sorting — the split, or the merge?" Then: "On 1,000 numbers sorted backwards, insertion sort made about half a million comparisons. Merge sort makes under five thousand. Where does the difference come from?" | Where the work is. |
| Homework brief | 5 | Walk `homework.md`: count the calls of merge sort for different sizes, predicting first; trace merge sort on paper; stretch, the calls of recursive binary search. | They leave knowing exactly what to do. |

## 6. Differentiation Notes

**If the student is flying:**

- Ask for the order of the merges on 6 elements before running it. (The split is uneven: three and three, then
  two and one.)
- Ask: "Merge takes from the left piece when the two values are equal: `a[i] <= a[j]`. What would change with
  `<`?" (The result is the same for numbers; for records with equal keys, their order would change — the sort
  would no longer be stable.)
- Hand them `practice.md` project 1, *How Sorted Is It?* (first choice): counting the pairs that are out of
  order, first by checking every pair, then during a merge sort — and comparing how much work each does.
  Project 2 sorts lesson 32's roster with merge sort.

**If the student is struggling:**

- Cut: recursive binary search (leave it on the concepts page) and the indentation. A plain `merged [...]` print
  after each merge is enough to see the order.
- Slow down on: **the merge.** Do it with cards three times before writing a line. Then write the main loop
  only, and run it; then add the two "what's left" loops and see the missing values appear.
- For the call order, use lesson 39's frames: one frame per `mergeSort` call, holding its `from` and `to`. The
  top frame finishes before the one under it moves on.
- **Never cut:** the call-order prediction, and the merge.

## 7. Student Templates / Starter Materials

- **Pre-filled:** `PredictMergeOrder.java` and `PredictBinaryCalls.java`, read-only until each prediction is
  written. Show this question before running `PredictMergeOrder.java`:

  > Merge sort, as on the board, sorts `{38, 27, 43, 3, 9, 82, 10, 5}`. Each merge joins two sorted pieces into
  > one. The first merge joins `[38]` and `[27]`. Which two pieces does the **third** merge join?
  >
  > A. `[27 38]` and `[3 43]`
  > B. `[9]` and `[82]`
  > C. `[43]` and `[3]`
  > D. `[3 27 38 43]` and `[5 9 10 82]`

  Key: **A**, checked on JDK 21. B is the level-by-level picture — all the pairs first; C is the second merge;
  D is the last. `PredictBinaryCalls.java` prints `-1 after 5 calls`: four calls with a `mid`, and a fifth with
  an empty range.
- **Student writes:** ✏️ an answer letter, and the number of calls `PredictBinaryCalls` makes, before running;
  `MergeSort.java` from an empty file.
- **Convention reminder:** ✏️ marks something written down before running anything.

## 8. Teacher Prep Notes

- **Before class:** run both predict files from `code/` and the reference `MergeSort.java` from `solutions.md`.
  Practise the merge with cards. Have the call tree drawn.
- **Known gotchas:**
  1. **The merge without the "what's left" loops.** When one piece runs out, the rest of the other is never
     copied: the result is too short, and the copy back leaves old values behind.
  2. **Copying back to the wrong place.** `a[k] = temp[k]` writes to the front of the array instead of
     `a[from + k]`. The first merge of the right half then overwrites the sorted left half.
  3. **`mid = (from + to) / 2` with both halves including `mid`.** The halves are `from..mid` and
     `mid + 1..to`. Calling `mergeSort(a, mid, to)` on two elements calls itself on the same two elements for
     ever: `StackOverflowError`.
  4. **The recursive binary search's result not returned.** `binarySearch(data, target, mid + 1, high);` without
     `return` — the answer is found deep down and lost on the way back up; the compiler complains about a
     missing return, or the method returns something else.
- **Likely misconceptions:**
  1. *"Merge sort does all the pairs, then all the fours."* It goes deep on the left first.
  2. *"Splitting sorts the array."* Splitting does nothing to the values; all the sorting is in the merge.
  3. *"Recursive binary search is faster than the loop."* Same comparisons, same answer; one extra call for the
     empty range.
- **Language note:** say **"split"** and **"merge"**, **"piece"** (or "run") for a sorted part of the array, and
  keep lesson 39's **"base case"**, **"frame"** and **"on the way back up"**.
- **From the 2024 course:** one project feeds this lesson; merge sort on a linked list (old L6 S6 homework,
  `L6S6H`) moved to the Java DSA course.
  - Merge Sort (old L6 S6 classwork, `L6S6C`), **refined** into the Build. Changes: it's now taught after
    recursion instead of before it; the methods are `static` instead of being called through `new MergeSort()`;
    C-style `int arr[]` becomes `int[] arr`; the two temporary arrays `L` and `R` become one `temp` array the
    merge fills and copies back; every split and merge is printed, indented by depth.

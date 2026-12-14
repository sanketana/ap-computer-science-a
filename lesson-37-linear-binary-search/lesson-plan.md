# Lesson 37 — Linear and Binary Search

Unit 4 — Data Collections · Lesson 37 of 43 · 60 minutes

## 1. Lesson Theme

Two ways to find a value in a collection, and why one is much faster when the data allows it.

- **Linear search** looks at every element from the start until it finds a match, and returns its index — or
  −1 once it has looked at them all. It works on any array or `ArrayList`, sorted or not. In the worst case it
  looks at every element: 1,000 elements, 1,000 looks. String's `indexOf` (lesson 9) is one, already
  used many times; today the student writes one for arrays and lists, and counts its looks.
- **Binary search** works only on **sorted** data. It looks at the middle element, and if that isn't the
  target, it throws away the half where the target can't be — `low = mid + 1` or `high = mid - 1` — and repeats
  on what's left, until it finds the target or `low` passes `high`. Each look halves what's left, so 1,000
  elements need at most 10 looks, and a million need 20.

The exam asks students to **trace** both, not to invent them: what `low`, `high` and `mid` are on each pass,
what the method returns, and how many passes it takes. It also asks why binary search on unsorted data gives
wrong answers — it does, silently, without any error. And it expects lesson 19's idea of counting statement
executions to be applied: linear search's count grows with the size of the data; binary search's grows with
how many times the size can be halved.

The project is **Search Comparer**: `Search.java`, with a linear and a binary search over the same sorted
array, each counting the elements it looks at, printed side by side for a value at the start, in the middle,
at the end, and not there at all.

- **Comes from:** l9 (`indexOf` returning −1, `compareTo`), l14 (trace tables), l19 (counting statement
  executions), l28–l29 (arrays and their algorithms), l32 (`ArrayList` traversal).
- **Sets up:** l38 (sorting — the data binary search needs), l40 (binary search written recursively), l42 (the
  mock's search-tracing questions).
- **Running threads:** **Predict → Observe → Explain** in exam shape: how many passes binary search makes on
  16 elements. **Returns, doesn't print**: both searches return an index. **Trace tables** (lesson 14) for
  `low`, `high` and `mid`.

## 2. Key Activity

**How many looks?** `PredictPasses.java` runs binary search for 32, the last of the 16 even numbers 2 to 32,
and counts the passes. The student chooses from four options (§7) before running. It prints
`found at 15 after 5 passes`. Most students say 4 — "16 is 2 to the 4th" — or 16. The trace on the board shows
why it's 5: the five `mid`s are 7, 11, 13, 14 and 15, and the range shrinks 16, 8, 4, 2, 1. Halving 16 four
times leaves **one** element, and that last one still has to be looked at.

The protected takeaway: **linear search looks at elements one by one and works on anything; binary search
halves the range with every look and works only on sorted data. For n elements, linear can take n looks;
binary takes at most the number of times n can be halved, plus one.**

## 3. Tools & Materials

- **Tools:** VS Code and the terminal.
- **Code files:** `code/PredictPasses.java` (the key prediction) and `code/PredictUnsorted.java` (the
  self-check: binary search on unsorted data). No starter for `Search.java`; the reference version is in
  `solutions.md`.
- **Concept page:** `concepts.md` — linear search on arrays and lists, binary search, the sorted precondition,
  counting looks, and a worked trace.
- **Board sketch:**

  ```
   index   0  1  2  3  4  5  6  7  8  9 10 11 12 13 14 15
   data    2  4  6  8 10 12 14 16 18 20 22 24 26 28 30 32        find 32

   pass   low  high  mid  data[mid]   what's left
    1      0    15    7     16        8..15   (8 left)
    2      8    15   11     24       12..15   (4)
    3     12    15   13     28       14..15   (2)
    4     14    15   14     30       15..15   (1)
    5     15    15   15     32       found

   mid = (low + high) / 2        too small -> low = mid + 1        too big -> high = mid - 1
   stop when low > high  ->  return -1

   n          linear (worst)   binary (worst)
   16             16                5
   1,000       1,000               10
   1,000,000   1,000,000           20
  ```

## 4. Learning Outcomes

By the end of the session the student can:

1. Write a linear search over an `int[]` or an `ArrayList<String>`, returning the index of the first match or
   −1.
2. Write and trace an iterative binary search, giving `low`, `high` and `mid` on every pass.
3. Explain why binary search needs sorted data, and show what it does on data that isn't sorted.
4. Give the most elements each search looks at for an array of a given size.

## 5. Class Activities

A high-level map of the hour. Protect **the pass-count prediction** and **binary search written and traced**;
the `ArrayList` version of linear search and the 1,000-element run are what give way.

| Phase | Min | What happens | Purpose |
|---|---|---|---|
| Recap | 5 | Homework back: the Unit 4 practice set — the one question most often wrong, and its error-log rule. Then: "`"banana".indexOf("z")` — what comes back, and why that number?" | −1 means "not found". |
| New concept | 10 | Linear search, written once from memory in a plain text editor: the loop, the `return i` inside it, the `return -1` after it. Then binary search on the board, the top half of the sketch: `low`, `high`, `mid`, and which half is thrown away. The student says each pass's `mid` before it's written. | Two searches, one idea each. |
| Predict → Observe → Explain | 8 | ✏️ `PredictPasses.java`, as a four-option question (§7). Run it. Then fill the trace table on the board, pass by pass. Ask: "16 halved four times is 1. Why five passes, not four?" | The halving, counted. |
| Build | 25 | `Search.java` from an empty file. A `private static int comparisons` and `getComparisons()`. `linearSearch(int[], int)`, then `binarySearch(int[], int)`, each adding 1 for every element it looks at. `compare(data, target)` prints one line of both. `main` runs 3, 47, 98 and 50 on the 16-element array. Then an array of 1,000 even numbers: 1998 and 999. Then `linearSearch(ArrayList<String>, String)`, with `equals`. | The Search Comparer. |
| Reflection | 7 | Explain to me: "Looking for 3, the first element, linear search won. Why? Is binary search still the better choice for a list of a million names?" Then run binary search on `{7, 3, 9, 1, 5}` for 3 in their head: what comes back, and is it an error? | Worst case versus one case; the precondition. |
| Homework brief | 5 | Walk `homework.md`: the Value Checker with first and last match; a binary search traced by hand; stretch, every matching index. | They leave knowing exactly what to do. |

## 6. Differentiation Notes

**If the student is flying:**

- Ask for `countLooksWorstCase(int n)`: the most passes binary search can make on `n` elements, by halving
  `n` in a loop. Check it against the program for 16 (5), 1,000 (10) and 1,000,000 (20).
- Ask: "Binary search on 16 elements found 3, the first element, in 4 looks, and 50, which isn't there, in 4
  looks too. When does it take 5?" (Only for some positions: 98 at the end took 5.)
- Hand them `practice.md` project 1, *Guess the Number* (first choice): the program finds the student's number
  from 1 to 100 by binary search in at most seven guesses. Project 2 is a phone book searched with
  `compareTo`.

**If the student is struggling:**

- Cut: the `ArrayList` version of linear search and the 1,000-element array. Keep the 16-element table.
- Slow down on: **the trace table.** One row per pass, `low`, `high`, `mid`, `data[mid]`, written before the
  next line of code runs. Point at the two halves on the printed array with two fingers.
- Use a phone book or a dictionary: open in the middle, decide which half, never look at the other half again.
- **Never cut:** the `PredictPasses` prediction, and binary search written and traced.

## 7. Student Templates / Starter Materials

- **Pre-filled:** `PredictPasses.java` and `PredictUnsorted.java`, read-only until each prediction is written.
  Show this question before running `PredictPasses.java`:

  > `data` holds the 16 even numbers 2, 4, 6, …, 32, in order. Binary search looks for 32, the last element,
  > with `mid = (low + high) / 2`. How many times does its loop run before it finds 32?
  >
  > A. 4
  > B. 5
  > C. 16
  > D. 8

  Key: **B**, checked on JDK 21. A is "16 is 2 to the 4th", forgetting the last single element still has to be
  looked at; C is linear search's count; D is "half of 16". `PredictUnsorted.java` prints `-1`: 3 is in the
  array, but binary search looks at 9 first and throws away the half 3 is in.
- **Student writes:** ✏️ an answer letter, and what `PredictUnsorted` prints, before running; `Search.java`
  from an empty file.
- **Convention reminder:** ✏️ marks something written down before running anything.

## 8. Teacher Prep Notes

- **Before class:** run both predict files from `code/` and the reference `Search.java` from `solutions.md`;
  have the trace table for 32 written out.
- **Known gotchas:**
  1. **`while (low < high)`.** With `<`, the last single element is never looked at: searching for 32 returns
     −1. It must be `<=`.
  2. **`low = mid` instead of `low = mid + 1`.** When `low` and `high` are next to each other, `mid` stays the
     same and the loop never ends. The `+ 1` and `- 1` are what make the range shrink.
  3. **Returning −1 inside the loop.** Linear search with `else return -1;` gives up after the first element.
     The −1 belongs after the loop, once everything has been looked at.
  4. **`==` between Strings** in the `ArrayList` version. `equals`, as always.
  5. **Counting the comparison twice.** Binary search's `==` and `<` look at the same element; the Search
     Comparer counts one look per pass. Agree on that before comparing numbers.
- **Likely misconceptions:**
  1. *"Binary search is always faster."* It takes fewer looks in the worst case. For the first element of an
     array, linear search wins — and binary search needs the data sorted first, which costs time too
     (lesson 38).
  2. *"Binary search on unsorted data throws an error."* It returns a wrong answer quietly. Nothing checks the
     precondition.
  3. *"16 elements, 4 passes."* Halving to one element takes 4 steps; looking at that element is a fifth.
- **Language note:** say **"look at"** or **"compare"** for one comparison with an element, **"pass"** for one
  run of binary search's loop, and **"precondition"** for "the data is sorted".
- **From the 2024 course:** the old course's search session had no search code; its class project, Tower of
  Hanoi, needs recursion and moves to lesson 39. Track the Bot went to lesson 28's practice projects and
  Oddish vs Evenish to lesson 16's homework. One project feeds this lesson.
  - Value Checker (old L4 S2 extra, `L4S2E1`), **refined** into homework task 1. Changes: the
    `StringBuilder` printer is gone; the array now holds a repeated value; `contains` is built on a linear
    search that returns an index, and `lastIndexOf` and, as the stretch, `allIndexesOf` are added — the
    spine's homework, on the old project.

# Lesson 28 — Arrays

Unit 4 — Data Collections · Lesson 28 of 43 · 60 minutes

## 1. Lesson Theme

Until now, every value has had its own variable. A week of temperatures would need seven: `mon`, `tue`,
`wed`… and a loop can't walk through seven different names. An **array** is one variable holding a
fixed number of values of the same type, each reached by its **index**: `temps[0]` to `temps[6]`.

Four things to learn, and one trap the exam keeps setting:

- **Creating one:** `new double[7]` (seven elements, each starting at the type's default: `0`, `0.0`,
  `false` or `null`) or an initialiser list, `{30, 32, 29}`.
- **Indexes run from 0 to `length - 1`.** `length` is a field, not a method — no brackets.
- **Two ways to walk it:** an indexed `for` loop, which can read and change any element, and an
  **enhanced `for`**, which reads each element in turn but can't change the array.
- **`ArrayIndexOutOfBoundsException`:** what Java does when an index is outside 0 to `length - 1`.

The trap is the third point. In `for (int t : temps) { t = t + 1; }`, `t` is a **copy** of each element, so
the array doesn't change. That's the key prediction.

Arrays are objects, like the ones in Unit 3: `int[] b = a;` makes two names for **one** array, and an array of
objects holds references. The homework's predictions check that.

The project is **Temp Manager**, the 2024 course's first array project, kept with one addition: the hottest
day, found with a second array of day names used in parallel.

- **Comes from:** l15 (`for` loops and their bounds), l16 (sum, average, maximum), l08 and l24 (references:
  arrays are objects too), l27 (a field across many records).
- **Sets up:** l29 (array algorithms), l30 (filling an array from a file), l31 (ArrayList, an array that
  grows), l34 (2D arrays), l37–l38 (searching and sorting arrays).
- **Running threads:** **Predict → Observe → Explain**, in exam shape: the enhanced `for` that assigns to its
  loop variable. **Returns, doesn't print**: `average` and `hottestIndex` return. **The error log**: the
  off-by-one bound.

## 2. Key Activity

**The loop that changed nothing.** `PredictEnhanced.java` holds `{30, 32, 29}`, runs
`for (int t : temps) { t = t + 1; }`, and prints the array; then it runs an indexed loop that does the same
thing and prints it again. The student chooses from four options (§7) before running. Most expect
`31 33 30` on the first line. It prints `30 32 29`, then `31 33 30`. `t` was given a copy of each element in
turn, and changing a copy leaves the original alone — the same rule as lesson 6's parameters. To change an
element, you need its index.

The protected takeaway: **an array holds a fixed number of values reached by index from 0 to `length - 1`; an
enhanced `for` can read every element but never replace one; and an index outside the range stops the program
with an `ArrayIndexOutOfBoundsException`.**

## 3. Tools & Materials

- **Tools:** VS Code and the terminal.
- **Code files:** `code/PredictEnhanced.java` (the key prediction) and `code/PredictBounds.java` (the
  self-check: default values and a loop that runs one step too far). Write each output *before* running. No
  starter for `TempManager.java`: the student writes it. Reference versions in `solutions.md`.
- **Concept page:** `concepts.md` — creating, indexing and walking arrays, default values, the exception,
  and arrays as objects.
- **Board sketch:**

  ```
   double[] temps = new double[7];          int[] t = {30, 32, 29};

   index:    0     1     2     3     4     5     6        temps.length is 7   (no brackets)
           [0.0] [0.0] [0.0] [0.0] [0.0] [0.0] [0.0]      last index is length - 1 = 6

   for (int i = 0; i < temps.length; i++)   -> i is an INDEX: read temps[i], or change it
   for (double v : temps)                   -> v is a COPY of each value: read only

   temps[7]  ->  ArrayIndexOutOfBoundsException: Index 7 out of bounds for length 7
  ```

## 4. Learning Outcomes

By the end of the session the student can:

1. Create an array with `new` or an initialiser list, and say what an unassigned element holds.
2. Read and change an element by its index, and say which index is the last and why.
3. Traverse an array with an indexed `for` and an enhanced `for`, and say why the enhanced `for` can't
   change the array.
4. Explain an `ArrayIndexOutOfBoundsException` from its message and fix the loop that caused it.

## 5. Class Activities

A high-level map of the hour. Protect **the enhanced-for prediction** — the exam tests it every year — and
the hottest day, which is the part of the build that needs an index.

| Phase | Min | What happens | Purpose |
|---|---|---|---|
| Recap | 5 | Lesson 26's practice set: questions 5–7 (references) from the key. Then: "Store seven temperatures and find the hottest day. How many variables?" | Why one name for many values. |
| New concept | 12 | Board sketch. `new double[7]` and default values; `{30, 32, 29}`; `temps[0]`, `temps.length`, the last index. An indexed `for` that fills and prints. Then an enhanced `for` that sums. Then `temps[7]` in a scratch file: read the exception message aloud. | Arrays, indexes and the two loops. |
| Predict → Observe → Explain | 10 | ✏️ `PredictEnhanced.java`, as a four-option question (§7). Run it; the student explains the first line with a drawing: the array, and `t` as a separate box that gets a copy. Then ✏️ `PredictBounds.java`: every line, and what happens at the end. Run it, fix the bound. | The enhanced-for copy; off by one. |
| Build | 20 | `TempManager.java`: `days` and `temps` side by side; a `Scanner` loop fills `temps` (lesson 5); print each day and its temperature; `average(double[] values)` returns the mean; `hottestIndex(double[] values)` returns the index, and `main` prints `days[h]`. Test with a tie for hottest: the earliest day wins. | The 2024 Temp Manager, plus the hottest day. |
| Reflection | 8 | Explain to me: "Why does `hottestIndex` return an index, not the temperature?" (The index finds the day's name too.) Then: "Could `average` use an enhanced `for`? Could a method that sets every temperature to 0?" | When each loop fits. |
| Homework brief | 5 | Walk `homework.md`: Max Min Finder, three predictions about arrays as objects, the second-highest stretch. | They leave knowing exactly what to do. |

## 6. Differentiation Notes

**If the student is flying:**

- Add `coldestIndex` and a count of days above the average (two passes: why can't it be one?).
- Ask: "`int[] b = temps;` then `b[0] = 99;` — what's `temps[0]`?" (99: one array, two names. It's homework
  prediction 1.)
- Hand them `practice.md` project 1, *Track the Bot* (first choice): a robot's moves in an `int[]`, its
  position returned as an `int[]`. Project 2 is a game of Nim on an array of piles; project 3 marks leaves in
  a `boolean[]`.

**If the student is struggling:**

- Cut: the `Scanner` input — write `double[] temps = {21.5, 24.0, 19.0, 24.0, 22.5, 18.0, 20.0};` instead;
  the second question of the reflection.
- Slow down on: **index versus value.** Draw the array as numbered boxes and say both out loud for every
  access: "index 2, value 19.0". `hottestIndex` keeps an *index*; it compares *values*.
- Run `PredictEnhanced` with a `println(t)` inside the first loop: the copy does change, and the array
  doesn't.
- **Never cut:** the enhanced-for prediction and `hottestIndex`.

## 7. Student Templates / Starter Materials

- **Pre-filled:** `PredictEnhanced.java` and `PredictBounds.java`, read-only until each prediction is
  written. Show this question before running `PredictEnhanced.java`:

  > What does `PredictEnhanced.java` print?
  >
  > A. `31 33 30` / `32 34 31`
  > B. `30 32 29` / `31 33 30`
  > C. `31 33 30` / `31 33 30`
  > D. `30 32 29` / `30 32 29`

  Key: **B**, checked on JDK 21. A takes both loops to change the array; C takes the enhanced `for` to change
  it and the second loop to do nothing new; D takes neither to change it. `PredictBounds.java` prints `0 0`,
  `1 7`, `2 7`, `3 16`, then stops with `ArrayIndexOutOfBoundsException: Index 4 out of bounds for length 4`.
- **Student writes:** ✏️ an answer letter, and `PredictBounds`'s lines, before running; `TempManager.java`
  from an empty file.
- **Convention reminder:** ✏️ marks something written down before running anything.

## 8. Teacher Prep Notes

- **Before class:** run both predict files. Run the reference `TempManager` with
  `21.5 24 19 24 22.5 18 20`: it prints each day, `Average: 21.285714285714285` and `Hottest: Tue (24.0)` —
  Tuesday and Thursday tie, and the earliest wins because the comparison is `>`.
- **Known gotchas:**
  1. **`temps.length()`.** `length` on an array is a field: `cannot find symbol … method length()`. Strings
     use `length()`; arrays use `length`. The exam ignores this slip on free-response; the compiler doesn't.
  2. **`i <= temps.length`.** The commonest array bug: the last pass asks for an element that doesn't exist.
  3. **Starting the maximum at 0.** With all temperatures below zero, `hottestIndex` must still work: start
     at index 0, not at the value 0 (lesson 16's rule).
  4. **`>=` in `hottestIndex`.** Ties then go to the latest day: Thursday instead of Tuesday.
  5. **Printing an array.** `System.out.println(temps)` prints something like `[D@1b6d3586` — the array's
     type and an address, not its values. Loop over it.
- **Likely misconceptions:**
  1. *"The enhanced `for` gives me the element."* It gives a copy of the value. (For an array of objects, a
     copy of the reference — so calling a method on it *can* change the object. Lesson 32 needs this.)
  2. *"`new double[7]` is empty."* It holds seven `0.0`s. An array of Strings holds seven `null`s.
  3. *"An array can grow."* Its length is fixed when it's created. Lesson 31's `ArrayList` can grow.
- **Language note:** say **"element"** for a value in the array, **"index"** for its position, and
  **"traverse"** for visiting every element. Read `temps[i]` as "temps at i".
- **From the 2024 course:** five projects feed this lesson.
  - Temperature Analyzer (old L4 S2, `L4S2C1`), **kept** as Temp Manager. Changes: the hottest day is added,
    with a parallel array of day names; the average and the hottest day are methods that return (the old
    program printed from `main`); the `°C` symbol is dropped so it prints the same in every terminal.
  - Max Min Finder (old L4 S2 homework, `L4S2H1`), **refined** into the homework. Changes: it didn't compile
    (a stray `L` before `public`); `StringBuilder` (outside the AP subset) becomes a String built with `+=`;
    the second-highest stretch is new.
  - Track the Bot (old L6 S1, `L6S1C`), **refined** into practice project 1. Changes: `switch` becomes an
    `else-if` chain; the varargs parameter `int... steps` becomes `int[] steps`. It was listed under lesson
    37's searching, but it never searches anything — it traverses an array, so it's here.
  - Game of Nim (old L6 S10 homework, `L6S10H`), **refined** into practice project 2. Changes: the recursive
    turn becomes a `while` loop; a new `Scanner` was made on every turn; players were forced to take from the
    piles in order — now they choose a pile; `?:` and `StringBuilder` are gone. The winner is now whoever
    takes the last stone (the old code announced the player *after* the last move as the winner).
  - Frogs and Leaves (old L4 S7 extra, `L4S7EN`), **refined** into practice project 3. Changes: a jump of 0
    looped forever and is now skipped; the unused parameter `n` is gone; the class is renamed from `Solution`.

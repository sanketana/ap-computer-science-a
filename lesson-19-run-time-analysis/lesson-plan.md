# Lesson 19 — Informal Run-Time Analysis

Unit 2 — Selection and Iteration · Lesson 19 of 43 · 60 minutes

## 1. Lesson Theme

Two programs can give the same answer and take very different amounts of work to get there. This hour the
student measures that work the way the exam does: by **counting how many times a statement runs**. Not
seconds, and not Big-O notation — the exam asks for counts, and this lesson replaces the old course's Big-O
session for that reason.

Three loop shapes cover almost every question. A **single loop** from 0 to `n` runs its body `n` times. Two
nested loops with fixed bounds run the inner body **`n × m`** times. And when the inner loop's bound is the
outer variable — last lesson's triangle — the count is **0 + 1 + 2 + … + (n − 1)**, which is `n(n − 1) / 2`.
The student predicts each count, then proves it by adding a counter variable.

The project is the **Loop Counter**: the three shapes, each with a counter, printed for several values of `n`
next to the count worked out by hand. Then the payoff: comparing two algorithms that do the same job by their
counts.

- **Comes from:** l14 (`while`, exact pass counts), l15 (`for`), l16 (`isPrime`, the perfect-number loop), l17
  (String loops), l18 (nested loops and the triangle).
- **Sets up:** l20 (FRQ 1 and the Unit 2 practice set), l37 (linear against binary search, compared by
  counts), l38 (counting the comparisons in selection and insertion sort).
- **Running threads:** **Predict → Observe → Explain**, with a counter as the observation. **Small values
  first**: every formula is checked by tracing `n` = 1, 2 and 3.

## 2. Key Activity

**Three shapes, three counts.** `PredictLoopShapes.java` sets `n` to 6 and runs three loops, each printing one
star per pass of its innermost body: a single loop, an `n` by `n` nested loop, and a nested loop whose inner
loop runs `j < i`. The student writes the three star counts before running. The first two are usually right
(6 and 36). The third is the one most get wrong — 21, 30 or 36 are common guesses. It prints 15: rows of 0, 1,
2, 3, 4 and 5 stars.

Then they build `LoopCounter.java` and check all three shapes for any `n`.

The protected takeaway: **a single loop runs `n` times, fixed nested loops `n × m`, and an inner loop bounded
by the outer variable `0 + 1 + … + (n − 1)` times — and when in doubt, trace `n` = 1, 2, 3 and look for the
pattern.**

## 3. Tools & Materials

- **Tools:** VS Code and the terminal. Paper.
- **Code files:** `code/PredictLoopShapes.java` (write the three counts *before* running).
  `code/PredictCount.java` belongs to the self-check. No starter: `LoopCounter.java` starts from an empty
  file. Reference versions in `solutions.md`.
- **Concept page:** `concepts.md` — counting executions, the three shapes, the triangular count, comparing two
  algorithms.
- **Board sketch:**

  ```
   single      for i < n                     n
   square      for i < n, for j < n          n * n
   triangle    for i < n, for j < i          0 + 1 + 2 + ... + (n - 1)

     n = 4:   i = 0 | 1 | 2 | 3
              inner 0 + 1 + 2 + 3 = 6

     pair them up:  (0 + 3) + (1 + 2) = 3 + 3    ->  n(n - 1) / 2
     n = 6:  6 * 5 / 2 = 15
  ```

## 4. Learning Outcomes

By the end of the session the student can:

1. Count exactly how many times a statement inside a single loop runs, for any start, bound and step.
2. Count the inner body of nested loops: `n × m` for fixed bounds, and the triangular count when the inner bound
   is the outer variable.
3. Check a count by adding a counter variable, and trace small values of `n` when the formula isn't obvious.
4. Compare two algorithms for the same job by their counts.

## 5. Class Activities

A high-level map of the hour. Protect **the three-shape prediction**. The algebra for the triangular count is
the risk (curriculum S19 teacher risk): if it stalls, cut the formula and trace small values of `n` instead —
the exam's multiple-choice options can be checked that way.

| Phase | Min | What happens | Purpose |
|---|---|---|---|
| Recap | 5 | Homework back: the pyramid's 55 stars and 45 spaces. Then: "lesson 16's perfect numbers took a second to run. Roughly how many times did the inner loop's body run?" | Counting as a question worth asking. |
| Predict → Observe → Explain | 12 | ✏️ The three star counts for `PredictLoopShapes.java`, as a four-option question (§7). Run it and count. The student explains 15 by listing each row's stars. | The three shapes, met by predicting. |
| New concept | 10 | Board sketch. Single loops with odd starts and steps: `i = 1; i <= n`, `i += 2`, `i *= 2`. Then the triangle: trace `n` = 1, 2, 3, 4, and pair up the terms to get `n(n − 1) / 2`. | Exact counts, and where the formula comes from. |
| Build | 23 | `LoopCounter.java`: three methods — `single(n)`, `square(n)`, `triangle(n)` — each running its loop with a counter and **returning** the count. `main` prints all three for `n` = 1, 5, 10 and 100 next to `n`, `n * n` and `n * (n - 1) / 2`. Then compare: checking every *pair* of `n` things can be written as the square (every `i` with every `j`) or the triangle (each pair once). For `n` = 100, how much work does the triangle save? | Counts checked by the program; two ways of doing one job compared. |
| Reflection | 5 | Explain to me: if `n` doubles, what happens to each of the three counts? Which shape would you rather your program was? | Selective judgment from counts. |
| Homework brief | 5 | Walk `homework.md`; do problem 4 together (a loop that halves). | They leave knowing exactly what to do. |

## 6. Differentiation Notes

**If the student is flying:**

- Ask for the count of `for (int j = i; j < n; j++)` inside `for (int i = 0; i < n; i++)` — the triangle the
  other way up, `n(n + 1) / 2` — and why it's not the same as `j < i`.
- Ask how many times `while (n > 1) n /= 2;` runs for `n` = 1000. (Nine, for 1000 down to 1 — a first taste of
  lesson 37's binary search.)
- Hand them `practice.md` project 1, *Prime checker, two ways* (first choice); project 2 compares letters in
  every pair.

**If the student is struggling:**

- Cut: the formula `n(n − 1) / 2`; trace `n` = 1 to 4, list the counts (0, 1, 3, 6) and spot the pattern.
- Slow down on: **one row at a time**, as in lesson 18: fix `i`, count the inner loop, write it down, move on.
- Write `single` first and run it for `n` = 5 before writing the nested ones.
- **Never cut:** the three-shape prediction and the counter in `LoopCounter`.

## 7. Student Templates / Starter Materials

- **Pre-filled:** `PredictLoopShapes.java`, read-only. Show this question before opening the file:

  > With `n` = 6, how many stars does each line have?
  >
  > A. 6, 36, 36
  > B. 6, 36, 21
  > C. 6, 36, 15
  > D. 6, 12, 15

  Key: **C**, checked on JDK 21. A multiplies when the inner bound isn't fixed; B counts the triangle as
  1 + 2 + … + 6 (rows from 1, not 0); D adds the nested loops' bounds instead of multiplying.
- **Student writes:** ✏️ an answer letter before running; `LoopCounter.java` from an empty file.
- **Convention reminder:** ✏️ marks something written down before running anything.

## 8. Teacher Prep Notes

- **Before class:** run `PredictLoopShapes.java` (6, 36 and 15 stars) and `PredictCount.java` (`30`). The
  build's comparison for `n` = 100: square 10,000, triangle 4,950 — just under half.
- **Known gotchas:**
  1. **Counting the checks instead of the passes.** A loop that runs `n` times checks its condition `n + 1`
     times. The exam asks about the body (or one named statement); read which.
  2. **`i <= n` against `i < n`.** From 0, `i <= n` is `n + 1` passes. From 1, it's `n`.
  3. **The counter inside the wrong loop.** `count++` must sit in the body being counted — the inner loop's,
     for nested shapes.
  4. **Integer division in `n * (n - 1) / 2`.** It's always exact, because one of `n` and `n - 1` is even —
     but write the multiplication first; `n / 2 * (n - 1)` is wrong when `n` is odd.
- **Likely misconceptions:**
  1. *"Two loops means n²."* Only when both bounds are fixed. The triangle is about half of that.
  2. *"Faster code is shorter code."* `isPrime` with `d * d <= n` is the same length as with `d < n`, and does
     a tiny fraction of the work.
  3. *"The count depends on the computer."* The number of times a statement runs depends only on the code and
     the input. That's why the exam can ask for it.
- **Language note:** say **"how many times does this run?"**, never "how fast is it?". Say **"statement
  execution count"** once, so the student recognises the exam's phrase.
- **From the 2024 course:** no legacy project maps to this lesson; the old course taught Big-O notation here,
  which the exam no longer asks for. `LoopCounter.java` is new, from the spine. Practice project 1 reuses
  lesson 16's Prime Checker; project 2's pair comparisons are the count behind lesson 18's palindrome pieces.

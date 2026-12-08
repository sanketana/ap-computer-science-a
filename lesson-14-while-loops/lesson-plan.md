# Lesson 14 — while Loops

Unit 2 — Selection and Iteration · Lesson 14 of 43 · 60 minutes

## 1. Lesson Theme

Every line so far ran once, or not at all. This hour a block of code runs **again and again, while a
condition stays true**. The `while` loop is the first piece of code whose behaviour the student can't see by
reading top to bottom; they have to trace it, pass by pass. The trace tables from lesson 2 come back here, and
they don't go away again.

The lesson turns on one question the exam asks in many forms: **exactly how many times does the body run,
and what's the variable's value when it stops?** `while (i < 10) i += 3;` from `i = 0` runs four times and
leaves `i` at `12`, not `9`, and not `10`. Off-by-one answers are the wrong options on every loop question.

The two other ideas are the **sentinel** — a special value the user types to say "stop" — and the
**infinite loop**, which every student writes sooner or later. The project is the **Reverse Order
Generator**: a countdown from any number, then a loop that runs until the user types 0.

- **Comes from:** l02 (trace tables), l05 (`Scanner`), l07 (the random-range formula, for the homework),
  l11 (conditions), l12 (`&&`, for the homework's loop condition).
- **Sets up:** l15 (`for` loops, the same loop in another shape), l16 (loop algorithms: sums, counts,
  digits), l17 (loops over Strings), l18 (nested loops), l19 (counting how many times a loop runs).
- **Running threads:** **Predict → Observe → Explain** with a trace table. **Boundaries**: every loop is
  tested with `0`, `1` and a negative. **Returns, doesn't print** returns in the practice projects.

## 2. Key Activity

**How many times?** `PredictWhile.java` starts `i` and `count` at `0` and loops `while (i < 10)`, adding 3 to
`i` and 1 to `count`. The student fills in a trace table — one row per pass, plus the check that fails —
before running, then writes the two lines the program prints. Many write `passes: 3`, or `i: 9`. The
program prints `passes: 4` and `i: 12`: `i` is `9` after the third pass, `9 < 10` is still true, so a fourth
pass runs.

Then they build `ReverseOrder.java`, and test it with `5`, `1`, `0` and `-3`.

The protected takeaway: **the condition is checked before every pass, including the first; the loop stops
the first time it's false, and the variable keeps the value that made it false.**

## 3. Tools & Materials

- **Tools:** VS Code and the terminal. Paper, ruled into a trace table.
- **Code files:** `code/PredictWhile.java` (trace it *before* running). `code/PredictCountdown.java` belongs
  to the self-check. No starter: `ReverseOrder.java` starts from an empty file. Reference versions in
  `solutions.md`.
- **Concept page:** `concepts.md` — `while`, the three parts of a loop, tracing, sentinels, infinite loops,
  off-by-one errors.
- **Board sketch:**

  ```
   int i = 0;                 <- 1. START   (before the loop)
   while (i < 10) {           <- 2. CHECK   (before every pass)
       i += 3;                <- 3. UPDATE  (inside the body)
   }

   trace:   check      i after pass
            0 < 10 T       3
            3 < 10 T       6
            6 < 10 T       9
            9 < 10 T      12
           12 < 10 F    -> stop. 4 passes, i is 12.

   Stuck in a loop?  Ctrl + C  in the terminal.
  ```

## 4. Learning Outcomes

By the end of the session the student can:

1. Write a `while` loop with a start, a condition and an update, and say which line is which.
2. Trace a `while` loop in a table and say exactly how many times its body runs and the final value of its
   variable.
3. Write a sentinel-controlled loop that reads input until a stop value.
4. Recognise a loop that never ends, say why, and stop a running program with Ctrl + C.

## 5. Class Activities

A high-level map of the hour. Protect **the trace-table prediction**: counting passes exactly is what every
loop question on the exam asks. If the hour runs short, the sentinel part of the build moves to the homework,
whose guessing game is sentinel-controlled anyway (curriculum S14 teacher risk); the prediction is never cut.

| Phase | Min | What happens | Purpose |
|---|---|---|---|
| Recap | 5 | Homework back: one De Morgan rewrite and one counterexample. Then: "print the numbers 1 to 100. How many `println`s?" | The need for a loop. |
| New concept | 10 | Board sketch: start, check, update. Write a loop printing 1 to 5 together and run it. Then, **before** anything goes wrong, show an infinite loop on purpose — delete the update, run it, stop it with Ctrl + C. | `while`, and the escape hatch, before panic. |
| Predict → Observe → Explain | 13 | ✏️ The trace table and both lines of `PredictWhile.java`, as a four-option question (§7). Run it. The student explains why there's a fourth pass. Then change the condition to `i <= 9` and to `i < 9` and predict each count. | Exact pass counts; the off-by-one at the boundary. |
| Build | 22 | `ReverseOrder.java`: read a number and count down to 1 on one line, then `Done.`. Test `5`, `1`, `0`, `-3`, predicting each. Then part 2: read numbers until the user types `0`, the sentinel, and say how many were typed before it. Test with `0` first. | A loop driven by input, and a loop that ends on a sentinel. |
| Reflection | 5 | Explain to me: in part 2, why is the first `nextInt()` *before* the loop and another one at the end of the body? | Teach-back on the sentinel pattern. |
| Homework brief | 5 | Walk `homework.md`; write the secret-number line together from lesson 7's formula. | They leave knowing exactly what to do. |

## 6. Differentiation Notes

**If the student is flying:**

- Ask for the countdown in steps of 2 that stops at exactly 1 or 2, whichever it reaches — and then what
  happens if the update is `n -= 2` and the condition is `n != 0`, starting from 5. Don't run that one until
  they've said why.
- Bring back lesson 2's trace table for the sentinel loop, with input `7 3 9 0`.
- Hand them `practice.md` project 1, *Square root by guessing* (first choice); project 2 is Collatz.

**If the student is struggling:**

- Cut: part 2 of the build (it moves to the homework); the `i <= 9` and `i < 9` variations.
- Slow down on: **the trace table.** Write the check in its own column every time, including the one that
  fails. Most off-by-one errors are a missing last row.
- If they write an infinite loop, celebrate it: Ctrl + C, then find the update together.
- **Never cut:** the trace-table prediction, and a countdown that handles `0`.

## 7. Student Templates / Starter Materials

- **Pre-filled:** `PredictWhile.java`, read-only. Show this question before opening the file:

  > What does the program print?
  >
  > A. `passes: 3` then `i: 9`
  > B. `passes: 4` then `i: 12`
  > C. `passes: 3` then `i: 12`
  > D. `passes: 4` then `i: 10`

  Key: **B**, checked on JDK 21. A stops a pass early; C counts the passes wrong but updates `i` correctly;
  D thinks the loop stops at its boundary value.
- **Student writes:** ✏️ the trace table and an answer letter before running; `ReverseOrder.java` from an
  empty file.
- **Convention reminder:** ✏️ marks something written down before running anything.

## 8. Teacher Prep Notes

- **Before class:** run `PredictWhile.java` (`passes: 4`, `i: 12`) and `PredictCountdown.java` (`5 3 1 `,
  then `n is -1`). Check that Ctrl + C stops a program in the student's terminal — in VS Code's Run button
  output, the stop is the square in the toolbar instead.
- **Pass counts for the variations**, from `i = 0` adding 3: `i < 10` → 4 passes, `i <= 9` → 4, `i < 9` → 3.
- **Known gotchas:**
  1. **No update.** `while (n > 0) { System.out.print(n); }` runs forever. Ctrl + C.
  2. **A semicolon after the condition.** `while (n > 0);` is a loop with an empty body. If `n` is positive
     it hangs with no output at all — the most confusing infinite loop there is.
  3. **The update outside the braces.** Without `{ }`, only the first line is in the body.
  4. **Reading input in the wrong place.** In a sentinel loop, the first read goes before the loop and the
     next read is the last line of the body. Read only inside, at the top, and the `0` gets counted.
  5. **The condition is checked before the first pass.** A loop whose condition starts false runs zero
     times: `ReverseOrder` with `0` prints only `Done.`
- **Likely misconceptions:**
  1. *"The loop stops the moment the condition becomes false."* It's only checked at the top. The rest of the
     body always finishes.
  2. *"The variable ends on the last value that passed."* It ends on the first value that failed: `12`, not
     `9`.
  3. *"`while` is like `if`."* An `if` checks once. A `while` goes back and checks again.
- **Language note:** say **"pass"** (or "iteration") for one run of the body, and **"the check"** for the
  condition being tested. Avoid "the loop runs until 10", which sounds like it includes 10.
- **From the 2024 course:** three projects feed this lesson.
  - Even numbers 100 to 2 (old L2 S4, `L2S4C`), **refined** into the Reverse Order Generator. Changes: the
    `for` loop becomes a `while` (`for` is next lesson); the start is typed by the user, not fixed at 100;
    the evens filter is dropped; the sentinel part is added.
  - Number-guessing game (old L3 S1 extra, `L3S1E1`), **refined** into the homework. Changes: it didn't
    compile (it imported a class that doesn't exist); the secret number now comes from lesson 7's
    random-range formula; `while (true)` with `break` becomes a loop condition, `guess != secret && guess !=
    0`, with `0` as the sentinel for giving up.
  - Square root by Newton's method (old L4 S4 extra, `L4S4NE1`), **refined** into practice project 1.
    Changes: `do-while` becomes `while`; `printf` becomes `println`; `0` no longer loops forever (it's
    handled first) and negative numbers are ruled out by a precondition; the loop stops when two guesses are
    within 0.0000001 of each other, not exactly equal.

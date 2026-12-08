# Lesson 15 — for Loops

Unit 2 — Selection and Iteration · Lesson 15 of 43 · 60 minutes

## 1. Lesson Theme

Last lesson's loops all had the same three parts — a start before the loop, a condition at the top, an update
at the end of the body — spread over several lines. A **`for` loop** puts all three on one line, where
they're easy to see and hard to forget. It's the loop for counting: when you know how many passes you want
before the loop begins.

The lesson turns on treating **`for` and `while` as one loop written two ways**. The exam asks students to
convert between them, and to say which of four loops prints the same as a given one. Every `for` loop can be
rewritten as a `while` by moving its three parts; the student does it with their own code.

The second idea is **scope**: a variable declared in the `for` header doesn't exist after the loop. The
project is the **Multiplication Table** for any number the user types, written as a `for` and again as a
`while` that prints exactly the same.

- **Comes from:** l05 (`Scanner`), l11 (`%` and chains, for FizzBuzz), l14 (`while`, trace tables,
  off-by-one).
- **Sets up:** l16 (loop algorithms: sums, counts, digits), l17 (`for` over a String's indexes), l18 (nested
  `for` loops), l28 (`for` over an array).
- **Running threads:** **Predict → Observe → Explain** on pass counts. **One loop, two ways**: every `for`
  is checked against its `while`. **Boundaries**: tables for `0` and a negative.

## 2. Key Activity

**How many, and the last one?** `PredictFor.java` loops `for (int i = 1; i <= 10; i += 2)` and prints `i`.
The student writes how many lines it prints and the last number, before running. Many say `10` for the last
number, or `6` lines. It prints five lines, ending at `9`: after `9`, the update makes `i` `11`, and
`11 <= 10` is false. The student then writes the same loop as a `while` and runs both.

Then they build `MultiplicationTable.java`, both ways.

The protected takeaway: **a `for` header is start; condition; update — the start runs once, the condition
before every pass, the update after every pass — and any `for` can be rewritten as a `while` by moving those
three parts.**

## 3. Tools & Materials

- **Tools:** VS Code and the terminal. Paper.
- **Code files:** `code/PredictFor.java` (count and last value *before* running). `code/PredictForWhile.java`
  belongs to the self-check. No starter: `MultiplicationTable.java` starts from an empty file. Reference
  versions in `solutions.md`.
- **Concept page:** `concepts.md` — the three parts of a `for` header, the order they run in, `for` against
  `while`, loop-variable scope.
- **Board sketch:**

  ```
          1 start      2 check     4 update
             |            |           |
   for (int i = 1;    i <= 10;     i += 2) {
       System.out.println(i);         <- 3 body
   }                                     then back to 2

   the same loop as a while:
   int i = 1;                <- start
   while (i <= 10) {         <- check
       System.out.println(i);
       i += 2;               <- update, last line of the body
   }

   for's i is gone after the loop.  while's i is still there.
  ```

## 4. Learning Outcomes

By the end of the session the student can:

1. Name the three parts of a `for` header and say when each one runs.
2. Say how many times a `for` loop runs and the last value it uses, including loops that count down or step
   by more than 1.
3. Rewrite a `for` loop as a `while` loop, and a counting `while` loop as a `for` loop.
4. Say why a variable declared in a `for` header can't be used after the loop.

## 5. Class Activities

A high-level map of the hour. Protect **the `for` ↔ `while` conversion**: it's the exam's question, and the
reason this lesson exists. Students who know Python find the rest easy (curriculum S15 teacher risk); cut
nothing, and if the hour has room left, start lesson 16's first algorithm — adding up 1 to `n` — at the end of
Build.

| Phase | Min | What happens | Purpose |
|---|---|---|---|
| Recap | 5 | Homework back: the guessing game's loop condition, and the seven-guess answer. Then rewrite `ReverseOrder`'s countdown on the board and circle its start, condition and update. | The three parts, in a loop they wrote. |
| New concept | 10 | Board sketch: the same three parts in one header. Number the order they run in: 1, then 2-3-4, 2-3-4, … Write a `for` printing 1 to 5, then 5 down to 1. Declare `i` in the header, then try to print `i` after the loop: read `cannot find symbol` together. | The header, its order, and scope. |
| Predict → Observe → Explain | 12 | ✏️ Line count and last value of `PredictFor.java`, as a four-option question (§7). Run it. The student explains why `9`, then writes the same loop as a `while`, runs it, and compares. | Pass counts; the first conversion. |
| Build | 23 | `MultiplicationTable.java`: read a number; print `7 x 1 = 7` to `7 x 10 = 70` with a `for`. Test `7`, `0`, `-3`. Then the same table again as a `while`, below it, and check every line matches. If there's time: a count-down table from 10 to 1, and lesson 16's sum of 1 to `n`. | The anchor loop, both ways. |
| Reflection | 5 | Explain to me: when would you choose `while` over `for`? Use your guessing game and your table as the two examples. | Choosing the loop for the job. |
| Homework brief | 5 | Walk `homework.md`; say the FizzBuzz rules aloud and ask which check must come first. | They leave knowing exactly what to do. |

## 6. Differentiation Notes

**If the student is flying:**

- Ask for the table backwards, 10 down to 1, by changing only the header.
- Ask for a loop that prints `0 5 10 … 100` two different ways: stepping by 5, and stepping by 1 and
  multiplying.
- Hand them `practice.md` project 1, *The countdown clock* (first choice); project 2 is the growing line.
- Start lesson 16: the sum of 1 to `n`, checked against `n * (n + 1) / 2`.

**If the student is struggling:**

- Cut: counting down and stepping by more than 1 in New concept; do them in the self-check instead.
- Slow down on: **the order of the header.** Point at each part as it runs while tracing aloud: "start…
  check, body, update… check, body, update… check — false, stop."
- Trace `PredictFor.java` in a table like lesson 14's before writing the answer.
- **Never cut:** the `PredictFor.java` prediction and the `while` version of the table.

## 7. Student Templates / Starter Materials

- **Pre-filled:** `PredictFor.java`, read-only. Show this question before opening the file:

  > How many lines does it print, and what is the last number?
  >
  > A. 5 lines, last `9`
  > B. 5 lines, last `10`
  > C. 6 lines, last `11`
  > D. 10 lines, last `10`

  Key: **A**, checked on JDK 21. B thinks the loop lands on its boundary; C prints the value that failed the
  check; D ignores `i += 2`.
- **Student writes:** ✏️ an answer letter before running; `MultiplicationTable.java` from an empty file.
- **Convention reminder:** ✏️ marks something written down before running anything.

## 8. Teacher Prep Notes

- **Before class:** run `PredictFor.java` (`1`, `3`, `5`, `7`, `9`) and `PredictForWhile.java` (`10 7 4 1 `
  twice, then `k is -2`).
- **Known gotchas:**
  1. **Commas instead of semicolons.** `for (int i = 1, i <= 10, i++)` doesn't compile. The header's three
     parts are separated by semicolons.
  2. **A semicolon after the header.** `for (int i = 1; i <= 10; i++);` runs an empty body ten times; the
     block below then runs once, and can't see `i`.
  3. **Using `i` after the loop.** `cannot find symbol`. If it's needed afterwards, declare it before the loop
     (or use a `while`).
  4. **Changing the loop variable inside the body.** Legal, and almost always a bug: the update in the header
     still runs too.
  5. **`0` and negatives.** The table for `0` is ten lines of `0`; for `-3` it's `-3 x 1 = -3` and so on.
     Both are correct. Nothing in the spec says the number must be positive.
- **Likely misconceptions:**
  1. *"The update runs before the body."* It runs after. On the first pass, `i` is the start value.
  2. *"`for` and `while` are for different things."* They're the same loop. `for` is the tidy way to write a
     loop with a counter; `while` is the clear way to write one that waits for something.
  3. *"`i <= 10` means the last value is 10."* Only if the steps land on 10. `PredictFor.java` is the
     evidence.
- **Language note:** say **"the header"** for the line in brackets after `for`, and **"loop variable"** for
  `i`. Read `i++` as "add one to `i`".
- **From the 2024 course:** three projects feed this lesson.
  - Multiplication table (old L2 S3, `L2S3C`), **kept** as the build. Changes: the `while` version is added
    below the `for`, to practise conversion; the `Scanner` is closed; tested with `0` and negatives.
  - FizzBuzz (old L2 S3 homework, `L2S3H`), **refined** into the homework. Changes: the old version printed
    `Fizz` for 15, 30, 45 and every other multiple of 15. That bug is now part 2 of the homework, a bug hunt;
    the student's own version has a `FizzBuzz` branch, checked first.
  - FizzBuzz with `while` and `do-while` (old L2 S4 homework, `L2S4H`), **refined** into the homework stretch.
    Changes: it didn't compile (its code was outside any class); `do-while` is dropped (outside the AP subset);
    the same multiple-of-15 bug is fixed.

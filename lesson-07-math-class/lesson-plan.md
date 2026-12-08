# Lesson 7 — The Math Class

Unit 1 — Using Objects and Methods · Lesson 7 of 43 · 60 minutes

## 1. Lesson Theme

Last lesson the student wrote static methods and called them. This hour they call someone else's: the
`Math` class, part of Java's library. `Math.abs`, `Math.pow`, `Math.sqrt` and `Math.random` are the four on
the Java Quick Reference, and calling them is exactly `Calculator.add(2, 3)` — class name, dot, method,
arguments.

The lesson's real target is one formula: `(int) (Math.random() * range) + min`. Some version of it is on
almost every exam, and the marks are lost at its edges — what's the smallest value it can give, what's the
largest, and is the largest included? The student answers those by reasoning about `Math.random()`'s range,
not by running it a hundred times and hoping.

- **Comes from:** l04 (casts truncate; where the cast's brackets go), l06 (calling a static method,
  return types).
- **Sets up:** l08 (calling methods on objects instead of classes), l14 (a number-guessing game built on
  the random range).
- **Running threads:** **Predict → Observe → Explain** on the range's edges. **Read the return type** —
  `Math.pow` and `Math.sqrt` give back a `double` even when the answer looks whole.

## 2. Key Activity

**The edges of a dice roll.** `Math.random()` never gives the same number twice, so the predict file
replaces it with its two extremes: `0.0` and `0.9999999`. The student works out `(int) (x * 6) + 1` for
both — `1` and `6` — and then the trap: `(int) x * 6 + 1`, where the cast grabs `x` alone and the answer is
`1` every time.

Then they build `DiceSimulator.java`: two dice, each roll and the total, run ten times with a tally.

The protected takeaway: **`Math.random()` runs from `0.0` up to but not including `1.0`, so
`(int) (Math.random() * n) + min` gives `n` different whole numbers, from `min` to `min + n - 1`.**

## 3. Tools & Materials

- **Tools:** VS Code and the terminal. Paper for the edge predictions and the tally.
- **Code files:** `code/PredictRange.java` (predict all three lines *before* running).
  `code/PredictMath.java` belongs to the self-check. No starter: `DiceSimulator.java` is written from empty.
  Reference version in `solutions.md`.
- **Concept page:** `concepts.md` — the four `Math` methods, their return types, and the range formula.
- **Board sketch:**

  ```
     Math.random()          0.0  ..........................  0.999...   (never 1.0)
     * 6                    0.0  ..........................  5.999...
     (int)                  0     1     2     3     4     5
     + 1                    1     2     3     4     5     6       <- six values

     (int) (Math.random() * count) + lowest
                             count = highest - lowest + 1
  ```

## 4. Learning Outcomes

By the end of the session the student can:

1. Call `Math.abs`, `Math.pow` and `Math.sqrt`, and say which return a `double`.
2. State the range of `Math.random()`, including which end is never reached.
3. Predict the smallest and largest values of `(int) (Math.random() * n) + min`.
4. Write an expression for a random whole number between two given values, inclusive.

## 5. Class Activities

A high-level map of the hour. Protect **the edge prediction**. If time runs short, cut the
distance-formula derivation (curriculum S7 teacher risk) — the homework uses the formula, it doesn't need
deriving.

| Phase | Min | What happens | Purpose |
|---|---|---|---|
| Recap | 8 | Homework back: the overloads and `max3`. Ask: `max` was a static method in *your* class. What would calling one in *someone else's* class look like? | Bridge to `Math.` calls. |
| New concept | 10 | `Math.abs(-7)`, `Math.pow(2, 3)`, `Math.sqrt(16)` — print each; point at `8.0` and `4.0`. Then `Math.random()` printed three times. Draw the board sketch. | The library, and the range. |
| Predict → Observe → Explain | 12 | ✏️ The three lines of `PredictRange.java`. Run it. The student explains line 3 — the cast took `0.9999999` alone and made it `0`. | The formula's edges and its commonest mis-bracketing. |
| Build | 20 | `DiceSimulator.java` from empty: a `roll()` method returning `(int) (Math.random() * 6) + 1`; `main` rolls two dice and prints each and the total. Run it ten times; tally the totals on paper. Last five minutes: change it to a twelve-sided die — what changes, and only that. | The formula in a method, and a feel for randomness. |
| Reflection | 5 | Explain to me: what would you write for a random number from 10 to 20, and how do you know 20 can come up? | Teach-back on the formula. |
| Homework brief | 5 | Walk `homework.md`; write the `Math.sqrt` line of the distance formula together. | They leave knowing exactly what to do. |

## 6. Differentiation Notes

**If the student is flying:**

- Ask why seven is the most common total of two dice, from the tally — then count the ways on paper.
- Ask for an expression that gives a random *even* number from 2 to 20.
- Hand them `practice.md` project 1, *The PIN maker*.

**If the student is struggling:**

- Cut: the twelve-sided die; `Math.abs` beyond one example.
- Slow down on: **the formula as three steps.** Write `Math.random()`, then `* 6`, then `(int)`, then
  `+ 1` on four lines, with the smallest and largest value of each line beside it, like the board sketch.
- **Never cut:** the edge prediction. If time collapses, the three edge lines and a one-die `roll()` are the
  lesson.

## 7. Student Templates / Starter Materials

- **Pre-filled:** `PredictRange.java`, read-only. Show the three expressions on paper first, with
  `x = 0.0` and `x = 0.9999999`, and ask for the values before the file is opened.
- **Student writes:** ✏️ three values before running; a tally of ten runs; `DiceSimulator.java` from empty.
- **Convention reminder:** ✏️ marks something written down before running anything.

## 8. Teacher Prep Notes

- **Before class:** run `PredictRange.java` (`1`, `6`, `1`) and `PredictMath.java` (`7`, `8.0`, `5.0`,
  `33`). Run `DiceSimulator.java` a few times so you know what the output looks like.
- **Known gotchas:**
  1. **`Math.pow` returns a `double`.** `int x = Math.pow(2, 3);` won't compile: `possible lossy conversion
     from double to int`. Cast it: `(int) Math.pow(2, 3)`.
  2. **`(int) Math.random() * 6 + 1` is always `1`.** The cast binds to `Math.random()` alone, which
     truncates to `0`. It's the exam's favourite wrong option.
  3. **Forgetting the `+ 1` in the count.** For 3 to 8 there are six values, `8 - 3 + 1`. With
     `* (8 - 3)` the largest is `7`.
  4. **`Math.sqrt` of a negative** gives `NaN` ("not a number"), not an error.
- **Likely misconceptions:**
  1. *"`Math.random()` can give 1."* It can't; that's why the `(int)` never produces the count itself.
  2. *"I ran it 20 times and never saw 6, so the formula's wrong."* Randomness isn't proof either way;
     reason about the edges.
  3. *"`Math` is an object."* It's a class; its methods are static. Lesson 8 is about objects.
- **Language note:** say **"from 0 up to but not including 1"** every time. Read `Math.pow(2, 3)` as
  **"2 to the power 3"**.
- **From the 2024 course:**
  - Dice roller (old L2 S6, `L2S6C`) — **refined** into the Dice Simulator. Changes: `java.util.Random`
    replaced by `Math.random()` (the exam's tool); the `while (true)` loop with `break`, the `p`/`e` key
    menu and the per-roll `if` messages removed, because loops and `if` aren't taught yet (the "Press
    Enter" prompt that did nothing goes with them); a second die and the total added; the roll moved into a
    `roll()` method.
  - Distance Calculator (old L2 S6 homework, `L2S6H`) — **kept** as the homework. Changes: the formula
    moved into a `distance` method (lesson 6), header comment, `Scanner` closed. Reference in
    `solutions.md`.

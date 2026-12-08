# Lesson 4 — Casting and Range of Variables

Unit 1 — Using Objects and Methods · Lesson 4 of 43 · 60 minutes

## 1. Lesson Theme

Lesson 3 showed what happens when two `int`s meet at `/`. This hour is about taking control of it. A
**cast** — `(int)` or `(double)` written in front of a value — changes its type on purpose. The student
learns three moves: widening, which Java does for them (`int` into `double`); casting to `int`, which
truncates towards zero; and casting one operand of a division to `double` to keep the decimal part.

Casting questions are short, frequent on the multiple-choice section, and lost on one detail: **where the
brackets are**. `(double)(7 / 2)` is `3.0` and `(double) 7 / 2` is `3.5`. Same characters, different order
of events. After this hour the student reads a cast by asking "what does this cast apply to, and when?"

The last part is range. An `int` holds whole numbers up to `Integer.MAX_VALUE`, 2,147,483,647. One more and
it wraps round to the most negative `int` without any error. It's a short topic, and on the exam it's a
single fact — know it, don't dwell on it.

- **Comes from:** l03 (integer division, `%`, and the misconception that storing in a `double` fixes it).
- **Sets up:** l07 (`(int) (Math.random() * n)`), l16 (averages in loops), l29 (averages over arrays).
- **Running threads:** **Predict → Observe → Explain** (three casts, written before running). **Read the
  types first**, carried over from lesson 3.

## 2. Key Activity

**Three casts.** `PredictCasts.java` prints `(int) (7 / 2.0)`, `(double) (7 / 2)` and `(double) 7 / 2`. The
student writes the three values, decimal points included, before it runs. The second and third look almost
identical and give `3.0` and `3.5`. Explaining why — the cast in the second applies to an answer that has
already lost its `.5` — is the lesson.

Then they build `BillSplitter.java`: split a bill among friends in whole cents and show what's left over.

The protected takeaway: **a cast applies to the one value straight after it, so put it where the decimal
part still exists.**

## 3. Tools & Materials

- **Tools:** VS Code and the terminal. Paper for the three predictions.
- **Code files:** `code/PredictCasts.java` (predict all three *before* running). `code/PredictShares.java`
  belongs to the self-check. No starter: `BillSplitter.java` is written from empty. Reference version in
  `solutions.md`.
- **Concept page:** `concepts.md` — widening, casts, rounding by cast, `Integer.MAX_VALUE` and overflow.
- **Board sketch:**

  ```
     (double) (7 / 2)          (double) 7 / 2
               \___/            \________/
                 3                 7.0
         \___________/          \____________/
              3.0                  7.0 / 2 = 3.5

     cast first  -> decimal kept
     divide first -> decimal already gone

     (int) 3.99  -> 3      (int) -3.99 -> -3      (towards zero)
     (int) (x + 0.5)  rounds x, when x is positive
  ```

## 4. Learning Outcomes

By the end of the session the student can:

1. Predict the value and type of an expression that mixes `int` and `double`, including casts.
2. Place a `(double)` cast so that a division between two `int`s keeps its decimal part.
3. Round a positive `double` to the nearest `int` with `(int) (x + 0.5)`, and say why it fails for negatives.
4. State the range of an `int` and predict what `Integer.MAX_VALUE + 1` gives.

## 5. Class Activities

A high-level map of the hour. Protect **the three casts** and the bill splitter's `(double)`. If time is
short, overflow is cut to one line on the board and left to `concepts.md` (curriculum S4 teacher risk).

| Phase | Min | What happens | Purpose |
|---|---|---|---|
| Recap | 8 | Homework back: the digit splitter. Then ask: last lesson, `double half = 7 / 2;` held `3.0`. How could we ever get `3.5` from two `int`s? | Opens the question casting answers. |
| New concept | 10 | Widening (`double d = 5;` is `5.0`; `int x = 3.7;` won't compile). The cast as an instruction: `(int) 3.99` is `3`, `(int) -3.99` is `-3`. Draw the board sketch. Rounding by `+ 0.5`. | The rules before the test. |
| Predict → Observe → Explain | 12 | ✏️ Three values from `PredictCasts.java`, decimal points included. Run it. The student explains the second line in their own words before you say anything. | The brackets moment. |
| Build | 20 | `BillSplitter.java` from empty: a total and a number of friends; print the exact share with a cast, then each person's share in whole cents and what's left over. Test `100.00` and `3`. | Casting in a program with a real reason to cast. |
| Reflection | 5 | Explain to me why `(double) (total / people)` gives the wrong answer and `(double) total / people` doesn't. Then: what is `Integer.MAX_VALUE + 1`? | Teach-back on the protected takeaway. |
| Homework brief | 5 | Walk `homework.md`; do the first expression together. | They leave knowing exactly what to do. |

## 6. Differentiation Notes

**If the student is flying:**

- Ask why `(int) (4.35 * 100)` is `434`, not `435`. Show them `4.35 * 100` printed on its own.
- Ask for a way to round to two decimal places using only a cast, `* 100`, `+ 0.5` and `/ 100.0`.
- Hand them `practice.md` project 1, *Round to the cent*.

**If the student is struggling:**

- Cut: `Integer.MIN_VALUE`; one sentence on `MAX_VALUE` is enough.
- Slow down on: **what the cast is touching.** Have them draw a box round the value straight after each
  `(double)` or `(int)` before they evaluate anything.
- Do the three casts as three separate lines with a variable in between: `int q = 7 / 2;`
  `double d = (double) q;` — then they see the `.5` is gone before the cast ever runs.
- **Never cut:** the three casts. If time collapses, the three casts and a two-line bill splitter are the
  lesson.

## 7. Student Templates / Starter Materials

- **Pre-filled:** `PredictCasts.java`, read-only. Predict before opening it in the editor: show the three
  expressions on screen or paper.
- **Student writes:** ✏️ three values before running; `BillSplitter.java` from empty.
- **Convention reminder:** ✏️ marks something written down before running anything.

## 8. Teacher Prep Notes

- **Before class:** run `PredictCasts.java`: `3`, `3.0`, `3.5`. Then `PredictShares.java`: `33`,
  `33.333333333333336`, `3`, `-2147483648`.
- **Known gotchas:**
  1. **`33.333333333333336`.** The last digit surprises everyone. A `double` stores binary fractions, so
     most decimals are a tiny bit off; `0.1 + 0.2` prints `0.30000000000000004`. Name it, don't explain
     binary.
  2. **Money in `double`s.** `(int) (4.35 * 100)` is `434`, because `4.35 * 100` is
     `434.99999999999994`. The bill splitter works in whole cents for exactly this reason; the `+ 0.5`
     guards the conversion.
  3. **`(int) (x + 0.5)` on negatives.** `(int) (-2.7 + 0.5)` is `-2`, not `-3`. The exam knows this. A
     negative number needs `- 0.5`, and choosing between them needs an `if` (lesson 11).
  4. **Overflow is silent.** No error, no warning: `Integer.MAX_VALUE + 1` is `-2147483648`.
- **Likely misconceptions:**
  1. *"`(double)` in front of anything gives a decimal answer."* Only if the cast happens before the
     division.
  2. *"`(int)` rounds."* It truncates towards zero. `(int) 9.99` is `9`.
  3. *"Overflow causes an error."* It doesn't; it wraps.
- **Language note:** say **"cast to double"** and **"truncate"**, never "round", for `(int)`.
- **From the 2024 course:** no legacy project maps to this lesson. `BillSplitter.java` is written new from
  the spine.

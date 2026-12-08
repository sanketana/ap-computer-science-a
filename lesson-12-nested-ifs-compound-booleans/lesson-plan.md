# Lesson 12 — Nested ifs and Compound Booleans

Unit 2 — Selection and Iteration · Lesson 12 of 43 · 60 minutes

## 1. Lesson Theme

Last lesson's conditions asked one question each. Real rules ask several at once: "you fail if **any**
subject is under 40", "the main line is for voters who are 18 **and** under 60". This hour the student joins
conditions with **`&&`** (and), **`||`** (or) and **`!`** (not), and puts an `if` inside another `if`.

The lesson turns on **short-circuit evaluation**: Java works out the left side of `&&` or `||` first, and if
that already decides the answer, it never looks at the right side. That's a favourite multiple-choice trap,
because it decides whether a line of code crashes. `x != 0 && 10 / x > 2` is safe when `x` is `0`; the same
two conditions the other way round divide by zero.

The project is the **Report Card**: three marks in, one result out, with a rule that a single failed subject
is a fail whatever the average. The homework grows the **Voting Bot** with a nested `if`.

- **Comes from:** l04 (`/ 3.0` for an average), l06 (methods that return), l11 (relational operators, chains,
  `VotingBot.java`).
- **Sets up:** l13 (deciding whether two compound conditions mean the same thing), l14 (loop conditions with
  `&&`, such as the guessing game's), l16 (algorithms with compound conditions), l20 (FRQ 1).
- **Running threads:** **Predict → Observe → Explain**, this time predicting a crash. **Returns, doesn't
  print**: `result` returns a word. **Boundaries**: every condition tested either side of its number.

## 2. Key Activity

**Crash or not?** `PredictShortCircuit.java` sets `x` to `0` and prints `x != 0 && 10 / x > 2`, then the same
two conditions swapped. The student decides, for each line, whether it prints or crashes, before running. The
first prints `first: false`; the second throws `ArithmeticException: / by zero`. Explaining why the first is
safe — the left side is already false, so `&&` doesn't look at the right — is the moment.

Then they build `ReportCard.java`, and use `||` to say "any one fail".

The protected takeaway: **`&&` and `||` work out the left side first, and skip the right side when the left
already decides the answer; put the guard on the left.**

## 3. Tools & Materials

- **Tools:** VS Code and the terminal. Paper.
- **Code files:** `code/PredictShortCircuit.java` (predict print-or-crash for each line *before* running).
  `code/PredictLogic.java` belongs to the self-check. No starter: `ReportCard.java` starts from an empty file.
  Reference versions in `solutions.md`.
- **Concept page:** `concepts.md` — `&&`, `||`, `!`, precedence, short-circuit evaluation, truth tables,
  nested `if`.
- **Board sketch:**

  ```
     a      b    | a && b   a || b   !a
   true   true   |  true     true    false
   true   false  |  false    true    false
   false  true   |  false    true    true
   false  false  |  false    false   true

   &&  true only if BOTH are true     -> left false? answer is false, right side skipped
   ||  true if EITHER is true         -> left true?  answer is true,  right side skipped

   order:   !   then   &&   then   ||
  ```

## 4. Learning Outcomes

By the end of the session the student can:

1. Combine conditions with `&&`, `||` and `!`, and work out an expression with all three in the right order.
2. Predict when short-circuit evaluation skips the right-hand side, and order a condition so it can't crash.
3. Fill in a truth table for a two-variable compound condition.
4. Turn a nested `if` into one compound condition, and say which version is clearer.

## 5. Class Activities

A high-level map of the hour. Protect **the short-circuit prediction**: it stays abstract unless the student
sees the crash (curriculum S12 teacher risk). If the hour runs short, the truth-table drill moves to the
homework, where part 2 already has it; the prediction is never cut.

| Phase | Min | What happens | Purpose |
|---|---|---|---|
| Recap | 6 | Homework back: the grade chain, and why "invalid" comes first. Then: "a voter is sent to the main line if they're 18 or over and under 60. How would you check that with what you know?" Let them try nested `if`s. | The need for `&&`, from last lesson's project. |
| New concept | 12 | Draw the board sketch. Fill in the `&&` and `||` columns together, then `!`. Write `age >= 18 && age < 60`. Show `18 <= age < 60` failing to compile. Then precedence: work out `true \|\| false && false` both ways and say which Java does. | The three operators and their order. |
| Predict → Observe → Explain | 12 | ✏️ Print or crash, for each line of `PredictShortCircuit.java`, as a four-option question (§7). Run it. Read the exception message together: what, and which line. The student explains why the first line was safe. | Short-circuit evaluation decides whether code crashes. |
| Build | 20 | `ReportCard.java`: a `result(int m1, int m2, int m3)` method that returns `"fail"`, `"pass"`, `"merit"` or `"distinction"`. Any mark under 40 is a fail (one `\|\|` condition, checked first); otherwise the average decides: 75 and over distinction, 60 and over merit. Test on the boundary cases in §8, predicting each first. | Compound conditions in a real rule, in the right order. |
| Reflection | 5 | Explain to me: why does the fail check come before the average? What would `(100, 100, 25)` get if it didn't? | Teach-back on order and `\|\|`. |
| Homework brief | 5 | Walk `homework.md`; sketch the senior-line `if` inside the voting `if` together. | They leave knowing exactly what to do. |

## 6. Differentiation Notes

**If the student is flying:**

- Ask for the result method with **no** chain at all for the fail rule: can `!` and `&&` say "all three
  passed" instead? (That's lesson 13's question, early.)
- Ask which of `m1 < 40 || m2 < 40 || m3 < 40` is ever skipped when `m1` is `30`, and why that's harmless here
  but not in `PredictShortCircuit.java`.
- Hand them `practice.md` project 1, *Does it fit?* (first choice); project 2 is the cinema ticket.

**If the student is struggling:**

- Cut: precedence beyond "`&&` before `||`"; the truth-table drill (it's in the homework).
- Slow down on: **`&&` against `||` in English.** "A fail in *any* subject" is `||`; "passed *every*
  subject" is `&&`. Say the rule aloud, then write it.
- Write the report card as nested `if`s first if that's how they think. Turning it into one condition can
  come after it works.
- **Never cut:** the short-circuit prediction and the fail-first rule in `result`.

## 7. Student Templates / Starter Materials

- **Pre-filled:** `PredictShortCircuit.java`, read-only. Show this question before opening the file:

  > `x` is `0`. What happens?
  >
  > A. Both lines print `false`.
  > B. Both lines crash with `/ by zero`.
  > C. The first line prints `first: false`, then the second crashes.
  > D. The first line crashes, so the second never runs.

  Key: **C**, checked on JDK 21. A is "`&&` is the same both ways round"; B is "Java works out both sides
  every time"; D reads `&&` right to left.
- **Student writes:** ✏️ an answer letter before running; `ReportCard.java` from an empty file.
- **Convention reminder:** ✏️ marks something written down before running anything.

## 8. Teacher Prep Notes

- **Before class:** run `PredictShortCircuit.java` (`first: false`, then `Exception in thread "main"
  java.lang.ArithmeticException: / by zero` at line 10) and `PredictLogic.java` (`false`, `true`, `true`,
  `true`).
- **Report card test cases** (all checked on JDK 21): `(90, 85, 80)` distinction; `(90, 85, 39)` fail;
  `(60, 60, 60)` merit; `(75, 75, 74)` merit — the average is 74.67; `(40, 40, 40)` pass; `(100, 100, 25)`
  fail, though its average is 75.
- **Known gotchas:**
  1. **`18 <= age < 60`.** Reads like maths; won't compile: `bad operand types for binary operator '<'`.
     Java works out `18 <= age` to a `boolean`, then can't compare a `boolean` with `60`.
  2. **`age >= 18 && < 60`.** Each side of `&&` must be a whole condition. Write `age` twice.
  3. **`&` and `|`.** One character, compiles, and doesn't short-circuit. Not on the exam; always double them.
  4. **`!m1 < 40`.** `!` binds tighter than `<`, so Java tries "not `m1`" first: `bad operand type int for
     unary operator '!'`. Brackets: `!(m1 < 40)`.
  5. **Integer average.** `(m1 + m2 + m3) / 3` happens to give the same results here, because the boundaries
     are whole numbers. Use `3.0` anyway (lesson 4): the moment the average is printed or the boundary is
     `72.5`, it matters.
- **Likely misconceptions:**
  1. *"Java always works out both sides."* Not for `&&` and `||`. `PredictShortCircuit.java` is the evidence.
  2. *"`&&` and `||` have the same priority, so it's left to right."* `&&` comes first. `PredictLogic.java`'s
     third line, `a > 3 || b > 15 && a == 4`, is `true` because of it; left to right gives `false`.
  3. *"'Or' means one or the other but not both."* In Java, `||` is true when both are true.
- **Language note:** read `&&` as "and", `||` as "or", `!` as "not". Say **"compound condition"** for one
  built with them, and **"short-circuit"** for skipping the right side.
- **From the 2024 course:** two projects feed this lesson.
  - Voting checker with a senior line (old L2 S2 homework, `L2S2H`), **kept** as the Voting Bot Advanced
    homework. Changes: the ages become `final` constants; the "in how many years" line from lesson 11 is
    kept; the `Scanner` is closed; the stretch adds the compound-condition rewrite.
  - Triangle fit (old L6 S1 homework, `L6S1H`), **refined** into practice project 1. Changes: arrays (lesson
    28) are replaced by six `int` parameters; a non-triangle such as 1, 2, 3 is now rejected; the "sides in
    order" assumption the old version made silently is now a written precondition.

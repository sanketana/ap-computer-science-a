# Lesson 3 — Expressions and Operators

Unit 1 — Using Objects and Methods · Lesson 3 of 43 · 60 minutes

## 1. Lesson Theme

Arithmetic is the most-traced thing on the multiple-choice section, and almost all of the marks lost on it
come from two operators: `/` between two whole numbers, and `%`. A student who has used Python or a
calculator expects `7 / 2` to be `3.5`. In Java, between two `int`s, it's `3` — not rounded, the decimal
part simply thrown away. After this hour the student evaluates any arithmetic expression by hand, and checks
the types before the numbers.

`%` is the other half. It's the remainder after whole-number division, and it is far more useful than it
first looks: it tells you whether a number is even, gives you the last digit, and wraps values round. The
homework uses `/` and `%` together to take a number apart digit by digit — the same move lesson 16 turns
into a loop.

This is also the session where the **Pocket Calculator** anchor starts. It runs on two numbers set in the
code. Lesson 6 gives it methods and keyboard input, and the student moves their own lines into methods
rather than rewriting them — so everything written today is kept.

- **Comes from:** l02 (variables, `int` vs `double`, and the percentage stretch that printed `0` — open with
  it).
- **Sets up:** l04 (casting, to get the decimal back on purpose), l06 (the calculator grows methods), l16
  (digit extraction in a loop).
- **Running threads:** **Predict → Observe → Explain**, now laid out as four-option questions — the format
  of the multiple-choice section (cross-cutting practice 2). **Trace tables** for compound assignment.

## 2. Key Activity

**The expression card.** `PredictExpressions.java` prints eight expressions. The student answers each one
as a four-option question (§7) on paper before anything runs. The first two lines decide the lesson:
`7 / 2` is `3` and `7.0 / 2` is `3.5`. The difference is one `.0`, and it changes the type of the whole
result.

Then they build `Calculator.java`: all five operations on two `int`s, chosen so that `/` and `%` both show
something.

The protected takeaway: **between two `int`s, `/` throws the decimal part away and `%` gives what was thrown
away — so check the types before you work out the numbers.**

## 3. Tools & Materials

- **Tools:** VS Code and the terminal. Paper for the card.
- **Code files:** `code/PredictExpressions.java` (the card — predict all eight *before* running).
  `code/PredictCompound.java` belongs to the self-check. No starter: `Calculator.java` is written from empty
  and kept for lesson 6. Reference version in `solutions.md`.
- **Concept page:** `concepts.md` — the operators, precedence, integer division, `%`, compound assignment,
  `+` with Strings.
- **Board sketch:**

  ```
       17 / 5  =  3        17 % 5  =  2
          ^                     ^
     how many whole 5s     what's left over
       fit in 17            after taking them

       17 = 5 * 3 + 2      (always: a == b * (a / b) + a % b)

     int / int   -> int     (decimal part dropped)
     double / int -> double (decimal part kept)
  ```

## 4. Learning Outcomes

By the end of the session the student can:

1. Evaluate an expression with `+ - * / %` by hand, applying precedence and left-to-right order.
2. Predict whether `/` gives a whole number or a decimal from the types of its operands.
3. Use `%` to find a remainder, test for even and odd, and get the last digit of a number.
4. Trace `+=`, `-=`, `*=`, `/=`, `%=`, `++` and `--` in a trace table.
5. Predict the result of `+` when a `String` is involved, reading left to right.

## 5. Class Activities

A high-level map of the hour. Protect **the expression card** — it is exam practice in exam format. If
String concatenation derails the session, cut it: it moves to lesson 9 (curriculum S3 teacher risk).

| Phase | Min | What happens | Purpose |
|---|---|---|---|
| Recap | 8 | Homework back: their percentage stretch. Whoever got `0` from `mark / MAX_MARKS * 100` — ask why. Let them guess; don't answer yet. | The puzzle today solves. |
| New concept | 10 | Draw the board sketch. `/` and `%` on two `int`s, then with a `double`. Precedence: `* / %` before `+ -`, then left to right. Compound assignment and `++`, traced in a table. | The rules, before they're tested. |
| Predict → Observe → Explain | 12 | ✏️ The card: eight four-option questions from §7, answered on paper. Then run `code/PredictExpressions.java` and mark them. For each miss, name the rule that was broken. | Exam-format prediction, and the integer-division moment. |
| Build | 20 | `Calculator.java` from empty: two `int`s set in the code, and `+ - * / %` each printed as `17 / 5 = 3`. Then: change the numbers so `/` and `%` show something interesting. Last five minutes: set the second number to `0`, predict, run. | The Pocket Calculator anchor, first version. |
| Reflection | 5 | Explain to me why `mark / MAX_MARKS * 100` gave 0 in your homework, and how you'd fix it without changing any variable's type. | Teach-back, closing the recap's puzzle. |
| Homework brief | 5 | Walk `homework.md`; get the hundreds digit of `482` together. | They leave knowing exactly what to do. |

## 6. Differentiation Notes

**If the student is flying:**

- Give them `a == b * (a / b) + a % b` and ask them to check it for `-17` and `5`. It still holds — and it
  explains why `-17 % 5` is `-2`, not `3`.
- Ask what `"1" + 2 + 3` and `1 + 2 + "3"` print, and why they differ.
- Hand them `practice.md` project 1, *Seconds to clock time*, or project 2, *Fewest coins*.

**If the student is struggling:**

- Cut: String concatenation — it moves to lesson 9. Cut `/=` and `%=`; `+=` and `++` are enough today.
- Slow down on: **checking the types first.** Before any number, ask "is this `int` and `int`?" and have
  them write `int` or `double` above each operand.
- If `%` won't land, do it with objects: 17 sweets shared among 5 people — each gets 3 (`/`), 2 are left
  (`%`).
- **Never cut:** the card. If time collapses, the card and a three-line calculator are the lesson.

## 7. Student Templates / Starter Materials

- **Pre-filled:** `PredictExpressions.java`, read-only. Show the card below — on screen or on paper —
  *without* the file open. The keyed answers are the program's real output, checked on JDK 21.

  | # | expression | A | B | C | D | key |
  |---|---|---|---|---|---|---|
  | 1 | `7 / 2` | 3.5 | 3 | 4 | 3.0 | B |
  | 2 | `7.0 / 2` | 3 | 3.0 | 3.5 | 4 | C |
  | 3 | `7 % 2` | 3 | 1 | 3.5 | 0 | B |
  | 4 | `2 + 3 * 4` | 20 | 14 | 24 | 9 | B |
  | 5 | `17 % 5 * 2` | 4 | 7 | 2 | 1 | A |
  | 6 | `10 - 4 - 3` | 9 | 3 | 11 | -3 | B |
  | 7 | `-7 / 2` | -4 | -3 | -3.5 | 3 | B |
  | 8 | `1 + 2 + "3"` | 6 | 123 | 33 | 15 | C |

  The distractors are the real mistakes: rounding instead of dropping (1C, 7A), keeping the decimal
  (1A, 7C), doing `+` before `*` (4A), right-to-left evaluation (5B, 6A), and reading `+` as all-String
  (8B).
- **Student writes:** ✏️ an answer letter for all eight before running; `Calculator.java` from empty.
- **Convention reminder:** ✏️ marks something written down before running anything.

## 8. Teacher Prep Notes

- **Before class:** run `PredictExpressions.java`: `3`, `3.5`, `1`, `14`, `4`, `3`, `-3`, `33`. Know why
  each one is what it is.
- **Known gotchas:**
  1. **Division by zero.** `17 / 0` with `int`s crashes: `ArithmeticException: / by zero`. `17.0 / 0` doesn't
     crash — it prints `Infinity`. Students find the second more alarming than the first.
  2. **`%` with negatives.** The sign follows the left operand: `-7 % 2` is `-1`. A test for odd numbers
     written as `n % 2 == 1` fails for negative odd numbers. Lesson 11 needs `n % 2 != 0`.
  3. **`-7 / 2` is `-3`, not `-4`.** Java drops the decimal part *towards zero*. Python's `//` rounds down
     and gives `-4` — Python students will be confident and wrong.
  4. **`++` inside a bigger expression.** `x++ + ++x` is not on the exam and is a waste of the hour. Use
     `++` only as a statement on its own line.
- **Likely misconceptions:**
  1. *"`/` rounds."* It truncates. `7 / 2` is `3` and `-7 / 2` is `-3`; nothing is rounded.
  2. *"Putting the result in a `double` fixes it."* `double half = 7 / 2;` holds `3.0`. The division
     happened between two `int`s *before* the value was stored. Lesson 4 is built on this.
  3. *"`%` is percent."* It's remainder. Say "mod" or "remainder", never "percent".
- **Language note:** say **"integer division"** and **"remainder"**, and read `%` aloud as **"mod"**. For
  `+=`, say **"add to"**: `total += 5` is "add 5 to total".
- **From the 2024 course:** Simple Calculator (old S7 classwork, `L1S7C`) — kept as the anchor's first
  version. Changes: `%` added, since the spine's build has all five operations; the numbers changed from
  `10` and `5` to `17` and `5`, because `10 / 5` hides integer division entirely; a header comment added.
  The old S8 topic "`==` vs `===`" is not taught — `===` isn't Java.

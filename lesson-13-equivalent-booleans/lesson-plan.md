# Lesson 13 — Equivalent Boolean Expressions

Unit 2 — Selection and Iteration · Lesson 13 of 43 · 60 minutes

## 1. Lesson Theme

Two conditions can look different and mean exactly the same thing, and two can look almost the same and
mean different things. This hour the student learns to tell which, with two tools: **De Morgan's laws**,
which say how to push a `!` inside brackets, and the **truth table**, which settles any argument by trying
every input.

The exam tests this with multiple-choice questions whose wrong answers look right: "which of these is
equivalent to `!(x > 3 && y < 5)`?" The trap is to flip the comparisons and forget to flip `&&` to `||`. A
student who checks one row of a truth table catches it.

The second idea returns to lesson 8's aliasing and lesson 9's warning: for objects, **`==` asks "same
object?" and `equals` asks "same contents?"**. Two Strings with the same letters can fail `==`.

The project is the **Leap Year Finder**: the leap-year rule written as nested `if`s and as one boolean
expression, and both run on the same years to show they agree.

- **Comes from:** l08 (references and aliasing), l09 (`equals` and `==` on Strings), l12 (`&&`, `||`, `!`,
  truth tables, nested `if`).
- **Sets up:** l17 (String algorithms, which compare with `equals`; the palindrome bug is `==`), l20 (FRQ 1),
  and every "which is equivalent?" multiple-choice question.
- **Running threads:** **Predict → Observe → Explain** on a truth table. **Prove it, don't trust it**: two
  versions agree only if a test shows it. **Returns, doesn't print**: both leap-year methods return a
  `boolean`.

## 2. Key Activity

**The rewrite that looks right.** `PredictDeMorgan.java` prints `!(a && b)` and `!a && !b` for all four
pairs of `a` and `b`. The student fills in both columns on paper first. Most expect them to match. They agree
on two rows and disagree on two: `true, false` and `false, true`. Then the student finds the expression that
*does* match `!(a && b)` — `!a || !b` — and checks it on all four rows.

Then they build `LeapYear.java` twice and prove the two versions agree.

The protected takeaway: **to push `!` inside brackets, flip each part and swap `&&` with `||`; and two
conditions are only equivalent if they agree on every row of the truth table.**

## 3. Tools & Materials

- **Tools:** VS Code and the terminal. Paper, ruled into a truth table.
- **Code files:** `code/PredictDeMorgan.java` (fill in the table *before* running),
  `code/PredictSameString.java` (`==` against `equals`). `code/PredictRewrite.java` belongs to the
  self-check. No starter: `LeapYear.java` starts from an empty file. Reference versions in `solutions.md`.
- **Concept page:** `concepts.md` — De Morgan's laws, flipping comparisons, proving equivalence, `==` against
  `equals`.
- **Board sketch:**

  ```
   !(a && b)   is the same as   !a || !b
   !(a || b)   is the same as   !a && !b
         flip each part, and swap && with ||

   flipping a comparison:
     <  becomes >=      >  becomes <=      == becomes !=

   !(age >= 13 && age <= 19)   ->   age < 13 || age > 19
        "not a teenager"              "too young or too old"

   String a = "lab";      a ---> [ "lab" ]
   String b = ...;        b ---> [ "lab" ]       a == b       false  (two objects)
                                                 a.equals(b)  true   (same letters)
  ```

## 4. Learning Outcomes

By the end of the session the student can:

1. Rewrite `!(a && b)` and `!(a || b)` with De Morgan's laws, including conditions with comparisons inside.
2. Prove two boolean expressions equivalent, or not, with a truth table.
3. Find one input that shows a wrong rewrite gives a different answer.
4. Compare objects with `equals`, and say that `==` on objects compares references.

## 5. Class Activities

A high-level map of the hour. Protect **the truth-table prediction**: it's what turns "looks the same" into
"is the same". `equals` gets squeezed at the end (curriculum S13 teacher risk): if the hour runs short, part 3
of the homework is set as its predict set, and the teacher says so — it is set, not dropped.

| Phase | Min | What happens | Purpose |
|---|---|---|---|
| Recap | 5 | Homework back: the third truth table ("exactly one of them"), and nested against flat Voting Bots — which did they prefer? | Truth tables are already familiar. |
| Predict → Observe → Explain | 12 | ✏️ Both columns of `PredictDeMorgan.java` on paper, as a four-option question (§7). Run it. Circle the rows that differ. Then the student writes a third column, `!a \|\| !b`, checks it against `!(a && b)` row by row, and adds it to the program. | The obvious rewrite is wrong; a table proves it. |
| New concept | 10 | Board sketch: both laws, then flipping comparisons. Rewrite `!(age >= 13 && age <= 19)` together. Two quick ones on the board for the student: `!(x < 0 \|\| x > 100)` and `!(done \|\| count == 10)`. | The laws, with comparisons inside. |
| Build | 20 | `LeapYear.java`: `isLeapNested(int year)` with nested `if`s, then `isLeap(int year)` as one `return`. A `test(int year)` method prints the year and both answers. `main` tests 2024, 2023, 1900, 2000, 2100 and 1600, predicting each first. Last six minutes: ✏️ `PredictSameString.java` — four lines on paper, then run. | One rule two ways, shown to agree; `equals` from lessons 8 and 9. |
| Reflection | 8 | Explain to me: a friend says `!(year % 4 == 0 && year % 100 != 0)` is the same as `year % 4 != 0 && year % 100 == 0`. Find a year that proves them wrong. | Critical evaluation of a rewrite, aloud. |
| Homework brief | 5 | Walk `homework.md`; do the first De Morgan rewrite together. Say whether part 3 is set. | They leave knowing exactly what to do. |

## 6. Differentiation Notes

**If the student is flying:**

- Ask for `!(a && b && c)` with three variables. How many rows does its truth table need?
- Ask whether `isLeap` could be written with `||` on the outside instead, and to prove it with the same six
  years. (It can: `year % 400 == 0 || year % 4 == 0 && year % 100 != 0`.)
- Hand them `practice.md` project 1, *Are they the same?* (first choice); project 2 is the login check.

**If the student is struggling:**

- Cut: three-variable expressions; the second law until the first is solid.
- Slow down on: **English first.** "Not (rich and famous)" means "not rich, or not famous" — either is enough.
  Say the sentence, then write the code.
- Let them check every rewrite by running it on all four rows before trusting it. Slow is fine; guessing
  isn't.
- **Never cut:** the truth-table prediction, and both leap-year versions agreeing on 1900 and 2000.

## 7. Student Templates / Starter Materials

- **Pre-filled:** `PredictDeMorgan.java` and `PredictSameString.java`, read-only. Show this question before
  opening `PredictDeMorgan.java`:

  > On how many of the four rows do `!(a && b)` and `!a && !b` give the same answer?
  >
  > A. All four — they're the same expression.
  > B. Two: when `a` and `b` are both true, and when both are false.
  > C. One: only when both are false.
  > D. None.

  Key: **B**, checked on JDK 21. A is the misconception the lesson is for; C reads `!(a && b)` as `false`
  except when both are false; D is a guess that "a wrong rewrite is always wrong".
- **Student writes:** ✏️ the truth table and an answer letter before running; the four `PredictSameString`
  lines; `LeapYear.java` from an empty file.
- **Convention reminder:** ✏️ marks something written down before running anything.

## 8. Teacher Prep Notes

- **Before class:** run `PredictDeMorgan.java` (rows: `false false`, `true false`, `true false`,
  `true true`), `PredictSameString.java` (`true`, `false`, `true`, `true`) and `PredictRewrite.java`
  (`false false`, `true false`).
- **Leap-year test years**, all checked on JDK 21: 2024 and 2000 and 1600 are leap years; 2023, 1900 and 2100
  aren't. 1900 and 2000 are the two that test the century rules.
- **Known gotchas:**
  1. **Flipping `<` to `>`.** The opposite of `x < 0` is `x >= 0`, not `x > 0`. Zero is the row that catches
     it.
  2. **Brackets in `isLeap`.** `year % 4 == 0 && year % 100 != 0 || year % 400 == 0` happens to be right,
     because `&&` comes first — but say why, or write the brackets.
  3. **Why `b` is built in `PredictSameString.java`.** Two identical String literals in one program may be the
     same object, so `"lab" == "lab"` can be `true`. Building `b` while the program runs makes a separate
     object. The exam's rule is simple: compare Strings with `equals`, always.
- **Likely misconceptions:**
  1. *"`!` just goes on each part."* It also swaps `&&` and `||`. `PredictDeMorgan.java` is the evidence.
  2. *"If it works on the examples, it's equivalent."* Only if the examples are every row. One disagreeing row
     is enough to prove two expressions different.
  3. *"`==` compares what's inside."* For `int`, `double` and `boolean`, yes. For objects, it compares which
     object — lesson 8's arrows.
- **Language note:** say **"equivalent"**, meaning "same answer for every input", not "looks similar".
  Say **"reference"** for what `==` compares on objects.
- **From the 2024 course:** two projects feed this lesson.
  - Leap year (old L3 S1, `L3S1C`), **kept** as `isLeapNested`. Changes: it becomes a method that returns a
    `boolean` instead of printing; the single-expression `isLeap` and the side-by-side test are added; the
    `Scanner` input is replaced by fixed test years.
  - De Morgan simplifier (old L6 S12, `L6S12C`), **refined** into practice project 1. Changes: the regular
    expressions and lambdas are gone (outside the AP subset, and they didn't compile); the task stays the same
    — are two expressions equivalent? — and is now answered by checking all eight rows of a truth table.

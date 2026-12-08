# Lesson 11 — Boolean Expressions and if

Unit 2 — Selection and Iteration · Lesson 11 of 43 · 60 minutes

## 1. Lesson Theme

Unit 2 opens here. Until now, every program ran every line, top to bottom, whatever it was given. This hour
the program starts to **choose**. A comparison like `age >= 18` is an expression with a `boolean` value, and
`if` runs a block only when that value is `true`.

The lesson turns on one rule the exam tests again and again: **in an `else-if` chain, only the first true
branch runs.** When the conditions overlap, the order of the chain decides the answer. A chain that checks
`temp > 15` before `temp > 25` will never say "hot", and nothing warns you.

The first `if` the student writes pays off a promise from lessons 3 and 6: the **Pocket Calculator** stops
crashing on a zero divisor. Then the **Voting Bot** is built: an age in, and one of three answers out. The
lessons 8 and 9 problems that had to wait for `if` (which rectangle is largest, is this email address
sensible) come back in §6 and the practice projects.

- **Comes from:** l02 (`boolean`, `final`), l03 (`%`), l05 (`Scanner`, preconditions), l06 (`Calculator.java`
  version 2, methods that return).
- **Sets up:** l12 (compound conditions and nested `if`), l13 (equivalent conditions), l14 (the loop
  condition is a boolean expression), l20 (FRQ 1 Part A is almost always a method with a chain in it).
- **Running threads:** **Predict → Observe → Explain** — this time, naming a branch before running.
  **Returns, doesn't print**: the homework's `grade` method returns a letter. **Boundaries**: every
  condition is tested on the number either side of it.

## 2. Key Activity

**The chain that never says "hot".** `PredictChain.java` has one method, `describe(int temp)`, with an
`else-if` chain that checks `temp > 15` before `temp > 25`, and calls it with `30`, `20` and `0`. The student
names the branch for each call before running. Most write `hot` for `30`. The program says `warm`: `30 > 15`
is true, so the first branch runs and the chain is finished. The `hot` branch can never run.

Then they build `VotingBot.java`, and put its branches in an order they can defend.

The protected takeaway: **Java checks a chain's conditions from the top and runs only the first true branch;
when conditions overlap, the order decides the answer.**

## 3. Tools & Materials

- **Tools:** VS Code and the terminal. Paper.
- **Code files:** `code/PredictCompare.java` (five comparisons, from the 2024 course's age check),
  `code/PredictChain.java` (name the branch for each call *before* running). `code/PredictElse.java` belongs
  to the self-check. No starter for the build: `VotingBot.java` starts from an empty file. The student opens
  their own `Calculator.java` from lesson 6. Reference versions in `solutions.md`.
- **Concept page:** `concepts.md` — relational operators, `boolean` expressions, `if`, `if-else`, `else-if`
  chains, why order matters.
- **Board sketch:**

  ```
   age >= 18      is an expression. Its value is true or false.

   if (age >= 18) {             <- checked first
       ...can vote...              runs if true, and the chain is DONE
   } else if (age > 0) {        <- only checked if the first was false
       ...not yet...
   } else {                     <- runs if every condition above was false
       ...not a real age...
   }

   =   puts a value in a variable        age = 18;
   ==  asks whether two values are equal  age == 18
  ```

## 4. Learning Outcomes

By the end of the session the student can:

1. Write a comparison with `==`, `!=`, `<`, `>`, `<=` or `>=`, and say that its value is a `boolean`.
2. Write `if`, `if-else` and `else-if` chains with braces on every block.
3. Name the branch a chain runs for a given input, and say that only the first true branch runs.
4. Put overlapping conditions in an order that gives the right answer, and test each boundary.

## 5. Class Activities

A high-level map of the hour. Protect **the chain prediction**: naming branches before running is the skill
the exam marks. If the hour runs short, the calculator fix shrinks to a demonstration (curriculum S11 teacher
risk: cut nothing else); the prediction is never cut.

| Phase | Min | What happens | Purpose |
|---|---|---|---|
| Recap | 7 | Homework back, then the formative check's re-teach notes. Open `Calculator.java` and run it with `17` and `0`: the crash from lesson 3, still there. "What would the program need to be able to do to avoid this?" | The need for `if`, from their own code. |
| New concept | 13 | ✏️ The five lines of `PredictCompare.java`; run it. Draw the board sketch. Write the first `if` together: in `Calculator.java`, the `/` and `%` lines go inside `if (num2 != 0)`, with an `else` that explains. Run it with `17 0` and `17 5`. | Comparisons are values; the first `if` fixes a real bug. |
| Predict → Observe → Explain | 12 | ✏️ The branch for each call in `PredictChain.java`, as a four-option question (§7). Run it. The student explains why `30` gives `warm`, then reorders the chain so `30` gives `hot` and runs it again. | Only the first true branch runs; order decides. |
| Build | 18 | `VotingBot.java` from an empty file: read an age; `18` or over can vote; `1` to `17` gets "in N years" using a `final` constant; `0` or below isn't a real age. Test on `18`, `17`, `1`, `0` and `-5`, predicting each answer first. Last five minutes: swap two branches and see which inputs break. | A chain in the right order, tested at its boundaries. |
| Reflection | 5 | Explain to me: your bot has three branches. Which inputs did you test, and why those numbers? | Teach-back on boundaries. |
| Homework brief | 5 | Walk `homework.md`; write the first two branches of `grade` together, and say why the invalid marks come first. | They leave knowing exactly what to do. |

## 6. Differentiation Notes

**If the student is flying:**

- Make the bot say "1 year", not "1 years". That's one more branch: where does it go?
- Bring back lesson 8's `RectangleDemo.java`: the program now names the largest rectangle instead of printing
  three `true`/`false` lines.
- Hand them `practice.md` project 1, *How many solutions?* (first choice); project 2 finishes lesson 9's email
  checker.
- Curriculum S11 teacher risk: if there's still time, move straight into lesson 12's question — can you check
  "18 or over **and** under 60" in one condition?

**If the student is struggling:**

- Cut: the reorder-and-rerun step of the prediction; do it on paper instead.
- Slow down on: **`=` against `==`**. Say "gets" for `=` and "equals?" for `==`, out loud, every time.
- Draw the chain as a ladder: Java climbs down from the top and steps off at the first rung that's true.
- **Never cut:** the chain prediction, and a bot that handles all three kinds of age.

## 7. Student Templates / Starter Materials

- **Pre-filled:** `PredictCompare.java` and `PredictChain.java`, read-only. Show this question before opening
  `PredictChain.java`:

  > `describe(30)`, `describe(20)` and `describe(0)` print, in order:
  >
  > A. `hot`, `warm`, `cool`
  > B. `warm`, `warm`, `freezing`
  > C. `warm`, `warm`, `cool`
  > D. `hot`, `warm`, `freezing`

  Key: **B**, checked on JDK 21. A and D read the chain as "the best match" rather than "the first true one";
  C misses that `0 > 0` is false.
- **Student writes:** ✏️ the five `PredictCompare` lines and an answer letter before running; the `if` in
  their own `Calculator.java`; `VotingBot.java` from an empty file.
- **Convention reminder:** ✏️ marks something written down before running anything.

## 8. Teacher Prep Notes

- **Before class:** run `PredictCompare.java` (`false`, `false`, `true`, `false`, `true`), `PredictChain.java`
  (`warm`, `warm`, `freezing`) and `PredictElse.java` (`big`, `even`, `not huge`, `first`). Have the
  student's lesson 6 `Calculator.java` open.
- **Known gotchas:**
  1. **`if (age = 18)`.** One `=` is assignment. Java won't compile it: `incompatible types: int cannot be
     converted to boolean`. Good — read the message together.
  2. **A semicolon after the condition.** `if (age >= 18);` compiles. The `;` is an empty statement, so the
     block below runs every time. Nothing warns you.
  3. **No braces.** Without `{ }`, only the next line belongs to the `if`. Insist on braces for every block,
     even one line long.
  4. **`else` with nothing to attach to.** An `else` after a line that isn't the end of an `if` block gives
     `'else' without 'if'`.
  5. **"1 years".** The arithmetic is right and the English isn't. Fine for today; it's a §6 extension.
- **Likely misconceptions:**
  1. *"Java picks the best-matching branch."* It picks the first true one. `PredictChain.java` is the
     evidence.
  2. *"Separate `if`s and an `else-if` chain are the same."* Separate `if`s are each checked; a chain stops
     at the first true branch. The self-check's `PredictElse.java` tests exactly this.
  3. *"`else` has a condition."* It doesn't. It catches whatever every condition above it missed.
- **Language note:** say **"branch"** for each block of a chain, and **"condition"** for what's in the
  brackets. Read `==` as "equals?", with the question in your voice.
- **From the 2024 course:** four projects feed this lesson.
  - Age check (old L1 S8, `L1S8C`), **refined** into `PredictCompare.java`. Changes: the misleading "Enter
    first number" prompt and the class name `Calculator` are gone; the age is fixed in the code so the file
    is a prediction, not an input program; four more comparisons added.
  - Voting checker (old L2 S1, `L2S1C`), **kept** as the Voting Bot. Changes: the "in how many years" line
    and the `final` constant are added; the `Scanner` is closed.
  - Grade calculator (old L2 S1 homework `L2S1H` and old L2 S2 `L2S2C`), **refined** and merged into the
    homework's Grade Checker. Changes: the `switch` version is dropped (outside the AP subset); the chain
    becomes a `grade` method that returns the letter; marks outside 0–100 now give "invalid" instead of a
    grade.
  - Quadratic solutions (old L5 S7 extra, `L5S7E`), **kept** as practice project 1. Changes: the stretch adds
    an `a == 0` branch that has to go first.

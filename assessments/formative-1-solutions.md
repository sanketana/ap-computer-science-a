# formative-1 — marking notes

TEACHER-ONLY. Answers live in `formative-1.yaml`; this file holds what a machine can't mark —
what a short answer needs for full marks, what a wrong answer tells you, what to re-teach.
Number the sections to match the question ids.

Every question is original, and every code answer was checked by running it on JDK 21. The check runs
in lesson 10, on paper, with no compiler. It is diagnostic: use it to choose the re-teach, not to grade.

## q1

A missing space (`Name:Asha`) means the student didn't read the String's leading space — minor. `Name:` and
`Asha` on separate lines means `print` and `println` are confused: re-teach from lesson 1. `C:\\data` or
`\"done\"` printed literally means escapes haven't landed.

## q2

Full marks need **5** and a reason that says the value was copied. "5 because `a` changed after" is enough.
**8** means the student thinks `b = a` links the variables — lesson 2's trace table, and worth noting before
lesson 8's references, where the opposite is true for objects.

## q3

**a** (7.6) or **b** (8): integer division hasn't landed — the commonest Unit 1 miss and the most likely
re-teach. **d** (4): `%` is being ignored or read as something else.

## q4

Line 2 is the diagnostic one. `83.66666666666667` there means the student thinks a cast on the outside of
brackets keeps the decimal: re-teach from lesson 4's board sketch. `84` on line 1 means `/` is being read as
rounding. The exact digits on line 3 aren't the point; `83.6…` or `83.67` shows the idea.

## q5

Full marks need a precondition the **caller** can make true (`s` isn't empty, or `s.length() >= 1`) and a
postcondition that says what's **returned**. Common half-answers:

- "Precondition: s is a String" — true but says nothing; ask what would break the method.
- A postcondition that describes printing — the student is mixing up return and print (lesson 6).
- "The method checks that s isn't empty" — that's lesson 5's misconception: a precondition is the caller's
  promise, not the method's check.

## q6

`got 6` / `got 6` means the student thinks `triple` changed `x`: pass by value (lesson 6's
`PredictPassByValue`). A final line of `48` comes from the same mistake: with `x` taken as 6,
`triple(triple(6)) - 6` is `54 - 6`. A final line of `18` means they dropped the `- x`.

## q7

**b**: the student thinks `Math.random()` can reach 1.0, or that the `4` is the top of the range. **c**:
forgot the `+ 2`. **d**: counted three values — the off-by-one the formula is famous for.

## q8

Any answer with `15 15 15` means `y = x` was read as changing the object rather than moving `y`'s arrow.
`10 10 10` means `z = y` was read as a copy. Re-teach with lesson 8's arrow sketch, redrawing after every
line. `true` on the second line means `==` is being read as "same area".

## q9

**a** is the end-index mistake, the one lesson 9 protects. **c** is counting from 1. Either one: number the
letters on paper together and redo it.

## q10

Full marks need both halves: `==` compares **references** (same object?) and `equals` compares the
**characters**. "Because `==` is for numbers" is half right — accept it as a start, then ask why it can give
`false` for two equal-looking Strings.

## What to re-teach

Tally the misses by lesson. In order of how often they come up: integer division and casting (q3, q4) →
lesson 4's board sketch; references (q8, q10) → lesson 8's arrows; `substring` (q9) → numbered letters. The
re-teach in lesson 10 takes the biggest one; note the rest for lesson 11's recap.

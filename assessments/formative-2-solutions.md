# formative-2 — marking notes

TEACHER-ONLY. Answers live in `formative-2.yaml`; this file holds what a machine can't mark —
what a short answer needs for full marks, what a wrong answer tells you, what to re-teach.
Number the sections to match the question ids.

Every question is original, and every code answer was checked by running it on JDK 21 (q3 against every `x`
from −5 to 5 and `y` from −5 to 8; each wrong option disagrees somewhere in that range). The check runs in
the first 15 minutes of lesson 27, on paper, with no compiler. It is diagnostic: use it to choose the
re-teach, not to grade. Units 2 and 3 are tested directly; Unit 1 is underneath them (q5's Strings, q8–q10's
objects), since formative-1 and lesson 10 covered it on its own.

## q1

**a** (4): missed the first pass (`i = 1`) or the last (`i = 16`) — trace it as a table, one row per pass.
**b** or **d**: the update was read as `i++` or `i += 2`. A student who can't count passes of a doubling loop
will struggle with binary search in lesson 37: note it.

## q2

**b**: the student thinks every true branch of an `else-if` chain runs. **c**: the first `if` was read as part
of the chain. **d**: they think the more specific condition wins. Any of the three → lesson 12's flowchart of
an `else-if` chain, with `t = 31` walked through it.

## q3

**a** is the commonest miss: the comparisons were flipped but `&&` was kept. **b** flips `>=` to `<=`. **c**
flips only one part. Re-teach with lesson 13's truth table, filled in for `x = 0, y = 3`.

## q4

All three lines are needed. A missing third line, or `k is 1`, means the student thinks the loop stops
*on* the last printed value rather than after one more update. `k is 10` means they think the `for` loop's `k`
and the `while` loop's `k` are the same variable.

## q5

`stops` on the first line means `letter + result` was read as `result + letter`: which side the new letter goes
on decides the order. `1` on the second line usually means the last letter was missed — a loop bound slip.

## q6

Full marks: **10** with a count that shows the rows getting shorter (4 + 3 + 2 + 1, or a drawing). **16** means
the inner loop was treated as independent of `i`; **6** usually means `j < i` was read instead of `j = i`.
Re-teach with lesson 18's star triangles.

## q7

Full marks need both halves: **why** (the parameter has the same name and hides the instance variable, so
the assignment goes from the parameter to itself) and **the fix** (`this.title = title;`, or renaming the
parameter). "Because it isn't set" with no reason gets half. If the fix offered is `String title = title;`
— a new local variable — that's lesson 25's scope bug as well: re-teach both together.

## q8

`true` on the first line: the student thinks `spend` returns whether the card has money left, or missed that
`addValue(-20)` is refused. A balance of 10 means the refused `addValue` was applied. `Card G-3: -1` means
`spend` was taken to go through anyway. Lesson 23's rule: a mutator that validates refuses *and changes
nothing*.

## q9

`10` on the first line, or `false` on the second, means `richer` was read as returning a copy. That's the
reference idea from lesson 8 again: redraw lesson 24's arrows — `y` gets the same arrow as `x`. The third line
is rarely missed.

## q10

**a**: the id was read as being set *after* the increment (lesson 25's order gotcha). **c**: `issued` was read
as an instance variable, so every badge counts only itself. **d**: the student thinks `getIssued` returns the
last id. **c** needs lesson 25's drawing again: one box beside the class, one box in each object.

## What to re-teach

Tally the misses by unit. Unit 3 misses (q7–q10) come first: lessons 27–40 all store objects in arrays and
lists, and references (q9) and static (q10) come back in lesson 28's arrays of objects and lesson 32's
roster. Unit 2 misses go to the recap of lessons 28 and 29, which loop over arrays: tracing (q1, q4, q6) is
what array algorithms need most. Note the rest for the lesson 41 summative.

# Lesson 36 — FRQ 4: 2D Array Practice

Unit 4 — Data Collections · Lesson 36 of 43 · 60 minutes

## 1. Lesson Theme

**FRQ 4, 2D Array,** is 6 of the exam's 25 free-response points. The question gives a small record class —
an object with accessor methods — and a class holding a **2D array** of those objects, and asks for **one
method** that works over the grid: total a row or a column, check whether something is true of every element,
count matches, find a position, or look at neighbours. As with FRQ 3, the student never writes a class.

Today's question is the **2026 released FRQ 4** (Question 4 in the 2026 free-response PDF on AP Central), the
only FRQ 4 released in the 2025–26 format. It's linked, never copied. The student writes it in 22 minutes in a
plain text editor, then marks it against the official scoring guidelines, one criterion at a time. It is the
last released question the course uses; every free-response question from here on, including lesson 42's
mock, is written for this course.

The idea the hour turns on: **an FRQ 4 answer is lesson 35's loops with lesson 33's points.** Reaching every
element it needs, calling an accessor on an element, the comparison, a total or count, and the algorithm —
split this time into two points, because a 2D question usually asks for two decisions at once. The trap that
is new to FRQ 4 is choosing the wrong index: `grid.length` is the number of **rows**, `grid[r].length` the
number of **columns**, and an answer that swaps them works only on a square grid.

This is the last of the four FRQ sessions (lessons 20, 26, 33, 36). The score completes the FRQ trend. It is
also the Unit 4 checkpoint: the homework is the Unit 4 practice set.

- **Comes from:** l20, l26, l33 (the FRQ session shape, the error log), l9 (`equals`), l34 (2D arrays, both
  traversal orders), l35 (one row or column, searching, neighbours, grids of objects).
- **Sets up:** l41 (the summative), l42 (the mock's FRQ 4 and its 2D array questions), l43 (the error log).
- **Running threads:** **The error log** (cross-cutting practice 4). **College Board material is linked,
  never copied** (cross-cutting practice 5). **No-autocomplete practice** (cross-cutting practice 3).

## 2. Key Activity

**The checklist, then twenty-two minutes, then the rubric.** Before the timer, the student reads the FRQ 4
checklist in `concepts.md` aloud, and the teacher names the one rule out loud: **rows are `grid.length`,
columns are `grid[r].length`, and the first index is always the row.** Then they open Question 4 of the 2026
free-response questions and write the method in a plain text editor — no autocomplete, no compiling. Then,
with the official scoring guidelines on the teacher's screen, they mark it one criterion at a time, saying yes
or no for their own answer before the teacher does, and trace both of the question's example calls through
their code to check the two algorithm points.

The protected takeaway: **FRQ 4 is marked on reaching the elements it needs, calling an accessor on an element,
the comparison, a total built in the loop, and two algorithm points. Fix one index to walk a row or a column;
`equals` for Strings; decide "all of them" only after the loop has seen all of them.**

## 3. Tools & Materials

- **Tools:** a plain text editor (not VS Code's Java mode) for the timed answer; a timer; the error log.
- **Files (linked from AP Central, not copied):**
  - The question: 2026 AP Computer Science A free-response questions, Question 4:
    <https://apcentral.collegeboard.org/media/pdf/ap26-frq-computer-science-a.pdf>
  - The scoring guidelines, Question 4 and the general rules on the first pages:
    <https://apcentral.collegeboard.org/media/pdf/ap26-sg-computer-science-a.pdf>
  - The Java Quick Reference:
    <https://apcentral.collegeboard.org/media/pdf/ap-computer-science-a-java-quick-reference.pdf>
- **Concept page:** `concepts.md` — how FRQ 4 is built and marked, its common shapes, the FRQ 4 checklist,
  and a worked example (`Cinema`).
- **Board sketch:**

  ```
   FRQ 4 — 2D Array — 6 points (typical shape)             what costs it
   1  reach every element needed, no bounds errors          grid.length for a row's length / [c][r] / <=
   2  call an accessor on an element                        grid.getX() / grid[r].getX() / a misspelt name
   3  the comparison                                        == or != between Strings / >= for "more than"
   4  start a total or count; add to it in the loop         no starting value / reset in the wrong place
   5  algorithm: the first decision ("are all the same?")   decided after one element / an early return
   6  algorithm: the answer, returned                       printed / a column instead of a row / no return

   ROW r:     for (int c = 0; c < grid[r].length; c++)  ... grid[r][c] ...     for (Thing t : grid[r])
   COLUMN c:  for (int r = 0; r < grid.length; r++)     ... grid[r][c] ...
  ```

## 4. Learning Outcomes

By the end of the session the student can:

1. Write one method over a 2D array of objects from a specification, in 22 minutes, with no autocomplete and
   no compiler.
2. Run the FRQ 4 checklist over an answer and say which scoring criterion each line protects.
3. Mark an answer against the six FRQ 4 criteria, and log each lost point with the rule that would have kept
   it.

## 5. Class Activities

A high-level map of the hour. The FRQ session shape (curriculum appendix): what loses points, the timed
question, marking together, the error log. Protect **the full 22 minutes** and **the marking**; the recap is
what gives way.

| Phase | Min | What happens | Purpose |
|---|---|---|---|
| Recap | 5 | Homework back: the spiral of a single row — did any number come out twice? Then: "Lesson 35's bounds check. Say it as one condition." | Rows, columns and bounds, fresh before the timer. |
| New concept: what loses points | 8 | Open the 2026 scoring guidelines at the first pages: algorithm points, and the errors readers ignore. Then the board sketch: the six criteria of a typical FRQ 4 and what costs each. The student reads the FRQ 4 checklist in `concepts.md` aloud. Name the rule: rows are `grid.length`, columns `grid[r].length`. | Know the points before writing. |
| Build: the FRQ, timed | 22 | ✏️ Question 4 of the 2026 free-response questions, in a plain text editor. Timer on; questions about the wording only. If they finish early: trace both example calls through their own method, writing down the total and every decision after each element; then the checklist, line by line. Record the time they stopped. | Exam conditions. |
| Marking | 15 | Official scoring guidelines on the teacher's screen. For each of the six criteria, the student reads it, then says yes or no for their own answer and why; the teacher checks the decision rules. Total out of 6 at the top of the file. Then the four FRQ scores side by side. | Marking is learnt by marking. |
| Reflection: the error log | 5 | Every lost point gets a row: the question, the criterion, the rule ("decide that every element matches only after the loop"). Compare with the rows from lessons 20, 26 and 33: which rule has come up twice? | The log feeds lessons 42 and 43. |
| Homework brief | 5 | Walk `homework.md`: the Unit 4 practice set under time, then the error log; the stretch is a second FRQ 4. | They leave knowing what's next. |

## 6. Differentiation Notes

**If the student is flying** (finishes in under 15 minutes, or scores 6):

- Ask for the same method written the other way: with an enhanced `for` over the row if they used indexes, or
  indexes if they used the enhanced `for`. Which version is easier to get wrong on point 1?
- Ask: "Your answer works on a 2 × 2 board. Does it work on a board with 3 rows and 7 columns? Show me the
  line that makes it work." (Any bound that says `board.length` where it means the row's length breaks it.)
- Hand them `practice.md` project 1, *Cinema Seats* (first choice): a grid of `Seat` objects and five FRQ
  4-style methods over it. Project 2 is setting their own FRQ 4.

**If the student is struggling** (can't start, or scores 0 to 2):

- Before the timer, read the question aloud together and, on paper, list: the 2D array's name, the accessors
  the record class gives, what the method returns, and whether it works on one row, one column or the whole
  grid. Then start the clock.
- If the algorithm stalls, say: "Write the loop over the row first. Then call one accessor inside it. Then the
  total. Then the decision." That's the order the points are listed in.
- In the error log, name the rule ("the first index is the row"), never "careless".
- **Never cut:** the 22 minutes under exam conditions, and marking against the official criteria.

## 7. Student Templates / Starter Materials

- **Pre-filled:** nothing. The question is opened from AP Central; the student writes from an empty file.
- **Student writes:** ✏️ the method in a plain text editor, in 22 minutes; then their score out of 6, the time
  they stopped, and the error-log rows.
- **Convention reminder:** ✏️ marks something written down before running anything — today, nothing runs
  until it's marked.

## 8. Teacher Prep Notes

- **Before class:** do Question 4 yourself, timed, and mark it against the scoring guidelines. Trace both of
  the question's example calls through your answer. Have the student's lesson 20, 26 and 33 scores and the
  error log to hand: today's score completes the FRQ trend.
- **Why the 2026 question today:** it is the only FRQ 4 released in the 2025–26 format. Older released FRQ 4s
  were worth a different number of points and often had two parts, so they aren't used.
- **This question works on one row and makes two decisions.** The total of the row, and whether every space
  in it is the same colour. Students who have only written "count" or "total" loops tend to decide the colour
  question from the first two spaces. If they freeze, the hint is the question's own wording — "all spaces in
  the row" — and nothing more.
- **Where answers to this question lose points** (the decision rules in the scoring guidelines are the
  authority; these are the ones to look at first):
  1. **Point 1:** a loop bounded by `board.length` (the number of rows) when it walks the target row; on a
     board that isn't square it misses spaces or runs off the end. `board[c][targetRow]` — the indexes the
     wrong way round — also loses it. An enhanced `for` over `board[targetRow]` earns it.
  2. **Point 2:** calling `getColor()` or `getPoints()` on `board` or on `board[targetRow]` instead of on one
     `Space`, or misspelling either name.
  3. **Point 3:** colours are Strings; `==` or `!=` between them loses the comparison point.
  4. **Point 4:** a sum with no starting value, or one that isn't added to inside a loop.
  5. **Point 5, the first algorithm point:** deciding "all the same colour" too early. The usual forms: a
     `return` inside the loop as soon as two spaces match; a flag set back to `true` by a later match after an
     earlier mismatch set it `false`; or counting matching neighbouring pairs and comparing the count with the
     number of spaces instead of the number of pairs (one fewer).
  6. **Point 6, the second algorithm point:** returning the right value in both cases — the total, or twice
     the total. Summing a column instead of the row, returning in only one branch, or printing the answer
     loses it. An answer that doubles inside the loop rather than once at the end gets the arithmetic wrong.
- **Known gotchas:**
  1. **The neighbour comparison off the end.** Comparing `board[targetRow][c]` with `board[targetRow][c + 1]`
     while `c` runs to `length - 1` throws on the last space. Comparing every space with the **first** one
     avoids the `+ 1` altogether.
  2. **Two loops when one will do.** Summing in one loop and checking colours in another is fine and earns
     every point. Don't push a student to merge them under time.
  3. **Doubling the board, not the row.** A nested loop over the whole board when the question names one row
     loses point 6.
- **Likely misconceptions:**
  1. *"I need two nested loops because it's a 2D array."* One row needs one loop; the row index is fixed.
  2. *"`board[targetRow].length` and `board[0].length` are different."* On a rectangular grid they're the
     same number; either earns the point.
  3. *"The precondition says at least two columns, so I should check it."* Preconditions are guaranteed; the
     answer relies on them and doesn't test them.
- **Language note:** keep the earlier FRQ sessions' words — **"scoring criterion"**, **"decision rules"**,
  **"algorithm point"** — and say **"accessor"** for `getColor()` and `getPoints()`.
- **From the 2024 course:** no legacy project maps to this lesson. The old course had no 2D array
  free-response practice; the practice set, the homework's FRQ, both practice projects and the worked example
  are written for this course.

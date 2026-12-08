# Lesson 18 — Nested Loops

Unit 2 — Selection and Iteration · Lesson 18 of 43 · 60 minutes

## 1. Lesson Theme

A loop's body can hold any statement, including another loop. This hour the student puts a loop inside a
loop, and learns the one rule that makes them readable: **the inner loop runs all the way through, from its
start, for every single pass of the outer loop.** Rows and columns, every pair of letters, every start and end
of a substring — they're all a loop inside a loop.

The lesson turns on counting. With an inner bound that's a fixed number, the inner body runs outer × inner
times. When the inner bound is the **outer variable** — `j <= i` — each row is a different length, and the
count is 1 + 2 + 3 + … That shape is the setup for 2D arrays (lesson 34) and for both sorts (lesson 38), and
next lesson counts it properly.

The project is the **Number Pattern**: a triangle of numbers whose height the user chooses. Patterns make the
two loops visible: the outer loop is the rows, the inner loop is what goes on one row.

- **Comes from:** l15 (`for`, loop-variable scope), l16 (counting), l17 (`substring` windows).
- **Sets up:** l19 (counting how many times the inner body runs), l34 and l35 (2D arrays, row by row), l38
  (selection and insertion sort, whose inner loops depend on the outer variable).
- **Running threads:** **Predict → Observe → Explain** on a star count. **Boundaries**: every pattern tested
  with a height of 0 and 1.

## 2. Key Activity

**How many stars?** `PredictStars.java` has an outer loop `i` from 1 to 4 and an inner loop `j` from 1 to
`i`, printing one `*` per inner pass and a new line after each row. The student writes the total number of
stars and draws the shape before running. Students who multiply say 16. It prints 10, as a triangle: row 1
has 1 star, row 2 has 2, and so on, because the inner loop's bound grows with `i`.

Then they build `NumberPattern.java`.

The protected takeaway: **the inner loop restarts and runs to the end on every pass of the outer loop; when its
bound is the outer variable, each row is a different length.**

## 3. Tools & Materials

- **Tools:** VS Code and the terminal. Squared paper for drawing patterns.
- **Code files:** `code/PredictStars.java` (count and draw *before* running). `code/PredictGrid.java` belongs
  to the self-check. No starter: `NumberPattern.java` starts from an empty file. Reference versions in
  `solutions.md`.
- **Concept page:** `concepts.md` — how nested loops run, inner bounds that depend on the outer variable,
  printing a pattern row by row.
- **Board sketch:**

  ```
   for (int i = 1; i <= 4; i++) {          OUTER: one pass per ROW
       for (int j = 1; j <= i; j++) {      INNER: runs fully, every row
           System.out.print("*");          print: stays on the row
       }
       System.out.println();               println: AFTER the inner loop, ends the row
   }

     i   inner runs j = ...    row
     1   1                     *
     2   1 2                   **
     3   1 2 3                 ***
     4   1 2 3 4               ****      total 1 + 2 + 3 + 4 = 10
  ```

## 4. Learning Outcomes

By the end of the session the student can:

1. Say that the inner loop runs all the way through for every pass of the outer loop.
2. Count how many times the inner body runs when the inner bound is a number (outer × inner) and when it's the
   outer variable (1 + 2 + … ).
3. Print a pattern row by row, with `print` inside the inner loop and `println` after it.

## 5. Class Activities

A high-level map of the hour. Protect **the star-count prediction**: the count, not the picture, is what the
exam asks. Pattern-making absorbs the hour (curriculum S18 teacher risk): if it runs short, cut the second
pattern — part 2 of the build — never the prediction.

| Phase | Min | What happens | Purpose |
|---|---|---|---|
| Recap | 5 | Homework back: the overlapping `"aa"` count. Then: "print a 3 by 4 block of stars." Let them try with one loop, then show two. | The need for a loop inside a loop. |
| New concept | 10 | Board sketch. Trace a 3 by 4 block on the board: the outer variable, then every value the inner one takes, row by row. Where does `println` go, and what happens if it's inside the inner loop? Run both. | How nested loops run; `print` against `println`. |
| Predict → Observe → Explain | 12 | ✏️ The star count and the shape for `PredictStars.java`, as a four-option question (§7). Run it. The student explains why 10, not 16, and changes `j <= i` to `j <= 4` to see 16. | Inner bounds that depend on the outer variable. |
| Build | 23 | `NumberPattern.java`: read a height; row `r` prints `1` to `r`. Test heights 4, 1 and 0, drawing each first. Part 2: the same triangle with **one** counter that keeps going across rows (`1`, `2 3`, `4 5 6`, …), declared before both loops. | A pattern of the user's size; where a variable lives. |
| Reflection | 5 | Explain to me: in part 2, why does the counter have to be declared before the outer loop, and not inside it? | Teach-back on where variables live. |
| Homework brief | 5 | Walk `homework.md`; draw a height-3 pyramid on squared paper and count the spaces in front of each row. | They leave knowing exactly what to do. |

## 6. Differentiation Notes

**If the student is flying:**

- Ask for the triangle upside down — `1 2 3 4`, `1 2 3`, … — by changing only the inner loop's header.
- Ask how many times the inner body runs for height `n` in part 1, as a formula. (It's lesson 19's question.)
- Hand them `practice.md` project 1, *Palindromes inside a word* (first choice); project 2 is the times grid.

**If the student is struggling:**

- Cut: part 2 of the build (curriculum S18 teacher risk).
- Slow down on: **one row at a time.** Cover the outer loop with a hand, set `i` to 3, and ask what the inner
  loop alone prints. Then uncover it.
- Trace in a table with two columns, `i` and `j`, a row per inner pass, and a line under each finished row.
- **Never cut:** the star-count prediction and part 1 of the triangle.

## 7. Student Templates / Starter Materials

- **Pre-filled:** `PredictStars.java`, read-only. Show this question before opening the file:

  > How many stars does it print, and in what shape?
  >
  > A. 16, in a 4 by 4 square
  > B. 10, in a triangle, one star on the first row
  > C. 10, all on one line
  > D. 4, one on each row

  Key: **B**, checked on JDK 21. A ignores that the bound is `i`; C misses that `println` ends each row; D
  thinks the inner loop runs once per row.
- **Student writes:** ✏️ an answer letter and a drawing before running; `NumberPattern.java` from an empty
  file.
- **Convention reminder:** ✏️ marks something written down before running anything.

## 8. Teacher Prep Notes

- **Before class:** run `PredictStars.java` (four rows: `*` to `****`) and `PredictGrid.java` (`1 2 3 4 `,
  `2 4 6 8 `, `3 6 9 12 `).
- **Known gotchas:**
  1. **`println` inside the inner loop.** Every number lands on its own line. The row ends after the inner
     loop, not inside it.
  2. **Reusing `i` for the inner loop.** `for (int i …)` inside `for (int i …)` doesn't compile:
     `variable i is already defined`. Use `j`.
  3. **The counter declared inside the outer loop.** In part 2, it restarts at 1 every row and the pattern
     looks just like part 1.
  4. **Height 0.** Prints nothing at all — correct, and worth predicting.
- **Likely misconceptions:**
  1. *"The two loops take turns."* The inner loop finishes completely before the outer one moves on.
  2. *"Nested means multiply."* Only when the inner bound is fixed. `PredictStars.java` is the evidence.
  3. *"The inner variable remembers where it got to."* It starts again from its start value every row.
- **Language note:** say **"outer"** and **"inner"** loop, and **"row"** for one pass of the outer loop in a
  pattern. Avoid "the second loop", which sounds like one after the other.
- **From the 2024 course:** four projects feed this lesson.
  - Numbers 1 to 9 in a 3 by 3 grid (old L2 S5, `L2S5C`), **kept** as the starting point: its counter that
    keeps going across rows is part 2 of the build, now in a triangle whose height the user chooses.
  - Right triangle of stars (old L2 S5 homework, `L2S5H`), **kept** as `PredictStars.java`'s shape. Changes:
    the height is fixed at 4 so the file is a prediction, not an input program.
  - Centred pyramid (old L3 S1 homework, `L3S1H`), **kept** as the Pyramid Printer homework. Changes: the
    `Scanner` is closed; the hollow-square stretch is added.
  - Every palindrome inside a word (old L3 S7 extra, `L3S7E2`), **refined** into practice project 1. Changes:
    `charAt` and the two-index `while` loop become lesson 17's `reverse` and `equals`; pieces of one letter
    are left out; the stretch counts how many pieces are checked, which lesson 19 picks up.

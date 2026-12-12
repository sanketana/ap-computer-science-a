# Lesson 34 — 2D Arrays

Unit 4 — Data Collections · Lesson 34 of 43 · 60 minutes

## 1. Lesson Theme

A seating plan, a game board, a spreadsheet, an image: data with rows **and** columns. Java stores a grid as a
**2D array** — an array whose elements are themselves arrays, one per row. FRQ 4 is always a 2D array, so this
lesson and the next carry 6 free-response points.

Three ideas:

- **Creating one.** `new int[rows][cols]`, or an initialiser list of rows: `{{1, 2, 3}, {4, 5, 6}}`. The first
  size is always the rows. **`grid.length` is the number of rows; `grid[0].length` is the number of columns.**
  `grid[r][c]` is row `r`, column `c`. Unassigned elements hold the default, exactly as in lesson 28.
- **Two orders.** **Row-major**: the outer loop runs over rows, the inner over columns — reading a page line by
  line. **Column-major**: the outer loop runs over columns, the inner over rows. The element is still written
  `grid[r][c]` either way; only which loop is outside changes. Getting the bounds wrong is the lesson's bug:
  on a square grid nobody notices, and on a rectangle it crashes.
- **Enhanced `for` on a 2D array.** The outer loop gives **a whole row** (`int[] row`), and a second loop
  walks it. Like lesson 28's enhanced `for`, it reads but can't replace an element.

The project is the **Identity Matrix**, from the 2024 course: check whether a grid is an identity matrix (1s
down the main diagonal, 0s everywhere else), build an n × n one, and — time allowing — return a grid's
transpose, whose rows are the old grid's columns.

- **Comes from:** l18 (nested loops), l28 (arrays, indexes, default values, enhanced `for`), l29 (array
  algorithms).
- **Sets up:** l35 (row and column sums, searching a grid, neighbours, a grid of objects; Tic Tac Toe), l36
  (FRQ 4), l42 (the mock).
- **Running threads:** **Predict → Observe → Explain** in exam shape: the column-major print order. **Returns,
  doesn't print**: `gridToString` returns text, `transpose` returns a new grid.

## 2. Key Activity

**Which order?** `PredictColumnMajor.java` walks the grid `{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}` with the column
loop outside and the row loop inside, printing `grid[r][c]`. The student chooses from four options (§7) before
running. It prints `1 4 7 2 5 8 3 6 9`. Students who see `grid[r][c]` and expect `1 2 3 4…` haven't separated
*how an element is named* from *which order the loops visit them*. The explanation is a finger on the grid on
the board: the outer loop picks the column, the inner loop walks down it. Then the self-check's
`PredictBounds2D.java` shows the same loops on a 2 × 3 grid with the bounds swapped — `1 2 4 5`, then a crash —
which is why the bounds must come from the right `length`.

The protected takeaway: **`grid.length` is the rows and `grid[0].length` is the columns; the outer loop decides
the order (rows outside: row-major; columns outside: column-major); the element is always `grid[r][c]`; and an
enhanced `for` over a 2D array gives one row at a time.**

## 3. Tools & Materials

- **Tools:** VS Code and the terminal.
- **Code files:** `code/PredictColumnMajor.java` (the key prediction) and `code/PredictBounds2D.java` (the
  self-check). No starter for `IdentityMatrix.java`; the reference version is in `solutions.md`.
- **Concept page:** `concepts.md` — creating a 2D array, rows and columns, row-major and column-major order,
  enhanced `for` on a 2D array, and the bounds mistake.
- **Board sketch:**

  ```
   int[][] grid = new int[2][3];          2 rows, 3 columns, all 0
                    c=0  c=1  c=2
          r=0   [   1    2    3  ]        grid.length     -> 2   (rows)
          r=1   [   4    5    6  ]        grid[0].length  -> 3   (columns)
                                          grid[1][2]      -> 6   (row 1, column 2)

   ROW-MAJOR                              COLUMN-MAJOR
   for (int r = 0; r < grid.length; r++)       for (int c = 0; c < grid[0].length; c++)
     for (int c = 0; c < grid[0].length; c++)    for (int r = 0; r < grid.length; r++)
       ... grid[r][c] ...    1 2 3 4 5 6           ... grid[r][c] ...    1 4 2 5 3 6

   for (int[] row : grid)          <- each element of a 2D array is a ROW
     for (int value : row)
  ```

## 4. Learning Outcomes

By the end of the session the student can:

1. Create a 2D array with `new` or an initialiser list, and say what `grid.length`, `grid[0].length` and
   `grid[r][c]` each give.
2. Traverse a grid in row-major and column-major order, and predict the order of the elements.
3. Traverse a grid with nested enhanced `for` loops, and say why the outer variable is an `int[]`.
4. Write methods that check, build and transform a grid, returning their results.

## 5. Class Activities

A high-level map of the hour. Protect **the column-major prediction** and **`isIdentity`**. Swapping rows and
columns in the loop bounds is the risk (curriculum S34 teacher risk): every loop the student writes today is
checked on a rectangle, not only on a square. The transpose is cut to the homework first.

| Phase | Min | What happens | Purpose |
|---|---|---|---|
| Recap | 7 | Homework back: the timed `removeUnderAge` answer. Mark points 1 and 5 together, tracing the example through it (Tom and Max are next to each other on purpose); the teacher marks points 2–4 after class, and lost points go in the error log. Then: "Lists and arrays are one row. What's data with rows *and* columns?" | The FRQ 3 log, then from a line to a grid. |
| New concept | 12 | Board sketch, top: `new int[2][3]`, the picture, `length` and `[0].length` read aloud, `grid[1][2]`. Then an initialiser list. Then row-major: the student writes the nested loop and prints the 2 × 3 grid, one row per line. Then the enhanced `for` version. | Making and walking a grid. |
| Predict → Observe → Explain | 8 | ✏️ `PredictColumnMajor.java`, as a four-option question (§7). Run it. The student explains `1 4 7…` with a finger on the board's grid. Then they change the grid to 2 × 3 and run again: the bounds still work, because they come from the right `length`. | The two orders, and where bounds come from. |
| Build | 20 | `IdentityMatrix.java` from an empty file: `isIdentity(int[][])` — square first, then every element against `r == c`; `identity(int n)` building a new grid; `gridToString` returning the grid as text. `main` checks three grids (an identity, a near miss, a 2 × 3) and prints `identity(4)`. If time: `transpose`, tested on the 2 × 3. | The Identity Matrix. |
| Reflection | 8 | Explain to me: "Why does `isIdentity` check `grid.length == grid[0].length` first? What would the loops do on a 2 × 3 grid without it?" Then: "When you write a nested loop, how do you choose which `length` goes in which loop?" | Square versus rectangle; bounds from `length`. |
| Homework brief | 5 | Walk `homework.md`: the multiplication grid, then the `Matrix` class's transpose; stretch, a symmetric-matrix check. | They leave knowing exactly what to do. |

## 6. Differentiation Notes

**If the student is flying:**

- Add `isDiagonal` (zeros everywhere off the main diagonal, anything on it) and `trace` (the sum of the main
  diagonal) — each one loop, not two.
- Ask: "`int[][] copy = grid;` then `copy[0][0] = 9;` — what's in `grid[0][0]`?" (9: lesson 24's aliasing. A 2D
  array is an object holding references to row objects.)
- Hand them `practice.md` project 1, *Matrix Add and Subtract* (first choice): two grids combined element by
  element, with a size check. Project 2 flips and inverts a greyscale image.

**If the student is struggling:**

- Cut: `transpose` (it's homework anyway) and the enhanced-`for` version of the printing.
- Slow down on: **`r` and `c`.** Always name the loop variables `r` and `c`, never `i` and `j`, and label the
  board's picture with them. Say "row r, column c" every time `grid[r][c]` is written.
- Draw every grid as a box of boxes before coding anything with it.
- **Never cut:** the column-major prediction and `isIdentity`.

## 7. Student Templates / Starter Materials

- **Pre-filled:** `PredictColumnMajor.java` and `PredictBounds2D.java`, read-only until each prediction is
  written. Show this question before running `PredictColumnMajor.java`:

  > `grid` is `{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}`. What does this print?
  >
  > ```java
  > for (int c = 0; c < grid[0].length; c++) {
  >     for (int r = 0; r < grid.length; r++) {
  >         System.out.print(grid[r][c] + " ");
  >     }
  > }
  > ```
  >
  > A. `1 4 7 2 5 8 3 6 9`
  > B. `1 2 3 4 5 6 7 8 9`
  > C. `1 5 9`
  > D. An `ArrayIndexOutOfBoundsException`

  Key: **A**, checked on JDK 21. B reads `grid[r][c]` and assumes row-major whatever the loops say. C thinks `r`
  and `c` move together, one step each time. D thinks putting the column loop outside breaks the bounds — on
  this square grid nothing can go out of range. `PredictBounds2D.java` prints `1 2 4 5 ` and then stops with
  `ArrayIndexOutOfBoundsException: Index 2 out of bounds for length 2`.
- **Student writes:** ✏️ an answer letter, and `PredictBounds2D`'s output, before running; `IdentityMatrix.java`
  from an empty file.
- **Convention reminder:** ✏️ marks something written down before running anything.

## 8. Teacher Prep Notes

- **Before class:** run both predict files from `code/`, and the reference `IdentityMatrix` from
  `solutions.md`: `true false false false`, then the 4 × 4 identity, `true true`, and the 3 × 2 transpose.
  Have the lesson 33 homework and the 5-point guide from lesson 33's `solutions.md` ready for the recap.
- **Known gotchas:**
  1. **Swapped bounds.** `r < grid[0].length` with `c < grid.length`. Silent on a square, a crash or missed
     elements on a rectangle. Test every loop on a 2 × 3.
  2. **`grid[0].length` on an empty grid.** `new int[0][0]` has no row 0, so `grid[0]` throws. The 2024 checker
     crashed here; `isIdentity` checks `grid.length == 0` first (and `||` short-circuits, lesson 13).
  3. **`for (int x : grid)`.** `incompatible types: int[] cannot be converted to int`. The outer variable is a
     row: `int[] row`.
  4. **Changing an element through the enhanced `for`.** `for (int v : row) { v = v * 10; }` changes nothing in
     the grid — `v` is a copy (lesson 28). Assigning through `row[0] = 99;` does change it: `row` is a reference
     to the real row.
  5. **`new int[n][n]` already holds 0s.** `identity` only needs to set the diagonal.
  6. **The transpose's size.** A 2 × 3 grid's transpose is 3 × 2: `new int[grid[0].length][grid.length]`. Using
     the old grid's dimensions works on a square and crashes on a rectangle — the 2024 `Matrix` class's bug.
- **Likely misconceptions:**
  1. *"`grid[r][c]` is x then y."* It's row then column — y then x, if anything. Never say x and y.
  2. *"A 2D array is a table Java stores as a table."* It's an array of row arrays; that's why `grid[0].length`
     works and why the enhanced `for` gives rows.
  3. *"Column-major needs `grid[c][r]`."* The element is always `grid[r][c]`; only the loop order changes.
- **Language note:** say **"row r, column c"** for `grid[r][c]`, **"row-major"** and **"column-major"** for the
  two orders, and **"rectangular"** for grids where every row has the same length (all the exam uses).
- **From the 2024 course:** four projects feed this lesson.
  - Identity Matrix Checker (old L4 S3, `L4S3C`), **refined** into the Build. Changes: typed input is replaced
    by grids in `main`; a 0 × 0 grid crashed with `ArrayIndexOutOfBoundsException` and now returns `false`;
    building an n × n identity is added (the spine's task; the old one only checked); the transpose is added;
    printing becomes `gridToString`, which returns.
  - Multiplication Table (old L4 S3 homework, `L4S3H`), **refined** into homework task 1, Multiplication Grid.
    Changes: the labels were wrong (`3 x 1 = 6` on the second row — the label used the column but the product
    used both); `label` now takes both numbers from the cell's own row and column; the typed-in multiplier is
    dropped, so the grid is the times table itself; `columnTotal` is added as a column-major task.
  - Matrix Transpose (old L4 S4, `L4S4NC`), **refined** into homework task 2. Changes: transposing a non-square
    matrix crashed when printed, because the `rows` and `columns` fields weren't swapped — the class now keeps
    no separate counts and reads them from the array; `transpose` returns a new `Matrix` instead of changing
    this one; `print` becomes `toString`; the second top-level class in one file is split out; `isSymmetric`
    is the stretch.
  - Matrix Addition and Subtraction (old L4 S4 extra, `L4S4NE3`), **refined** into practice project 1. Changes:
    it didn't compile (a string literal broken across two lines); `add` and `subtract` return `null` for grids
    of different sizes instead of crashing; the Scanner was closed twice; multiplication is the stretch.

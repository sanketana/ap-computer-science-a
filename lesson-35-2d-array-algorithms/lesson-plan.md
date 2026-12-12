# Lesson 35 — 2D Array Algorithms

Unit 4 — Data Collections · Lesson 35 of 43 · 60 minutes

## 1. Lesson Theme

Lesson 34 walked a grid. Today the walks do work: the algorithms FRQ 4 asks for, on a grid of **objects**
rather than numbers, which is how FRQ 4 is usually set. It is also the course's largest build, and it draws on
all four units: a class with private state and a constructor (Unit 3), decisions and loops (Unit 2), String
methods (Unit 1), and a 2D array inside it (Unit 4).

Four algorithms, each a small change to lesson 34's loops:

- **A row or a column.** Fix `r` and walk `c` across, or fix `c` and walk `r` down — one loop, not two. Totals,
  counts and "are they all the same?" all work this way.
- **Searching a grid.** Both loops, and an `if` inside: count the matches, or return where the first one is.
- **Neighbours.** The cells above, below, left and right of `[r][c]` are `[r-1][c]`, `[r+1][c]`, `[r][c-1]`
  and `[r][c+1]` — and at an edge or a corner, some of them aren't there. **Check the position is on the grid
  before looking at it**: `r >= 0 && r < grid.length && c >= 0 && c < grid[0].length`, joined to the access by
  `&&` so the short-circuit protects it.
- **A 2D array of objects.** `new String[3][3]` is full of `null`, and calling a method on `null` throws.
  Fill the grid in the constructor, or test for `null` first. Then `board[r][c].equals("X")` and
  `garden[r][c].isWatered()` are method calls on one element, exactly like lesson 32's lists.

The project is **Tic Tac Toe**, the Unit 4 anchor: a `TicTacToe` class holding a 3 × 3 `String[][]` board
filled with `"-"`, a `play` method that refuses moves off the board or onto a taken square, `countInRow` and
`countInColumn`, and a `winner` method built from them. A `main` lets two people play, squares numbered 1 to 9.
The diagonals are the homework stretch if the class runs out of time.

- **Comes from:** l12–l13 (conditions, short-circuit), l21–l25 (classes, constructors, private state,
  methods), l29 (array algorithms), l32 (methods on the objects in a collection), l34 (2D arrays, both
  orders).
- **Sets up:** l36 (FRQ 4), l42 (the mock's FRQ 4 and its 2D array questions).
- **Running threads:** **Predict → Observe → Explain** in exam shape: a neighbour count at a corner with no
  bounds check. **Returns, doesn't print**: `winner` returns a String; `toString` returns the board.
  **Projects grow**: lesson 34's grid printing becomes the board's `toString`.

## 2. Key Activity

**Crash or count?** `PredictCorner.java` counts the neighbours of the corner cell `[0][0]` that hold 1,
looking up, down, left and right, with no bounds checks. The student chooses from four options (§7) before
running. It stops at the first check with `ArrayIndexOutOfBoundsException: Index -1 out of bounds for length 3`.
Students who come from Python often choose `2`: in Python, index `-1` quietly means the last row. In Java there
is no row −1, and nothing is ever looked at. The fix is written straight away, as a helper —
`isInside(grid, r, c)` — joined to each access with `&&`, and the same corner then gives the right count, 2.

The protected takeaway: **to total a row or a column, fix one index and loop the other; to look at a neighbour,
check it's on the grid first, in the same condition, with `&&`; and a 2D array of objects starts full of
`null`, so fill it before calling methods on its elements.**

## 3. Tools & Materials

- **Tools:** VS Code and the terminal.
- **Code files:** `code/PredictCorner.java` (the key prediction) and `code/PredictNullCell.java` (the
  self-check). No starter for `TicTacToe.java`; the reference version is in `solutions.md`.
- **Concept page:** `concepts.md` — one row and one column, searching, neighbours and bounds, grids of
  objects, and a worked example on a grid of `Plot` objects.
- **Board sketch:**

  ```
            c-1    c    c+1
     r-1          [ ]               on the grid?
     r     [ ]   [r,c]   [ ]        r >= 0 && r < grid.length && c >= 0 && c < grid[0].length
     r+1          [ ]

   if (isInside(grid, r - 1, c) && grid[r - 1][c] == 1)     <- && stops before the access

   ROW r:     for (int c = 0; c < grid[0].length; c++)  ... grid[r][c] ...    (r fixed)
   COLUMN c:  for (int r = 0; r < grid.length; r++)     ... grid[r][c] ...    (c fixed)

   String[][] board = new String[3][3];     <- 9 x null.  board[0][0].equals("X") -> NullPointerException
  ```

## 4. Learning Outcomes

By the end of the session the student can:

1. Total or count along one row or one column of a grid with a single loop.
2. Search a whole grid for a value or an object, counting matches or returning a position.
3. Check a cell's neighbours with a bounds test before every access, and explain why the order of the test and
   the access matters.
4. Write a class that holds a 2D array of objects, fills it in the constructor, and calls methods on its
   elements.

## 5. Class Activities

A high-level map of the hour. Protect **the `PredictCorner` prediction** and **`play` and `winner` for rows and
columns**. This is the course's largest build: the diagonals and the interactive `main` are what give way, in
that order — both have a place in the homework.

| Phase | Min | What happens | Purpose |
|---|---|---|---|
| Recap | 5 | Homework back: `columnTotal(grid, 4)` is 275, and the transpose's size — `new int[cols][rows]`. Then: "Lesson 34 visited every cell. What if you only want one row?" | From every cell to some cells. |
| New concept | 10 | Board sketch, bottom half first: one row (`r` fixed), one column (`c` fixed), on a 3 × 4 grid the student writes and runs. Then searching: both loops, an `if`, a count. Then a `String[][]` made with `new`, and the student prints `board[0][0]`: `null`. | The algorithms, and objects in a grid. |
| Predict → Observe → Explain | 8 | ✏️ `PredictCorner.java`, as a four-option question (§7). Run it; read `Index -1` aloud. The student writes `isInside`, puts it in front of each access with `&&`, and runs it again: 2. Then they swap the order (access first, then `isInside`) and run it: the crash is back. | Bounds before access. |
| Build | 25 | `TicTacToe.java` from an empty file. Fields: the board, whose turn, the number of moves. The constructor fills the board with `"-"`. `play(row, col)`: refuse off the board or a taken square, otherwise place and pass the turn. `countInRow`, `countInColumn`. `winner()`: `"X"`, `"O"`, `"draw"` or `"none"`, from the counts. `toString`. Then `main` for two players, squares 1 to 9: `(slot - 1) / 3` and `(slot - 1) % 3`. | The Tic Tac Toe anchor. |
| Reflection | 7 | Explain to me: "Why does the constructor fill the board with `"-"`? What would `play` do on a board of `null`s?" Then: "Where in your class is a bounds check, and what would happen without it?" | Objects start null; bounds protect accesses. |
| Homework brief | 5 | Walk `homework.md`: Row Averages and the Spiral Matrix; stretch, the diagonal wins (if not finished in class). | They leave knowing exactly what to do. |

## 6. Differentiation Notes

**If the student is flying:**

- Add `emptyNeighbours(int row, int col)`: how many of the up-to-eight squares around a square are still `"-"`,
  with a bounds check for each. A corner has 3 neighbours, an edge 5, the centre 8.
- Ask: "Your `winner` only works on 3 × 3. What would you change to play on 4 × 4, four in a row?" (Nothing, if
  every loop is bounded by `board.length` and a win is `count == board.length` — the reference does this.)
- Hand them `practice.md` project 1, *Rotting Oranges* (first choice): neighbours with bounds checks, round
  after round, until nothing changes. Project 2 is a maze game on a grid of Strings; project 3 rotates a
  matrix in place.
- One more, from the 2024 course, if they finish a practice project: the **Celebrity Finder** on a
  "who knows whom" grid (reference in `solutions.md` §6).

**If the student is struggling:**

- Cut: the diagonals (homework stretch) and the interactive `main` — test with `play` calls written into
  `main` instead, and print `winner()` after each.
- Slow down on: **the bounds check.** Write it once as `isInside` and reuse it; don't let them write the four
  comparisons inline four times.
- Draw the board as a 3 × 3 picture labelled with `r` and `c`, and the slot numbers 1–9 in the same picture, so
  `(slot - 1) / 3` and `% 3` can be checked by eye.
- **Never cut:** the `PredictCorner` prediction, and `play` with `winner` for rows and columns.

## 7. Student Templates / Starter Materials

- **Pre-filled:** `PredictCorner.java` and `PredictNullCell.java`, read-only until each prediction is written.
  Show this question before running `PredictCorner.java`:

  > `grid` is `{{0, 1, 0}, {1, 0, 0}, {0, 0, 1}}`, and `r` and `c` are both 0. The code checks `grid[r - 1][c]`,
  > then `grid[r + 1][c]`, then `grid[r][c - 1]`, then `grid[r][c + 1]`, adding 1 to `count` for each that
  > holds 1, and then prints `count`. What happens?
  >
  > A. It prints `2`
  > B. It throws an `ArrayIndexOutOfBoundsException` naming index 3
  > C. It throws an `ArrayIndexOutOfBoundsException` naming index -1
  > D. It prints `1`

  Key: **C**, checked on JDK 21. A treats off-grid cells as "not counted" — or uses Python's rule, where index
  −1 means the last row; Java has no such rule. B checks the wrong edge: `r + 1` and `c + 1` are 1, which exist.
  D counts only one of the two real neighbours. `PredictNullCell.java` stops with a `NullPointerException`
  before printing anything.
- **Student writes:** ✏️ an answer letter, and what `PredictNullCell` does, before running; `TicTacToe.java`
  from an empty file.
- **Convention reminder:** ✏️ marks something written down before running anything.

## 8. Teacher Prep Notes

- **Before class:** run both predict files from `code/`, and play the reference `TicTacToe` from
  `solutions.md` through a win, a draw, a taken square and a bad input (`x`, `12`, an empty line).
- **Known gotchas:**
  1. **The bounds check after the access.** `grid[r - 1][c] == 1 && isInside(grid, r - 1, c)` still crashes:
     `&&` stops at the first false, so the check must come first.
  2. **`board[r][c] == "X"`.** Strings are compared with `equals` (lesson 9). Here `==` often seems to work,
     because the same literal is reused, and then fails on a String read from input. Use `equals` every time.
  3. **A board of `null`s.** `new String[3][3]` without the constructor's fill: the first `equals` throws a
     `NullPointerException`. The message names the array access.
  4. **`play` that changes the turn on a refused move.** Return `false` *before* changing anything.
  5. **Slot to row and column.** Squares 1–9: row `(slot - 1) / 3`, column `(slot - 1) % 3`. Forgetting the
     `- 1` puts square 3 in row 1.
  6. **The draw check before the win check.** On the ninth move, a winning move is reported as a draw. Check
     both players for a win first.
- **Likely misconceptions:**
  1. *"A row total needs two loops."* One loop; the row index is fixed.
  2. *"Java skips an index that doesn't exist."* It throws. Python's negative indexes don't exist in Java.
  3. *"An array of Strings starts as empty Strings."* It starts as `null`. `""` is a String; `null` is no
     object at all.
- **Language note:** say **"neighbour"** for the cells above, below, left and right (and **"the eight
  around"** when diagonals count too), **"on the grid"** for the bounds test, and **"fill"** for setting every
  element in the constructor.
- **From the 2024 course:** seven projects feed this lesson.
  - Tic Tac Toe (`Hero1TicTacToe`), **refined** into the Build. Changes: the board was a 1D `String[9]` with
    the eight winning lines listed in a `switch`; it's now a 3 × 3 `String[][]` inside a class, and rows,
    columns and diagonals are found by loops; `try`/`catch`, `continue`, `Arrays.asList` and static fields are
    gone; a non-number input used to loop forever (the bad token was never consumed) — input is now read as a
    whole line and checked with `"123456789".indexOf`; the squares show `"-"` instead of their numbers.
  - Row Average Calculator (old L4 S3 extra, `L4S3E`), **kept** as homework task 1. Changes: one class with a
    header comment, the printing helpers folded into `main`, and `rowAverages` and `bestRow` made `public`.
  - Spiral Matrix (old L6 S11 homework, `L6S11H`), **refined** into homework task 2. Changes: `while (true)`
    with `break`s becomes `while (top <= bottom && left <= right)` with two `if`s; the method returns the
    spiral as an `int[]` instead of printing it; tested on rectangles, a single row and a single column.
  - Rotting Oranges (old L5 S4, `L5S4C`), **refined** into practice project 1. Changes: `while (true)` with
    `break` becomes a loop that runs while the number of fresh oranges goes down; the grid size is read from
    the array instead of constants; each minute builds a new grid instead of numbering cells by round; the
    caller's grid is no longer changed; `stillFresh` is the stretch.
  - Directional Movement Game (old L6 S7 homework, `L6S7H`), **refined** into practice project 2, Maze Game.
    Changes: the player never actually moved on the grid and the obstacles were ignored — the player's
    position is now drawn on the grid and walls block moves; `enum`, `switch`, `char`, `?:` and `continue`
    are gone; the maze is built from Strings, so it's the same every run; the fog of war is the stretch.
  - Rotate Matrix (old L5 S2, `L5S2C1`), **kept** as practice project 3. Changes: one class with a header
    comment, a named `offset` for the repeated `i - first`, and `rotatedCopy` for rectangles as the stretch.
  - Celebrity Finder (old L5 S1 homework, `L5S1H`), **refined** into the §6 extra. Changes: an empty party
    returned 0 (person 0 as the celebrity) and now returns −1; the separate size parameter is gone, read from
    the array instead.

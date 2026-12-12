# Homework — Lesson 35

## 1. Row Averages

Write `RowAverages.java`. `main` reads a 3 × 3 grid of whole numbers from the keyboard, row by row, and then
uses two methods:

```java
public static double[] rowAverages(int[][] grid)   // one average per row
public static int bestRow(double[] averages)       // the index of the highest; the first if two tie
```

Print each row's average and the **number** (1, 2 or 3) of the row with the highest average. For the input
`5 -2 8 7 7 7 0 0 21`:

```
Row 1: 3.6666666666666665
Row 2: 7.0
Row 3: 7.0
Highest average: row 2
```

Rows 2 and 3 tie, and the first wins. Make sure the averages are `double`s: `(5 + -2 + 8) / 3` as `int`s is 3.

## 2. Spiral Matrix

Write `Spiral.java` with

```java
public static int[] spiralOrder(int[][] grid)
```

which **returns** every element of the grid in spiral order — along the top row, down the right column, back
along the bottom row, up the left column, and then round again inside — in a new `int[]`.

```
 1  2  3  4  5
16 17 18 19  6          1 2 3 4 ... 25
15 24 25 20  7    ->
14 23 22 21  8
13 12 11 10  9
```

Keep four variables for the edges that are left — `top`, `bottom`, `left`, `right` — and move each one in after
you've used it. Loop **while `top <= bottom && left <= right`**. Test on these too, each of which should come out
as 1, 2, 3, … in order:

```
 1  2  3  4        1 2        1 2 3        1
10 11 12  5        8 3                     2
 9  8  7  6        7 4                     3
                   6 5
```

The single row and the single column are where most spirals print some numbers twice. An empty grid
(`new int[0][0]`) should give an empty array.

## 3. Stretch — diagonal wins

If your Tic Tac Toe doesn't spot a diagonal win yet, add `countOnDownDiagonal(String mark)` (top-left to
bottom-right) and `countOnUpDiagonal(String mark)` (top-right to bottom-left), one loop each, and use them in
`winner`. Use `board.length` everywhere instead of 3. Then play two games to test them: X taking squares 1, 5
and 9, and X taking 3, 5 and 7.

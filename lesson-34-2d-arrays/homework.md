# Homework — Lesson 34

## 1. Multiplication Grid

Write `TimesGrid.java` with three methods:

```java
public static int[][] timesGrid(int rows, int cols)      // grid[r][c] is (r + 1) * (c + 1)
public static String label(int[][] grid, int r, int c)   // e.g. "3 x 4 = 12" for [2][3]
public static int columnTotal(int[][] grid, int c)        // the sum of one column
```

In `main`, make a 10-row, 5-column grid and print it row by row, with a tab (`"\t"`) after each number. Then
print three labels and two column totals:

```
label(grid, 2, 3)     ->  3 x 4 = 12
label(grid, 1, 0)     ->  2 x 1 = 2
label(grid, 9, 4)     ->  10 x 5 = 50
columnTotal(grid, 0)  ->  55
```

Both numbers in a label must come from the cell's own row and column. Work out `columnTotal(grid, 4)` on paper
before you run it.

## 2. Transpose a matrix

Write a class `Matrix.java` that holds an `int[][]`:

```java
public Matrix(int[][] values)
public int getRows()
public int getColumns()
public Matrix transpose()      // a NEW Matrix; this one is unchanged
public String toString()       // one line per row, numbers separated by spaces
```

The transpose's rows are this matrix's columns: a 2 × 3 matrix becomes 3 × 2. Don't keep the number of rows
and columns in fields of their own — read them from the array whenever you need them. Test with

```
1 2 3            1 4
4 5 6    ->      2 5
                 3 6
```

and check that `getRows()` and `getColumns()` of the transpose are 3 and 2, and that transposing twice gives
back the original.

## 3. Stretch — symmetric

Add `public boolean isSymmetric()`: true if the matrix is square and every element equals its mirror image
across the main diagonal (`data[r][c] == data[c][r]`). A matrix is symmetric exactly when it equals its own
transpose — but write it without making a transpose. Can you check each pair only once?

```
2 7 1          2 7 1
7 5 0          7 5 0
1 0 9          1 3 9
 true           false
```

A 2 × 3 matrix is never symmetric.

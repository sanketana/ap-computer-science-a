# 2D Arrays

## The Idea

Some data has rows *and* columns: a cinema's seats, a game board, a spreadsheet of marks by student and test,
the pixels of an image. Java stores a grid as a **2D array**. Underneath, it's an array of arrays: an outer
array with one element per row, and each of those elements is itself an array — one row of values.

```java
int[][] grid = {
    {1, 2, 3},
    {4, 5, 6}
};
```

Two pairs of brackets in the type, two indexes to reach an element: `grid[1][2]` is **row 1, column 2** — the
6. The row always comes first.

## How It Works

### Making a grid

```java
int[][] seats = new int[4][6];            // 4 rows, 6 columns, every element 0
String[][] board = new String[3][3];      // 3 x 3, every element null
double[][] temps = {{21.5, 24.0}, {19.0, 22.5}};   // an initialiser list of rows
```

The first size is the number of rows, the second the number of columns. Unassigned elements hold the default
for their type, exactly as in lesson 28: `0`, `0.0`, `false`, or `null` for objects.

### Rows and columns

| expression | gives | for `seats` above |
|---|---|---|
| `seats.length` | the number of **rows** | 4 |
| `seats[0].length` | the number of **columns** (the length of row 0) | 6 |
| `seats[r]` | the whole of row `r`, an `int[]` | |
| `seats[r][c]` | the element in row `r`, column `c` | |
| `seats[seats.length - 1][seats[0].length - 1]` | the bottom-right element | `seats[3][5]` |

Every 2D array on the exam is **rectangular**: every row has the same length, so `grid[0].length` is the
column count for every row.

### Row-major order

The outer loop goes down the rows; the inner loop goes across one row. It's the order you read a page in.

```java
for (int r = 0; r < grid.length; r++) {
    for (int c = 0; c < grid[0].length; c++) {
        System.out.print(grid[r][c] + " ");
    }
    System.out.println();
}
```

For the 2 × 3 grid above: `1 2 3`, then `4 5 6` on the next line.

### Column-major order

The outer loop goes across the columns; the inner loop goes down one column.

```java
for (int c = 0; c < grid[0].length; c++) {
    for (int r = 0; r < grid.length; r++) {
        System.out.print(grid[r][c] + " ");
    }
}
```

`1 4 2 5 3 6`. The element is **still** `grid[r][c]` — row first. Only the order of the loops changed.

### Where the bounds come from

The loop over `r` stops at `grid.length`; the loop over `c` stops at `grid[0].length`. Whichever loop is
outside, `r` goes with `length` and `c` goes with `[0].length`. Swap them and a square grid hides the mistake,
while a rectangle crashes or skips elements. Always test on a rectangle.

### Enhanced `for` on a 2D array

```java
for (int[] row : grid) {
    for (int value : row) {
        System.out.print(value + " ");
    }
    System.out.println();
}
```

The outer loop's variable is an `int[]`: each element of a 2D array is a whole row. This is always row-major.
As in lesson 28, `value` is a copy: assigning to it changes nothing in the grid. Use it to read, count and
total; use indexes to change elements.

## Worked Example

Check whether a grid is an **identity matrix**: square, with 1 on the main diagonal (where `r == c`) and 0
everywhere else.

```
1 0 0      1 0 0      1 0 0
0 1 0      0 1 0      0 1 0
0 0 1      0 1 1
 yes         no         no (not square)
```

**The wrong turn:**

```java
public static boolean isIdentity(int[][] grid) {
    for (int r = 0; r < grid.length; r++) {
        if (grid[r][r] != 1) {
            return false;
        }
    }
    return true;
}
```

It only looks at the diagonal, so the middle grid — with a stray 1 below the diagonal — passes. And on a
2 × 3 grid it never notices the grid isn't square.

**The fix:** check the shape first, then every element.

```java
public static boolean isIdentity(int[][] grid) {
    if (grid.length == 0 || grid.length != grid[0].length) {
        return false;
    }
    for (int r = 0; r < grid.length; r++) {
        for (int c = 0; c < grid[0].length; c++) {
            if (r == c && grid[r][c] != 1) {
                return false;
            }
            if (r != c && grid[r][c] != 0) {
                return false;
            }
        }
    }
    return true;
}
```

`grid.length == 0` is checked first, so `grid[0]` is never reached on an empty grid — `||` stops as soon as
the left side is true (lesson 13). Building one is shorter, because a new `int[n][n]` is already all 0s:

```java
int[][] result = new int[n][n];
for (int i = 0; i < n; i++) {
    result[i][i] = 1;
}
```

## Vocabulary

| Term | Meaning |
|---|---|
| **2D array** | an array of arrays, used for a grid: `int[][]` |
| **row-major** | visiting every element of row 0, then row 1, and so on |
| **column-major** | visiting every element of column 0, then column 1, and so on |
| **rectangular** | every row has the same number of columns |
| **main diagonal** | the elements where the row equals the column: `grid[i][i]` |
| **transpose** | a new grid whose rows are the old grid's columns: `result[c][r] = grid[r][c]` |

## Common Mistakes

**`grid.length` used as the column count.** It's the rows. Columns are `grid[0].length`.

**Swapped loop bounds.** Silent on a square, wrong on a rectangle.

**Writing `grid[c][r]` for column-major.** The element is always `grid[r][c]`; change the loop order instead.

**`for (int x : grid)`.** Each element of `grid` is an `int[]`.

**Assigning to an enhanced-`for` variable.** It changes the copy, not the grid.

**`grid[0]` on an empty grid.** There's no row 0. Check `grid.length` first.

## Where This Shows Up

FRQ 4 is always a 2D array — usually of objects, walked row by row or column by column, with a count, a
total or a search (lessons 35 and 36). Multiple-choice questions give a nested loop and ask what it prints, or
which loop visits a given set of elements: the column-major order and the bounds mistake are favourites.
Outside the exam, images, spreadsheets, maps and game boards are all grids.

## Key Takeaways

- `new int[rows][cols]`; `grid[r][c]` is row `r`, column `c`.
- `grid.length` is the rows; `grid[0].length` is the columns.
- Row-major: rows outside. Column-major: columns outside. The element is `grid[r][c]` either way.
- `r` is bounded by `grid.length`, `c` by `grid[0].length` — test on a rectangle.
- An enhanced `for` over a 2D array gives one row at a time.

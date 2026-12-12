# Solutions — Lesson 34 (teacher only)

## 1. Multiplication Grid

```java
// Lesson 34 homework — Multiplication Grid: timesGrid fills a rows x cols grid with
// (row + 1) * (column + 1); label returns one cell written out as a sum, taking both numbers
// from the cell's own row and column; columnTotal adds one column.

public class TimesGrid {
    public static int[][] timesGrid(int rows, int cols) {
        int[][] grid = new int[rows][cols];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                grid[r][c] = (r + 1) * (c + 1);
            }
        }
        return grid;
    }

    /** Returns the cell at [r][c] as "a x b = product", for example "3 x 4 = 12" at [2][3]. */
    public static String label(int[][] grid, int r, int c) {
        return (r + 1) + " x " + (c + 1) + " = " + grid[r][c];
    }

    public static int columnTotal(int[][] grid, int c) {
        int total = 0;
        for (int r = 0; r < grid.length; r++) {
            total += grid[r][c];
        }
        return total;
    }

    public static void main(String[] args) {
        int[][] grid = timesGrid(10, 5);
        for (int[] row : grid) {
            for (int value : row) {
                System.out.print(value + "\t");
            }
            System.out.println();
        }
        System.out.println(label(grid, 2, 3));
        System.out.println(label(grid, 1, 0));
        System.out.println(label(grid, 9, 4));
        System.out.println(columnTotal(grid, 0) + " " + columnTotal(grid, 4));
    }
}
```

Output, checked on JDK 21:

```
1	2	3	4	5
2	4	6	8	10
3	6	9	12	15
4	8	12	16	20
5	10	15	20	25
6	12	18	24	30
7	14	21	28	35
8	16	24	32	40
9	18	27	36	45
10	20	30	40	50
3 x 4 = 12
2 x 1 = 2
10 x 5 = 50
55 275
```

`columnTotal(grid, 4)` is 5 × (1 + 2 + … + 10) = 5 × 55 = 275. The 2024 version's bug — a label built from the
column alone while the product used both — is exactly what `label` taking `r` and `c` prevents. Look for
`columnTotal` looping on `r < grid.length` with `c` fixed: a column-major walk of one column.

## 2. Transpose a matrix

`Matrix.java`, with the stretch:

```java
// Lesson 34 homework — Matrix: a class holding an int[][]. The number of rows and columns is
// always read from the array itself, so a transpose can't leave them out of date. transpose
// returns a new Matrix; the stretch, isSymmetric, checks whether a matrix equals its transpose.

public class Matrix {
    private int[][] data;

    /** Precondition: values has at least one row, and every row has the same length. */
    public Matrix(int[][] values) {
        data = values;
    }

    public int getRows() {
        return data.length;
    }

    public int getColumns() {
        return data[0].length;
    }

    public Matrix transpose() {
        int[][] result = new int[getColumns()][getRows()];
        for (int r = 0; r < getRows(); r++) {
            for (int c = 0; c < getColumns(); c++) {
                result[c][r] = data[r][c];
            }
        }
        return new Matrix(result);
    }

    /** Stretch: true if the matrix is square and data[r][c] == data[c][r] for every r and c. */
    public boolean isSymmetric() {
        if (getRows() != getColumns()) {
            return false;
        }
        for (int r = 0; r < getRows(); r++) {
            for (int c = r + 1; c < getColumns(); c++) {
                if (data[r][c] != data[c][r]) {
                    return false;
                }
            }
        }
        return true;
    }

    public String toString() {
        String text = "";
        for (int[] row : data) {
            for (int value : row) {
                text += value + " ";
            }
            text += "\n";
        }
        return text;
    }

    public static void main(String[] args) {
        Matrix m = new Matrix(new int[][] {{1, 2, 3}, {4, 5, 6}});
        Matrix t = m.transpose();
        System.out.print(m);
        System.out.print(t);
        System.out.println(t.getRows() + " x " + t.getColumns());
        System.out.print(t.transpose());

        Matrix s = new Matrix(new int[][] {{2, 7, 1}, {7, 5, 0}, {1, 0, 9}});
        Matrix n = new Matrix(new int[][] {{2, 7, 1}, {7, 5, 0}, {1, 3, 9}});
        System.out.println(s.isSymmetric() + " " + n.isSymmetric() + " " + m.isSymmetric());
    }
}
```

Output:

```
1 2 3 
4 5 6 
1 4 
2 5 
3 6 
3 x 2
1 2 3 
4 5 6 
true false false
```

The line to look for is `new int[getColumns()][getRows()]` — the sizes swapped. A student who writes
`new int[getRows()][getColumns()]` gets a correct answer on a square and an `ArrayIndexOutOfBoundsException`
on the 2 × 3. Keeping `rows` and `columns` as fields is the 2024 bug waiting to happen: if `transpose` changed
`data` in place, the fields would go stale. Reading them from the array removes the problem.

## 3. Stretch — symmetric

In §2's file. The inner loop starting at `c = r + 1` checks each pair above the diagonal once against its
mirror below; the diagonal itself always matches. A version that checks every `[r][c]` is correct too, just
twice the work. The square check comes first, or `data[c][r]` runs off a 2 × 3 grid.

## 4. Classwork — `IdentityMatrix.java` (reference)

```java
// Lesson 34 — Identity Matrix: isIdentity checks whether a grid is an identity matrix (square,
// 1 on the main diagonal, 0 everywhere else); identity builds an n x n one; transpose returns a
// new grid whose rows are the old grid's columns. gridToString returns the grid as text.

public class IdentityMatrix {
    /** True if grid is square, has 1 where row == column and 0 everywhere else. An empty grid is not. */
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

    /** Returns a new n x n identity matrix. Precondition: n >= 1. */
    public static int[][] identity(int n) {
        int[][] result = new int[n][n];
        for (int i = 0; i < n; i++) {
            result[i][i] = 1;
        }
        return result;
    }

    /** Returns a new grid with the rows and columns of grid swapped. Precondition: grid has at least one row. */
    public static int[][] transpose(int[][] grid) {
        int[][] result = new int[grid[0].length][grid.length];
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                result[c][r] = grid[r][c];
            }
        }
        return result;
    }

    /** Returns the grid as lines of numbers separated by spaces, one line per row. */
    public static String gridToString(int[][] grid) {
        String text = "";
        for (int[] row : grid) {
            for (int value : row) {
                text += value + " ";
            }
            text += "\n";
        }
        return text;
    }

    public static void main(String[] args) {
        int[][] a = {{1, 0, 0}, {0, 1, 0}, {0, 0, 1}};
        int[][] b = {{1, 0, 0}, {0, 1, 0}, {0, 1, 1}};
        int[][] c = {{1, 0, 0}, {0, 1, 0}};
        int[][] empty = new int[0][0];
        System.out.println(isIdentity(a) + " " + isIdentity(b) + " " + isIdentity(c) + " " + isIdentity(empty));

        int[][] four = identity(4);
        System.out.print(gridToString(four));
        System.out.println(isIdentity(four) + " " + isIdentity(transpose(four)));

        int[][] wide = {{1, 2, 3}, {4, 5, 6}};
        System.out.print(gridToString(transpose(wide)));
    }
}
```

Output:

```
true false false false
1 0 0 0 
0 1 0 0 
0 0 1 0 
0 0 0 1 
true true
1 4 
2 5 
3 6 
```

The four checks: an identity, a near miss with a stray 1 below the diagonal, a 2 × 3 grid, and an empty grid
(which crashed the 2024 checker). `transpose(four)` is still an identity — a quick sanity check that the
transpose leaves the diagonal alone.

## 5. Practice projects

**Matrix Add and Subtract (with the stretch):**

```java
// Lesson 34 practice — Matrix Add and Subtract: add and subtract return a new grid, or null if
// the two grids aren't the same size. The stretch, multiply, returns the matrix product, or null
// if a's column count isn't b's row count.

public class MatrixMath {
    public static boolean sameSize(int[][] a, int[][] b) {
        return a.length == b.length && a[0].length == b[0].length;
    }

    public static int[][] add(int[][] a, int[][] b) {
        if (!sameSize(a, b)) {
            return null;
        }
        int[][] result = new int[a.length][a[0].length];
        for (int r = 0; r < a.length; r++) {
            for (int c = 0; c < a[0].length; c++) {
                result[r][c] = a[r][c] + b[r][c];
            }
        }
        return result;
    }

    public static int[][] subtract(int[][] a, int[][] b) {
        if (!sameSize(a, b)) {
            return null;
        }
        int[][] result = new int[a.length][a[0].length];
        for (int r = 0; r < a.length; r++) {
            for (int c = 0; c < a[0].length; c++) {
                result[r][c] = a[r][c] - b[r][c];
            }
        }
        return result;
    }

    /** Stretch: result[r][c] is the sum of a[r][k] * b[k][c] over every k. */
    public static int[][] multiply(int[][] a, int[][] b) {
        if (a[0].length != b.length) {
            return null;
        }
        int[][] result = new int[a.length][b[0].length];
        for (int r = 0; r < a.length; r++) {
            for (int c = 0; c < b[0].length; c++) {
                int sum = 0;
                for (int k = 0; k < b.length; k++) {
                    sum += a[r][k] * b[k][c];
                }
                result[r][c] = sum;
            }
        }
        return result;
    }

    public static String gridToString(int[][] grid) {
        if (grid == null) {
            return "null\n";
        }
        String text = "";
        for (int[] row : grid) {
            for (int value : row) {
                text += value + " ";
            }
            text += "\n";
        }
        return text;
    }

    public static void main(String[] args) {
        int[][] a = {{1, 2, 3}, {4, 5, 6}};
        int[][] b = {{6, 5, 4}, {3, 2, 1}};
        int[][] c = {{1, 0}, {0, 1}, {2, 2}};
        System.out.print("A + B\n" + gridToString(add(a, b)));
        System.out.print("A - B\n" + gridToString(subtract(a, b)));
        System.out.print("B - A\n" + gridToString(subtract(b, a)));
        System.out.print("A + C\n" + gridToString(add(a, c)));
        System.out.print("A x C\n" + gridToString(multiply(a, c)));
        System.out.print("A x B\n" + gridToString(multiply(a, b)));
    }
}
```

Output:

```
A + B
7 7 7 
7 7 7 
A - B
-5 -3 -1 
1 3 5 
B - A
5 3 1 
-1 -3 -5 
A + C
null
A x C
7 8 
16 17 
A x B
null
```

A × C, row 0, column 0: 1·1 + 2·0 + 3·2 = 7. The inner `k` loop runs to `b.length` (equally `a[0].length`,
since they must match). The common bug is bounding `k` by `a.length`, which works only when `a` is square.

**Image Flip (with the stretch):**

```java
// Lesson 34 practice — Image Flip: a greyscale picture as an int[][] of brightness values, 0 to 255.
// flipHorizontal mirrors left to right, flipVertical top to bottom, invert turns light to dark;
// each returns a new grid. The stretch, crop, returns a rectangle cut from the picture.

public class ImageFlip {
    public static int[][] flipHorizontal(int[][] img) {
        int cols = img[0].length;
        int[][] result = new int[img.length][cols];
        for (int r = 0; r < img.length; r++) {
            for (int c = 0; c < cols; c++) {
                result[r][c] = img[r][cols - 1 - c];
            }
        }
        return result;
    }

    public static int[][] flipVertical(int[][] img) {
        int rows = img.length;
        int[][] result = new int[rows][img[0].length];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < img[0].length; c++) {
                result[r][c] = img[rows - 1 - r][c];
            }
        }
        return result;
    }

    public static int[][] invert(int[][] img) {
        int[][] result = new int[img.length][img[0].length];
        for (int r = 0; r < img.length; r++) {
            for (int c = 0; c < img[0].length; c++) {
                result[r][c] = 255 - img[r][c];
            }
        }
        return result;
    }

    /** Stretch: the height x width rectangle whose top-left corner is [top][left], or null if it doesn't fit. */
    public static int[][] crop(int[][] img, int top, int left, int height, int width) {
        if (top < 0 || left < 0 || height < 1 || width < 1
                || top + height > img.length || left + width > img[0].length) {
            return null;
        }
        int[][] result = new int[height][width];
        for (int r = 0; r < height; r++) {
            for (int c = 0; c < width; c++) {
                result[r][c] = img[top + r][left + c];
            }
        }
        return result;
    }

    public static String gridToString(int[][] grid) {
        if (grid == null) {
            return "null\n";
        }
        String text = "";
        for (int[] row : grid) {
            for (int value : row) {
                text += value + " ";
            }
            text += "\n";
        }
        return text;
    }

    public static void main(String[] args) {
        int[][] img = {
            {0, 50, 100, 150},
            {10, 60, 110, 160},
            {20, 70, 120, 255}
        };
        System.out.print("horizontal\n" + gridToString(flipHorizontal(img)));
        System.out.print("vertical\n" + gridToString(flipVertical(img)));
        System.out.print("invert\n" + gridToString(invert(img)));
        System.out.print("crop 1,1,2,2\n" + gridToString(crop(img, 1, 1, 2, 2)));
        System.out.print("crop 2,2,2,2\n" + gridToString(crop(img, 2, 2, 2, 2)));
        System.out.print("original\n" + gridToString(img));
    }
}
```

Output:

```
horizontal
150 100 50 0 
160 110 60 10 
255 120 70 20 
vertical
20 70 120 255 
10 60 110 160 
0 50 100 150 
invert
255 205 155 105 
245 195 145 95 
235 185 135 0 
crop 1,1,2,2
60 110 
70 120 
crop 2,2,2,2
null
original
0 50 100 150 
10 60 110 160 
20 70 120 255 
```

`cols - 1 - c` is lesson 29's reverse index, applied to each row. Students who flip **in place** with
`img[r][c] = img[r][cols - 1 - c]` overwrite the left half before copying it to the right, and get a
palindrome row (`150 100 100 150`) — and the "original" printed last is no longer the original. Building a new
grid avoids both.

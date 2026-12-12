# Practice — 2D Arrays

Two projects for when the Identity Matrix works and there's time left. Take either one.

## Practice Projects

### 1. Matrix Add and Subtract

Two grids of the same size are added by adding the elements in the same position, and subtracted the same
way. Write `MatrixMath.java` with

```java
public static boolean sameSize(int[][] a, int[][] b)
public static int[][] add(int[][] a, int[][] b)        // a new grid, or null if the sizes differ
public static int[][] subtract(int[][] a, int[][] b)   // a new grid, or null if the sizes differ
public static String gridToString(int[][] grid)        // "null" for a null grid
```

Test with

```
A = 1 2 3      B = 6 5 4      C = 1 0
    4 5 6          3 2 1          0 1
                                  2 2
```

printing A + B, A − B, B − A and A + C.

**The stretch:** `public static int[][] multiply(int[][] a, int[][] b)`. The product exists only when `a` has
as many columns as `b` has rows; it has `a`'s rows and `b`'s columns, and element `[r][c]` is the sum of
`a[r][k] * b[k][c]` for every `k`. That's three nested loops. Return `null` when the sizes don't fit.

**Done when:** A + B is all 7s; A − B is `-5 -3 -1` over `1 3 5`; B − A is its negative; A + C is `null`; and for
the stretch, A × C is `7 8` over `16 17`, and A × B is `null`.

### 2. Image Flip

A greyscale picture is a grid of brightness values from 0 (black) to 255 (white). Write `ImageFlip.java` with
methods that each **return a new grid** and leave the original alone:

```java
public static int[][] flipHorizontal(int[][] img)   // mirror left to right
public static int[][] flipVertical(int[][] img)     // mirror top to bottom
public static int[][] invert(int[][] img)           // every value v becomes 255 - v
```

Test on

```
 0  50 100 150
10  60 110 160
20  70 120 255
```

and print the original again at the end, to prove it hasn't changed.

**The stretch:** `public static int[][] crop(int[][] img, int top, int left, int height, int width)` returns the
`height` × `width` rectangle whose top-left corner is `img[top][left]`, or `null` if any of it would fall off
the picture.

**Done when:** the horizontal flip's first row is `150 100 50 0`; the vertical flip's first row is
`20 70 120 255`; the inverted grid's last value is `0`; the original prints unchanged; and for the stretch,
`crop(img, 1, 1, 2, 2)` is `60 110` over `70 120`, and `crop(img, 2, 2, 2, 2)` is `null`.

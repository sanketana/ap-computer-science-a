# 2D Array Algorithms

## The Idea

Once you can walk a grid, most grid problems are a small change to the walk. Total one row: walk across it
and keep the row fixed. Find every cell that matches: walk the whole grid with an `if` inside. Look at the
cells around one cell: four positions, each one step away.

Two things make grids harder than lists. First, **edges**: a cell in the corner has only two neighbours, and
asking for one that isn't there crashes the program. Second, grids are often of **objects** — a board of
Strings, a garden of `Plot`s — and a new grid of objects is full of `null` until you fill it.

## How It Works

### One row, one column

To walk along row `r`, keep `r` fixed and loop over the columns. To walk down column `c`, keep `c` fixed and
loop over the rows. One loop each, not two.

```java
int rowTotal = 0;
for (int c = 0; c < grid[0].length; c++) {
    rowTotal += grid[r][c];          // r never changes
}

int colTotal = 0;
for (int r = 0; r < grid.length; r++) {
    colTotal += grid[r][c];          // c never changes
}
```

A row is bounded by the number of columns; a column is bounded by the number of rows. The same shape counts
matches, finds the largest, or checks whether every element is the same.

The main diagonal needs one loop too: `grid[i][i]`. The other diagonal of a square grid is
`grid[i][grid.length - 1 - i]`.

### Searching a grid

Both loops, and an `if` inside. Count the matches, or return as soon as you find one:

```java
public static boolean contains(int[][] grid, int target) {
    for (int r = 0; r < grid.length; r++) {
        for (int c = 0; c < grid[0].length; c++) {
            if (grid[r][c] == target) {
                return true;
            }
        }
    }
    return false;
}
```

The `return false` goes after both loops: only once every cell has been checked do you know it isn't there.

### Neighbours, and staying on the grid

The four neighbours of `[r][c]`:

```
            [r-1][c]
[r][c-1]    [r][c]     [r][c+1]
            [r+1][c]
```

At an edge, some of these don't exist. `grid[-1][0]` throws an `ArrayIndexOutOfBoundsException` — Java has no
negative indexes. So before looking at any neighbour, check it's **on the grid**:

```java
public static boolean isInside(int[][] grid, int r, int c) {
    return r >= 0 && r < grid.length && c >= 0 && c < grid[0].length;
}
```

and put the check **first**, joined to the access with `&&`:

```java
if (isInside(grid, r - 1, c) && grid[r - 1][c] == 1) {
    count++;
}
```

`&&` stops as soon as its left side is false (lesson 13), so the access on the right only runs when the cell
exists. Written the other way round — access first — it still crashes.

### Grids of objects

```java
String[][] board = new String[3][3];
```

This makes nine places for Strings, and every one of them holds `null`, not `""`. Calling a method on `null`
throws a `NullPointerException`:

```java
board[0][0].equals("X")     // NullPointerException
```

So a class that holds a grid of objects **fills it in its constructor**:

```java
for (int r = 0; r < board.length; r++) {
    for (int c = 0; c < board[0].length; c++) {
        board[r][c] = "-";
    }
}
```

After that, each element is an object you can call methods on: `board[r][c].equals("X")`, or for a grid of
your own class, `plots[r][c].isWatered()`.

## Worked Example

A `Plot` has `getCrop()` and `isWatered()`. A `Garden` holds `private Plot[][] plots;`:

```
            c = 0              c = 1              c = 2
r = 0   bean, watered      pea, dry           kale, watered
r = 1   leek, dry          bean, watered      corn, watered
```

**Count the watered plots in column `c`.** Fix `c`, walk the rows, call the method on each element:

```java
public int wateredInColumn(int c) {
    int count = 0;
    for (int r = 0; r < plots.length; r++) {
        if (plots[r][c].isWatered()) {
            count++;
        }
    }
    return count;
}
```

Columns 0, 1 and 2 give 1, 1 and 2.

**Count the dry neighbours of `[r][c]`.** The wrong turn is to look at all four straight away:

```java
if (!plots[r - 1][c].isWatered()) { count++; }     // at r = 0: Index -1 out of bounds
```

The fix is a helper that checks the position first:

```java
private boolean isDry(int r, int c) {
    if (r < 0 || r >= plots.length || c < 0 || c >= plots[0].length) {
        return false;                  // off the grid: not a dry plot
    }
    return !plots[r][c].isWatered();
}

public int dryNeighbours(int r, int c) {
    int count = 0;
    if (isDry(r - 1, c)) { count++; }
    if (isDry(r + 1, c)) { count++; }
    if (isDry(r, c - 1)) { count++; }
    if (isDry(r, c + 1)) { count++; }
    return count;
}
```

| cell | above | below | left | right | dry neighbours |
|---|---|---|---|---|---|
| `[0][0]` bean | off the grid | leek, dry | off the grid | pea, dry | 2 |
| `[1][1]` bean | pea, dry | off the grid | leek, dry | corn, watered | 2 |
| `[0][2]` kale | off the grid | corn, watered | pea, dry | off the grid | 1 |

## Vocabulary

| Term | Meaning |
|---|---|
| **neighbour** | a cell one step up, down, left or right (sometimes the eight around, diagonals too) |
| **on the grid / in bounds** | `0 <= r < grid.length` and `0 <= c < grid[0].length` |
| **bounds check** | testing a position is on the grid before accessing it |
| **`null`** | no object at all; the starting value of every element in a new array of objects |
| **`NullPointerException`** | thrown when a method is called on `null` |
| **fill** | set every element of a grid, usually in the constructor |

## Common Mistakes

**Two loops for one row.** Fix the row index; loop the columns only.

**Bounding a column walk by `grid[0].length`.** A column has one element per row: `grid.length`.

**No bounds check at an edge.** `Index -1 out of bounds`. Check before every neighbour access.

**The bounds check after the access.** `grid[r-1][c] == 1 && isInside(...)` still crashes. Check first.

**A grid of objects left unfilled.** `NullPointerException` on the first method call.

**`==` on Strings in a grid.** `board[r][c] == "X"` compares references. Use `equals`.

**`return false` inside the loops of a search.** It gives up after the first cell. Return `false` only after
both loops.

## Where This Shows Up

FRQ 4 is a 2D array, usually of objects with accessor methods, and asks for a method like these: a total along
a row, a count of matching cells, or a check of the cells around one cell. Lesson 36 is FRQ 4 under time.
Multiple-choice questions ask what a neighbour loop does at an edge, or what's in a new grid of objects. Game
boards, maps, spreadsheets and image filters are all these same few walks.

## Key Takeaways

- One row: `r` fixed, loop `c` to `grid[0].length`. One column: `c` fixed, loop `r` to `grid.length`.
- Search: both loops, an `if`, and the "not found" answer after both loops.
- Neighbours: `[r±1][c]` and `[r][c±1]` — check each is on the grid first, joined with `&&`.
- A new grid of objects is full of `null`: fill it before calling methods.
- Strings in a grid are compared with `equals`.

# Solutions — Lesson 36 (teacher only)

## 1. The Unit 4 practice set

Every question is original. Each snippet was run on JDK 21 and the keyed answer is the actual output. The set
covers CED topics 4.1–4.13, the Unit 4 topics taught so far; 4.14–4.17 (searching, sorting, recursion) are in
the summative and the mock.

**Key:** 1 A · 2 B · 3 C · 4 D · 5 B · 6 A · 7 C · 8 D · 9 A · 10 B · 11 C · 12 A.

| Q | topic | correct | where the wrong options come from |
|---|---|---|---|
| 1 | 4.3 | `0 null` | B: every element read as `null`, numbers too; C: index 3 read as past the end of a length-4 array; D: arrays mistaken for local variables, which do need a value before use |
| 2 | 4.4 | `4 8` | A: the enhanced `for` read as changing the array (6, 10, 14, then + 1); C: the doubling counted, the `+= 1` missed; D: neither loop read as changing anything |
| 3 | 4.5 | `1 1 1 1 1` | A: a shift **left**, what the student may have meant; B: a shift right done properly, walking backwards; D: `a[i - 1]` read as reaching index −1 |
| 4 | 4.5 | `0` | A: the intended answer, if `max` had started at `temps[0]`; B: the minimum; C: the first element |
| 5 | 4.6 | `3[]` | A: `nextLine` read as the next line; C: `nextLine` read as the next token; D: the line ending read as a bad number |
| 6 | 4.7 | `154` | B: all of it read as String joining; C: all of it read as addition; D: a space invented between the parts |
| 7 | 4.8 | `[eel, fox]` | A: `set` read as inserting; B: `add(1, ...)` read as adding at the end; D: `remove(0)` missed |
| 8 | 4.10 | `[35, 80, 90]` | A: what was meant — 35 and 20 are skipped after each removal; B: only the first removal counted; C: the shrinking list read as breaking the loop |
| 9 | 4.11 | `3 5 0` | B: rows and columns swapped; C: `g[1][4]` read as `g[2][4]`; D: the last indexes given as the lengths |
| 10 | 4.12 | `362514` | A: row-major, both loops backwards; C: row-major with each row reversed; D: column-major left to right |
| 11 | 4.13 | `1` | A: the diagonal neighbour `[1][1]` counted too; B: the cell itself counted as well; D: the `&&` read as not protecting the access |
| 12 | 4.1 | A | B: `private` protects the data from other classes, not from being collected; C: less data, still not needed; D: still kept and still at risk |

Question 8 is lesson 32's forward-removal bug with a new list; question 4 is lesson 28's "start the maximum at
the first element". If either is missed, the error-log row should name the rule, not the question.

## 2. Mark it and log it

There's no single answer. Look for "why" entries that name a rule ("the first index is the row; `g.length`
counts rows") rather than an attitude ("rushed"). Questions 9–11 are lesson 34 and 35 in three forms; a
student who misses two of them should redo lesson 35's `PredictCorner` and lesson 34's column-major
prediction before lesson 42's mock.

## 3. Stretch — a second FRQ 4: `heaviestColumn`

**The exam answer** is the method alone:

```java
public int heaviestColumn()
{
    int bestCol = 0;
    int bestTotal = 0;
    for (int c = 0; c < shelves[0].length; c++)
    {
        int total = 0;
        for (int r = 0; r < shelves.length; r++)
        {
            total += shelves[r][c].getWeight();
        }
        if (total > bestTotal)
        {
            bestTotal = total;
            bestCol = c;
        }
    }
    return bestCol;
}
```

Starting `bestTotal` at 0 works because every weight is positive, so column 0's total is always more than 0.
Starting it at column 0's total, or at `Integer.MIN_VALUE`, is also correct.

**Runnable version:**

```java
// Lesson 36 homework — Crate: one crate on a warehouse shelf, with what's in it and its weight in kg.
// Given with the question; the student writes only Warehouse's heaviestColumn.

public class Crate {
    private String item;
    private int weight;

    public Crate(String item, int weight) {
        this.item = item;
        this.weight = weight;
    }

    public String getItem() {
        return item;
    }

    public int getWeight() {
        return weight;
    }

    public String toString() {
        return item + " " + weight;
    }

    public static void main(String[] args) {
        Crate c = new Crate("rice", 6);
        System.out.println(c + ": " + c.getItem() + ", " + c.getWeight() + " kg");
    }
}
```

```java
// Lesson 36 homework — Warehouse: shelves of crates in rows and columns. heaviestColumn returns the
// index of the column whose crates weigh the most in total; the first such column if two tie.

public class Warehouse {
    private Crate[][] shelves;

    public Warehouse(Crate[][] shelves) {
        this.shelves = shelves;
    }

    public int heaviestColumn() {
        int bestCol = 0;
        int bestTotal = 0;
        for (int c = 0; c < shelves[0].length; c++) {
            int total = 0;
            for (int r = 0; r < shelves.length; r++) {
                total += shelves[r][c].getWeight();
            }
            if (total > bestTotal) {
                bestTotal = total;
                bestCol = c;
            }
        }
        return bestCol;
    }

    public static void main(String[] args) {
        Crate[][] example = {
            {new Crate("rice", 2), new Crate("tea", 3), new Crate("flour", 6), new Crate("salt", 5)},
            {new Crate("oil", 4), new Crate("soap", 5), new Crate("sugar", 4), new Crate("lentils", 6)},
            {new Crate("pens", 1), new Crate("tape", 2), new Crate("glue", 3), new Crate("cups", 2)}
        };
        Warehouse w = new Warehouse(example);
        System.out.println("heaviestColumn: " + w.heaviestColumn());

        Crate[][] one = {{new Crate("box", 9)}};
        System.out.println("one crate: " + new Warehouse(one).heaviestColumn());
        Crate[][] tie = {{new Crate("a", 3), new Crate("b", 3)}, {new Crate("c", 3), new Crate("d", 3)}};
        System.out.println("all equal: " + new Warehouse(tie).heaviestColumn());
    }
}
```

**Scoring guide (6 points):**

| # | criterion | will not earn the point if |
|---|---|---|
| 1 | Accesses every element of `shelves`, column by column or otherwise, with no bounds error | the loops' bounds are swapped (`r < shelves[0].length`), or `shelves[c][r]` is used |
| 2 | Calls `getWeight()` on a `Crate` from the array | it's called on `shelves` or on a row; or never called |
| 3 | Starts a total for each column at 0 and adds every weight in that column to it | the total starts only once, before both loops; or a row is added up instead |
| 4 | Compares a column's total with the greatest total so far | the comparison is with the previous column only |
| 5 | Keeps the index of the column with the greatest total, the first one on a tie (algorithm) | `>=` is used, so a later column wins a tie; or the total is kept instead of the index |
| 6 | Returns the correct index, after every column has been considered (algorithm) | the return is inside the loop; the answer is printed; or a row's index is returned |

**Where it goes wrong** (each checked on JDK 21 against the example):

- **`>=` instead of `>`:** returns `3`. Columns 2 and 3 both total 13 and the later one wins. Point 5 is lost.
- **The total started once, before both loops:** returns `3`. The totals run on — 7, 17, 30, 43 — so the last
  column always "wins". Point 3 is lost, and usually 6. This is the one place where FRQ 3's rule (start the
  count once, before the loop) is wrong: each column needs its own total.
- **Rows instead of columns** (the outer loop over rows): returns `1`, the heaviest row (16, 19, 8). Points 1,
  3 and 6 are lost.

## 4. Classwork — the 2026 FRQ 4, timed

The question and its scoring guidelines are on AP Central (links in the plan's §3); no model answer is copied
here. Mark with the official guidelines on screen. The plan's §8 lists where answers to this question lose
each point; the two that matter most:

- **"All the same colour" decided early.** Ask the student to trace the question's own first example call
  through their code, writing down their flag (or count) after every space. A flag that goes back to `true`, or
  a `return` inside the loop, shows up within two spaces.
- **`board.length` bounding a row.** Ask what their code does on a board with 2 rows and 5 columns. If the
  answer is "it stops after 2 spaces", point 1 is lost, even though the question's example might pass.

Record the score out of 6, and the time the student stopped, at the top of their answer file. With it, the
four FRQ scores — lessons 20, 26, 33 and 36 — make the FRQ trend.

## 5. Practice projects

**Cinema Seats (with the stretch):**

```java
// Lesson 36 practice — Seat: one cinema seat, with its price and whether it's booked.

public class Seat {
    private int price;
    private boolean booked;

    public Seat(int price, boolean booked) {
        this.price = price;
        this.booked = booked;
    }

    public int getPrice() {
        return price;
    }

    public boolean isBooked() {
        return booked;
    }

    /** Books the seat and returns true; returns false, changing nothing, if it was already booked. */
    public boolean book() {
        if (booked) {
            return false;
        }
        booked = true;
        return true;
    }

    public String toString() {
        if (booked) {
            return "X";
        }
        return ".";
    }

    public static void main(String[] args) {
        Seat s = new Seat(200, false);
        System.out.println(s + " " + s.book() + " " + s + " " + s.book() + " " + s.getPrice());
    }
}
```

```java
// Lesson 36 practice — Cinema: a grid of Seat objects, built from a picture of the room ('X' booked,
// '.' free) and one price per row. FRQ 4 shapes: a row, a column, the whole grid, a run in a row.

public class Cinema {
    private Seat[][] seats;

    /** layout[r] is row r, one letter per seat; rowPrices[r] is the price of every seat in row r. */
    public Cinema(String[] layout, int[] rowPrices) {
        seats = new Seat[layout.length][layout[0].length()];
        for (int r = 0; r < seats.length; r++) {
            for (int c = 0; c < seats[0].length; c++) {
                boolean taken = layout[r].substring(c, c + 1).equals("X");
                seats[r][c] = new Seat(rowPrices[r], taken);
            }
        }
    }

    /** Books row, col and returns true; false if that seat is off the grid or already booked. */
    public boolean book(int row, int col) {
        if (row < 0 || row >= seats.length || col < 0 || col >= seats[0].length) {
            return false;
        }
        return seats[row][col].book();
    }

    public int freeInRow(int row) {
        int count = 0;
        for (int c = 0; c < seats[row].length; c++) {
            if (!seats[row][c].isBooked()) {
                count++;
            }
        }
        return count;
    }

    public int takingsForColumn(int col) {
        int total = 0;
        for (int r = 0; r < seats.length; r++) {
            if (seats[r][col].isBooked()) {
                total += seats[r][col].getPrice();
            }
        }
        return total;
    }

    public int takings() {
        int total = 0;
        for (Seat[] row : seats) {
            for (Seat s : row) {
                if (s.isBooked()) {
                    total += s.getPrice();
                }
            }
        }
        return total;
    }

    /** The first column c where seats c and c + 1 of the row are both free; -1 if there is none. */
    public int pairInRow(int row) {
        for (int c = 0; c < seats[row].length - 1; c++) {
            if (!seats[row][c].isBooked() && !seats[row][c + 1].isBooked()) {
                return c;
            }
        }
        return -1;
    }

    /** Stretch: the first column where n free seats sit side by side in the row; -1 if there is none. */
    public int blockInRow(int row, int n) {
        int run = 0;
        for (int c = 0; c < seats[row].length; c++) {
            if (seats[row][c].isBooked()) {
                run = 0;
            } else {
                run++;
                if (run == n) {
                    return c - n + 1;
                }
            }
        }
        return -1;
    }

    public String toString() {
        String result = "";
        for (int r = 0; r < seats.length; r++) {
            for (int c = 0; c < seats[0].length; c++) {
                result += seats[r][c];
            }
            result += "\n";
        }
        return result;
    }

    public static void main(String[] args) {
        String[] layout = {"X.XX", ".XX.", "XX.."};
        int[] prices = {150, 200, 250};
        Cinema hall = new Cinema(layout, prices);
        System.out.print(hall);
        System.out.println("Column 2 takings: " + hall.takingsForColumn(2));
        System.out.println("Column 0 takings: " + hall.takingsForColumn(0));
        System.out.println("Free in row 1: " + hall.freeInRow(1));
        System.out.println("Takings: " + hall.takings());
        System.out.println("Pair in rows 0, 1, 2: " + hall.pairInRow(0) + " " + hall.pairInRow(1) + " "
                + hall.pairInRow(2));
        System.out.println("book(0, 1): " + hall.book(0, 1) + ", again: " + hall.book(0, 1)
                + ", book(3, 0): " + hall.book(3, 0));
        System.out.println("Takings now: " + hall.takings());

        Cinema wide = new Cinema(new String[] {"..X...X..."}, new int[] {120});
        System.out.println("Blocks of 3, 4, 2: " + wide.blockInRow(0, 3) + " " + wide.blockInRow(0, 4) + " "
                + wide.blockInRow(0, 2));
    }
}
```

Output, checked on JDK 21:

```
X.XX
.XX.
XX..
Column 2 takings: 350
Column 0 takings: 400
Free in row 1: 2
Takings: 1350
Pair in rows 0, 1, 2: -1 -1 2
book(0, 1): true, again: false, book(3, 0): false
Takings now: 1500
Blocks of 3, 4, 2: 3 -1 0
```

`pairInRow` loops to `length - 1` so that `c + 1` stays on the grid. In `blockInRow`, a block of `n` that ends
at column `c` starts at `c - n + 1`. The bounds check in `book` must come before the access; `Seat.book()` does
the "already booked" check, so `Cinema` doesn't repeat it.

**Set an FRQ 4** — answers vary. Check the student's against the done-when list: it compiles, the example
grid isn't square, every criterion is decidable yes or no. An example of the kind of question to expect, with
its model answer:

> *Orchard.* `Tree` has `getKind()` (a `String`) and `getFruit()` (an `int`). `Orchard` has
> `private Tree[][] trees;`, with no null elements. Write `countLoneTrees(String kind)`: how many trees of that
> kind have no tree of the same kind directly above, below, left or right of them. For the orchard below,
> `countLoneTrees("apple")` returns 2 (the apples at row 0 column 0, and row 2 column 0), `"mango"` returns 1,
> and `"pear"` returns 0.
>
> ```
> apple  mango  apple  apple
> mango  mango  pear   apple
> apple  pear   pear   mango
> ```

```java
// Lesson 36 practice — Tree: one tree in an orchard, with its kind and how much fruit it gave (kg).
// The record class of the example "Set an FRQ 4" question.

public class Tree {
    private String kind;
    private int fruit;

    public Tree(String kind, int fruit) {
        this.kind = kind;
        this.fruit = fruit;
    }

    public String getKind() {
        return kind;
    }

    public int getFruit() {
        return fruit;
    }

    public static void main(String[] args) {
        Tree t = new Tree("mango", 40);
        System.out.println(t.getKind() + " " + t.getFruit());
    }
}
```

```java
// Lesson 36 practice — Orchard: the model answer to the example "Set an FRQ 4" question.
// countLoneTrees returns how many trees of a kind have no tree of the same kind directly above,
// below, left or right of them.

public class Orchard {
    private Tree[][] trees;

    public Orchard(Tree[][] trees) {
        this.trees = trees;
    }

    public int countLoneTrees(String kind) {
        int count = 0;
        for (int r = 0; r < trees.length; r++) {
            for (int c = 0; c < trees[0].length; c++) {
                if (trees[r][c].getKind().equals(kind)) {
                    boolean lone = !sameKind(r - 1, c, kind) && !sameKind(r + 1, c, kind)
                            && !sameKind(r, c - 1, kind) && !sameKind(r, c + 1, kind);
                    if (lone) {
                        count++;
                    }
                }
            }
        }
        return count;
    }

    /** True if r, c is on the grid and the tree there is of the given kind. */
    private boolean sameKind(int r, int c, String kind) {
        return r >= 0 && r < trees.length && c >= 0 && c < trees[0].length
                && trees[r][c].getKind().equals(kind);
    }

    public static void main(String[] args) {
        String[][] kinds = {
            {"apple", "mango", "apple", "apple"},
            {"mango", "mango", "pear", "apple"},
            {"apple", "pear", "pear", "mango"}
        };
        Tree[][] grid = new Tree[3][4];
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 4; c++) {
                grid[r][c] = new Tree(kinds[r][c], 10 * (r + c + 1));
            }
        }
        Orchard o = new Orchard(grid);
        System.out.println(o.countLoneTrees("apple") + " " + o.countLoneTrees("mango") + " "
                + o.countLoneTrees("pear") + " " + o.countLoneTrees("plum"));
    }
}
```

Output: `2 1 0 0` (the last call is a kind that isn't there). Scoring guide in brief: (1) every element
reached; (2) `getKind()` called on a `Tree`; (3) kinds compared with `equals`; (4) a count started once and
added to inside the loops; (5) each neighbour checked only when it's on the grid (algorithm); (6) a tree
counted only when **none** of its neighbours match, and the count returned (algorithm). The wrong answer that
crashes at an edge is the same method without the bounds tests in `sameKind`: for `"apple"` it throws
`ArrayIndexOutOfBoundsException: Index -1` at the very first tree, row 0 column 0, looking for the row above.

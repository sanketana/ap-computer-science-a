# Writing an FRQ 4 Method

## The Idea

**FRQ 4, 2D Array,** is worth 6 of the exam's 25 free-response points. The question gives you a small record
class — say, a `Seat` with `isBooked()` and `getPrice()` — and a class that holds a **2D array** of those
records. You write **one method** in that second class. It walks some or all of the grid, asks each record for
its data through the accessors, and returns an answer.

It's lesson 35's loops with lesson 33's points. The 6 points are again for the **parts of the loop**, with the
algorithm split in two because a 2D question usually asks for two things at once:

1. reaching **every element the method needs** — a row, a column or the whole grid — with no bounds errors;
2. **calling an accessor** correctly on an element;
3. the **comparison** the question asks for;
4. a **total or count** that's started and then changed inside the loop;
5. and 6. the **algorithm** — usually one point for a decision ("are they all the same?", "which is
   biggest?") and one for the right value, returned.

The exact six change from question to question. The scoring guidelines for each question list them.

## How It Works

### Read the question in this order

1. **The record class.** Write down each accessor and what it returns.
2. **The 2D array.** Its name, and what one element is: `Seat[][] seats`, so `seats[r][c]` is one `Seat`.
3. **The method header.** What it returns, and its parameters. A parameter called `row` or `col` usually
   means the method works on one line of the grid, not all of it.
4. **The preconditions.** "No element is null", "at least two columns", "`row` is a valid index": you can rely
   on all of them, and you don't test them.
5. **The example.** Trace your answer through every example call before you stop.

### Which loop

| the method works on… | the loop | bounded by |
|---|---|---|
| one row `r` | `for (int c = 0; c < grid[r].length; c++)` — or `for (Thing t : grid[r])` | the row's length: the number of **columns** |
| one column `c` | `for (int r = 0; r < grid.length; r++)` | `grid.length`: the number of **rows** |
| the whole grid | both, rows outside, columns inside | `grid.length`, then `grid[r].length` |
| every row (or column) in turn | both, with the row's total started **inside** the outer loop | as for the whole grid |

The last line is the one that differs from FRQ 3. To find the row with the biggest total, each row needs its
own total, so `total = 0` goes **inside** the outer loop — at the start of each row — and the best-so-far goes
outside both.

### The shapes

| shape | inside the loop | after the loop |
|---|---|---|
| **total or count** of a row, a column or the grid | `if (test) total += ...;` | `return total;` |
| **all of them?** | `if (one doesn't match) all = false;` | `if (all) ...` |
| **any of them?** | `if (one matches) found = true;` — or return `true` at once | `return found;` / `return false;` |
| **best row or column** | a total for each line, then `if (total > best) {...}` | return the best's index |
| **neighbours** | an on-the-grid check joined with `&&` to each access (lesson 35) | return the count |

"All of them" can only be decided **after** the loop has seen every element. "Any of them" can be decided as
soon as one is found. Getting those two the wrong way round is the commonest way to lose an algorithm point.

### The FRQ 4 checklist

Run it before you start and again before you stop.

1. **The first index is the row.** `grid[r][c]`, always.
2. **Rows are `grid.length`; columns are `grid[r].length`.** Walking a row, the loop is bounded by the row's
   length; walking a column, by `grid.length`. Test your answer on a grid that isn't square.
3. Every index runs from `0` to length − 1: `<`, not `<=`. If you compare `[c]` with `[c + 1]`, stop one
   early.
4. Accessors are called on **one element**: `seats[r][c].getPrice()`, never `seats.getPrice()` or
   `seats[r].getPrice()`. Names exactly as given, with `()`.
5. Strings are compared with **`equals`**. "More than" is `>`.
6. A total for the whole answer starts **before** the loops; a total for each row starts **inside** the outer
   loop.
7. "All of them" is decided **after** the loop. The `return` comes after the loop unless the question wants
   you to stop early — and it returns; it doesn't print.

Then trace every example call through your code.

## Worked Example

A question (written for this course, in the exam's style) gives a `Seat` class with `isBooked()`, which
returns a `boolean`, and `getPrice()`, which returns an `int`. The `Cinema` class has a field
`private Seat[][] seats;`. Write `takingsForColumn(int col)`, which returns the total price of the booked seats
in column `col`.

The cinema has three rows of four seats. `X` is booked; row 0's seats cost 150, row 1's 200 and row 2's 250.

```
          col 0  col 1  col 2  col 3
row 0       X      .      X      X       150 each
row 1       .      X      X      .       200 each
row 2       X      X      .      .       250 each
```

`takingsForColumn(2)` should return 350, and `takingsForColumn(0)` should return 400.

**The wrong turns:**

```java
public int takingsForColumn(int col) {
    int total = 0;
    for (int r = 0; r < seats[0].length; r++) {     // the number of columns, bounding the rows
        if (seats[col][r].isBooked) {               // indexes swapped; isBooked with no ()
            total += seats.getPrice();              // an accessor called on the whole grid
        }
        return total;                               // inside the loop
    }
}
```

Five mistakes in nine lines. The first two are the ones only a 2D array can produce: on this 3 × 4 cinema,
`r` runs to 3 and `seats[col][r]` reads row 2, column `r`, instead of column 2 — and `seats[2][3]` is the last
seat there is. It doesn't compile, either: a method is called without `()`, an array has no `getPrice`, and
there's a way through the method that reaches no `return`.

**The answer:**

```java
public int takingsForColumn(int col) {
    int total = 0;
    for (int r = 0; r < seats.length; r++) {
        if (seats[r][col].isBooked()) {
            total += seats[r][col].getPrice();
        }
    }
    return total;
}
```

| `r` | `seats[r][2]` | `isBooked()` | `total` |
|---|---|---|---|
| 0 | `X`, 150 | true | 150 |
| 1 | `X`, 200 | true | 350 |
| 2 | `.`, 250 | false | 350 |

The column index stays at 2 the whole time; only the row changes, and `seats.length` — three rows — bounds it.
Column 0 gives 150 + 250 = 400.

## Vocabulary

| Term | Meaning |
|---|---|
| **record class** | the given class whose objects fill the grid, read through accessors |
| **row-major / column-major** | visiting the grid row by row, or column by column (lesson 34) |
| **flag** | a `boolean` that starts one way and is changed when the loop finds something, like `all` or `found` |
| **precondition** | what's guaranteed before the method runs — you rely on it and don't test it |
| **algorithm point** | a criterion for the method working as a whole; FRQ 4 usually has two |
| **decision rules** | the scoring guidelines' list of what does and doesn't earn each point |

## Common Mistakes

**`grid.length` as the length of a row.** It's the number of rows. On a square grid you won't notice.

**`grid[c][r]`.** The first index is the row.

**An accessor on the grid or a row.** `seats.getPrice()`, `seats[r].getPrice()` — only one element has the
method.

**`==` between Strings.** Use `equals`.

**"All of them" decided early.** A `return true` inside the loop after one match; or a flag set back to `true`.

**A total started in the wrong place.** Before the loops for one total; inside the outer loop for one per row.

**Comparing `[c]` with `[c + 1]` all the way to the end.** The last comparison runs off the grid.

**Printing the answer.** FRQ methods return.

## Where This Shows Up

Every exam has an FRQ 4 — 6 points, about 22 minutes, and usually the last question. Lesson 42's mock has one,
and the error log's FRQ 4 rows are what lesson 43 revises. The multiple-choice section has 2D array tracing
too: row-major versus column-major order, and what `length` means.

## Key Takeaways

- FRQ 4 is one method over a 2D array of objects; the record's accessors are your only way in.
- The first index is the row; rows are `grid.length`, columns `grid[r].length`.
- One row or one column needs one loop, with the other index fixed.
- A total per row starts inside the outer loop; one total for everything starts before both.
- Decide "all of them" after the loop; trace every example call before you stop.

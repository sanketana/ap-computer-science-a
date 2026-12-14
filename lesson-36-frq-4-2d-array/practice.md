# Practice — FRQ 4: 2D Array

Two projects for when the FRQ is marked and logged and there's time left. Take either one.

## Practice Projects

### 1. Cinema Seats

Build the cinema from the concepts page's worked example, and give it the methods an FRQ 4 might ask for.

Write `Seat.java` — a price (`int`) and whether it's booked (`boolean`), with `getPrice()`, `isBooked()`, a
`book()` that books the seat and returns `true` (or returns `false`, changing nothing, if it was already
booked), and a `toString` that returns `"X"` for booked and `"."` for free.

Then `Cinema.java`, which holds a `Seat[][]` and has:

```java
public Cinema(String[] layout, int[] rowPrices)   // layout[r] is row r: "X.XX"; one price per row
public boolean book(int row, int col)             // false if off the grid or already booked
public int freeInRow(int row)
public int takingsForColumn(int col)
public int takings()                              // every booked seat in the room
public int pairInRow(int row)                     // the first column c where c and c + 1 are both free; -1 if none
public String toString()                          // the room, one row per line
```

The constructor fills every place in the grid with a new `Seat`, reading one letter of the layout at a time
with `substring`. Write each other method as if it were on the exam — the right length for the loop, the
accessor on one element, the return after the loop — and only then run it. `pairInRow` compares `[c]` with
`[c + 1]`: make sure it stops in time.

**The stretch:** `public int blockInRow(int row, int n)`, the first column of `n` free seats side by side in a
row, or −1. Keep a count of the free seats in a row so far, and start it again at every booked seat.

**Done when:** for the layout `{"X.XX", ".XX.", "XX.."}` with prices `{150, 200, 250}`, `main` prints the room
and then `Column 2 takings: 350`, `Column 0 takings: 400`, `Free in row 1: 2`, `Takings: 1350`, and pairs
`-1 -1 2` for rows 0, 1 and 2; `book(0, 1)` returns `true` the first time and `false` the second, `book(3, 0)`
returns `false`, and the takings are then 1500. For the stretch, on the single row `"..X...X..."`,
`blockInRow` gives `3` for 3 seats, `-1` for 4, and `0` for 2.

### 2. Set an FRQ 4

Write your own FRQ 4 in the exam's format, for someone else to answer:

- a record class shown as a partial definition: at least two accessors with comments, no code;
- a class holding a 2D array of those records, and the header and comment of **one** method to write, with
  its preconditions (no nulls? at least one row?) and the sentence about which index is the row;
- a worked example: the grid's contents in a table, one or two calls, and what each returns;
- a 6-point scoring guide in the official shape — the elements reached, the accessor, the comparison, the total
  or count, and two algorithm points — with at least one "will not earn the point if" line for each;
- a model answer.

**The stretch:** make your question one that needs a **neighbour check** — something about the cells above,
below, left and right of each cell — and write two wrong answers: one that crashes at an edge, and one that
earns every point except one algorithm point.

**Done when:** your model answer compiles, and a `main` with the example's grid prints exactly the example's
answers; the example grid isn't square; each scoring criterion is something a reader could decide yes or no;
and your teacher has answered the question under time and been marked with your guide.

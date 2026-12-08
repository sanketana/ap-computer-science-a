# Practice — Passing and Returning Objects

Two projects for when `transfer` and `Bank.java` work, and there's time left. Take either one.

## Practice Projects

### 1. Points and midpoints

Write `Point.java`: a point with a `double` x and y.

```java
public Point(double x, double y)
public double getX()
public double getY()
public void moveBy(double dx, double dy)      // changes this point
public Point midpoint(Point other)            // returns a NEW point halfway between; changes nothing
public double distanceTo(Point other)         // Math.sqrt and Math.pow, lesson 7
public String toString()                      // e.g. "(3.0, 4.0)"
```

`midpoint` and `distanceTo` can read `other.x` directly: `private` belongs to the class, so one `Point` can
see another `Point`'s fields.

In a `main`, make `p` at (0, 0) and `q` at (6, 8). Print their midpoint and the distance between them. Then
make `Point alias = q;`, move `alias` by (−6, 0), and print `q` and the midpoint. Before running, write what
you expect: which of them moved?

**The stretch:** write

```java
public static Point closest(Point target, Point a, Point b, Point c)
```

which returns whichever of `a`, `b`, `c` is nearest `target` — **one of them, not a copy** — skipping any that
are `null`, the earliest on a tie, and `null` if all three are. Prove it returns an alias: move the point it
returns, then print the original.

**Done when:** the midpoint of (0, 0) and (6, 8) is (3.0, 4.0) and the distance is 10.0; moving `alias` moves
`q` but not the midpoint; and `closest` handles all-`null` without crashing.

### 2. Library checkout

Three classes, where one object refers to another.

- `Member`: a name and a number of books on loan (at most 2), with `getName()`, `getLoans()`,
  `canBorrow()`, `borrowOne()` and `returnOne()`.
- `Book`: a title and a `Member borrower` that is `null` when the book is in. `getTitle()`, `getBorrower()`,
  `setBorrower(Member m)`, and a `toString` that gives `"Holes (in)"` or `"Holes (out to Asha)"`.
- `Library`, with two static methods:

  ```java
  /** Lends b to m. Returns false, changing nothing, if either is null, the book is already out,
   *  or the member already has two books. */
  public static boolean lend(Book b, Member m)

  /** Takes b back. Returns the member who had it, or null if it wasn't out (or b is null). */
  public static Member giveBack(Book b)
  ```

`lend` changes **two** objects it was given — the book and the member. `giveBack` returns one of the objects
the book was pointing at.

**The stretch:** `whoHas(String title, Book a, Book b, Book c)` returns the member holding the book with that
title, or `null` if no book has that title or it isn't out.

**Done when:** Asha can borrow two books and is refused a third; a book that's out can't be lent again;
`lend(book, null)` returns `false` without crashing; `giveBack` returns Asha and drops her loans to 1; and a
second `giveBack` on the same book returns `null`.

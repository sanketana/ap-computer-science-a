# Homework — Lesson 18

## 1. Pyramid Printer

Write `Pyramid.java`. It reads a height and prints a centred pyramid of `* ` (a star and a space). Height 4:

```
   * 
  * * 
 * * * 
* * * * 
```

Each row is two inner loops, one after the other: first some spaces, then some stars. Before you write any
code, fill in this table for height 4:

| row | spaces in front | stars |
|---|---|---|
| 1 | | |
| 2 | | |
| 3 | | |
| 4 | | |

Then write each column as an expression in `row` and `height`. Those expressions are your two inner loops'
bounds. Test with heights 4, 1 and 0.

## 2. Count it

Without running anything: for a height of 10, how many `* ` does your pyramid print in all? How many spaces
in front? Then add two counters to your program to check.

## 3. Stretch — a hollow square

Print a 5 by 5 square that's only a border:

```
*****
*   *
*   *
*   *
*****
```

Use one pair of nested loops, and an `if` inside that decides, for each position, whether it's on the edge.
Then make the size a variable and check it still works for 2 and for 7.

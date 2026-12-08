# Practice — Variables and Primitive Types

Two projects for when `ExamMarks.java` works and there's time left. Take either one.

## Practice Projects

### 1. The honest swap

Write `Swap.java` with `int a = 12;` and `int b = 30;`, and swap their values so that the program prints
`a = 30, b = 12`.

**The stretch:** do it **without a third variable** — only `a`, `b`, assignment and `+` and `-`. Fill in a
trace table before you run it, to prove it works before the computer does.

**Done when:** it prints `a = 30, b = 12`, it still works when you change the starting values to any two
other whole numbers (try a negative one), and your trace table matches every line.

### 2. Table to program

Here is a trace table. Write the program that produces it — five lines, one per row, using only the three
variables shown.

| line | p | q | r |
|---|---|---|---|
| 1 | 4 | – | – |
| 2 | 4 | 9 | – |
| 3 | 4 | 9 | 13 |
| 4 | 13 | 9 | 13 |
| 5 | 13 | 9 | 4 |

**The stretch:** line 5 can't be `r = 4;` — no number may appear in line 3, 4 or 5. Every value has to come
from the other variables.

**Done when:** your program prints `p`, `q` and `r` at the end as `13 9 4`, and no line from 3 to 5 contains
a number.

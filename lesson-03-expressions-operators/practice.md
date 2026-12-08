# Practice — Expressions and Operators

Two projects for when `Calculator.java` works and there's time left. Take either one.

## Practice Projects

### 1. Seconds to clock time

Write `ClockTime.java`. Store a number of seconds in an `int` — try `7384` — and print it as hours,
minutes and seconds:

```
7384 seconds is 2 h 3 min 4 s
```

**The stretch:** add days, so that `200000` seconds prints `2 d 7 h 33 min 20 s` — and use no `if`, no
subtraction, and no variable that you assign to more than once. Only `/` and `%`.

**Done when:** it's right for `7384`, `200000`, `59`, `60` and `0`, and you checked at least two of them by
hand before running.

### 2. Fewest coins

Write `Change.java`. An amount of change in cents is stored in an `int`. Print how many of each coin to
hand back, using the fewest coins: 50, 20, 10, 5, 2 and 1 cent.

```
87 cents: 1 x 50, 1 x 20, 1 x 10, 1 x 5, 1 x 2, 0 x 1
```

**The stretch:** use one variable for "what's still owed" and update it with compound assignment
(`%=` is the interesting one) after each coin. Fill in a trace table for `87` before you run it.

**Done when:** the coins always add back up to the amount — check `87`, `99`, `3` and `0` — and your trace
table matches the program line for line.

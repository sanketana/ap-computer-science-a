# Practice — while Loops

Two projects for when `ReverseOrder.java` handles `0` and negatives, and there's time left. Take either one.

## Practice Projects

### 1. Square root by guessing

You can find a square root with nothing but division, by guessing and improving. To find the square root of
`n`, start with a guess of `n`. Then, over and over, replace the guess with the average of `guess` and
`n / guess`. Each new guess is closer than the last.

Write `SquareRoot.java` with:

```java
/** Returns the square root of n. Precondition: n >= 0. */
public static double squareRoot(double n)
```

Keep improving while the new guess and the old one differ by more than `0.0000001`; use `Math.abs` for the
difference. `main` prints your answer next to `Math.sqrt` for `2`, `25`, `0.25` and `1000000`.

**The stretch:** what happens with `0`? Trace the first pass on paper before you run it — `n / guess` is
`0.0 / 0.0` — then run it and look up the word it prints. Make `0` work, with a check before the loop.

**Done when:** every answer agrees with `Math.sqrt` to at least six decimal places, `squareRoot(0)` returns
`0.0`, and the method has no `println`.

### 2. Collatz

Take any whole number from 1 up. If it's even, halve it; if it's odd, multiply it by 3 and add 1. Repeat until
you reach 1. Every number anyone has tried gets there, but nobody has proved that every number does.

Write `Collatz.java` with a method that **returns** how many steps a number takes to reach 1:

```java
/** Returns the number of steps for n to reach 1. Precondition: n >= 1. */
public static int steps(int n)
```

Trace `6` on paper before you run anything: 6, 3, 10, 5, 16, 8, 4, 2, 1.

**The stretch:** write a second method, `highest(int n)`, that returns the largest value reached on the way.
`27` takes a surprisingly long road — find out how high it climbs.

**Done when:** `steps(1)` is `0`, `steps(6)` is `8`, `steps(7)` is `16`, and you can say what `steps(27)` and
`highest(27)` return.

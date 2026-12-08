# Homework — Lesson 7

## 1. Distance Calculator

Write `DistanceCalculator.java`. It reads two points from the keyboard — `x1`, `y1`, then `x2`, `y2`, all
`int`s — and prints the straight-line distance between them:

```
distance = √((x2 − x1)² + (y2 − y1)²)
```

Put the formula in a method, `public static double distance(int x1, int y1, int x2, int y2)`, that
**returns** the distance. Use `Math.pow` for the squares and `Math.sqrt` for the root.

Before you run it, work out the distance from `(0, 0)` to `(3, 4)` by hand. Then test that, and
`(-1, 1)` to `(2, 5)`.

## 2. Stretch — a random number between two numbers

Extend it, or write a new `RandomBetween.java`: the user types a lowest and a highest number, and the
program prints a random whole number between them, **both included**.

Put the formula in a method, `randomBetween(int low, int high)`. Then prove on paper — using `0.0` and
`0.9999999` in place of `Math.random()` — that `low` and `high` can both come up, for `low = 3`,
`high = 8`.

# Informal Run-Time Analysis

## The Idea

Two programs can give the same answer and do very different amounts of work. Checking whether 997 is prime by
trying every divisor up to 996 takes 995 tries; stopping at the square root takes 30. Same answer, about a
thirtieth of the work.

The way to measure that work — on the exam, and when choosing between two ways of writing something — is to
**count how many times a statement runs**. Not seconds, which depend on the computer, but the number of
times, which depends only on the code and its input.

## How It Works

**A single loop.** Count the values the loop variable takes:

| loop | passes |
|---|---|
| `for (int i = 0; i < n; i++)` | `n` |
| `for (int i = 1; i <= n; i++)` | `n` |
| `for (int i = 0; i <= n; i++)` | `n + 1` |
| `for (int i = 0; i < n; i += 2)` | about `n / 2` (exactly, for even `n`) |
| `for (int i = 1; i < n; i *= 2)` | the number of doublings from 1 to `n`: 7 for `n` = 100 |

For anything unusual, list the values: `i` = 0, 3, 6, 9 for `i < 10; i += 3` is 4 passes.

**Nested loops with fixed bounds.** The inner body runs once for every combination: `n × m` times.

```java
for (int i = 0; i < n; i++) {
    for (int j = 0; j < m; j++) {
        count++;                   // n * m times
    }
}
```

**Nested loops where the inner bound is the outer variable.** The inner loop runs a different number of times
on each pass:

```java
for (int i = 0; i < n; i++) {
    for (int j = 0; j < i; j++) {
        count++;                   // 0 + 1 + 2 + ... + (n - 1) times
    }
}
```

That sum is `n(n − 1) / 2`. To see why, pair the first term with the last, the second with the second-last:
for `n` = 6, (0 + 5) + (1 + 4) + (2 + 3) is three pairs of 5, which is 15. In general, there are `n / 2` pairs
each adding up to `n − 1`.

If you can't remember the formula, trace small values of `n` — 1, 2, 3, 4 — and match the pattern (0, 1, 3, 6)
against the options.

**Checking a count with a counter.** Add `int count = 0;` before the loops and `count++;` in the body you're
counting. Print it afterwards. A counter is the experiment that checks your prediction.

**Comparing two algorithms.** Count each one for the same input, and see how the counts grow as `n` grows:

| `n` | single, `n` | triangle, `n(n − 1) / 2` | square, `n²` |
|---|---|---|---|
| 10 | 10 | 45 | 100 |
| 100 | 100 | 4,950 | 10,000 |
| 1,000 | 1,000 | 499,500 | 1,000,000 |

When `n` doubles, a single loop does twice the work and a nested one about four times as much.

## Worked Example

How many times does `count++` run?

```java
for (int i = 0; i < 10; i += 2) {
    for (int j = i; j < 10; j++) {
        count++;
    }
}
```

The outer loop's `i` takes 0, 2, 4, 6 and 8. The inner loop starts at `i` and runs while `j < 10`, so it runs
`10 − i` times:

| `i` | inner passes |
|---|---|
| 0 | 10 |
| 2 | 8 |
| 4 | 6 |
| 6 | 4 |
| 8 | 2 |

10 + 8 + 6 + 4 + 2 = **30**. The common wrong answers: 50 (5 × 10, as if the inner bound were fixed), and 25
(forgetting the outer step is 2, then halving).

## Vocabulary

| term | meaning |
|---|---|
| **statement execution count** | how many times a statement runs for a given input |
| **pass** | one run of a loop's body |
| **counter** | a variable added to a loop, `count++`, to measure how many times it runs |
| **triangular count** | 0 + 1 + … + (n − 1), the count of an inner loop bounded by the outer variable |
| **efficiency** | how much work an algorithm does for its input; fewer executions is more efficient |

## Common Mistakes

**Multiplying when the inner bound depends on the outer variable.** `j < i` is roughly half of `n²`, not
`n²`. Trace the first few rows.

**Off by one at the boundary.** From 0, `i < n` is `n` passes and `i <= n` is `n + 1`. Check the first and
last values.

**Counting condition checks instead of passes.** A loop that runs `n` times checks its condition `n + 1` times.
Read whether the question asks about the body, the condition, or one named statement.

**Writing the formula in the wrong order.** `n * (n - 1) / 2` is always exact. `n / 2 * (n - 1)` drops a half
when `n` is odd: integer division (lesson 4).

## Where This Shows Up

The exam asks it directly: "how many times is the statement executed?" and "which expression gives the number
of times…?" about single and nested loops, with options that differ by one or by a factor of two. Lesson 37
compares linear and binary search by counting how many values each checks, and lesson 38 counts the
comparisons in selection and insertion sort — the same skill on bigger code.

## Key Takeaways

- Measure work by counting how many times a statement runs.
- Single loop: `n`. Nested with fixed bounds: `n × m`. Inner bound is the outer variable: `n(n − 1) / 2`.
- When unsure, trace `n` = 1, 2, 3 and look for the pattern.
- A counter variable checks any prediction.
- As `n` grows, a nested loop's count grows much faster than a single loop's.

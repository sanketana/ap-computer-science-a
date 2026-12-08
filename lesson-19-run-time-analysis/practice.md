# Practice — Informal Run-Time Analysis

Two projects for when `LoopCounter.java` matches every count by hand, and there's time left. Take either one.

## Practice Projects

### 1. Prime checker, two ways

Lesson 16's `isPrime` stopped at the square root. Was it worth it? Write `PrimeCount.java` with two methods
that each **return** how many divisors they test before they know the answer:

```java
public static int slowChecks(int n)     // tries d from 2 while d < n
public static int fastChecks(int n)     // tries d from 2 while d * d <= n
```

Both stop at the first divisor that divides `n`. Print both counts for the primes 97, 997, 9973 and 99991, and
predict each fast count before you run it.

**The stretch:** find a number that isn't prime but makes the two methods test the same number of divisors —
more than 50 of them. (Think about which divisor the fast one would find last.)

**Done when:** you have a table of both counts for the four primes, and one sentence on how each count grows
when `n` is about ten times bigger.

### 2. Any repeated letter?

Does a word have a letter that appears twice? One way: compare every letter with every letter after it.

Write `RepeatCheck.java` with `allPairs(String word)`, which runs that comparison for every pair and
**returns** how many comparisons it made. Before running, predict the count for `"cat"`, `"planet"` and a
10-letter word, and write the count for any length `n` as an expression.

**The stretch:** write `untilRepeat(String word)`, which stops as soon as it finds a repeated letter and returns
how many comparisons it made by then. Try `"aabcdef"`, `"abcdefa"`, `"abcdeff"` and `"abcdefg"`. Which is the
best case and which the worst?

**Done when:** `allPairs` gives `3`, `15` and `45`, your expression gives the same, and you can say why
`"abcdefa"` needs 6 comparisons but `"abcdeff"` needs 21.

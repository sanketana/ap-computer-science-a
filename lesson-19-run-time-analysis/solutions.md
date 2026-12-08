# Solutions — Lesson 19 (teacher only)

## 1. Eight counts

| # | count | why | in `n` |
|---|---|---|---|
| 1 | 20 | 0 to 19 | |
| 2 | 20 | 1 to 20 | |
| 3 | 7 | 0, 3, 6, 9, 12, 15, 18 | |
| 4 | 5 | 20, 10, 5, 2, 1 — then `1 / 2` is 0 | |
| 5 | 5 | `k` before each pass: 1, 3, 9, 27, 81; ends at **243** | |
| 6 | 20 | 4 × 5 | `5n` (or `4n`, if the 5 is the `n`) |
| 7 | 15 | 1 + 2 + 3 + 4 + 5 (`j <= i`, from 0) | `n(n + 1) / 2` |
| 8 | 21 | 6 + 5 + 4 + 3 + 2 + 1 | `n(n + 1) / 2` |

Checked on JDK 21 with the program below. Numbers 7 and 8 look different and count the same: both are
1 + 2 + … + `n`. That's worth a sentence. The common errors: 3 as 6 (stopping at 15 or miscounting), 4 as 4
(forgetting `1` is a pass), 5 as 4 (missing that the check happens before `k` reaches 243).

## 2. Check them, and 3. Stretch

```java
// The eight counts from the homework, each with x reset and printed, plus the stretch.

public class EightCounts {
    public static void main(String[] args) {
        int x = 0;
        for (int i = 0; i < 20; i++) { x++; }
        System.out.println("1: " + x);

        x = 0;
        for (int i = 1; i <= 20; i++) { x++; }
        System.out.println("2: " + x);

        x = 0;
        for (int i = 0; i < 20; i += 3) { x++; }
        System.out.println("3: " + x);

        x = 0;
        for (int i = 20; i > 0; i /= 2) { x++; }
        System.out.println("4: " + x);

        x = 0;
        int k = 1;
        while (k < 100) {
            k *= 3;
            x++;
        }
        System.out.println("5: " + x + ", k is " + k);

        x = 0;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) { x++; }
        }
        System.out.println("6: " + x);

        x = 0;
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j <= i; j++) { x++; }
        }
        System.out.println("7: " + x);

        x = 0;
        for (int i = 1; i <= 6; i++) {
            for (int j = i; j <= 6; j++) { x++; }
        }
        System.out.println("8: " + x);

        // Stretch: exactly n * n / 2 for even n — half the rows, every column.
        for (int n = 2; n <= 10; n += 4) {
            int count = 0;
            for (int i = 0; i < n / 2; i++) {
                for (int j = 0; j < n; j++) {
                    count++;
                }
            }
            System.out.println("n = " + n + ": " + count + " (n * n / 2 = " + n * n / 2 + ")");
        }
    }
}
```
Prints the eight counts above, then `n = 2: 2`, `n = 6: 18`, `n = 10: 50`, each matching `n * n / 2`. Run on
JDK 21. Another `if`-free stretch: the outer loop runs `n` times and the inner `n / 2`.

## 4. Classwork — `LoopCounter.java` (reference)

```java
// Loop Counter — the three loop shapes from the prediction, each with a counter,
// for any n, printed next to the count worked out by hand.
// The line to look at: count++, the one statement whose runs we're counting.

public class LoopCounter {
    /** Returns how many times the body of a single loop from 0 to n - 1 runs. */
    public static int single(int n) {
        int count = 0;
        for (int i = 0; i < n; i++) {
            count++;
        }
        return count;
    }

    /** Returns how many times the inner body of an n by n nested loop runs. */
    public static int square(int n) {
        int count = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                count++;
            }
        }
        return count;
    }

    /** Returns how many times the inner body runs when the inner loop stops at i. */
    public static int triangle(int n) {
        int count = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                count++;
            }
        }
        return count;
    }

    /** Prints the three counts for n, and the counts worked out by hand. */
    public static void report(int n) {
        System.out.println("n = " + n + ": " + single(n) + " " + square(n) + " " + triangle(n)
                + "   by hand: " + n + " " + n * n + " " + n * (n - 1) / 2);
    }

    public static void main(String[] args) {
        report(1);
        report(5);
        report(10);
        report(100);
    }
}
```
Prints, on JDK 21:

```
n = 1: 1 1 0   by hand: 1 1 0
n = 5: 5 25 10   by hand: 5 25 10
n = 10: 10 100 45   by hand: 10 100 45
n = 100: 100 10000 4950   by hand: 100 10000 4950
```

The build's comparison for `n` = 100: checking each pair once (the triangle) is 4,950 against the square's
10,000 — just under half, and always under half, because the square also compares each thing with itself and
every pair twice.

## 5. Practice projects

**Prime checker, two ways:**

```java
// Prime checker, two ways — count how many times each version tests a divisor.
// The line to look at: the two loop conditions, d < n and d * d <= n.

public class PrimeCount {
    /** Returns how many divisors the slow check tests: every d from 2 to n - 1, stopping at the first that divides n.
     *  Precondition: n >= 2. */
    public static int slowChecks(int n) {
        int checks = 0;
        for (int d = 2; d < n; d++) {
            checks++;
            if (n % d == 0) {
                return checks;
            }
        }
        return checks;
    }

    /** Returns how many divisors the fast check tests: d from 2 while d * d <= n, stopping at the first that divides n.
     *  Precondition: n >= 2. */
    public static int fastChecks(int n) {
        int checks = 0;
        for (int d = 2; d * d <= n; d++) {
            checks++;
            if (n % d == 0) {
                return checks;
            }
        }
        return checks;
    }

    /** Prints both counts for n. */
    public static void report(int n) {
        System.out.println(n + ": slow " + slowChecks(n) + ", fast " + fastChecks(n));
    }

    public static void main(String[] args) {
        report(97);
        report(997);
        report(9973);
        report(99991);
        report(9999);
        report(9409);
    }
}
```
Prints, on JDK 21:

```
97: slow 95, fast 8
997: slow 995, fast 30
9973: slow 9971, fast 98
99991: slow 99989, fast 315
9999: slow 2, fast 2
9409: slow 96, fast 96
```

For a prime, the slow count is `n − 2` and the fast count is the whole square root minus 1. Ten times bigger
`n` makes the slow count ten times bigger and the fast count only about three times bigger (√10 ≈ 3.2). The
stretch: the square of a prime, such as 9409 = 97 × 97 (or 2809 = 53 × 53, with 52 tests each) — its only
divisor besides 1 and itself is its square root, the last one the fast method tries.

**Any repeated letter?**, with the stretch:

```java
// Any repeated letter? — compare every pair of letters, and count the comparisons.
// The line to look at: j = i + 1, so each pair is compared once.

public class RepeatCheck {
    /** Returns how many pairs of letters are compared when every pair is checked. */
    public static int allPairs(String word) {
        int comparisons = 0;
        for (int i = 0; i < word.length(); i++) {
            for (int j = i + 1; j < word.length(); j++) {
                comparisons++;
            }
        }
        return comparisons;
    }

    /** Stretch: returns how many comparisons are made before the first repeat is found
     *  (or all of them, if there is no repeat). */
    public static int untilRepeat(String word) {
        int comparisons = 0;
        for (int i = 0; i < word.length(); i++) {
            for (int j = i + 1; j < word.length(); j++) {
                comparisons++;
                if (word.substring(i, i + 1).equals(word.substring(j, j + 1))) {
                    return comparisons;
                }
            }
        }
        return comparisons;
    }

    public static void main(String[] args) {
        System.out.println(allPairs("cat") + " " + allPairs("planet") + " " + allPairs("abcdefghij"));
        System.out.println(untilRepeat("aabcdef") + " " + untilRepeat("abcdefa") + " " + untilRepeat("abcdeff")
                + " " + untilRepeat("abcdefg"));
    }
}
```
Prints `3 15 45`, then `1 6 21 21`. Run on JDK 21. The count for length `n` is `n(n − 1) / 2`, the triangle.
`"aabcdef"` is the best case (the first comparison finds it); `"abcdeff"` and a word with no repeat are the
worst (every pair is checked). `"abcdefa"` needs 6 because the first letter is compared with each of the six
after it, and the last of those is the match.

# Solutions — Lesson 4 (teacher only)

## 1. Ten casts

All ten checked on JDK 21.

| # | expression | value | the rule |
|---|---|---|---|
| 1 | `(int) 9.99` | `9` | truncates, doesn't round |
| 2 | `(int) -9.99` | `-9` | towards zero |
| 3 | `(double) 5` | `5.0` | |
| 4 | `5 / 2 * 2.0` | `4.0` | `5 / 2` is `2` first, left to right |
| 5 | `5 / 2.0 * 2` | `5.0` | `2.5 * 2` |
| 6 | `(int) (3.7 + 0.5)` | `4` | rounding by cast |
| 7 | `(int) 3.7 + 0.5` | `3.5` | cast binds to `3.7` only: `3 + 0.5` |
| 8 | `(double) (1 / 3)` | `0.0` | division first, then cast |
| 9 | `10 / 4 + 10 % 4` | `4` | `2 + 2` |
| 10 | `(int) 2.5 * 2` | `4` | `2 * 2` |

Numbers 4, 7 and 8 are where the marks go. If 7 was wrong, go back to "a cast applies to the one value
straight after it".

## 2. Stretch — the doubling edge

`Integer.MAX_VALUE` is `2147483647`, so half of it, rounded down, is `1073741823`.

```java
System.out.println(1073741823 * 2);    // 2147483646
System.out.println(1073741824 * 2);    // -2147483648
```

The answer is `1073741824` (which is 2 to the power 30). Accept any working that starts from `MAX_VALUE / 2`.

## 3. Classwork — `BillSplitter.java` (reference)

```java
// Bill Splitter: shares a bill equally among friends in whole cents, and shows
// what can't be split. The lines to look at: the (double) cast and the / 100.0.

public class BillSplitter {
    public static void main(String[] args) {
        double total = 100.00;
        int friends = 3;

        System.out.println("Exact share: " + total / friends);
        System.out.println("Truncated: " + (int) (total / friends));

        int totalCents = (int) (total * 100 + 0.5);
        int shareCents = totalCents / friends;
        int leftoverCents = totalCents % friends;

        System.out.println("Each of " + friends + " pays " + shareCents / 100.0);
        System.out.println("Left over: " + leftoverCents / 100.0);
    }
}
```

Prints `Exact share: 33.333333333333336`, `Truncated: 33`, `Each of 3 pays 33.33`, `Left over: 0.01`.
Compiled and run on JDK 21.

If the student stores `total` as an `int` (whole currency units), they'll need `(double) total / friends`
for the exact share — that's the cast the spine asks for, so accept it and check the cast's position.
`1000` among `7` gives `142`, `6` left over, exact `142.85714285714286`.

Prices like `10.10` print as `10.1`; formatting to two places isn't on the exam. Don't spend time on it.

## 4. Practice projects

**Round to the cent:** `(int) (price * 100 + 0.5) / 100.0` — `2.345` → `2.35`. Negatives:
`(int) (price * 100 - 0.5) / 100.0` — `-2.345` → `-2.35`. `(int) (4.35 * 100)` is `434` because
`4.35 * 100` is `434.99999999999994`.

**The overflow clock:** `secondsPerYear` is `31536000`. 68 years is `2144448000`; 69 years overflows to
`-2118983296`. `Integer.MAX_VALUE / secondsPerYear` is `68`: the most whole years an `int` can count in
seconds. With `long`, 69 years is `2175984000`.

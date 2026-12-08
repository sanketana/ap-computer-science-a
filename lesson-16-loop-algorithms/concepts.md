# Loop Algorithms

## The Idea

Most loops you'll ever write do one of a small number of jobs: add things up, count things, find the
biggest or smallest, or check whether a number divides another. These are the **standard algorithms**, and
FRQ 1 expects you to write them without stopping to think.

They all have the same shape, in three places:

```java
int sum = 0;                          // BEFORE the loop: declare and start
for (int i = 1; i <= 100; i++) {
    sum += i;                         // INSIDE the loop: update
}
System.out.println(sum);              // AFTER the loop: use it — 5050
```

Get the three places right, and above all the start value, and the algorithm works.

## How It Works

**Sum and average.** Start the sum at `0` and add each value. To average, also count the values, and divide
**after** the loop, with one side cast to `double` so the decimal isn't lost (lesson 4):

```java
int sum = 0;
int count = 0;
for (int i = 3; i < 20; i += 3) {     // 3, 6, 9, 12, 15, 18
    sum += i;
    count++;
}
double average = sum / (double) count;   // 63 / 6.0 is 10.5; 63 / 6 would be 10
```

If the count could be `0`, check it before dividing.

**Counting.** Start a count at `0` and add one each time a value passes a test:

```java
int evens = 0;
for (int i = 1; i <= 10; i++) {
    if (i % 2 == 0) {
        evens++;
    }
}
```

**Minimum and maximum.** Keep the best value so far, and replace it whenever a better one comes along. The
start value matters. Start a maximum at `0` and give it only negative numbers, and it stays `0` — an answer
that was never one of the values. Start it at the **first value** instead, or at the most extreme `int`
there is:

```java
int max = Integer.MIN_VALUE;          // anything is bigger than this
int min = Integer.MAX_VALUE;          // anything is smaller than this
```

**Divisibility.** `n % d == 0` means "`d` divides `n` exactly". A number is **prime** if it's at least 2
and nothing from 2 up divides it. You only need to try divisors while `d * d <= n`: if `n` has a divisor
bigger than its square root, it also has one smaller, and you'd have found that first.

```java
public static boolean isPrime(int n) {
    if (n < 2) {
        return false;
    }
    for (int d = 2; d * d <= n; d++) {
        if (n % d == 0) {
            return false;             // found a divisor: stop now
        }
    }
    return true;                      // only after trying them all
}
```

**Digit extraction.** `n % 10` is the last digit of `n`; `n / 10` is `n` with its last digit removed.
Repeat until nothing is left:

```java
int digitSum = 0;
while (n > 0) {
    digitSum += n % 10;
    n /= 10;
}
```

For a negative `n`, `n % 10` is negative too (`-43 % 10` is `-3`) and `n > 0` is false straight away. Use
`Math.abs(n)` first.

## Worked Example

What does `isPrime(9)` return, and how many divisors does it try?

- `9 < 2`? No.
- `d` is `2`: `2 * 2 <= 9`, yes. `9 % 2` is `1`, not 0. Carry on.
- `d` is `3`: `3 * 3 <= 9`, yes. `9 % 3` is `0`: return `false`.

Two divisors tried. Now `isPrime(13)`: `d` is 2 (`13 % 2` is 1), then 3 (`13 % 3` is 1), then 4 — but
`4 * 4` is `16`, which is more than `13`, so the loop ends and the method returns `true`. Three checks of the
condition, two divisors tried, instead of eleven.

The common wrong version puts `return true;` in an `else` inside the loop. Then `isPrime(9)` tries 2, finds
it doesn't divide, and returns `true` — and 9 is "prime".

## Vocabulary

| term | meaning |
|---|---|
| **algorithm** | a step-by-step method for a job, such as finding the largest value |
| **running total** | a sum updated on every pass of a loop |
| **accumulator** | any variable that builds up a result across passes: a sum, a count, a String |
| **start value** | what an algorithm's variable holds before the loop begins |
| **divisor** | a number that divides another exactly: `n % d == 0` |
| **prime** | a whole number of 2 or more whose only divisors are 1 and itself |
| **digit extraction** | taking a number apart with `% 10` (last digit) and `/ 10` (the rest) |

## Common Mistakes

**Starting a maximum at 0.**

```java
int max = 0;               // wrong if every value is negative
int max = first;           // right: start at a real value
```

**Declaring the accumulator inside the loop.**

```java
for (int i = 1; i <= 10; i++) {
    int sum = 0;           // reset to 0 on every pass
    sum += i;
}
System.out.println(sum);   // cannot find symbol: sum only exists inside the loop
```

**Integer division in the average.** `sum / count` between two `int`s drops the decimal. Cast first:
`sum / (double) count`.

**Returning `true` too early.** In a "check every candidate" loop, `return false` can happen inside the loop
as soon as something fails. `return true` can only happen after the loop, once everything has passed.

## Where This Shows Up

FRQ 1 almost always needs one of these algorithms inside the method you write, and a wrong start value or a
`return` in the wrong place is exactly what costs the "algorithm" point in its scoring. On the multiple-choice section,
expect a loop with a sum or a maximum and a question about what it prints — often with a start value that
quietly breaks it. Lesson 29 does every one of these over an array, and FRQ 3 and FRQ 4 are built from them.

## Key Takeaways

- Before the loop: declare and start. Inside: update. After: use.
- Sums and counts start at 0. Maximums and minimums start at a real value, or `Integer.MIN_VALUE` and
  `Integer.MAX_VALUE`.
- Average after the loop, with a cast: `sum / (double) count`.
- `n % d == 0` means `d` divides `n`. `n % 10` is the last digit; `n / 10` drops it.
- In a "check everything" loop, return `false` as soon as one fails; return `true` only after the loop.

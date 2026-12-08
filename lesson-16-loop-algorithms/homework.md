# Homework — Lesson 16

## 1. FizzBuzz 2

Your FizzBuzz from lesson 15 printed a hundred lines. This one prints only five. Write `FizzBuzzCount.java`:
loop from 1 to 100 with the same chain, but instead of printing, **count** how many times each branch would
run. Then print the four counts and their total:

```
Fizz: ...
Buzz: ...
FizzBuzz: ...
Numbers: ...
Total: ...
```

Before you run it, work out the FizzBuzz count on paper (how many multiples of 15 are there up to 100?), and
say what the total must be.

## 2. Oddish or Evenish

A number is **Oddish** if the sum of its digits is odd, and **Evenish** if it's even. 43 is Oddish:
4 + 3 is 7.

Write `OddishEvenish.java` with two methods:

```java
public static int digitSum(int n)               // returns the sum of n's digits
public static String oddishOrEvenish(int n)     // returns "Oddish" or "Evenish"
```

`oddishOrEvenish` calls `digitSum`. Neither method prints. Test with `43`, `373`, `4433` and `0`, writing the
digit sum and the answer for each before you run it.

Then test `-43`. It should be Oddish, like `43`. If yours says Evenish, trace your loop by hand with `-43` —
what is `-43 % 10` in Java? — and fix it.

## 3. Stretch — perfect numbers

A **perfect number** equals the sum of its divisors smaller than itself: 6 is 1 + 2 + 3. Write
`PerfectNumbers.java` with a method `divisorSum(int n)` that returns that sum, and a loop in `main` that
prints every perfect number below 10,000.

There are only four. It takes a moment to run: in lesson 19 you'll work out roughly how many times the inner
loop's body runs, and why.

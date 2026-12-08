# Practice — Loop Algorithms

Two projects for when `PrimeChecker.java` lists the primes correctly, and there's time left. Take either one.

## Practice Projects

### 1. Days between two dates

How many days is it from 25 December 2025 to 1 January 2026? Write `DaysBetween.java` to answer that kind of
question for any two dates, using only `int` arithmetic, loops and methods:

```java
public static int daysInMonth(int month, int year)     // 28, 29, 30 or 31
public static int dayOfYear(int day, int month, int year)
public static int daysBetween(int d1, int m1, int y1, int d2, int m2, int y2)
```

Use lesson 13's leap-year rule for February. `dayOfYear` adds up the days in every month before the given one,
plus the day. Start with two dates in the same year: `daysBetween` is then one `dayOfYear` minus the other.

**The stretch:** make it work across years. Write `dayNumber(day, month, year)`, which counts days from
1 January of year 1, adding 365 or 366 for every whole year before; then `daysBetween` subtracts two day
numbers.

**Done when:** 1 to 7 March 2026 is `6`; 1 January to 31 December 2026 is `364`; 28 February to 1 March is
`2` in 2024 and `1` in 2023; and, with the stretch, 25 December 2025 to 1 January 2026 is `7`.

### 2. Armstrong numbers

153 is an **Armstrong number**: its digits cubed add up to itself, 1 + 125 + 27 = 153. Write `Armstrong.java`
with a method `powerSum(int n, int digits)` that returns the sum of each digit of `n` raised to the power
`digits`, and print every three-digit Armstrong number.

**The stretch:** an Armstrong number of any length uses the number of digits as the power: 1634 is
1 + 1296 + 81 + 256. Write `countDigits(int n)`, and print every Armstrong number from 1 to 99,999.

**Done when:** the three-digit list is `153 370 371 407`, every method returns rather than prints, and the
stretch finds the four-digit and five-digit ones too.

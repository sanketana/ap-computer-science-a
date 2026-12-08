# Solutions — Lesson 16 (teacher only)

## 1. FizzBuzz 2

```java
// FizzBuzz 2 — doesn't print FizzBuzz; counts how many of each word it would print.
// The line to look at: the four counters, all started at 0 before the loop.

public class FizzBuzzCount {
    public static void main(String[] args) {
        int n = 100;
        int fizz = 0;
        int buzz = 0;
        int fizzBuzz = 0;
        int numbers = 0;
        for (int i = 1; i <= n; i++) {
            if (i % 15 == 0) {
                fizzBuzz++;
            } else if (i % 3 == 0) {
                fizz++;
            } else if (i % 5 == 0) {
                buzz++;
            } else {
                numbers++;
            }
        }
        System.out.println("Fizz: " + fizz);
        System.out.println("Buzz: " + buzz);
        System.out.println("FizzBuzz: " + fizzBuzz);
        System.out.println("Numbers: " + numbers);
        System.out.println("Total: " + (fizz + buzz + fizzBuzz + numbers));
    }
}
```
Prints `Fizz: 27`, `Buzz: 14`, `FizzBuzz: 6`, `Numbers: 53`, `Total: 100`. Run on JDK 21. The paper working:
there are 6 multiples of 15 up to 100 (15 to 90); 33 multiples of 3, less those 6, is 27; 20 multiples of 5,
less 6, is 14. The total must be 100, because every number takes exactly one branch — a good check that the
chain is a chain.

## 2. Oddish or Evenish

```java
// Oddish or Evenish — a number is Oddish if the sum of its digits is odd.
// The line to look at: Math.abs. Without it, every negative number is "Evenish".

public class OddishEvenish {
    /** Returns the sum of the digits of n. Works for negative n too. */
    public static int digitSum(int n) {
        n = Math.abs(n);
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }

    /** Returns "Oddish" if n's digit sum is odd, "Evenish" if it is even. */
    public static String oddishOrEvenish(int n) {
        if (digitSum(n) % 2 == 1) {
            return "Oddish";
        }
        return "Evenish";
    }

    public static void main(String[] args) {
        System.out.println(43 + " " + digitSum(43) + " " + oddishOrEvenish(43));
        System.out.println(373 + " " + digitSum(373) + " " + oddishOrEvenish(373));
        System.out.println(4433 + " " + digitSum(4433) + " " + oddishOrEvenish(4433));
        System.out.println(0 + " " + digitSum(0) + " " + oddishOrEvenish(0));
        System.out.println(-43 + " " + digitSum(-43) + " " + oddishOrEvenish(-43));
    }
}
```
Prints:

```
43 7 Oddish
373 13 Oddish
4433 14 Evenish
0 0 Evenish
-43 7 Oddish
```

Run on JDK 21. Without `Math.abs`, a `while (n > 0)` loop never runs for `-43`, so the sum is 0 and the answer
Evenish. The 2024 version looped `while (n != 0)` instead, which does run: `-43 % 10` is `-3`, then `-4 % 10`
is `-4`, so its digit sum was `-7`; `-7 % 2` is `-1`, not `1`, so it said Evenish too. Either way, the trace
the homework asks for shows the student why. `digitSum(n) % 2 != 0` is an equally good test, and with a
`while (n != 0)` loop it gives the right answer even without `Math.abs`.

## 3. Stretch — perfect numbers

```java
// Perfect numbers below 10,000 — a number equal to the sum of its divisors below itself.
// The line to look at: the inner loop's d < n, and the sum reset to 0 for every n.

public class PerfectNumbers {
    /** Returns the sum of the divisors of n that are less than n. Precondition: n >= 1. */
    public static int divisorSum(int n) {
        int sum = 0;
        for (int d = 1; d < n; d++) {
            if (n % d == 0) {
                sum += d;
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        for (int n = 2; n < 10000; n++) {
            if (divisorSum(n) == n) {
                System.out.println(n);
            }
        }
    }
}
```
Prints `6`, `28`, `496`, `8128`; about a second on JDK 21. The inner loop runs `n - 1` times for every `n`,
so close to 50 million passes in all — lesson 19 counts this properly.

## 4. Classwork — `PrimeChecker.java` (reference)

```java
// Prime Checker — isPrime for one number, then every prime below a number the user types.
// The line to look at: d * d <= n. No divisor bigger than the square root is needed.

import java.util.Scanner;

public class PrimeChecker {
    /** Returns true if n is prime. */
    public static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }
        for (int d = 2; d * d <= n; d++) {
            if (n % d == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("List the primes below: ");
        int limit = input.nextInt();

        int count = 0;
        for (int n = 2; n < limit; n++) {
            if (isPrime(n)) {
                System.out.print(n + " ");
                count++;
            }
        }
        System.out.println();
        System.out.println(count + " primes below " + limit);
        input.close();
    }
}
```
Run on JDK 21: `30` lists `2 3 5 7 11 13 17 19 23 29` and `10 primes below 30`; `100` gives 25 primes; `2`
lists nothing and says `0 primes below 2`. `isPrime` on the test values: 0 and 1 `false` (the `n < 2` check),
2 `true` (the loop never runs: `2 * 2 > 2`), 9 `false` at `d = 3`, 13 `true`, 25 `false` at `d = 5` — the case
that needs `<=` rather than `<` in `d * d <= n`.

Accept `d < n` as the bound in a first version; it's right, just slower. `return true` must be after the loop.

## 5. Practice projects

**Days between two dates** (from the 2024 course's date difference), with the stretch:

```java
// Days between two dates — in int arithmetic, with lesson 13's leap-year rule.
// The line to look at: dayOfYear's loop, which adds up the months before the given one.

public class DaysBetween {
    /** Returns true if year is a leap year. */
    public static boolean isLeap(int year) {
        return year % 4 == 0 && (year % 100 != 0 || year % 400 == 0);
    }

    /** Returns the number of days in month (1 to 12) of year. */
    public static int daysInMonth(int month, int year) {
        if (month == 2) {
            if (isLeap(year)) {
                return 29;
            }
            return 28;
        } else if (month == 4 || month == 6 || month == 9 || month == 11) {
            return 30;
        }
        return 31;
    }

    /** Returns which day of its year a date is: 1 January is 1. */
    public static int dayOfYear(int day, int month, int year) {
        int total = day;
        for (int m = 1; m < month; m++) {
            total += daysInMonth(m, year);
        }
        return total;
    }

    /** Main task: returns the days from the first date to the second, in the same year.
     *  Precondition: both dates are real dates in year, and the first is not after the second. */
    public static int daysBetweenInYear(int d1, int m1, int d2, int m2, int year) {
        return dayOfYear(d2, m2, year) - dayOfYear(d1, m1, year);
    }

    /** Stretch: returns a day count from a fixed starting point, so two dates can be subtracted. */
    public static int dayNumber(int day, int month, int year) {
        int total = dayOfYear(day, month, year);
        for (int y = 1; y < year; y++) {
            if (isLeap(y)) {
                total += 366;
            } else {
                total += 365;
            }
        }
        return total;
    }

    /** Stretch: returns the number of days from the first date to the second, across years.
     *  Precondition: both are real dates, and the first is not after the second. */
    public static int daysBetween(int d1, int m1, int y1, int d2, int m2, int y2) {
        return dayNumber(d2, m2, y2) - dayNumber(d1, m1, y1);
    }

    public static void main(String[] args) {
        System.out.println(daysBetweenInYear(1, 3, 7, 3, 2026));
        System.out.println(daysBetweenInYear(1, 1, 31, 12, 2026));
        System.out.println(daysBetweenInYear(28, 2, 1, 3, 2024));
        System.out.println(daysBetweenInYear(28, 2, 1, 3, 2023));
        System.out.println(daysBetween(25, 12, 2025, 1, 1, 2026));
        System.out.println(daysBetween(1, 1, 2000, 1, 1, 2026));
    }
}
```
Prints `6`, `364`, `2`, `1`, `7`, `9497`. Run on JDK 21. The last one, 1 January 2000 to 1 January 2026, is 26
years of 365 days plus 7 leap days (2000, 2004 … 2024). `dayNumber` loops over every year before the given
one, so it's slow for very large years but instant for any real date.

**Armstrong numbers**, with the stretch:

```java
// Armstrong numbers — three-digit numbers equal to the sum of the cubes of their digits.
// The line to look at: the digits taken off with % 10 and / 10, as in digitSum.

public class Armstrong {
    /** Returns the sum of each digit of n raised to the power digits. Precondition: n >= 0. */
    public static int powerSum(int n, int digits) {
        int sum = 0;
        while (n > 0) {
            int d = n % 10;
            sum += (int) Math.pow(d, digits);
            n /= 10;
        }
        return sum;
    }

    /** Returns how many digits n has. Precondition: n >= 1. */
    public static int countDigits(int n) {
        int count = 0;
        while (n > 0) {
            count++;
            n /= 10;
        }
        return count;
    }

    public static void main(String[] args) {
        for (int n = 100; n <= 999; n++) {
            if (powerSum(n, 3) == n) {
                System.out.print(n + " ");
            }
        }
        System.out.println();

        // Stretch: any number of digits, up to 99,999.
        for (int n = 1; n <= 99999; n++) {
            if (powerSum(n, countDigits(n)) == n) {
                System.out.print(n + " ");
            }
        }
        System.out.println();
    }
}
```
Prints `153 370 371 407`, then `1 2 3 4 5 6 7 8 9 153 370 371 407 1634 8208 9474 54748 92727 93084`. Run on
JDK 21. `Math.pow` returns a `double`, so the cast is needed before adding to an `int`; for these small whole
numbers it's exact. Every one-digit number is an Armstrong number of length 1 — a nice question to ask before
running.

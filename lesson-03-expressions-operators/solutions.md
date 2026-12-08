# Solutions — Lesson 3 (teacher only)

## 1. The digit splitter

```java
public class DigitSplitter {
    public static void main(String[] args) {
        int number = 482;
        int hundreds = number / 100;
        int tens = number / 10 % 10;
        int ones = number % 10;
        System.out.println(hundreds + " " + tens + " " + ones);
    }
}
```

Prints `4 8 2`. The middle digit is the one to look at: `number / 10 % 10`. Students often write
`number % 100 / 10`, which also works — accept it and ask them to explain why both do.

Check the `" "` between digits: `hundreds + tens + ones` with no Strings adds them up and prints `14`. That
is today's concatenation point turning up in the wild.

## 2. Stretch — reverse it

```java
int reversed = ones * 100 + tens * 10 + hundreds;    // 284
```

For `470` it prints `74`. Is that right? As a number, yes: `074` *is* `74`. As "the digits backwards", the
leading zero is lost. Any sentence that notices the zero disappeared is the answer you want; the fix needs
Strings (lesson 9).

## 3. Classwork — `Calculator.java` (reference, from the 2024 course)

The Pocket Calculator anchor, first version. Ported from the 2024 course's Simple Calculator (`L1S7C`):
`%` added, numbers changed from `10` and `5` to `17` and `5`.

```java
// Pocket Calculator — version 1: five operations on two numbers set in the code.
// Lesson 6 moves each operation into its own method and adds keyboard input.
// The lines to look at: `/` and `%` — between two ints, a pair.

public class Calculator {
    public static void main(String[] args) {
        int num1 = 17;
        int num2 = 5;

        int divResult = num1 / num2;
        System.out.println(num1 + " / " + num2 + " = " + divResult);

        int modResult = num1 % num2;
        System.out.println(num1 + " % " + num2 + " = " + modResult);

        int multResult = num1 * num2;
        System.out.println(num1 + " * " + num2 + " = " + multResult);

        int addResult = num1 + num2;
        System.out.println(num1 + " + " + num2 + " = " + addResult);

        int subResult = num1 - num2;
        System.out.println(num1 + " - " + num2 + " = " + subResult);
    }
}
```

Prints `17 / 5 = 3`, `17 % 5 = 2`, `17 * 5 = 85`, `17 + 5 = 22`, `17 - 5 = 12`. Compiled and run on JDK 21.
With `num2 = 0` it crashes on the first line with `ArithmeticException: / by zero` — the student's own
calculator must be kept for lesson 6, crash included; lesson 11 is where it learns to check.

## 4. Practice projects

**Seconds to clock time**, with the stretch:

```java
// Seconds to clock time — hours, minutes and seconds, then days too.
// Only / and %. No if, no subtraction, and no variable assigned twice.

public class ClockTime {
    public static void main(String[] args) {
        int total = 7384;
        int hours = total / 3600;
        int minutes = total % 3600 / 60;
        int seconds = total % 60;
        System.out.println(total + " seconds is " + hours + " h " + minutes + " min " + seconds + " s");

        // Stretch: days as well.
        int big = 200000;
        int d = big / 86400;
        int h = big % 86400 / 3600;
        int m = big % 3600 / 60;
        int s = big % 60;
        System.out.println(big + " seconds is " + d + " d " + h + " h " + m + " min " + s + " s");
    }
}
```
Prints `7384 seconds is 2 h 3 min 4 s` and `200000 seconds is 2 d 7 h 33 min 20 s`; checked on JDK 21. With
the same three lines: `59` → `0 h 0 min 59 s`, `60` → `0 h 1 min 0 s`, `0` → `0 h 0 min 0 s`. The stretch
works because `total % 3600 / 60` takes the minutes from what's left after whole hours, without subtracting.

**Fewest coins**, the `%=` version:

```java
// Fewest coins — how many 50, 20, 10, 5, 2 and 1 cent coins make the change.
// The stretch version: one variable for what's still owed, updated with %= after each coin.

public class Change {
    public static void main(String[] args) {
        int amount = 87;
        int owed = amount;

        int fifties = owed / 50;
        owed %= 50;
        int twenties = owed / 20;
        owed %= 20;
        int tens = owed / 10;
        owed %= 10;
        int fives = owed / 5;
        owed %= 5;
        int twos = owed / 2;
        owed %= 2;
        int ones = owed;

        System.out.println(amount + " cents: " + fifties + " x 50, " + twenties + " x 20, " + tens
                + " x 10, " + fives + " x 5, " + twos + " x 2, " + ones + " x 1");
    }
}
```
Prints `87 cents: 1 x 50, 1 x 20, 1 x 10, 1 x 5, 1 x 2, 0 x 1`. Checked on JDK 21: `99` → `1, 2, 0, 1, 2, 0`;
`3` → `0, 0, 0, 0, 1, 1`; `0` → all zeros. Trace for `87`: `owed` goes 87, 37, 17, 7, 2, 0.

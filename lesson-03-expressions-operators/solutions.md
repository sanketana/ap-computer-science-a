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

**Seconds to clock time**, with days:

```java
int total = 200000;
int days = total / 86400;
int hours = total % 86400 / 3600;
int minutes = total % 3600 / 60;
int seconds = total % 60;
```

`200000` → `2 d 7 h 33 min 20 s`; `7384` → `0 d 2 h 3 min 4 s`.

**Fewest coins**, the `%=` version: `int owed = 87; int fifties = owed / 50; owed %= 50;` and so on down
the coins. `87` → `1, 1, 1, 1, 1, 0`; `99` → `1, 2, 0, 1, 2, 0`.

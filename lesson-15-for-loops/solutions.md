# Solutions — Lesson 15 (teacher only)

## 1. FizzBuzz

```java
// FizzBuzz — 1 to 100: multiples of 3 say Fizz, of 5 say Buzz, of both say FizzBuzz.
// The line to look at: the first condition. It has to be the multiples of 15.

public class FizzBuzz {
    public static void main(String[] args) {
        for (int i = 1; i <= 100; i++) {
            if (i % 15 == 0) {
                System.out.println("FizzBuzz");
            } else if (i % 3 == 0) {
                System.out.println("Fizz");
            } else if (i % 5 == 0) {
                System.out.println("Buzz");
            } else {
                System.out.println(i);
            }
        }
    }
}
```

The first fifteen lines: `1 2 Fizz 4 Buzz Fizz 7 8 Fizz Buzz 11 Fizz 13 14 FizzBuzz`. Line 30 is `FizzBuzz`,
line 100 is `Buzz`. Run on JDK 21. `i % 3 == 0 && i % 5 == 0` is equally right for the first check; the only
thing that matters is that it comes first.

## 2. Bug hunt

The first wrong line is 15: it prints `Fizz` instead of `FizzBuzz`. Six lines are wrong — 15, 30, 45, 60, 75
and 90. Checked by running the buggy version on JDK 21 and comparing it with the correct one. The bug: only the
first true branch of a chain runs, and every multiple of 15 is a multiple of 3, so the `Fizz` branch catches
it and nothing else is checked. There's no branch for "both", and adding one at the bottom wouldn't help: it
has to go first.

This is the 2024 course's own FizzBuzz, unchanged; the bug was in the original.

## 3. Stretch — FizzBuzz as a while loop

```java
// FizzBuzz as a while loop: the for header's three parts, moved.

public class FizzBuzzWhile {
    public static void main(String[] args) {
        int i = 1;
        while (i <= 100) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println("FizzBuzz");
            } else if (i % 3 == 0) {
                System.out.println("Fizz");
            } else if (i % 5 == 0) {
                System.out.println("Buzz");
            } else {
                System.out.println(i);
            }
            i++;
        }
    }
}
```

`diff` prints nothing: the two outputs are identical (checked on JDK 21). The usual slip is leaving `i++` out,
which prints `1` forever (Ctrl + C), or putting it at the top of the body, which prints 2 to 101.

## 4. Classwork — `MultiplicationTable.java` (reference)

```java
// Multiplication Table — the table for any number the user types, 1 to 10.
// Then the same loop again as a while, to show they're one loop written two ways.
// The line to look at: the for header, and where its three parts went in the while.

import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Table of: ");
        int num = input.nextInt();

        for (int i = 1; i <= 10; i++) {
            System.out.println(num + " x " + i + " = " + num * i);
        }

        System.out.println("-- the same, as a while --");
        int i = 1;
        while (i <= 10) {
            System.out.println(num + " x " + i + " = " + num * i);
            i++;
        }
        input.close();
    }
}
```

`7` prints `7 x 1 = 7` to `7 x 10 = 70`, twice. `0` prints ten lines ending `= 0`, twice; `-3` prints
`-3 x 1 = -3` to `-3 x 10 = -30`, twice. Run on JDK 21. The second `int i` is legal only because the `for`
loop's `i` no longer exists — a good moment to point at scope. If the student wrote `num * i` inside the
String without brackets, Java still multiplies first (`*` before `+`), so it's right; brackets are clearer.

## 5. Practice projects

**The countdown clock:**

```java
// Countdown Clock — counts down from a number of seconds in steps of 5, as m:ss.
// The line to look at: the update, s -= 5.

public class CountdownClock {
    /** Returns seconds as m:ss. Precondition: seconds >= 0. */
    public static String clock(int seconds) {
        int m = seconds / 60;
        int s = seconds % 60;
        if (s < 10) {
            return m + ":0" + s;
        }
        return m + ":" + s;
    }

    public static void main(String[] args) {
        for (int s = 125; s >= 0; s -= 5) {
            System.out.print(clock(s) + " ");
        }
        System.out.println();
    }
}
```

Prints `2:05 2:00 1:55 … 0:05 0:00`, 26 values. Run on JDK 21. The padding `if` belongs in `clock`: then
`clock` returns a correct time for any caller, and `main` only loops.

**The growing line:**

```java
// Growing Line — a triangle of stars with one loop, by growing a String.
// The line to look at: line = line + "*", which keeps last pass's stars.

public class GrowingLine {
    public static void main(String[] args) {
        int n = 4;
        String line = "";
        for (int i = 1; i <= n; i++) {
            line = line + "*";
            System.out.println(line);
        }

        String spaces = "          ";
        line = "";
        for (int i = 1; i <= n; i++) {
            line = line + "*";
            System.out.println(spaces.substring(0, n - i) + line);
        }
    }
}
```

Prints both four-line triangles. Changing `n` to `7` prints both seven-line ones; checked on JDK 21. The
spaces String must be at least `n - 1` long, or `substring` throws
`StringIndexOutOfBoundsException` — a fair precondition to write in a comment. Lesson 18 prints
triangles with nested loops; this version is worth keeping to compare.

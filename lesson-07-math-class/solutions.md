# Solutions — Lesson 7 (teacher only)

## 1. Distance Calculator

```java
// Distance Calculator: the straight-line distance between two points.
// The line to look at: Math.sqrt of the two Math.pow calls added together.

import java.util.Scanner;

public class DistanceCalculator {
    public static double distance(int x1, int y1, int x2, int y2) {
        return Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("x1: ");
        int x1 = input.nextInt();
        System.out.print("y1: ");
        int y1 = input.nextInt();
        System.out.print("x2: ");
        int x2 = input.nextInt();
        System.out.print("y2: ");
        int y2 = input.nextInt();

        System.out.println("Distance: " + distance(x1, y1, x2, y2));

        input.close();
    }
}
```

Ported from the 2024 course's Distance Calculator (`L2S6H`); the formula is now a returning method.
`(0, 0)` to `(3, 4)` → `Distance: 5.0`; `(-1, 1)` to `(2, 5)` → `5.0` as well (3 across, 4 up). `(0, 0)`
to `(1, 1)` → `1.4142135623730951`. Checked on JDK 21.

Accept `(x2 - x1) * (x2 - x1)` in place of `Math.pow` — it's correct, and it returns an `int` square. The
point of the homework is `Math.sqrt` and a returning method.

## 2. Stretch — a random number between two numbers

```java
public static int randomBetween(int low, int high) {
    return (int) (Math.random() * (high - low + 1)) + low;
}
```

For `3` and `8`: with `0.0`, `(int) (0.0 * 6) + 3` is `3`; with `0.9999999`, `(int) (5.9999994) + 3` is
`8`. Without the `+ 1` in the count, the largest is `7`. Checked on JDK 21.

## 3. Classwork — `DiceSimulator.java` (reference)

```java
// Dice Simulator: rolls two six-sided dice and prints each roll and the total.
// Run it ten times and keep a tally of the totals.
// The line to look at: (int) (Math.random() * 6) + 1 — the range formula.

public class DiceSimulator {
    public static int roll() {
        return (int) (Math.random() * 6) + 1;
    }

    public static void main(String[] args) {
        int first = roll();
        int second = roll();
        System.out.println("You rolled " + first + " and " + second);
        System.out.println("Total: " + (first + second));
    }
}
```

A run prints, for example, `You rolled 2 and 4` and `Total: 6`. Watch the brackets round
`(first + second)`: without them, `"Total: " + first + second` prints `Total: 24` — lesson 3's
left-to-right concatenation. The twelve-sided version changes `6` to `12` and nothing else.

## 4. Practice projects

**The PIN maker**, with the stretch:

```java
// The PIN maker — a random four-digit PIN from a method, then its digits and their sum.
// Edges: Math.random() of 0.0 gives 1000; of 0.9999999 gives 9999.

public class PinMaker {
    /** Returns a random whole number from 1000 to 9999. */
    public static int newPin() {
        return (int) (Math.random() * 9000) + 1000;
    }

    public static void main(String[] args) {
        int pin = newPin();
        System.out.println("PIN: " + pin);

        // Stretch: the four digits, with / and % only.
        int d1 = pin / 1000;
        int d2 = pin / 100 % 10;
        int d3 = pin / 10 % 10;
        int d4 = pin % 10;
        System.out.println(d1 + " " + d2 + " " + d3 + " " + d4);
        System.out.println("Sum: " + (d1 + d2 + d3 + d4));
    }
}
```
Two runs on JDK 21 printed `3428` (digits `3 4 2 8`, sum `17`) and `6381` (sum `18`). The paper check:
`(int) (0.0 * 9000) + 1000` is `1000`; `(int) (0.9999999 * 9000) + 1000` is `(int) 8999.9991 + 1000`, `9999`.

**Savings with interest**, with the stretch:

```java
// Savings with interest — amount = start * (1 + rate)^years, with Math.pow.
// The stretch rounds to the cent with lesson 4's cast.

public class Savings {
    /** Returns start grown at rate per year for years years. Precondition: years >= 0. */
    public static double amountAfter(double start, double rate, int years) {
        return start * Math.pow(1 + rate, years);
    }

    public static void main(String[] args) {
        double amount = amountAfter(1000, 0.05, 10);
        System.out.println(amount);
        System.out.println((int) (amount * 100 + 0.5) / 100.0);
        System.out.println(amountAfter(1000, 0.05, 0));
    }
}
```
Prints `1628.894626777442`, `1628.89`, `1000.0`; checked on JDK 21. The unrounded amount has many decimal
places because `1.05` multiplied by itself ten times has that many, and `double` keeps about sixteen
significant digits of it.

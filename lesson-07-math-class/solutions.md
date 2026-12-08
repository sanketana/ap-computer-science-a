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

**The PIN maker:** `return (int) (Math.random() * 9000) + 1000;` — edges `1000` and `9999`. Digits:
`pin / 1000`, `pin / 100 % 10`, `pin / 10 % 10`, `pin % 10`.

**Savings with interest:** `return start * Math.pow(1 + rate, years);`. 1000, 5%, 10 years →
`1628.894626777442`; rounded with `(int) (amount * 100 + 0.5) / 100.0` → `1628.89`. 0 years →
`Math.pow(1.05, 0)` is `1.0`, so `1000.0`. Checked on JDK 21.

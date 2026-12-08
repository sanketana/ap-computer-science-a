# Solutions — Lesson 14 (teacher only)

## 1. Guessing Game (with the stretch)

```java
// Guessing Game — guess a secret number from 1 to 100; 0 gives up.
// The line to look at: the loop condition, which ends on a right guess or on 0.

import java.util.Scanner;

public class GuessingGame {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int secret = (int) (Math.random() * 100) + 1;
        int guesses = 0;

        System.out.print("Guess (1-100, 0 to give up): ");
        int guess = input.nextInt();
        while (guess != secret && guess != 0) {
            guesses++;
            if (guess < secret) {
                System.out.println("Too low.");
            } else {
                System.out.println("Too high.");
            }
            System.out.print("Guess (1-100, 0 to give up): ");
            guess = input.nextInt();
        }

        if (guess == secret) {
            guesses++;
            System.out.println("Got it in " + guesses + " guesses.");
        } else {
            System.out.println("The number was " + secret + ".");
        }
        input.close();
    }
}
```

Run on JDK 21: typing 1, 2, 3 … in order wins on the secret number with `Got it in N guesses.`, where N is the
secret; typing `0` first prints `The number was …` straight away. The loop condition in English: "keep going
while the guess is wrong and isn't 0."

Check: the secret is `(int) (Math.random() * 100) + 1`, not `* 101` and not without the `+ 1` (lesson 7);
the first `nextInt()` is before the loop and the second is the last line of the body. A student who used
`while (true)` and `break` has written what the old course did; it works, but ask for the condition
instead — a loop whose condition says when it stops is the kind the exam's code uses.

The win's extra `guesses++` is because the winning guess ends the loop before the body can count it. A student
who counts at the top of the body instead has to undo it for the `0`; either is fine if both cases come out
right.

## 2. What's the secret?

Without knowing the number, you can't tell a wrong "Too high" from a right one, and you can't steer to a win to
test the ending. Printing it makes a random program testable.

## 3. Stretch answer

Seven. Guessing the middle halves what's left each time: 100, 50, 25, 13, 7, 4, 2, 1. That's binary search,
lesson 37.

## 4. Classwork — `ReverseOrder.java` (reference)

```java
// Reverse Order Generator — counts down from a number the user types.
// Part 2 reads numbers until the user types 0, the sentinel, and counts them.
// The line to look at: n--, the update. Without it the loop never ends.

import java.util.Scanner;

public class ReverseOrder {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Count down from: ");
        int n = input.nextInt();
        while (n > 0) {
            System.out.print(n + " ");
            n--;
        }
        System.out.println("Done.");

        int count = 0;
        System.out.print("A number (0 to stop): ");
        int next = input.nextInt();
        while (next != 0) {
            count++;
            System.out.print("A number (0 to stop): ");
            next = input.nextInt();
        }
        System.out.println("You typed " + count + " numbers before the 0.");
        input.close();
    }
}
```

Run on JDK 21:

| input | prints |
|---|---|
| `5`, then `7 3 9 0` | `5 4 3 2 1 Done.` then `You typed 3 numbers before the 0.` |
| `1`, then `0` | `1 Done.` then `You typed 0 numbers before the 0.` |
| `0`, then `0` | `Done.` then `You typed 0 numbers before the 0.` |
| `-3`, then `0` | `Done.` then `You typed 0 numbers before the 0.` |

`0` and `-3` show that a loop whose condition starts false runs zero times. If part 2 counts the `0`, the read
is in the wrong place (§8, gotcha 4).

## 5. Practice projects

**Square root by guessing** (from the 2024 course's Newton's method):

```java
// Square Root — keep improving a guess until it stops changing.
// The line to look at: the while condition, which compares two guesses.

public class SquareRoot {
    /** Returns the square root of n. Precondition: n >= 0. */
    public static double squareRoot(double n) {
        if (n == 0) {
            return 0.0;
        }
        double guess = n;
        double next = (guess + n / guess) / 2;
        while (Math.abs(next - guess) > 0.0000001) {
            guess = next;
            next = (guess + n / guess) / 2;
        }
        return next;
    }

    public static void main(String[] args) {
        System.out.println(squareRoot(2) + " " + Math.sqrt(2));
        System.out.println(squareRoot(25) + " " + Math.sqrt(25));
        System.out.println(squareRoot(0.25) + " " + Math.sqrt(0.25));
        System.out.println(squareRoot(1000000) + " " + Math.sqrt(1000000));
        System.out.println(squareRoot(0) + " " + Math.sqrt(0));
    }
}
```

Prints `1.414213562373095 1.4142135623730951`, `5.0 5.0`, `0.5000000000000006 0.5`, `1000.0 1000.0`,
`0.0 0.0`. Run on JDK 21. Without the zero check, `0.0 / 0.0` is `NaN` ("not a number"); every comparison
with `NaN` is `false`, so the loop stops at once and the method returns `NaN`. The old course's `do-while`
version used `!= 0` as its condition, which is `true` for `NaN`, so it looped forever. Negative numbers never
settle, which is why the precondition is there.

**Collatz:**

```java
// Collatz — halve an even number, triple-and-add-one an odd one, until 1.
// The line to look at: the loop condition. Nobody has proved it always ends.

public class Collatz {
    /** Returns the number of steps for n to reach 1. Precondition: n >= 1. */
    public static int steps(int n) {
        int count = 0;
        while (n != 1) {
            if (n % 2 == 0) {
                n = n / 2;
            } else {
                n = 3 * n + 1;
            }
            count++;
        }
        return count;
    }

    /** Returns the largest value reached on the way to 1. Precondition: n >= 1. */
    public static int highest(int n) {
        int top = n;
        while (n != 1) {
            if (n % 2 == 0) {
                n = n / 2;
            } else {
                n = 3 * n + 1;
            }
            if (n > top) {
                top = n;
            }
        }
        return top;
    }

    public static void main(String[] args) {
        System.out.println(steps(1) + " " + steps(6) + " " + steps(7) + " " + steps(27));
        System.out.println(highest(6) + " " + highest(27));
    }
}
```

Prints `0 8 16 111`, then `16 9232`. Run on JDK 21. `steps(1)` is `0`: the condition is false at once. If
the student puts the step count and the highest value in one method, it will have to print one of them; two
methods that each return one answer is the cleaner design.

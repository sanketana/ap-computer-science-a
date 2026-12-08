# Solutions — Lesson 11 (teacher only)

## 1. Grade Checker

```java
// Grade Checker — turns a mark out of 100 into a letter grade.
// The line to look at: the first branch, which catches marks that aren't 0–100.

import java.util.Scanner;

public class GradeChecker {
    public static final int A_MIN = 90;
    public static final int B_MIN = 80;
    public static final int C_MIN = 70;
    public static final int D_MIN = 60;

    /**
     * Returns the letter grade for a mark, or "invalid" if the mark isn't 0 to 100.
     */
    public static String grade(int mark) {
        if (mark < 0) {
            return "invalid";
        } else if (mark > 100) {
            return "invalid";
        } else if (mark >= A_MIN) {
            return "A";
        } else if (mark >= B_MIN) {
            return "B";
        } else if (mark >= C_MIN) {
            return "C";
        } else if (mark >= D_MIN) {
            return "D";
        } else {
            return "F";
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Mark out of 100: ");
        int mark = input.nextInt();
        System.out.println("Grade: " + grade(mark));
        input.close();
    }
}
```

| mark | `100` | `90` | `89` | `60` | `59` | `0` | `-10` | `150` |
|---|---|---|---|---|---|---|---|---|
| grade | A | A | B | D | F | F | invalid | invalid |

Checked on JDK 21. This is the stretch version, with the constants; the plain version has the numbers in the
conditions and is otherwise the same. The two `"invalid"` branches are separate because `&&` and `||` arrive
next lesson; a student who already knows `||` and writes `mark < 0 || mark > 100` is right.

Look for: `grade` returns and doesn't print; the chain ends in `else` (without it, `missing return
statement`); `89` gives B, which shows `>=` rather than `>`. With the stretch, `A_MIN = 85` makes `88` an A.

## 2. Why the order?

`150 >= 90` is true, so if the A check comes first, `150` gets an A and the `"invalid"` branch is never
reached. The out-of-range checks have to come before any check they overlap with.

## 3. Classwork — `Calculator.java` version 3 (reference)

The lesson 6 calculator with its first `if`. Nothing was deleted: the five methods are unchanged, and the
`/` and `%` lines moved inside the `if`.

```java
// Pocket Calculator — version 3: the divide-by-zero check.
// Grown from version 2 (lesson 6): the five methods are unchanged; main now
// checks num2 before it divides.
// The line to look at: if (num2 != 0).

import java.util.Scanner;

public class Calculator {
    public static int add(int a, int b) {
        return a + b;
    }

    public static int subtract(int a, int b) {
        return a - b;
    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    /** Precondition: b != 0 */
    public static int divide(int a, int b) {
        return a / b;
    }

    /** Precondition: b != 0 */
    public static int remainder(int a, int b) {
        return a % b;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("First number: ");
        int num1 = input.nextInt();
        System.out.print("Second number: ");
        int num2 = input.nextInt();

        if (num2 != 0) {
            System.out.println(num1 + " / " + num2 + " = " + divide(num1, num2));
            System.out.println(num1 + " % " + num2 + " = " + remainder(num1, num2));
        } else {
            System.out.println("Can't divide by zero, so no / or %.");
        }
        System.out.println(num1 + " * " + num2 + " = " + multiply(num1, num2));
        System.out.println(num1 + " + " + num2 + " = " + add(num1, num2));
        System.out.println(num1 + " - " + num2 + " = " + subtract(num1, num2));

        input.close();
    }
}
```

`17 5` prints the same five lines as version 2. `17 0` prints `Can't divide by zero, so no / or %.`, then
`17 * 0 = 0`, `17 + 0 = 17` and `17 - 0 = 17`. Run on JDK 21.

## 4. Classwork — `VotingBot.java` (reference)

```java
// Voting Bot — reads an age and says whether that person can vote, and if not,
// in how many years they can.
// The line to look at: the order of the chain — the invalid ages come last.

import java.util.Scanner;

public class VotingBot {
    public static final int VOTING_AGE = 18;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = input.nextInt();

        if (age >= VOTING_AGE) {
            System.out.println("You can vote.");
        } else if (age > 0) {
            int years = VOTING_AGE - age;
            System.out.println("Not yet. You can vote in " + years + " years.");
        } else {
            System.out.println("That isn't a real age.");
        }

        input.close();
    }
}
```

| age | `18` | `30` | `17` | `1` | `0` | `-5` |
|---|---|---|---|---|---|---|
| prints | You can vote. | You can vote. | …vote in 1 years. | …vote in 17 years. | That isn't a real age. | That isn't a real age. |

Run on JDK 21. Swapping the first two branches breaks every adult age: `30 > 0` is true, so `30` is told it
can vote in `-12` years. The "1 years" extension is `else if (age == 17)` placed before `else if (age > 0)`,
or a check on `years` inside the branch.

## 5. Practice projects

**How many solutions?** (from the 2024 course's quadratic exercise):

```java
// How many real solutions does ax^2 + bx + c = 0 have?
// The line to look at: the a == 0 check, which must come first.

public class QuadraticSolutions {
    /**
     * Returns the number of real solutions of ax^2 + bx + c = 0,
     * or -1 if a is 0 (then it isn't a quadratic).
     */
    public static int solutions(int a, int b, int c) {
        if (a == 0) {
            return -1;
        }
        int discriminant = b * b - 4 * a * c;
        if (discriminant > 0) {
            return 2;
        } else if (discriminant == 0) {
            return 1;
        } else {
            return 0;
        }
    }

    public static void main(String[] args) {
        System.out.println(solutions(1, 0, -1));
        System.out.println(solutions(1, 0, 0));
        System.out.println(solutions(1, 0, 1));
        System.out.println(solutions(1, -3, 2));
        System.out.println(solutions(0, 2, 1));
    }
}
```

Prints `2`, `1`, `0`, `2`, `-1`. With the `a == 0` check moved to the bottom of the chain, `(0, 2, 1)` has
discriminant `4`, so it returns `2` before the check is ever reached: that's the point of the stretch.

**The email checker decides:**

```java
// Email Checker — decides whether an address looks sensible.
// The line to look at: each return false, one for each way an address fails.

public class EmailChecker {
    /** Returns true if email has an @ that isn't first, and a . after the @ with something between. */
    public static boolean isSensible(String email) {
        int at = email.indexOf("@");
        if (at <= 0) {
            return false;
        }
        String afterAt = email.substring(at + 1);
        int dot = afterAt.indexOf(".");
        if (dot <= 0) {
            return false;
        }
        if (dot == afterAt.length() - 1) {
            return false;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isSensible("asha.rao@school.org"));
        System.out.println(isSensible("asha.rao.school.org"));
        System.out.println(isSensible("asha@school"));
        System.out.println(isSensible("@."));
        System.out.println(isSensible("asha@school."));
        System.out.println(isSensible("asha@.org"));
    }
}
```

Prints `true`, then five `false`s. `at <= 0` covers both "no `@`" (`-1`) and "`@` first" (`0`) in one
condition. `"@."` fails at the first check; `"asha@.org"` fails because the dot comes straight after the `@`
(`dot` is `0`). The student may well write it as a chain of `else if`s ending in `return true`; that's
equally right. Using `&&` is fine if they've read ahead.

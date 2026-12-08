# Solutions — Lesson 12 (teacher only)

## 1. Voting Bot Advanced

```java
// Voting Bot Advanced — voters of 60 and over are sent to the senior line.
// The line to look at: the if inside the if.

import java.util.Scanner;

public class VotingBotAdvanced {
    public static final int VOTING_AGE = 18;
    public static final int SENIOR_AGE = 60;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your age: ");
        int age = input.nextInt();

        if (age >= VOTING_AGE) {
            if (age >= SENIOR_AGE) {
                System.out.println("You can vote. Please use the senior line.");
            } else {
                System.out.println("You can vote. Please use the main line.");
            }
        } else if (age > 0) {
            System.out.println("Not yet. You can vote in " + (VOTING_AGE - age) + " years.");
        } else {
            System.out.println("That isn't a real age.");
        }

        input.close();
    }
}
```

`60` → senior line; `59` and `18` → main line; `17` → `Not yet. You can vote in 1 years.`; `0` → `That isn't
a real age.` Run on JDK 21. Check that `60` goes to the senior line: `>= SENIOR_AGE`, not `>`. The student's
own lesson 11 lines should still be there, with the inner `if-else` added inside the first branch.

## 2. Truth tables

| `a` | `b` | `!a \|\| b` | `!(a \|\| b)` | `a && !b \|\| !a && b` |
|---|---|---|---|---|
| true | true | true | false | false |
| true | false | false | false | true |
| false | true | true | false | true |
| false | false | true | true | false |

Checked by running all four rows on JDK 21. The third is true when **exactly one** of `a` and `b` is true —
"one or the other, but not both", the everyday "or" that `||` isn't. The second column is the same as
`!a && !b`: that's lesson 13's De Morgan's law, and worth pointing at.

## 3. Stretch — no nesting

```java
if (age >= SENIOR_AGE) {
    System.out.println("You can vote. Please use the senior line.");
} else if (age >= VOTING_AGE && age < SENIOR_AGE) {
    System.out.println("You can vote. Please use the main line.");
} else if (age > 0 && age < VOTING_AGE) {
    System.out.println("Not yet. You can vote in " + (VOTING_AGE - age) + " years.");
} else {
    System.out.println("That isn't a real age.");
}
```

Same five outputs. The `&& age < SENIOR_AGE` and `&& age < VOTING_AGE` parts are true whenever they're
reached, because the branches above have already caught the larger ages, so a student who leaves them out is
also right — and has understood lesson 11. Either preference is fine if the reason is about the reader.

## 4. Classwork — `ReportCard.java` (reference)

```java
// Report Card — pass, merit or distinction across three subjects.
// Any one mark below 40 is a fail, whatever the average.
// The line to look at: the fail check comes first.

public class ReportCard {
    public static final int PASS_MARK = 40;

    /**
     * Returns "fail", "pass", "merit" or "distinction" for three marks.
     * Precondition: each mark is 0 to 100.
     */
    public static String result(int m1, int m2, int m3) {
        if (m1 < PASS_MARK || m2 < PASS_MARK || m3 < PASS_MARK) {
            return "fail";
        }
        double average = (m1 + m2 + m3) / 3.0;
        if (average >= 75) {
            return "distinction";
        } else if (average >= 60) {
            return "merit";
        } else {
            return "pass";
        }
    }

    public static void main(String[] args) {
        System.out.println(result(90, 85, 80));
        System.out.println(result(90, 85, 39));
        System.out.println(result(60, 60, 60));
        System.out.println(result(75, 75, 74));
        System.out.println(result(40, 40, 40));
        System.out.println(result(100, 100, 25));
    }
}
```

Prints `distinction`, `fail`, `merit`, `merit`, `pass`, `fail`. Run on JDK 21. `(100, 100, 25)` is the case
that proves the fail check comes first: its average is exactly 75. Accept a nested version (`if` no mark
fails, then the average chain inside) if it gives the same six answers.

## 5. Practice projects

**Does it fit?** (from the 2024 course's triangle fit):

```java
// Triangle Fit — does triangle 1 fit inside triangle 2?
// The line to look at: fits checks both are triangles before comparing sides.

public class TriangleFit {
    /** Returns true if sides a, b, c can make a triangle. Precondition: all sides > 0. */
    public static boolean isTriangle(int a, int b, int c) {
        return a + b > c && a + c > b && b + c > a;
    }

    /**
     * Returns true if both are triangles and each side of the first is no longer than
     * the matching side of the second.
     * Precondition: each triangle's sides are given shortest first (a1 <= b1 <= c1, a2 <= b2 <= c2).
     */
    public static boolean fits(int a1, int b1, int c1, int a2, int b2, int c2) {
        return isTriangle(a1, b1, c1) && isTriangle(a2, b2, c2)
                && a1 <= a2 && b1 <= b2 && c1 <= c2;
    }

    public static void main(String[] args) {
        System.out.println(fits(1, 1, 1, 1, 1, 1));
        System.out.println(fits(1, 1, 1, 2, 2, 2));
        System.out.println(fits(2, 3, 4, 2, 3, 3));
        System.out.println(fits(1, 2, 3, 5, 5, 5));
        System.out.println(fits(3, 4, 5, 4, 5, 6));
    }
}
```

Prints `true`, `true`, `false`, `false`, `true`. `(2, 3, 4)` into `(2, 3, 3)` fails on `c1 <= c2`; `(1, 2, 3)`
isn't a triangle, because `1 + 2 > 3` is false. The single-`return` bodies above are the stretch; an `if`
version is fine for the main task. Thanks to `&&` short-circuiting, the side comparisons are never made when
either triangle fails.

**The cinema ticket:**

```java
// Cinema Ticket — price from age, day and student card.
// The line to look at: the Tuesday rule, which beats every other rule.

public class CinemaTicket {
    /**
     * Returns the ticket price in rupees.
     * Precondition: age >= 0; day is 1 (Monday) to 7 (Sunday).
     */
    public static int price(int age, int day, boolean student) {
        if (day == 2) {
            return 100;
        }
        if (age < 12 || age >= 65) {
            return 120;
        }
        if (student && day <= 5) {
            return 150;
        }
        if (day >= 6) {
            return 250;
        }
        return 200;
    }

    public static void main(String[] args) {
        System.out.println(price(30, 1, false));
        System.out.println(price(30, 6, false));
        System.out.println(price(8, 6, false));
        System.out.println(price(70, 2, false));
        System.out.println(price(19, 3, true));
        System.out.println(price(19, 7, true));
        System.out.println(price(19, 2, true));
    }
}
```

Prints `200`, `250`, `120`, `100`, `150`, `250`, `100` for the seven cases in `main`. Run on JDK 21. The
order of the `if`s is the rule order; each `return` ends the method, so no `else` is needed.

The stretch, with the Sunday rule:

```java
// Cinema Ticket, stretch — children go free on a Sunday.
// The line to look at: the Sunday rule, which must come before the child rule.

public class CinemaTicketSunday {
    /**
     * Returns the ticket price in rupees.
     * Precondition: age >= 0; day is 1 (Monday) to 7 (Sunday).
     */
    public static int price(int age, int day, boolean student) {
        if (day == 2) {
            return 100;
        }
        if (day == 7 && age < 12) {
            return 0;
        }
        if (age < 12 || age >= 65) {
            return 120;
        }
        if (student && day <= 5) {
            return 150;
        }
        if (day >= 6) {
            return 250;
        }
        return 200;
    }

    public static void main(String[] args) {
        System.out.println(price(30, 1, false));
        System.out.println(price(30, 6, false));
        System.out.println(price(8, 6, false));
        System.out.println(price(70, 2, false));
        System.out.println(price(19, 3, true));
        System.out.println(price(19, 7, true));
        System.out.println(price(19, 2, true));
        System.out.println(price(8, 7, false));
        System.out.println(price(8, 2, false));
    }
}
```

Prints the same seven prices, then `0` for a child on a Sunday and `100` for a child on a Tuesday; checked on
JDK 21. The Sunday rule has to go above the child rule, or the child gets 120; it can go above or below the
Tuesday rule, since a Sunday is never a Tuesday. Only test cases with a child on a Sunday change.

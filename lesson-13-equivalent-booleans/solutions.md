# Solutions — Lesson 13 (teacher only)

## 1. Ten rewrites

```
1.  !a || !b
2.  !a && !b
3.  x <= 5
4.  x != y
5.  x >= 0 && x <= 100
6.  age < 18 || age >= 60
7.  !done && count != 10
8.  x == 3 || y == 3
9.  a && !b
10. !a || (!b && !c)
```

All ten checked on JDK 21 against the originals for every combination of the `boolean`s and every `x` and
`age` from -3 to 103 and `y` and `count` from -3 to 12. Number 9: `!(!a || b)` is `!!a && !b`, and `!!a` is
`a`. Number 10: the brackets in the answer matter; `!a || !b && !c` means the same because `&&` comes first,
but the brackets are clearer. For number 6, look for the boundary tests at 18 and 60.

## 2. Stretch — catch the wrong rewrite

| | a counterexample | original | wrong rewrite | correct rewrite |
|---|---|---|---|---|
| A | `x = 5, y = 10` | `true` | `false` | `x <= 5 \|\| y <= 5` |
| B | `a = true, b = false` | `false` | `true` | `!a && !b` |
| C | `x = 0` | `true` | `false` | `x < 1 \|\| x > 9` |

Checked on JDK 21. Other counterexamples are fine: for A, any input with `x` or `y` exactly `5` and the other
not below `5`; for B, any row where `a` and `b` differ; for C, any `x` outside 1 to 9. C is the one that's
never true: no number is both under 1 and over 9. That's the same mistake as `outside2` in the self-check.

## 3. `==` or `equals`

```
true
false
true
true
cat
```

Run on JDK 21. `t = s` copies the arrow, so `s == t` is `true`. `u` is built with `+` while the program runs,
so it's a separate object: `==` is `false`, `equals` is `true`. Line 4 is `false || true`. The last line is
the lesson 8 point: `t = "dog";` points `t` at a different object; `s` still points at `"cat"`. Strings can't
be changed, only replaced.

## 4. Classwork — `LeapYear.java` (reference)

```java
// Leap Year Finder — the same rule written two ways, tested on the same years.
// The line to look at: the single return in isLeap, against the nested ifs.

public class LeapYear {
    /** Returns true if year is a leap year. Nested-if version. */
    public static boolean isLeapNested(int year) {
        if (year % 4 == 0) {
            if (year % 100 == 0) {
                if (year % 400 == 0) {
                    return true;
                } else {
                    return false;
                }
            } else {
                return true;
            }
        } else {
            return false;
        }
    }

    /** Returns true if year is a leap year. One boolean expression. */
    public static boolean isLeap(int year) {
        return year % 4 == 0 && (year % 100 != 0 || year % 400 == 0);
    }

    public static void test(int year) {
        System.out.println(year + ": " + isLeapNested(year) + " " + isLeap(year));
    }

    public static void main(String[] args) {
        test(2024);
        test(2023);
        test(1900);
        test(2000);
        test(2100);
        test(1600);
    }
}
```

Prints:

```
2024: true true
2023: false false
1900: false false
2000: true true
2100: false false
1600: true true
```

Run on JDK 21. The reflection's counterexample: the correct rewrite of `!(year % 4 == 0 && year % 100 != 0)` is
`year % 4 != 0 || year % 100 == 0`. The friend's `&&` version disagrees on any year not divisible by 4, such
as 2023: the original is `true`, the friend's is `false`.

## 5. Practice projects

**Are they the same?** (from the 2024 course's De Morgan simplifier):

```java
// Boolean Expression — are two expressions equivalent? Check all eight rows.
// The line to look at: the && chain in main that collects all eight answers.

public class Equivalence {
    public static boolean left(boolean a, boolean b, boolean c) {
        return !(a || b) && c;
    }

    public static boolean right(boolean a, boolean b, boolean c) {
        return !a && !b && c;
    }

    /** Prints one row of the truth table and returns true if the two sides agree on it. */
    public static boolean row(boolean a, boolean b, boolean c) {
        boolean same = left(a, b, c) == right(a, b, c);
        System.out.println(a + " " + b + " " + c + " | " + left(a, b, c) + " " + right(a, b, c) + " " + same);
        return same;
    }

    public static void main(String[] args) {
        boolean r1 = row(true, true, true);
        boolean r2 = row(true, true, false);
        boolean r3 = row(true, false, true);
        boolean r4 = row(true, false, false);
        boolean r5 = row(false, true, true);
        boolean r6 = row(false, true, false);
        boolean r7 = row(false, false, true);
        boolean r8 = row(false, false, false);
        boolean all = r1 && r2 && r3 && r4 && r5 && r6 && r7 && r8;
        System.out.println("equivalent: " + all);
    }
}
```

Eight rows, every one ending `true`, then `equivalent: true`. Run on JDK 21. The stretch replaces the body
of `right` three times, running the program after each:

```java
return !(a || b || !c);     // equivalent: true
return !a || !b && c;       // equivalent: false
return !(a || b) || c;      // equivalent: false
```

The counterexample rows, from those runs:

- `!(a || b || !c)` **is** equivalent: De Morgan gives `!a && !b && c`.
- `!a || !b && c` isn't. Counterexamples: `true false true`, `false true true`, `false true false`,
  `false false false`.
- `!(a || b) || c` isn't. Counterexamples: `true true true`, `true false true`, `false true true`,
  `false false false`.

Any one counterexample per rewrite is enough. The `&&` chain over `r1` to `r8` is the loop the student will
write in lesson 16, done by hand.

**The login check:**

```java
// Login — compares a typed username with the stored one.
// The line to look at: equals, where == would say "not found" every time.

import java.util.Scanner;

public class Login {
    public static final String USERNAME = "asha";

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Username: ");
        String typed = input.nextLine();

        System.out.println("== says " + (typed == USERNAME));
        if (typed.equals(USERNAME)) {
            System.out.println("Welcome back, " + typed + ".");
        } else if (typed.compareTo(USERNAME) < 0) {
            System.out.println("Not found. " + typed + " comes before " + USERNAME + " alphabetically.");
        } else {
            System.out.println("Not found. " + typed + " comes after " + USERNAME + " alphabetically.");
        }
        input.close();
    }
}
```

Run on JDK 21 with `asha`: `== says false`, then `Welcome back, asha.` With `bob`: comes after; with `abe`:
comes before. `nextLine()` builds a new String from the keyboard, so `==` against the stored name is `false`
even when the letters match. The `== says` line is the evidence; a student's version can drop it once they've
seen it.

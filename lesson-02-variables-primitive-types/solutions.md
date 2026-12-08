# Solutions — Lesson 2 (teacher only)

## 1. More subjects, and a maximum

Any marks out of 80. The parts to check:

```java
public class ExamMarks {
    public static void main(String[] args) {
        final int MAX_MARKS = 80;
        int mathScore = 76;
        int scienceScore = 66;
        int historyScore = 59;
        int englishScore = 71;
        int computingScore = 80;
        int artScore = 45;

        System.out.println("Math: " + mathScore);
        // … one line per subject …
        int total = mathScore + scienceScore + historyScore
                + englishScore + computingScore + artScore;
        System.out.println("Total: " + total + " out of " + (6 * MAX_MARKS));
    }
}
```

Prints `Total: 397 out of 480` with these marks. The error they should have copied is
`cannot assign a value to final variable MAX_MARKS`.

Watch for `"out of " + 6 * MAX_MARKS` without brackets: it happens to work because `*` binds before `+`.
`"out of " + 6 + MAX_MARKS` doesn't — it prints `out of 680`. If a student hit that, it is lesson 3's
concatenation point; note it and move on.

## 2. Stretch — percentages

With `scienceScore = 66` and `MAX_MARKS = 80`:

- `scienceScore * 100 / MAX_MARKS` → `82` (the true value is 82.5; the `.5` is dropped)
- `scienceScore / MAX_MARKS * 100` → `0`

`66 / 80` between two `int`s is `0`, and `0 * 100` is `0`. Any guess that says "the division throws away
the decimal part" is right, and is exactly lesson 3's opening. Don't teach it here — praise the guess and
use it in l03's recap.

## 3. Classwork — `ExamMarks.java` (reference, from the 2024 course)

Ported from the 2024 course's Exam Marks (`L1S4H`): class renamed from `Main`, total added.

```java
// Exam Marks — marks stored in variables, printed with a total.
// The line to look at: `int total = ...` — it reads three variables and stores a fourth.

public class ExamMarks {
    public static void main(String[] args) {
        int mathScore = 95;
        int scienceScore = 88;
        int historyScore = 79;

        System.out.println("Math score: " + mathScore);
        System.out.println("Science score: " + scienceScore);
        System.out.println("History score: " + historyScore);

        int total = mathScore + scienceScore + historyScore;
        System.out.println("Total: " + total);
    }
}
```

Prints the three scores, then `Total: 262`. Compiled and run on JDK 21.

## 4. Practice projects

**The honest swap**, with a third variable and then the stretch without one:

```java
// The honest swap — swap two ints, first with a third variable, then without one.

public class Swap {
    public static void main(String[] args) {
        int a = 12;
        int b = 30;

        int temp = a;    // temp: 12
        a = b;           // a: 30
        b = temp;        // b: 12
        System.out.println("a = " + a + ", b = " + b);

        // Stretch: no third variable. Start again from 12 and 30.
        a = 12;
        b = 30;
        a = a + b;       // a: 42
        b = a - b;       // b: 12
        a = a - b;       // a: 30
        System.out.println("a = " + a + ", b = " + b);
    }
}
```
Prints `a = 30, b = 12` twice; checked on JDK 21, and with `-5` and `8` it gives `a = 8, b = -5`. Trace table
for the stretch:

| line | `a` | `b` |
|---|---|---|
| `a = a + b;` | 42 | 30 |
| `b = a - b;` | 42 | 12 |
| `a = a - b;` | 30 | 12 |

It can overflow for huge values — a lesson 4 point, not worth raising unless asked.

**Table to program:**

```java
// Table to program — five lines that produce the trace table exactly.
// Lines 3 to 5 contain no numbers: every value comes from another variable.

public class TableToProgram {
    public static void main(String[] args) {
        int p = 4;          // line 1
        int q = 9;          // line 2
        int r = p + q;      // line 3: 13
        p = r;              // line 4: p is 13
        r = p - q;          // line 5: r is 4
        System.out.println(p + " " + q + " " + r);
    }
}
```
Prints `13 9 4`; checked on JDK 21. Lines 3 to 5 contain no numbers, which is the stretch.

# Solutions — Lesson 10 (teacher only)

## 1. The Unit 1 practice set

Every question is original. Each snippet was run on JDK 21 (with lesson 8's `Rectangle` where used), and
the keyed answer is the actual output.

**Key:** 1 C · 2 C · 3 A · 4 D · 5 B · 6 B · 7 C · 8 D · 9 A · 10 C · 11 B · 12 D.

| Q | topic | correct | where the wrong options come from |
|---|---|---|---|
| 1 | 1.3 | `Say "hi"\n` | A: `\\n` read as a newline; B: escapes printed literally; D: `\\` printed as two backslashes |
| 2 | 1.6 | `5` | 7, 14, 4, 5. A: `%=` read as `/=` (14 / 5 = 2, then 3); B: `x++` skipped; D: `%=` skipped (14 + 1) |
| 3 | 1.5 | `4.0` | B: integer division missed; C: a `double` printed without `.0`; D: "rounded" 4.25 up |
| 4 | 1.5 | `-2147483647` | A: no overflow; B: overflow by one, not two; C: overflow taken as an error |
| 5 | 1.2, 1.5 | B | A widens; C is integer division stored as `2.0`; D is a legal cast |
| 6 | 1.9 | `123` | A: `f` read as adding; C: the calls' results joined as text; D: only the inner call |
| 7 | 1.10 | `int double` | A: `5 / 2` taken as `2.5`; B: `5 / 2.0` taken as an `int`; D: both reversed |
| 8 | 1.11 | `10.0` | A: `Math.pow` taken to return an `int`; B: `+` read as joining text; C: `2, 3` read as `2 * 3` |
| 9 | 1.13, 1.14 | `4` | B: `b` taken to follow `a` to `null`; C: the same, as a crash; D: `null` taken as zero |
| 10 | 1.15 | `boardkey` | A: the two pieces joined back in their original order; B: index counted from 1; D: `substring(0, 3)` stopping at 2 |
| 11 | 1.15 | `true 2 4` | A: `equals` confused with `==`; C: `indexOf` counted from 1; D: length off by one |
| 12 | 1.12, 1.13 | 2 | A: one object per variable; B: "they're all the same rectangle"; C: miscounted |

Question 11 is worth a sentence in the debrief: `a == b` would be `false` here — `b` is built at run time,
so it's a different object with the same letters. That's lesson 9's reason for `equals`.

## 2. Mark it and log it

There's no single answer. Look for "why" entries that name a rule ("`/` between ints drops the decimal")
rather than an attitude ("careless", "rushed"). If two misses share a reason, that's the re-teach for the
next recap. Keep a copy of the topics the student missed: lesson 20's checkpoint should check them again.

## 3. Practice projects

**Write the question.** The student's question will be their own; run its code before accepting the key, and
reject any wrong option that no real mistake would produce. A complete model answer:

> ```java
> String s = "COMPUTER";
> int n = s.length() / 3;
> System.out.println(s.substring(n, n + 3) + (7 / 2));
> ```
>
> What is printed?
>
> A. `MPU3.5` — integer division missed: `7 / 2` worked out as `3.5`
> B. `MPU3` — correct
> C. `MPUT3` — `substring`'s end index included
> D. `OMP3` — indexes counted from 1, so `n` is taken as the second letter

Run on JDK 21 to confirm the key:

```java
// Runs the model question's code, to confirm the keyed answer.

public class QuestionCheck {
    public static void main(String[] args) {
        String s = "COMPUTER";
        int n = s.length() / 3;
        System.out.println(s.substring(n, n + 3) + (7 / 2));
    }
}
```
It prints `MPU3`, so the key is **B**. `8 / 3` is `2`, and `substring(2, 5)` is `"MPU"`.

**The receipt**, with the stretch:

```java
// The receipt — item, total, total rounded to the nearest whole unit, and a receipt code.
// Every calculation is a method that returns; main only reads and prints.

import java.util.Scanner;

public class Receipt {
    /** Returns price times quantity. */
    public static double total(double price, int quantity) {
        return price * quantity;
    }

    /** Returns amount rounded to the nearest whole number. Precondition: amount >= 0. */
    public static int roundToWhole(double amount) {
        return (int) (amount + 0.5);
    }

    /** Returns the item's first three letters and a random number from 100 to 999.
     *  Precondition: item has at least three characters. */
    public static String receiptCode(String item) {
        int number = (int) (Math.random() * 900) + 100;
        return item.substring(0, 3) + number;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Item: ");
        String item = input.nextLine();
        System.out.print("Price: ");
        double price = input.nextDouble();
        System.out.print("Quantity: ");
        int quantity = input.nextInt();

        double t = total(price, quantity);
        System.out.println();
        System.out.println("Item:     " + item);
        System.out.println("Total:    " + t);
        System.out.println("Rounded:  " + roundToWhole(t));
        System.out.println("Code:     " + receiptCode(item));
        input.close();
    }
}
```
Run on JDK 21 with `Blue pen`, `2.25`, `2`: `Total: 4.5`, `Rounded: 5`, and a code like `Blu554`. With `Tea`,
`0.5`, `3`: `Total: 1.5`, `Rounded: 2`. The brackets in `receiptCode` matter: without them round the random
part, `+ 100` would join as text. The number is always 100 to 999, so always three digits. This version reads
the item with `nextLine()` first, so there's no leftover newline to fix; if the student asks for the item after
a number, they need lesson 5's throw-away `nextLine()`. Lessons used: 3 (`*`), 4 (cast), 5 (`Scanner`), 6
(methods), 7 (`Math.random`), 9 (`substring`); lesson 8's objects appear as the String and the `Scanner`.

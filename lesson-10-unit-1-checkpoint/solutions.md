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

**Write the question:** run the student's code before accepting the key. Good distractors are ones you can
name; reject any that no real mistake would produce.

**The receipt:** methods along these lines:

```java
public static double total(double price, int quantity) {
    return price * quantity;
}

public static int roundToWhole(double amount) {
    return (int) (amount + 0.5);
}

public static String receiptCode(String item) {
    return item.substring(0, 3) + ((int) (Math.random() * 900) + 100);
}
```

Watch the brackets in `receiptCode`: without them round the random part, `+ 100` joins as text. The
random part's range is 100 to 999 (`* 900`, `+ 100`). Item names shorter than three letters crash
`substring(0, 3)` — a precondition to document.

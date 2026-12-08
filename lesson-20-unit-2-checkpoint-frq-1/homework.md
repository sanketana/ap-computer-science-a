# Homework — Lesson 20

## 1. The Unit 2 practice set

Twelve questions in the exam's format. Set a timer for **25 minutes** and work on paper, with no compiler —
just like the exam. Write an answer letter for every question, even if you have to guess (and mark the
guesses). Each snippet runs inside a `main`.

### Question 1

What is printed?

```java
int score = 85;
String r = "";
if (score > 60) {
    r += "C";
}
if (score > 80) {
    r += "B";
} else if (score > 90) {
    r += "A";
} else {
    r += "F";
}
System.out.println(r);
```

A. `B`  B. `CBA`  C. `CB`  D. `CF`

### Question 2

What is printed?

```java
int x = 0;
int y = 5;
if (x != 0 && y / x > 1) {
    System.out.println("one");
} else if (x == 0 || y / x > 1) {
    System.out.println("two");
} else {
    System.out.println("three");
}
```

A. `one`  B. `two`  C. `three`  D. Nothing: an `ArithmeticException` is thrown.

### Question 3

`a` and `b` are `int` variables. Which expression is equivalent to `!(a > 5 || b <= 3)` for all values of `a`
and `b`?

A. `a <= 5 || b > 3`  B. `a < 5 && b > 3`  C. `a > 5 && b <= 3`  D. `a <= 5 && b > 3`

### Question 4

What is printed?

```java
int n = 50;
int steps = 0;
while (n > 1) {
    n = n / 3;
    steps++;
}
System.out.println(steps + " " + n);
```

A. `3 1`  B. `4 0`  C. `3 0`  D. `2 5`

### Question 5

This loop prints `2 5 8 11 `:

```java
for (int k = 2; k < 12; k += 3) {
    System.out.print(k + " ");
}
```

Which of these prints exactly the same thing?

```java
// A
int k = 2;
while (k < 12) {
    k += 3;
    System.out.print(k + " ");
}

// B
int k = 2;
while (k < 12) {
    System.out.print(k + " ");
    k += 3;
}

// C
int k = 2;
while (k < 11) {
    System.out.print(k + " ");
    k += 3;
}

// D
int k = 2;
while (k < 12)
    System.out.print(k + " ");
    k += 3;
```

### Question 6

What is printed?

```java
int best = 0;
for (int i = 1; i <= 5; i++) {
    int v = (i * 7) % 5 - 5;
    if (v > best) {
        best = v;
    }
}
System.out.println(best);
```

A. `-1`  B. `-5`  C. `0`  D. `-3`

### Question 7

What is printed?

```java
int n = 4072;
int result = 0;
while (n > 0) {
    result = result * 10 + n % 10;
    n /= 10;
}
System.out.println(result);
```

A. `2704`  B. `4072`  C. `274`  D. `13`

### Question 8

What is printed?

```java
String s = "banana";
int count = 0;
for (int i = 0; i < s.length() - 1; i++) {
    if (s.substring(i, i + 2).equals("an")) {
        count++;
    }
}
System.out.println(count);
```

A. `3`  B. `1`  C. Nothing: a `StringIndexOutOfBoundsException` is thrown.  D. `2`

### Question 9

What is printed?

```java
String w = "planet";
String out = "";
for (int i = 0; i < w.length(); i += 2) {
    out += w.substring(i, i + 1);
}
System.out.println(out);
```

A. `lnt`  B. `planet`  C. `pae`  D. `eap`

### Question 10

What is printed?

```java
for (int i = 1; i <= 3; i++) {
    for (int j = i; j <= 3; j++) {
        System.out.print(i * j + " ");
    }
    System.out.println();
}
```

A. three lines: `1 2 3`, then `4 6`, then `9`
B. three lines: `1 2 3`, then `2 4 6`, then `3 6 9`
C. three lines: `1`, then `2 4`, then `3 6 9`
D. one line: `1 2 3 4 6 9`

### Question 11

`n` is a positive `int`. How many times is `x++` executed?

```java
for (int i = 0; i < n; i++) {
    for (int j = i; j < n; j++) {
        x++;
    }
}
```

A. `n * n`  B. `n * (n - 1) / 2`  C. `n`  D. `n * (n + 1) / 2`

### Question 12

What is printed?

```java
int a = 4;
int b = 9;
if (a > 3) {
    if (b < 5) {
        System.out.print("P");
    } else if (a + b > 12) {
        System.out.print("Q");
    }
} else {
    System.out.print("R");
}
System.out.println("S");
```

A. `S`  B. `QS`  C. `RS`  D. `PQS`

## 2. Mark it and log it

Your teacher will give you the key. Mark your answers, then for every miss — and every right answer that was a
guess — add a row to your error log: the question, the topic, what you said, the answer, why you got it wrong,
and the rule. Then look down the "why" column. If two misses share a reason, write that reason at the top of
the page.

## 3. Stretch — a second FRQ 1, under time

Another original question in the exam's format, like the one you wrote in class. Set a timer for
**22 minutes**, type your answer in a plain text editor, and don't compile it. Your teacher will mark it
against a 7-point scoring guide.

A fitness app records how many steps its user walks each day. The class `StepTracker` contains a helper
method `stepsOn` and two methods for you to write.

```java
public class StepTracker {
    /** Returns the number of steps walked on the given day.
     *  Precondition: day >= 1 */
    public static int stepsOn(int day) {
        /* implementation not shown */
    }

    /** Returns the length of the longest run of consecutive days, from day 1 to day lastDay
     *  inclusive, on which the steps walked were at least goal.
     *  Returns 0 if no day reached goal.
     *  Precondition: lastDay >= 1, goal > 0 */
    public static int longestStreak(int goal, int lastDay) {
        /* to be implemented in part A */
    }

    /** Returns digits with a comma between every group of three digits, counting from the right.
     *  Precondition: digits.length() >= 1; digits contains only the characters 0 to 9. */
    public static String withCommas(String digits) {
        /* to be implemented in part B */
    }
}
```

**Part A.** Write `longestStreak`. You must use `stepsOn` appropriately to receive full credit.

For example, suppose the steps on days 1 to 10 are:

| day | 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 | 9 | 10 |
|---|---|---|---|---|---|---|---|---|---|---|
| steps | 8000 | 12000 | 10500 | 3000 | 11000 | 10000 | 15000 | 9999 | 10000 | 20000 |

| call | returns | why |
|---|---|---|
| `longestStreak(10000, 10)` | `3` | days 5, 6 and 7 |
| `longestStreak(12000, 10)` | `1` | days 2, 7 and 10 each reach 12000, but no two in a row |
| `longestStreak(25000, 10)` | `0` | no day reaches 25000 |
| `longestStreak(8000, 3)` | `3` | days 1, 2 and 3 |

**Part B.** Write `withCommas`.

| call | returns |
|---|---|
| `withCommas("1234567")` | `"1,234,567"` |
| `withCommas("1000")` | `"1,000"` |
| `withCommas("999")` | `"999"` |
| `withCommas("7")` | `"7"` |

# Solutions — Lesson 1 (teacher only)

## 1. The scorecard

Any team and any numbers. What to check is the output, not the content:

```java
public class Scorecard {
    public static void main(String[] args) {
        System.out.println("Mumbai Indians vs Chennai Super Kings");
        System.out.println("=====================================");
        System.out.println("Batter            Runs   Balls");
        System.out.println("Rohit Sharma        68      45");
        System.out.println("Suryakumar Yadav    41      22");
        System.out.println("Tilak Varma          9      11");
        System.out.println();
        System.out.println("Result: \"Mumbai won by 6 wickets\"");
    }
}
```

The escaped quotes on the last line are the point of the task. A student who wrote `'Mumbai won'` with
single quotes dodged it — ask them for the double quotes. Check that they wrote a prediction before the
first run, and what they got wrong in it: that tells you whether `print`/`println` landed.

A student whose numbers are stored in variables has gone ahead to lesson 2. Fine — but the homework is about
output.

## 2. Stretch — line the columns up

Spaces counted by hand, as in the reference above. The sentence you want is something like "every time a
name changes length I have to recount the spaces". `printf` and `String.format` solve it, and are not on
the exam — mention them only if asked.

## 3. Classwork — `FavouriteSports.java` (reference)

```java
public class FavouriteSports {
    public static void main(String[] args) {
        System.out.println("My two sports");
        System.out.println("-------------");
        System.out.println("1. Cricket");
        System.out.println("2. Football");
        System.out.println();
        System.out.println("Five players I rate (out of 10)");
        System.out.println("-------------------------------");
        System.out.println("Virat Kohli      9");
        System.out.println("Smriti Mandhana  9");
        System.out.println("Jasprit Bumrah  10");
        System.out.println("Lionel Messi    10");
        System.out.println("Aitana Bonmati   9");
    }
}
```

Compiled and run on JDK 21. The student's version will differ in content; it must compile, run, and look
the way they predicted.

## 4. Practice projects

**The escape test**, one statement:

```java
System.out.println("\"Hello,\" she said.\nThe file is in C:\\apcsa\\lesson01\nA backslash looks like \\ and a quote looks like \"");
```

**Break it on purpose.** A missing `}` at the end of `main` usually gives one message
(`reached end of file while parsing`); an unescaped quote gives two (`')' expected` and `';' expected`), because once the string ends early
the rest of the line is unreadable.

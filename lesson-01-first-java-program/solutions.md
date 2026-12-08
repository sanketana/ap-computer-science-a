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

**The escape test:**

```java
// The escape test — three lines of tricky output.
// Version 1 uses three println statements; the stretch is the single one below them.

public class EscapeTest {
    public static void main(String[] args) {
        System.out.println("\"Hello,\" she said.");
        System.out.println("The file is in C:\\apcsa\\lesson01");
        System.out.println("A backslash looks like \\ and a quote looks like \"");

        System.out.println();

        // Stretch: one statement, every line break from \n.
        System.out.println("\"Hello,\" she said.\nThe file is in C:\\apcsa\\lesson01\nA backslash looks like \\ and a quote looks like \"");
    }
}
```
Both halves print the same three lines, checked on JDK 21:

```
"Hello," she said.
The file is in C:\apcsa\lesson01
A backslash looks like \ and a quote looks like "
```

Check for trailing spaces with the student: put the cursor at the end of each line in the output.

**Break it on purpose.** One complete answer, made by breaking a copy of `FavouriteSports.java` five ways and
compiling each on JDK 21:

| mistake | message | how you'd find it from the message |
|---|---|---|
| missing `;` after `println("My two sports")` | `FavouriteSports.java:3: error: ';' expected` | line 3, and the `^` points just past the `)` |
| last `}` deleted | `FavouriteSports.java:5: error: reached end of file while parsing` | the line is the last one: count the `{` and `}` |
| `system.out.println` (lower-case s) | `FavouriteSports.java:4: error: package system does not exist` | Java read `system` as a package name; check capitals on that line |
| file saved as `Favourite.java` | `class FavouriteSports is public, should be declared in a file named FavouriteSports.java` | the message names the fix |
| `"My "two" sports"` | `')' expected` and `';' expected`, both on line 3 | the stretch answer: one mistake, two messages |

The stretch: the unescaped quote ends the String after `My `, so Java reads `two` as code, and nothing after it
on the line makes sense: two messages from one mistake. A student's predictions will be rougher; what to look
for is that they read the line number and the `^` before anything else.

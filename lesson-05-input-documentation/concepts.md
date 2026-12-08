# Input, Comments and Documentation

## The Idea

A program with every value typed into the code does the same thing every time. To make it answer
*someone*, it has to ask. In Java, the usual way to read from the keyboard is a `Scanner`.

The second idea is documentation: writing down, next to the code, what a piece of code needs and what it
promises. A comment is text the compiler ignores; documentation is the comment a person reads to use your
code without reading the code itself. Every free-response question on the exam is written this way: a
comment that says what a method must do, then the method's header.

## How It Works

**Reading input with `Scanner`.**

```java
import java.util.Scanner;               // at the very top of the file

public class Greeter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Name? ");
        String name = input.nextLine();   // a whole line of text

        System.out.print("Age? ");
        int age = input.nextInt();        // one whole number

        System.out.print("Height in m? ");
        double height = input.nextDouble(); // one decimal number

        System.out.println(name + ", " + age + ", " + height);
    }
}
```

| method | reads | returns |
|---|---|---|
| `nextLine()` | everything up to the end of the line | a `String` (the newline itself is thrown away) |
| `nextInt()` | the next whole number | an `int` |
| `nextDouble()` | the next number | a `double` |

`Scanner` is a class from Java's library, so the file needs `import java.util.Scanner;`. `System.in` is the
keyboard.

**The leftover newline.** When you type `15` and press Enter, the program receives `15\n`. `nextInt()` reads
the `15` and stops. The `\n` is still waiting. The next `nextLine()` reads up to that `\n` — which is
straight away — and returns an empty `String`.

```java
int age = input.nextInt();
String food = input.nextLine();     // "" — it read the end of the age line
```

The fix is to throw away the rest of the line after a number:

```java
int age = input.nextInt();
input.nextLine();                   // throw away the rest of the age line
String food = input.nextLine();     // now waits for the food
```

You only need this when a `nextLine()` comes after a `nextInt()` or `nextDouble()`.

**Comments.** The compiler skips them entirely.

```java
// a single-line comment: from // to the end of the line

/* a multi-line comment:
   everything between the markers */

/**
 * A documentation comment (Javadoc), placed just above a class or method.
 */
```

**Preconditions and postconditions.** A method's documentation says two things:

- a **precondition**: what must be true *before* the method is called. Making it true is the **caller's**
  job. The method doesn't have to check it.
- a **postcondition**: what will be true *after* the method has run — what it returns, or what it changed.

```java
/**
 * Returns the cost of a stay.
 * Precondition: nights >= 0 and rate > 0
 * Postcondition: returns nights * rate
 */
public static double cost(int nights, double rate)
```

If the caller breaks the precondition — passes `-2` nights — the method's promise no longer holds. The
documentation hasn't said what happens, so anything might.

**APIs and libraries.** A **library** is a collection of classes someone else wrote, such as `Scanner`,
`String` and `Math`. Its **API** is the documentation of what each class and method does: names, parameters,
return types, pre- and postconditions. You use a library by reading its API, not its code. The exam's Java
Quick Reference is a small API: the methods you may use, and what each one does.

## Worked Example

What does this program print if the user types `Ravi`, then `3`, then `Double`?

```java
Scanner input = new Scanner(System.in);
System.out.print("Name? ");
String name = input.nextLine();           // "Ravi"
System.out.print("Nights? ");
int nights = input.nextInt();             // 3, and "\n" is left behind
System.out.print("Room? ");
String room = input.nextLine();           // "" — it doesn't wait
System.out.println(name + ": " + nights + " nights, " + room + " room");
```

The program prints `Name? Nights? Room? ` on one line as the user types, and then:

```
Ravi: 3 nights,  room
```

Note the two spaces: `room` is the empty `String`. The user never got to type `Double`. Adding
`input.nextLine();` straight after the `nextInt()` gives `Ravi: 3 nights, Double room`.

## Vocabulary

| term | meaning |
|---|---|
| **`Scanner`** | a library class that reads input, here from the keyboard (`System.in`) |
| **`import`** | a line at the top of a file that lets you use a class from a library by its short name |
| **comment** | text in a program that the compiler ignores |
| **Javadoc** | a documentation comment, `/** ... */`, just above a class or method |
| **precondition** | what must be true before a method is called; the caller's job |
| **postcondition** | what is true after a method has run; the method's promise |
| **library** | a collection of classes written for others to use |
| **API** | the documentation of a library: what each class and method does and how to call it |

## Common Mistakes

**Forgetting the extra `nextLine()` after a number.** The text that follows comes back empty. If a
`String` is mysteriously `""`, look for a `nextInt()` or `nextDouble()` just before it.

**Forgetting the `import`.** Without `import java.util.Scanner;` the compiler reports `cannot find symbol`.

**Typing the wrong kind of value.** If `nextInt()` gets `three`, the program stops with
`java.util.InputMismatchException`. Checking input needs `if` and loops, which come later.

**Making the method check its precondition.** On the exam, a precondition is guaranteed by the caller. Code
that checks for it again wastes time and can introduce mistakes.

**Commenting what the code says.** `count = count + 1; // add 1 to count` tells the reader nothing new. A
useful comment says *why*, or what a method needs and promises.

## Where This Shows Up

Documentation questions are 10–15% of the multiple-choice section, mostly preconditions and postconditions:
"which call breaks the precondition?" or "which postcondition is true after this call?"

On the free-response section every question gives you documentation and a method header. Read the
precondition carefully: it tells you what you *don't* have to handle, such as an empty list or a negative
number. Read the postcondition even more carefully: it says what to return.

`Scanner` itself isn't tested on the exam, but you'll use it in every program that talks to a person.

## Key Takeaways

- `Scanner` reads from the keyboard: `nextLine()` for text, `nextInt()` and `nextDouble()` for numbers.
- After `nextInt()` or `nextDouble()`, call `nextLine()` once to throw away the rest of the line before
  reading text.
- The compiler ignores comments. `/** */` comments are documentation for the person using your code.
- A precondition is what the caller must make true before calling; a postcondition is what the method
  promises afterwards.

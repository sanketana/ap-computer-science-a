# Your First Java Program

## The Idea

A Java program is a text file you write, and a computer can't run text. Before anything happens, a program
called the **compiler** reads your file, checks that it is valid Java, and translates it into a form the
machine can run. Only then does the program run.

So there are always two steps, and two different ways for things to go wrong:

```
javac FavouriteSports.java     ← compile: check and translate
java FavouriteSports           ← run: actually do it
```

If the compiler finds something that isn't valid Java, it refuses, and nothing runs at all. That's a
**compile error**. If it compiles and runs but prints the wrong thing, that's **wrong output** — Java did
exactly what you wrote, and what you wrote wasn't what you meant.

The AP exam cares about the second kind far more than the first. Many multiple-choice questions show you
code and ask what it prints. Not roughly — exactly, down to the line breaks. That is the habit this course
starts on day one: before you run anything, write down what you expect to see.

## How It Works

**The smallest program.** Every Java program you write this year has this shape:

```java
public class Hello {
    public static void main(String[] args) {
        System.out.println("Hello");
    }
}
```

- `public class Hello` names the class. The file **must** be called `Hello.java` — same name, same capital
  letters.
- `public static void main(String[] args)` is where the program starts. Every line inside its `{ }` runs,
  top to bottom.
- Every statement ends with a semicolon `;`. Every `{` has a matching `}`.

What a class is, and what `public static void` means, come in later lessons. For now they are the frame
every program sits in.

**`println` vs `print`.** `System.out.println` prints its text and *then* a line break. `System.out.print`
prints the text and stops, so whatever is printed next carries on along the same line.

```java
System.out.print("Ready, ");
System.out.print("steady, ");
System.out.println("go!");
System.out.println("Done.");
```

```
Ready, steady, go!
Done.
```

The first three statements build one line between them. Only `println` ends it.

**Escape sequences.** Some characters can't be typed straight into a string. A backslash `\` starts an
*escape*: the next character means something special.

| you write | it prints |
|---|---|
| `\n` | a line break, in the middle of a string |
| `\"` | a double quote mark (without ending the string) |
| `\\` | one backslash |

```java
System.out.println("Line one\nLine two");
System.out.println("She said \"hi\".");
System.out.println("C:\\Users");
```

```
Line one
Line two
She said "hi".
C:\Users
```

## Worked Example

Predict the output of this, exactly:

```java
System.out.print("Score: ");
System.out.println(10);
System.out.print("Total\n");
System.out.print("end");
```

Work line by line, and mark every line break with `↵`:

1. `print("Score: ")` — `Score: ` with a space at the end, no `↵`.
2. `println(10)` — `10` carries on the same line, then `↵`.
3. `print("Total\n")` — `Total`, then the `\n` is a `↵`.
4. `print("end")` — `end`, and **no** `↵`.

```
Score: 10
Total
end
```

The usual wrong answer puts `10` on its own line, because "`println` means new line" — but the break comes
*after* the text, not before. The other one forgets that the last line has no break after it, so whatever
prints next (even the terminal's prompt) appears right after `end`.

## Vocabulary

| term | what it means |
|---|---|
| source code | The `.java` file you write. |
| compiler (`javac`) | Checks your source code and translates it into bytecode. |
| bytecode | The `.class` file the compiler makes. Not meant for humans to read. |
| JVM (`java`) | The Java Virtual Machine — runs the bytecode. |
| compile error | The compiler refused your code. Nothing runs. |
| string literal | Text in double quotes: `"Hello"`. |
| escape sequence | A backslash and a character that together mean something special: `\n`. |
| statement | One instruction, ending in `;`. |

## Common Mistakes

**The file name doesn't match the class.**

```
FavouriteSports.java:1: error: class Favourites is public, should be declared in a file named Favourites.java
```

The message says exactly what's wrong: rename the class or the file so they match.

**A missing semicolon.**

```
FavouriteSports.java:5: error: ';' expected
```

Look at the line it names — or the end of the line *before* it. Java reports where it noticed the problem,
which is sometimes one line after where you made it.

**A string that never ends.**

```java
System.out.println("She said "hi".");     // wrong
System.out.println("She said \"hi\".");   // right
```

Without the backslash, the second `"` ends the string, and `hi".");` is meaningless to Java. You get two
errors on the same line, `')' expected` and `';' expected` — one mistake, two messages.

**`System` with a small `s`.** Java is case-sensitive. `system.out.println` gives
`package system does not exist` — Java has no idea what lowercase `system` is. `System`, `String` and `main`
must be spelled exactly.

**Running the `.class` file by name.** It's `java FavouriteSports`, not `java FavouriteSports.class`.

## Where This Shows Up

Every program you write this year has `class` and `main` around it. Lesson 8 explains what a class actually
is, and lesson 21 has you write your own.

"What is printed as a result of executing this code?" is the most common question on the multiple-choice
section, and it starts with `print` and `println`. Strings come back in lesson 9, when you start taking them
apart.

## Key Takeaways

- Java is compiled, then run: `javac` checks and translates, `java` runs.
- A compile error means nothing ran. Wrong output means it ran and did what you wrote, not what you meant.
- `println` prints, then breaks the line. `print` doesn't break it.
- `\n` is a line break, `\"` a quote mark, `\\` a backslash.
- The file name matches the class name, capitals included.
- Before you run anything, write down exactly what you expect to see.

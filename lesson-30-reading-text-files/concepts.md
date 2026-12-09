# Reading Text Files

## The Idea

A program that only knows what was typed into it is a demonstration. Real data — a class's marks, a
year of rainfall, a list of addresses — is kept in **files**, and a program reads it in. A text file is just
characters: lines of letters, digits and spaces, each line ending with an invisible line break.

Java reads a text file with the same `Scanner` you used for the keyboard in lesson 5. The only change is
where it points:

```java
Scanner keyboard = new Scanner(System.in);           // lesson 5
Scanner in = new Scanner(new File("marks.txt"));     // a file
```

Everything a `Scanner` can do with a file — and everything the exam uses — is on page 2 of the Java Quick
Reference.

## How It Works

### Opening the file

```java
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class MarksFileAnalyser {
    public static void main(String[] args) throws IOException {
        Scanner in = new Scanner(new File("marks.txt"));
        // ... read ...
        in.close();
    }
}
```

`new File("marks.txt")` names the file; `new Scanner(...)` opens it for reading. If the file isn't there,
Java throws a `FileNotFoundException`, and it insists that any method which might do that says so in its
header: **`throws IOException`**. Without it, the program doesn't compile. Close the `Scanner` when you've
finished.

### Where the file is looked for

A file name with no folder in it, like `"marks.txt"`, is looked for in the **working directory**: the folder
you were in when you ran `java`. Not the folder the `.java` file is in, and not wherever VS Code happens to
be. Put the data file next to your program, `cd` to that folder in the terminal, and run from there. A name
like `"../assets/marks.txt"` means "go up one folder, then into `assets`".

### Reading to the end

`hasNext()` returns `true` while there is anything left in the file. The standard loop reads until there
isn't:

```java
while (in.hasNext()) {
    String line = in.nextLine();
    // use line
}
```

Four methods read the next piece. Each one moves the `Scanner` forward past what it read:

| method | reads | leaves the Scanner |
|---|---|---|
| `nextLine()` | the rest of the current line | at the start of the next line |
| `next()` | the next item — characters up to a space or line end | straight after the item |
| `nextInt()` | the next item, as an `int` | straight after the number |
| `nextDouble()` | the next item, as a `double` | straight after the number |

If the next item isn't a number, `nextInt()` and `nextDouble()` throw an **`InputMismatchException`**.
`hasNext()` doesn't protect you from that: it only checks that *something* is left.

### `nextInt()` followed by `nextLine()`

`nextInt()` stops straight after the number — before the line ending. A `nextLine()` after it reads the rest
of that line, which is empty, and returns `""`. It's lesson 5's bug, in a file. The simplest way round it is
to read whole lines and convert them yourself:

```java
int count = Integer.parseInt(in.nextLine());
```

### Splitting a line into fields

Data files often hold one record per line, with fields separated by commas. `split` cuts a String into an
array of the pieces between the separators:

```java
String[] parts = "Asha,87".split(",");    // {"Asha", "87"}
```

`parts[1]` is the *String* `"87"`. To do arithmetic with it, turn it into an `int` with
**`Integer.parseInt`** (or into a `double` with `Double.parseDouble`) — both on the Quick Reference:

```java
int mark = Integer.parseInt(parts[1]);    // 87
```

`parseInt` needs digits only: `" 87"` with a space throws a `NumberFormatException`.

### Count first, then the records

An array's size is fixed when it's made, so the program needs to know how many records there are *before*
reading them. A common file layout puts the count on the first line:

```
8
Asha,87
Ravi,62
...
```

Read the count, make the arrays, then a `for` loop reads exactly that many lines.

## Worked Example

`marks.txt` holds a count and then eight `name,mark` lines. Load it into two parallel arrays and find the top
score.

**The wrong turn:**

```java
int count = in.nextInt();
String[] names = new String[count];
int[] marks = new int[count];
for (int i = 0; i < count; i++) {
    String[] parts = in.nextLine().split(",");
    names[i] = parts[0];
    marks[i] = Integer.parseInt(parts[1]);
}
```

On the first pass, `nextLine()` returns the empty rest of the count's line. `"".split(",")` is an array holding
one empty String, so `parts[1]` throws `ArrayIndexOutOfBoundsException: Index 1 out of bounds for length 1`.

**The fix:** read the count as a whole line.

```java
int count = Integer.parseInt(in.nextLine());
```

Now each `nextLine()` in the loop reads one record:

| `i` | line read | `parts` | `names[i]` | `marks[i]` |
|---|---|---|---|---|
| 0 | `Asha,87` | `{"Asha", "87"}` | Asha | 87 |
| 1 | `Ravi,62` | `{"Ravi", "62"}` | Ravi | 62 |
| 2 | `Meera,94` | `{"Meera", "94"}` | Meera | 94 |
| … | | | | |

With the arrays filled, the rest is lesson 28: `topIndex(marks)` finds index 2, and `names[2]` is Meera. The
average is 585 / 8 = 73.125 — computed with a `(double)` cast, because `585 / 8` between `int`s is 73.

## Vocabulary

| Term | Meaning |
|---|---|
| **text file** | a file of characters arranged in lines |
| **`File`** | names a file: `new File("marks.txt")` |
| **working directory** | the folder `java` was run from; where a bare file name is looked for |
| **`throws IOException`** | in a method header: this method might fail to read a file |
| **item (token)** | a run of characters between spaces or line ends — what `next()` reads |
| **`split`** | cuts a String into an array of the pieces between a separator |
| **`Integer.parseInt`** | turns a String of digits into an `int` |
| **`InputMismatchException`** | thrown when `nextInt` or `nextDouble` meets something that isn't that type |
| **record** | one line of a data file, with its fields |

## Common Mistakes

**No `throws IOException`.** `unreported exception FileNotFoundException; must be caught or declared to be
thrown`. Add it to the header of the method that opens the file.

**A missing import.** `cannot find symbol … class File`: add `import java.io.File;`.

**The file isn't found.** `FileNotFoundException: marks.txt (No such file or directory)`. You ran `java` from a
different folder. `cd` to the file's folder.

**`nextLine()` straight after `nextInt()`.** Returns `""`. Read numbers on their own line with
`Integer.parseInt(in.nextLine())`.

**Trusting `hasNext()` to check the type.** It doesn't; `nextInt()` on a word throws.

**Doing arithmetic on `parts[1]`.** `"87" + 1` is `"871"`. Convert with `Integer.parseInt` first.

**`split(".")`.** In `split`, `.` means "any character", so this returns an empty array. Write `split("\\.")`.

**A count that doesn't match the file.** Too big, and `nextLine()` throws `NoSuchElementException: No line
found`; too small, and the last records are never read.

## Where This Shows Up

File reading is new to the exam in 2025–26 (topic 4.6), and only reading: multiple-choice questions trace a
`Scanner` loop over a small file, or ask what a `split` returns. The same pattern loads data in lesson 32's
StudentRoster, which reads this lesson's `marks.txt` into a list of student objects. Outside the course,
almost every program that analyses data starts by reading a file like this — a CSV, a log, a list.

## Key Takeaways

- `new Scanner(new File(name))` opens a file; the method needs `throws IOException`.
- A bare file name is looked for in the working directory: run `java` from the data file's folder.
- Read to the end with `while (in.hasNext())`; each `next…` call must match the next item.
- `nextInt()` leaves the line ending behind; read counts with `Integer.parseInt(in.nextLine())`.
- `split` cuts a line into fields; `Integer.parseInt` turns a field into a number.
- Put the count first, so the array can be made before the records are read.

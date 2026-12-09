# Lesson 30 — Reading Text Files

Unit 4 — Data Collections · Lesson 30 of 43 · 60 minutes

## 1. Lesson Theme

Every array so far was typed into the program or typed in at the keyboard. Real data lives in files. Reading a
text file was added to the exam in 2025–26 (topic 4.6), and only reading is tested. It is lesson 5's
`Scanner`, pointed at a file instead of the keyboard:

```java
Scanner in = new Scanner(new File("marks.txt"));
```

Five pieces, all on the Java Quick Reference:

- **`File` and `Scanner(File)`**, with `import java.io.File;` and `import java.util.Scanner;`.
- **`throws IOException`** in the header of any method that opens a file: the file might not be there, and
  Java makes the method say so.
- **A `hasNext()` loop** to read to the end, with `nextLine()`, `next()`, `nextInt()` or `nextDouble()`.
  `nextInt` throws an `InputMismatchException` if the next item isn't a number, and `nextLine` straight after
  `nextInt` returns the empty rest of the line (lesson 5's bug, again).
- **`split`** to cut a line into fields, and **`Integer.parseInt`** to turn a field into an `int`. `parseInt`
  belongs to the `Integer` class, which lesson 31 explains; today it's one method from the Quick Reference.
- **Into an array:** when the file's first line says how many records follow, the array can be made the right
  size before reading them.

The project is the **Marks File Analyser**: `marks.txt` holds a count and then `name,mark` lines; the program
loads them into two parallel arrays and reports the average and the top score. Its file comes back in lesson
32's StudentRoster. Marks with names attached are data about people, and the reflection asks who should see
them.

- **Comes from:** l05 (`Scanner`, the `nextLine` bug), l09 (Strings), l27 (records and fields; data about
  people), l28 (arrays, parallel arrays).
- **Sets up:** l31 (`Integer` and wrapper classes), l32 (StudentRoster, loaded from `marks.txt`), l33 (FRQ 3
  data is a list of records), l42 (the mock's file-reading questions).
- **Running threads:** **Predict → Observe → Explain** in exam shape: a `hasNext` loop meets a word.
  **Ethics in reflection** (cross-cutting practice 6: data about people). **Returns, doesn't print**.

## 2. Key Activity

**The word in the numbers.** `numbers.txt` holds one line: `12 7 oops 5`. `PredictStray.java` runs
`while (in.hasNext()) { total += in.nextInt(); System.out.println(total); }` and then prints `done`. The student
chooses from four options (§7) before running. Many expect the word to be skipped, or the loop to stop
politely. It prints `12`, `19`, then stops with `InputMismatchException`, and `done` is never printed.
`hasNext()` only asks whether *anything* is left — and "oops" is something. `nextInt()` is what fails, exactly
as the Quick Reference says. Files are read item by item, and each `next…` call must match what's actually
there.

The protected takeaway: **open a file with `new Scanner(new File(name))` in a method that `throws IOException`;
read to the end with a `hasNext()` loop; every `next…` call must match the next item; split each line with
`split` and convert fields with `Integer.parseInt`.**

## 3. Tools & Materials

- **Tools:** VS Code and **the terminal** — run every program with `java` from the folder that holds its data
  file.
- **Code files:** `code/PredictStray.java` (the key prediction) and `code/PredictNextLine.java` (the
  self-check), both reading from `assets/` — run them from the `code` folder. No starter for
  `FilePrinter.java` or `MarksFileAnalyser.java`. Reference versions in `solutions.md`.
- **Data files:** `assets/marks.txt` (eight students), `assets/numbers.txt`, `assets/count-and-name.txt`;
  for homework and practice, `assets/poem.txt`, `assets/addresses.txt`, `assets/sentences.txt`. All
  fictional or written for this course. The student copies `marks.txt` into the folder with their own program.
- **Concept page:** `concepts.md` — opening a file, the working directory, the reading methods and what each
  leaves behind, `split`, `parseInt`, and the count-first pattern.
- **Board sketch:**

  ```
   import java.io.File;  import java.io.IOException;  import java.util.Scanner;

   public static void main(String[] args) throws IOException {
       Scanner in = new Scanner(new File("marks.txt"));   <- looked for in the folder java runs from
       int count = Integer.parseInt(in.nextLine());        <- "8"  -> 8   (whole line: nothing left behind)
       ...
       String[] parts = in.nextLine().split(",");         <- "Asha,87" -> {"Asha", "87"}
       int mark = Integer.parseInt(parts[1]);              <- "87" -> 87
       in.close();
   }

   while (in.hasNext())  -> is there ANYTHING left?          next()     -> one word
                                                            nextLine() -> rest of the line
   nextInt() on "oops" -> InputMismatchException            nextInt()  -> one int, stops right after it
  ```

## 4. Learning Outcomes

By the end of the session the student can:

1. Open a text file with `new Scanner(new File(name))`, declare `throws IOException`, and say where a file
   name with no folder is looked for.
2. Read a file to the end with a `hasNext()` loop, and say what `nextLine`, `next`, `nextInt` and
   `nextDouble` each read and leave behind.
3. Split a line into fields with `split` and convert a field with `Integer.parseInt`.
4. Load a file whose first line is a count into parallel arrays, and report on the data.

## 5. Class Activities

A high-level map of the hour. Protect **the `PredictStray` prediction** and **reading `marks.txt` into the
arrays**. VS Code may not find the file (curriculum S30 teacher risk): run everything from
the terminal, in the data file's folder. If the path problem still costs time, `split` moves to the homework
and the Build reads `nextInt` marks only.

| Phase | Min | What happens | Purpose |
|---|---|---|---|
| Recap | 5 | Homework back: `rotateLeft(arr, 7)` and the balance point of `{2, -2, 7}`. Then: "Where did every array so far get its values? Where does real data live?" | From typed data to files. |
| New concept | 12 | Board sketch. The three imports; `throws IOException` and why. The working directory: `pwd` in the terminal, and that's where `marks.txt` is looked for. The `hasNext()` loop; `nextLine` vs `next` vs `nextInt`. Then `"Asha,87".split(",")` and `Integer.parseInt("87")` in a scratch file. | The reading toolkit. |
| Predict → Observe → Explain | 10 | ✏️ `PredictStray.java`, as a four-option question (§7). Run it from `code/`; read the exception's name aloud and find it on the Quick Reference. Then ✏️ `PredictNextLine.java`'s one line. Run it; the student explains `[] 3` with lesson 5's picture of the Scanner's position. | What each `next…` call reads. |
| Build | 20 | First `FilePrinter.java` (5 min): ask for a file name, print every line with its number — the reading pattern, run on `marks.txt`. Then `MarksFileAnalyser.java`: read the count with `Integer.parseInt(in.nextLine())`; make `names` and `marks`; a `for` loop splits each line into them; `average` and `topIndex` return; `main` reports. Then run `FilePrinter` on a file that doesn't exist and read the error. | The 2024 file reader, then the Marks File Analyser. |
| Reflection | 8 | Explain to me: "Why does the file start with the count?" (The array has to be made before reading.) Then the ethics question (cross-cutting practice 6): "`marks.txt` has every student's name beside their mark. Who should be able to open it? What changes if it's emailed to the whole class — and what would you change about the file so a teacher could still use it?" | Fixed size; data about people. |
| Homework brief | 5 | Walk `homework.md`: the word counter on `poem.txt`; stretch, the longest word. | They leave knowing exactly what to do. |

## 6. Differentiation Notes

**If the student is flying:**

- Add to the analyser: how many students are below 60, and everyone who got the top score (Meera and Arjun
  tie on 94).
- Ask: "What if the count on the first line is wrong — 9, with only 8 records?" (The ninth `nextLine` throws
  `NoSuchElementException`.) "And if it's 7?" (One student is silently never read.)
- Hand them `practice.md` project 1, *IP Address Verifier* (first choice): `split` on dots — where `"."` has to
  be written `"\\."` — and every rule for a valid address. Project 2 reverses the words of every line of a
  file.

**If the student is struggling:**

- Cut: `FilePrinter`; the second reflection question becomes the first homework question.
- Slow down on: **the Scanner's position.** Draw the file as one long line of characters, with `\n` at each
  line end, and an arrow for where the Scanner is. Move the arrow for every call.
- If the file isn't found, don't debug VS Code: open the terminal, `cd` to the folder, `ls` to see
  `marks.txt`, then `java MarksFileAnalyser`.
- **Never cut:** the `PredictStray` prediction and reading `marks.txt` into the arrays.

## 7. Student Templates / Starter Materials

- **Pre-filled:** `PredictStray.java` and `PredictNextLine.java`, read-only until each prediction is
  written; the data files in `assets/`. Show this question before running `PredictStray.java`:

  > `numbers.txt` holds `12 7 oops 5`. What does `PredictStray.java` print?
  >
  > A. `12`, `19`, then an `InputMismatchException` — `done` is not printed
  > B. `12`, `19`, `24`, `done`
  > C. `12`, `19`, `done`
  > D. An `InputMismatchException` before anything is printed

  Key: **A**, checked on JDK 21. B skips the word; C treats `hasNext()` as "is there another int?" (that's
  `hasNextInt`, which isn't on the Quick Reference); D thinks the Scanner checks the whole file first.
  `PredictNextLine.java` prints `[] 3`.
- **Student writes:** ✏️ an answer letter, and `PredictNextLine`'s line, before running; `FilePrinter.java`
  and `MarksFileAnalyser.java` from empty files.
- **Convention reminder:** ✏️ marks something written down before running anything.

## 8. Teacher Prep Notes

- **Before class:** copy `assets/marks.txt` next to your own copy of the reference analyser and run it from
  the terminal in that folder: `8 students`, `Average: 73.125`, `Top score: 94 (Meera)`. Run both predict
  files from `code/`. Check that VS Code's terminal opens in the folder you expect (`pwd`).
- **Known gotchas:**
  1. **`FileNotFoundException`.** The working directory isn't the file's folder. The message names the file it
     looked for: `marks.txt (No such file or directory)`. `cd`, then run.
  2. **`unreported exception FileNotFoundException; must be caught or declared to be thrown`.** The method
     that makes the `Scanner` is missing `throws IOException`. Add it to `main`'s header (and to any method
     that opens a file).
  3. **`cannot find symbol … class File`.** The `import java.io.File;` is missing.
  4. **`nextInt()` then `nextLine()`.** The count read with `nextInt` leaves the line ending behind, and the
     first record comes back as `""` — then `parts[1]` throws `ArrayIndexOutOfBoundsException`. Read the count
     with `Integer.parseInt(in.nextLine())`.
  5. **Spaces in the data.** `"Asha, 87".split(",")` gives `" 87"`, and `parseInt(" 87")` throws
     `NumberFormatException`. The course's files have no spaces after commas; real files often do.
  6. **`split(".")`.** `split` takes a pattern in which `.` means "any character", so it returns an empty
     array. Write `split("\\.")` (practice project 1).
- **Likely misconceptions:**
  1. *"`hasNext()` checks the type."* It checks that something is left. Only the `next…` call cares what it
     is.
  2. *"The file is found next to the `.java` file."* It's found in the folder `java` was run from.
  3. *"`split` changes the line."* It returns a new array; the String is unchanged (Strings never change,
     lesson 9).
- **Language note:** say **"token"** or **"item"** for what `next()` reads (a run of characters between
  spaces), **"line"** for what `nextLine()` reads, and **"working directory"** for the folder Java looks in.
- **From the 2024 course:** three projects feed this lesson.
  - File Reader (old L5 S6, `L5S6C2`), **refined** into the Build's `FilePrinter`. Changes: `try`/`catch` is
    outside the AP subset, so `main` declares `throws IOException` and a missing file stops the program with
    its message; `hasNextLine` (not on the Quick Reference) becomes `hasNext`; each line is numbered.
  - IP Address Validator (old L4 S7, `L4S7NC`), **refined** into practice project 1, IP Address Verifier.
    Changes: it returned an `int` 0 or 1, now a `boolean`; `try`/`catch` around `parseInt` becomes a digits
    check with `indexOf` before `parseInt` is called; `charAt` becomes `substring`; addresses are read from a
    file; an address ending in a dot (`1.2.3.4.`) used to pass, because `split` drops a trailing empty piece —
    it's now refused; the private-range check is the stretch.
  - Reverse Words (old L4 S7 homework, `L4S7NH`), **kept** as practice project 2. Changes: one class per
    file with a header comment, the separator becomes a parameter, and it runs on every line of a file;
    keeping the end punctuation in place is the stretch.
  - The Note Pad Editor (old L4 S1, `L4S1C`) **moves** to the Java DSA course: it writes files, which isn't
    on the exam.

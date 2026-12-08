# Lesson 1 — Your First Java Program

Unit 1 — Using Objects and Methods · Lesson 1 of 43 · 60 minutes

## 1. Lesson Theme

This is the first hour of the course, and the student leaves it having compiled and run a Java program
they typed themselves from an empty file. Most arrive with some Python or block code. Almost none have met a
language that has to be *compiled* before it runs, and that two-step — `javac`, then `java` — is the first
genuinely new idea.

The second idea is the one the whole course is built on: **the exact characters printed matter.** The
multiple-choice section asks "what is printed?" from Unit 1 onwards, and it means character by character:
where a line breaks, whether there's a space, whether a quote mark appears. `print` and `println` differ by
one invisible character, and that one character is the first trap of the exam. We start the habit of
predicting output precisely today, before the student has anything to lose.

`class` and `main` appear in every program from now on, and today they are scaffolding: named, not
explained. Say so out loud. Lesson 8 explains what a class is, and lesson 21 has the student write one.

- **Comes from:** nothing in this course. Whatever the student wrote before — Python, Scratch, nothing —
  find out in the first five minutes; it changes the pace of everything after.
- **Sets up:** l02 (values stored in variables, printed with the same `println`), l03 (expressions whose
  printed value is the whole question), and every "what is printed?" question on the exam.
- **Running threads:** **Predict → Observe → Explain** starts here and never stops. **Plain editor first**
  (cross-cutting practice 3) — the exam is typed with no autocomplete, so the first program is too.

## 2. Key Activity

**Write the output down, exactly, before running anything.** `PredictPrint.java` has six statements mixing
`print`, `println`, a `\n`, an escaped quote and an escaped backslash. The student writes the full output on
paper, line breaks and spaces included, then compiles and runs. Almost every student gets the content right
and the *shape* wrong: they put "Java" and "starts here." on separate lines, or miss that the last line has
no line break after it.

Then they build `FavouriteSports.java` from an empty file in a plain text editor, compile it with `javac` in
the terminal, meet at least one compile error, and fix it by reading the message.

The protected takeaway: **Java prints exactly what you tell it to — every space and every line break is
yours to decide, and yours to predict.**

## 3. Tools & Materials

- **Tools:** JDK 21; a plain text editor (TextEdit in plain-text mode, Notepad, or nano); a terminal. VS
  Code with the Extension Pack for Java is opened only in the last part of Build — see §6 if setup fails.
- **Code files:** `code/PredictPrint.java` (read and predict *before* running). There is no starter: the
  student starts `FavouriteSports.java` from an empty file. Reference version in `solutions.md`.
  `code/PredictEscapes.java` belongs to the self-check (`check.yaml`), not to the lesson.
- **Concept page:** `concepts.md` — compile vs run, the shape of a program, `print` vs `println`, escape
  sequences. Set it as the read-after.
- **Board sketch — draw this before opening any file:**

  ```
     FavouriteSports.java  --javac-->  FavouriteSports.class  --java-->  output
     (you write this)       compiler    (bytecode, not for      JVM      (what you
                            checks it   humans)                 runs it   predicted?)

     compile error: javac refuses; there is no .class, nothing runs
     wrong output:  it compiled, it ran, it did the wrong thing
  ```

## 4. Learning Outcomes

By the end of the session the student can:

1. Say what `javac` does and what `java` does, and which one produced a given error message.
2. Write, from an empty file, a class with a `main` method that compiles and runs.
3. Predict the exact output of a mix of `print` and `println` statements, including where lines break.
4. Use the escapes `\n`, `\"` and `\\` inside a string, and predict what each one prints.
5. Tell a compile error from wrong output, and read a compile error's file name, line number and message.

## 5. Class Activities

A high-level map of the hour. Protect **the written prediction of `PredictPrint.java`** — it is the habit
the whole course is built on. If setup eats time, the build shrinks; the prediction doesn't.

| Phase | Min | What happens | Purpose |
|---|---|---|---|
| Recap | 8 | No homework yet. Check the setup checklist (§8): `java -version` and `javac -version` both answer in the terminal. Ask what they've written before, in what. | Find out where the student starts, and that the tools work, before teaching anything. |
| New concept | 10 | Draw the board sketch. Type a three-line program live in the plain editor, compile, run. Name `class` and `main` as required scaffolding, explained in l08 and l21. Show `print` vs `println` once. | The two-step of compile then run, seen before it's explained. |
| Predict → Observe → Explain | 12 | ✏️ `code/PredictPrint.java`: write down the exact output, line breaks included, **don't run it**. Then compile and run. Compare line by line. Ask where each line break came from. | The house method, and the first meeting with "exact output". |
| Build | 20 | `FavouriteSports.java` from an empty file in the plain editor: two sports, five players with ratings, neatly laid out. Compile with `javac`, fix errors by reading them. Last five minutes: delete one semicolon on purpose, predict the message, compile. Then open the folder in VS Code and run it there. | Writing Java without autocomplete; reading a compile error. |
| Reflection | 5 | Explain to me the difference between a compile error and wrong output, using something that happened today. | Teach-back of the two kinds of failure. |
| Homework brief | 5 | Walk `homework.md` together; start the scorecard's first two lines with them. Point at `concepts.md`. | They leave knowing exactly what to do. |

## 6. Differentiation Notes

**If the student is flying:**

- Ask them to make one `println` produce three lines of output, then explain why that might be worse to
  read than three statements.
- Have them predict what `System.out.println("");` prints, and what `System.out.print("");` prints. Then
  run both.
- If there's real time left, hand them `practice.md` project 1, *The escape test* — reproducing tricky
  target output exactly, in as few statements as possible. Project 2 if they'd rather break things on purpose.

**If the student is struggling:**

- Cut: the VS Code half. Everything runs from the plain editor and terminal, and VS Code setup becomes part
  of the homework (curriculum S1 teacher risk).
- Slow down on: **where the line breaks are.** Have them draw a `↵` on paper wherever `println` or `\n`
  puts one. Most wrong predictions are a missing or extra `↵`.
- If compile errors overwhelm them, fix the first error only and compile again. Later errors are often
  echoes of the first.
- **Never cut:** the written prediction. If time collapses, do the prediction and a two-line build.

## 7. Student Templates / Starter Materials

- **Pre-filled:** `PredictPrint.java`, read-only — the student predicts it, they don't edit it.
- **Student writes:** ✏️ the full predicted output of `PredictPrint.java`, then `FavouriteSports.java` from
  an empty file — the class header, `main`, and every print statement. No starter, on purpose: the first
  file should be entirely theirs.
- **Convention reminder:** ✏️ marks something the student writes down before running anything. A blank
  prediction is an incomplete exercise; the prediction is the assessment, not the program.

## 8. Teacher Prep Notes

- **Before class:** send the setup checklist at least two days ahead — install JDK 21 (Temurin or Oracle),
  check `javac -version` in a terminal, install VS Code and the Extension Pack for Java, make a folder called
  `apcsa`. Ask the student to reply with a screenshot of `javac -version`. Know `PredictPrint.java`'s output
  cold:

  ```
  Java starts here.
  One
  Two 
  She said "run it".
  C:\code
  ```

  There is a space after `Two`, and no line break after `C:\code` — the terminal prompt appears on the same
  line. That last detail catches most students.
- **Known gotchas:**
  1. **File name must match the class name.** `public class FavouriteSports` must be saved as
     `FavouriteSports.java`, capital letters included. TextEdit on a Mac may save as `.rtf` or append
     `.txt`; switch it to plain text first (Format → Make Plain Text).
  2. **`javac` needs the `.java`, `java` must not have the `.class`.** `javac FavouriteSports.java` then
     `java FavouriteSports`. `java FavouriteSports.class` fails with a confusing message.
  3. **Windows `PATH`.** If `javac` isn't recognised, the JDK's `bin` folder isn't on `PATH`. Fixing it
     can eat twenty minutes; use the cut in §6 instead and fix it after class.
  4. **Curly quotes.** Code pasted from a document gets `“ ”` instead of `"`. The error is
     `illegal character: '\u201c'`. Typing, not pasting, avoids it.
- **Likely misconceptions:**
  1. *"`println` prints a line break before the text."* It prints the text, then the break. `print`
     followed by `println` joins two pieces onto one line.
  2. *"If it compiled, it's right."* Compiling only means Java understood it. Wrong output is a separate
     failure, and the exam's MCQs are mostly about this kind.
  3. *"The `.class` file is my program."* It's the compiler's translation. The program is the `.java`.
- **Language note:** say **"compile"** and **"run"** as two separate verbs every time, never "run it" for
  both. Say **"line break"**, not "new line", for what `println` adds — it's the thing they need to see on
  paper. Call `class` and `main` **"scaffolding we'll explain later"**, honestly.
- **Spine deviation:** curriculum S1's homework stretch says "line the columns up with `\t`". The tab
  escape isn't among the escape sequences the exam uses (`\n`, `\"`, `\\`), and CLAUDE.md keeps everything
  beyond the exam in `practice.md`, so the homework stretch lines columns up with spaces instead.
- **From the 2024 course:** old S3's "Favourite Sport" printer is this lesson's build — no code from it
  survives in `_drafts/legacy/`, so `FavouriteSports.java` is written fresh. Old S1–S2 (binary and number
  conversion) were dropped: not on the exam.

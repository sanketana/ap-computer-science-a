# Lesson 5 — Input, Comments and Documentation

Unit 1 — Using Objects and Methods · Lesson 5 of 43 · 60 minutes

## 1. Lesson Theme

Until now every value has been typed into the code. This hour the program asks for it. `Scanner` reads
from the keyboard, and it brings one famous bug with it: after `nextInt()`, the next `nextLine()` reads an
empty line instead of waiting. The student meets the bug on purpose, predicts it, and learns the one-line
fix.

The second half is about reading and writing **documentation**. On the multiple-choice section, 10–15% of
the questions are about it — mostly **preconditions** (what must be true before a method is called) and
**postconditions** (what will be true after). Every free-response question is written as a block of
documentation followed by a method header, so a student who reads documentation carefully loses fewer
marks. Comments (`//`, `/* */`, `/** */`) are where that documentation lives.

- **Comes from:** l02 (variables and types), l03 and l04 (expressions, and the cast for a cost).
- **Sets up:** l06 (methods — each one gets a Javadoc comment with a precondition), l30 (reading a whole
  table of input), and every free-response question.
- **Running threads:** **Predict → Observe → Explain** on the `nextLine` bug. **Read the documentation
  first** — from here on, every method the student writes carries a comment saying what it needs and what
  it promises.

## 2. Key Activity

**The empty answer.** `PredictChatbot.java` asks four questions. The student has four answers ready —
Asha, 15, pasta, Pune — and writes down every line they expect to see before running it. The program never
waits for the food: it prints `Your favourite food is ` with nothing after it, and the food ends up as the
hometown. Explaining where the empty string came from is the lesson's first half.

Then they build `ReceptionistBot.java`: a guest's name, number of nights and room type, read from the
keyboard, with a documentation comment that states its precondition.

The protected takeaway: **`nextInt()` leaves the end of the line behind, so after it, throw away the rest of
the line with one `nextLine()` before reading text.**

## 3. Tools & Materials

- **Tools:** VS Code and the terminal (`java` in a terminal, so the keyboard input is visible). Paper.
- **Code files:** `code/PredictChatbot.java` (predict *before* running). `code/PredictComments.java`
  belongs to the self-check. No starter: `ReceptionistBot.java` is written from empty. Reference version in
  `solutions.md`.
- **Concept page:** `concepts.md` — `Scanner`, the leftover-newline bug, comments, Javadoc, pre- and
  postconditions, APIs.
- **Board sketch:**

  ```
     what you type:     A s h a \n 1 5 \n p a s t a \n
                                       ^
     nextLine()  reads "Asha", eats its \n
     nextInt()   reads 15 ......... stops here, \n left behind
     nextLine()  reads up to the next \n  ->  ""   (empty!)

     fix:  int age = input.nextInt();
           input.nextLine();          // throw away the rest of the line
  ```

## 4. Learning Outcomes

By the end of the session the student can:

1. Read an `int`, a `double` and a line of text from the keyboard with `Scanner`.
2. Predict the empty string that `nextLine()` returns after `nextInt()`, and fix it.
3. Tell what the compiler ignores in a program with `//`, `/* */` and `/** */` comments.
4. Write a precondition and a postcondition for a given method header, and say which one the caller is
   responsible for.

## 5. Class Activities

A high-level map of the hour. Protect **the empty answer** and the pre/postcondition writing. If the
`nextLine` bug eats the build time, cut multi-line comments; never cut pre- and postconditions (curriculum
S5 teacher risk).

| Phase | Min | What happens | Purpose |
|---|---|---|---|
| Recap | 8 | Homework back: the ten casts. Go straight to the ones they missed. Then: every value so far has been typed into the code. How would a program ask someone? | Bridge from fixed values to input. |
| New concept | 10 | `import java.util.Scanner;`, `new Scanner(System.in)`, `nextLine`, `nextInt`, `nextDouble`. Show one input working. Don't mention the bug. | Enough to read input. |
| Predict → Observe → Explain | 12 | ✏️ The student writes every line `PredictChatbot.java` will print with their four answers. Run it in the terminal. Draw the board sketch; they explain where `""` came from. Add the fix and run again. | The `nextLine` bug, met on purpose. |
| Build | 20 | `ReceptionistBot.java` from empty: name, nights, room type; a `final` nightly rate; print a summary with the cost. Then a `/** */` comment above `main` with a precondition (nights is 0 or more) and a postcondition. Try typing `three` for nights. | Input, the fix, and documentation in one program. |
| Reflection | 5 | Explain to me: whose job is it to make a precondition true, the method's or the caller's? What happens if nobody does? | Teach-back on the exam's documentation idea. |
| Homework brief | 5 | Walk `homework.md`; write the first precondition together. | They leave knowing exactly what to do. |

## 6. Differentiation Notes

**If the student is flying:**

- Ask them to fix the chatbot a second way: read the age with `nextLine()` too, and keep it as a `String`.
- Ask what `nextDouble()` does with `3,5` and `3.5`, and test it.
- Hand them `practice.md` project 1, *The check-in form*.

**If the student is struggling:**

- Cut: `/* */` comments, `nextDouble`. Keep `//`, `/** */` and pre/postconditions.
- Slow down on: **the input as one long line of characters.** Write what they typed on the board with each
  `\n` visible, and move a finger along it as each `next...()` call reads.
- **Never cut:** the empty answer, and one precondition written by the student.

## 7. Student Templates / Starter Materials

- **Pre-filled:** `PredictChatbot.java`, read-only. It's the 2024 course's Chatbot with its fix removed.
- **Student writes:** ✏️ every line of output before running; `ReceptionistBot.java` from empty.
- **Convention reminder:** ✏️ marks something written down before running anything.

## 8. Teacher Prep Notes

- **Before class:** run `PredictChatbot.java` in a terminal, typing `Asha`, `15`, then `pasta` when it
  stops. The output is:

  ```
  What is your name? Nice to meet you, Asha
  How old are you? You are 15 years old
  What is your favourite food? Your favourite food is 
  Where is your hometown? Your hometown is pasta
  ```

  It only waits three times. `Pune` is never read.
- **Known gotchas:**
  1. **Run it in a terminal, not the VS Code "Run" button's debug console.** Some setups don't take
     keyboard input in the debug console. Use `java PredictChatbot` in the terminal.
  2. **Typing `three` for an `int`.** `nextInt()` crashes: `Exception in thread "main"
     java.util.InputMismatchException`. Show it once; checking input needs `if` and loops (lessons 11 and
     17).
  3. **`Scanner` not imported.** `cannot find symbol` on `Scanner` means the `import` line is missing.
  4. **"Resource leak: 'input' is never closed."** VS Code's Java extension shows this warning on any
     `Scanner` that isn't closed, and colours the folder yellow. It's a warning, not an error: the program
     runs. Add `input.close();` as the last line of `main`. The AP exam doesn't test it.
  5. **`nextDouble()` and the decimal comma.** On a computer set to a language that writes `3,5`,
     `nextDouble()` may reject `3.5`. If it happens, say so and move on.
- **Likely misconceptions:**
  1. *"`nextLine()` is broken."* It does exactly what it says: reads up to the end of the current line.
     The line just happens to be empty.
  2. *"A precondition is something the method checks."* On the AP exam it's a promise the *caller* makes.
     The method doesn't have to check it, and the student's FRQ code shouldn't.
  3. *"Comments change what the program does."* The compiler skips them. `PredictComments.java` makes the
     point.
- **Language note:** say **"precondition"** and **"postcondition"**, in full, every time — those are the
  exam's words. Read `/** */` as **"a documentation comment"**.
- **From the 2024 course:** Chatbot (old S6, `L1S6`) — kept as the predict file. Changes: the
  `input.nextLine();` fix line removed so the bug shows, renamed `PredictChatbot`, prompts tidied, header
  comment added. The fix goes back in during the lesson. `ReceptionistBot.java` is the spine's build, new.

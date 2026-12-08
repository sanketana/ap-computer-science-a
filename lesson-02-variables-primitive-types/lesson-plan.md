# Lesson 2 — Variables and Primitive Types

Unit 1 — Using Objects and Methods · Lesson 2 of 43 · 60 minutes

## 1. Lesson Theme

Lesson 1 printed text the student typed in directly. Today the program starts *remembering* things: a value
stored under a name, changed, read back. The three primitive types the exam uses — `int`, `double` and
`boolean` — arrive together, each with something it cannot hold.

The real subject of the hour is the **trace table**: a column per variable, a row per line, and a value
written in every cell as the code runs. It looks like bookkeeping. It is the single most useful tool on the
multiple-choice section, and every later trace — loops in Unit 2, objects in Unit 3, arrays in Unit 4 —
is this table with more rows. The student fills their first one today, on code designed to fool them: a
"swap" that doesn't swap.

Students coming from Python will ask why they have to write `int`. Answer it once, honestly: Java checks
types *before* the program runs, so a whole class of mistakes is caught by the compiler instead of by a
user. Then move on — the argument isn't worth the build time.

- **Comes from:** l01 (`println`, compiling, exact output).
- **Sets up:** l03 (expressions built from these variables, and integer division), l04 (what happens when
  `int` and `double` meet), and every trace on the exam.
- **Running threads:** **Predict → Observe → Explain**, now on paper as a trace table. **Exact output**
  continues: `"x = " + x` is the first time text and a number are printed together.

## 2. Key Activity

**The swap that doesn't.** `PredictTrace.java` sets `x = 3`, `y = 7`, then runs `x = y;` and `y = x;`. The
student fills a trace table before running it. Most expect the values to swap and predict `x = 7`, `y = 3`.
The output is `x = 7`, `y = 7` — because by the time `y = x` runs, `x` is already 7. The trace table shows
exactly the row where the 3 was lost.

Then they build `ExamMarks.java`: marks in variables, printed with a total.

The protected takeaway: **a variable holds one value at a time, and assignment copies a value in — it
doesn't link two variables together.**

## 3. Tools & Materials

- **Tools:** VS Code with the Extension Pack for Java, and the terminal. Paper for the trace table.
- **Code files:** `code/PredictTrace.java` (trace and predict *before* running).
  `code/PredictReassign.java` belongs to the self-check. No starter: `ExamMarks.java` is written from empty.
  Reference version in `solutions.md`.
- **Concept page:** `concepts.md` — declaring vs assigning, the three primitive types, `final`, trace tables.
- **Board sketch — draw the empty table before opening any file:**

  ```
     line              x     y     total
     ------------------------------------
     int x = 3;        3     -     -
     int y = 7;        3     7     -
     x = y;            ?     ?     -
     y = x;            ?     ?     -
     int total = x+y;  ?     ?     ?

     one cell = one value. Writing a new value crosses the old one out.
  ```

## 4. Learning Outcomes

By the end of the session the student can:

1. Tell declaring a variable (`int marks;`) from assigning to it (`marks = 80;`), and do both in one line.
2. Choose between `int`, `double` and `boolean` for a value, and say what each cannot hold.
3. Fill in a trace table for a sequence of assignments and predict every printed value from it.
4. Explain why `x = y; y = x;` doesn't swap two variables.
5. Declare a `final` constant and say what the compiler does if you try to change it.

## 5. Class Activities

A high-level map of the hour. Protect **the trace table for `PredictTrace.java`** — it's the method every
later trace uses. If time runs short, naming rules go to the concepts page (curriculum S2 teacher risk).

| Phase | Min | What happens | Purpose |
|---|---|---|---|
| Recap | 8 | Homework back: run their `Scorecard.java`; compare with the prediction they wrote. Ask what they'd change if the score changed every match. | Opens the need for stored values. |
| New concept | 10 | `int`, `double`, `boolean`: declare, assign, print. Show `int marks = 9.5;` failing to compile and read the message together. `final`. One sentence on why Java wants types. | The three types, and the compiler as a checker. |
| Predict → Observe → Explain | 12 | ✏️ Trace table for `code/PredictTrace.java` on paper — **don't run it**. Then run. Find the row where the 3 disappeared. Ask how they'd fix the swap (a third variable). | The house method, as a trace table. |
| Build | 20 | `ExamMarks.java` from empty: three subjects' marks in `int` variables, printed with labels, then a total. Last five minutes: declare `final int MAX_MARKS = 100;`, then try `MAX_MARKS = 90;` — predict the error, compile, read it. | Storing, combining and protecting values. |
| Reflection | 5 | Explain to me what `x = y;` does, without the word "equals". | Teach-back: assignment copies. |
| Homework brief | 5 | Walk `homework.md`; add the first extra subject with them. | They leave knowing exactly what to do. |

## 6. Differentiation Notes

**If the student is flying:**

- Ask them to fix the swap with a third variable, then ask whether it can be done without one. (It can, with
  arithmetic — that's `practice.md` project 1.)
- Ask what `double average = (95 + 88 + 79) / 3;` prints, and *don't* tell them. It's lesson 3's integer
  division arriving early; let them run it and be surprised.
- Hand them `practice.md` project 1, *The honest swap*, or project 2, *Table to program*.

**If the student is struggling:**

- Cut: naming rules and `final` beyond one example. Both are on the concepts page.
- Slow down on: **one cell, one value.** When a variable is reassigned, cross the old value out in the table
  — physically — so they see it's gone.
- If the type argument starts, give the one-sentence answer from §1 and park the rest for after class.
- **Never cut:** filling the trace table before running. A table filled after the run is a copy, not a
  prediction.

## 7. Student Templates / Starter Materials

- **Pre-filled:** `PredictTrace.java`, read-only.
- **Student writes:** ✏️ the trace table for `PredictTrace.java` on paper, and `ExamMarks.java` from an
  empty file.
- **Convention reminder:** ✏️ marks something the student writes down before running anything. The trace
  table is the prediction; a blank one is an incomplete exercise.

## 8. Teacher Prep Notes

- **Before class:** run `PredictTrace.java` and know the output cold: `x = 7`, `y = 7`, `total = 14`. The
  table row that matters is `y = x;` — at that moment `x` is already 7.
- **Known gotchas:**
  1. **`int marks = 9.5;`** doesn't compile: `incompatible types: possible lossy conversion from double to
     int`. Good — read the message with them; lesson 4 explains "lossy".
  2. **`double` prints a `.0`.** `double total = 262;` prints `262.0`. Students think something broke.
  3. **Uninitialised variables.** `int total; System.out.println(total);` fails with
     `variable total might not have been initialized`. Java won't let you read a box you never filled.
  4. **`=` is not "equals".** The word "equals" for `=` produces the swap misconception. See language note.
- **Likely misconceptions:**
  1. *"`x = y` links them, so changing `y` later changes `x`."* Assignment copies the value at that moment.
     The swap and the self-check (`PredictReassign.java`) both target this.
  2. *"`boolean` holds `"true"` the string."* It holds `true`, no quotes — a value, not text.
  3. *"`double` is just for money."* It's for anything that can have a fractional part. Lesson 4 shows its
     limits.
- **Language note:** read `x = y;` aloud as **"x gets the value of y"** or **"store y's value in x"**,
  never "x equals y". Lesson 11 introduces `==`, and the two must already sound different by then.
- **From the 2024 course:** Exam Marks (old S4 homework, `L1S4H`) — kept. Changes: class renamed from
  `Main` to `ExamMarks` so the file name says what it is; a total line added, since the spine's build prints
  totals; header comment added. The legacy file is the reference in `solutions.md`, not a starter — the
  student writes it from empty.

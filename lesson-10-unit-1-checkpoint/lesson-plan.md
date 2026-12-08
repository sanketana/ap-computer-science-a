# Lesson 10 — Unit 1 Checkpoint

Unit 1 — Using Objects and Methods · Lesson 10 of 43 · 60 minutes

## 1. Lesson Theme

Nine lessons of Unit 1 are done. Before `if` and loops arrive and every program gets longer, this hour
checks what has stuck, in exam form, and fixes what hasn't. Unit 1 is 15–25% of the multiple-choice
section, and its questions are short and unforgiving: one integer division, one cast, one `substring`
end index, and the answer is gone.

The hour has three parts. The first formative check (`formative-1`, 10 questions, 15 minutes) shows the
gaps. The re-teach goes straight at the biggest one — usually integer division, casting or `substring`.
Then a timed set of eight original multiple-choice questions, marked together, and every miss goes into the
**error log**: the question, the topic, and the reason it went wrong. The error log is started today and
kept until lesson 43, which is built from it.

- **Comes from:** l01–l09, all of Unit 1.
- **Sets up:** l11 (Unit 2 opens with `if`, which fixes the "no space in the name" and "which rectangle is
  largest" problems from lessons 8 and 9), l20 (the Unit 2 checkpoint, same shape), l43 (built from the
  error log).
- **Running threads:** **Predictions in exam shape** — everything today is four options, A–D. **The error
  log** (cross-cutting practice 4), from today on.

## 2. Key Activity

**The timed set and the error log.** Eight four-option questions in 15 minutes (§7) — just under the
exam's pace of about two minutes a question. Then marking together: for every miss, the student names the
rule they broke and writes a row in the error log. A wrong answer with a reason written down is worth more
than a right answer that was a guess.

The protected takeaway: **every wrong answer has a reason with a name — integer division, cast position,
`substring` end, aliasing — and writing the name down is how it stops happening.**

## 3. Tools & Materials

- **Tools:** paper and pencil for the check and the timed set — no compiler, as in the exam. VS Code only
  for checking a disputed answer afterwards. A timer.
- **Files:** `assessments/formative-1.yaml` (the check). The timed set is in §7 below. The student starts
  their error log as a table — on paper, or in a document they'll keep to lesson 43.
- **Concept page:** `concepts.md` — how to work a multiple-choice question, and how to keep the error log.
- **Board sketch:**

  ```
     ERROR LOG
     | date | where from | Q | topic | I said | answer | why I got it wrong     | the rule                |
     |------|------------|---|-------|--------|--------|------------------------|-------------------------|
     | ...  | L10 timed  | 3 | 1.6   | B      | A      | used a's old value     | each line uses the NEW  |
     |      |            |   |       |        |        | in b = b * a           | values from the line    |
     |      |            |   |       |        |        |                        | before it               |
  ```

## 4. Learning Outcomes

By the end of the session the student can:

1. Answer four-option Unit 1 questions on paper, at close to exam pace, with no compiler.
2. Name the rule behind each wrong answer — integer division, cast position, pass by value, aliasing,
   `substring` end, `indexOf` returning `-1`.
3. Keep an error log: question, topic, the wrong answer, the reason and the rule.

## 5. Class Activities

A high-level map of the hour. Protect **the re-teach**. If the check shows a gap too big for the time, the
timed set becomes homework (curriculum S10 teacher risk); the re-teach is never cut.

| Phase | Min | What happens | Purpose |
|---|---|---|---|
| Recap | 5 | Homework back: the email checker. Which address fooled the "after @" line, and why? | Closes lesson 9. |
| Formative check | 15 | `formative-1`: 10 questions, 15 minutes, on paper, no compiler. Mark it straight away together; note which topics the misses fall in. | Finds the gaps. |
| Re-teach (new concept) | 10 | The biggest gap from the check, taught again from a different angle — with a board sketch from the lesson it came from and two fresh examples the student works out. | Fixes the gap while it's visible. |
| Timed set — predict, then mark | 15 | ✏️ The eight questions in §7, 15 minutes, answer letters on paper. Then mark together. For each miss the student names the rule before you do. | Exam pace and exam format. |
| Reflection: the error log | 10 | Draw the board sketch. The student writes a row for every miss from the check and the timed set. Read the "why" column back: is there a pattern? | Starts the error log. |
| Homework brief | 5 | Walk `homework.md`: the Unit 1 practice set, timed, then marked from the key and logged. | They leave knowing exactly what to do. |

## 6. Differentiation Notes

**If the student is flying** (few or no misses):

- Ask them to explain, for one timed-set question, where every wrong option came from — which mistake
  produces each one.
- Hand them `practice.md` project 1, *Write the question*: one original question with four options built
  from real mistakes.

**If the student is struggling** (many misses on the check):

- Cut: the timed set moves to homework, alongside the practice set. Use the time for a second re-teach.
- Slow down on: **reading the types first.** For every question, before any arithmetic, write the type of
  each variable beside it.
- **Never cut:** the re-teach and at least one row in the error log.

## 7. Student Templates / Starter Materials

- **Pre-filled:** the timed set below, shown on screen or printed. The keys are from running each snippet
  on JDK 21. `Rectangle` is the class from lesson 8.

  **1.** What is printed?

  ```java
  System.out.print("A");
  System.out.println("B" + 1 + 2);
  System.out.print(1 + 2 + "C");
  ```

  A. `AB3` / `3C`  B. `AB12` / `3C`  C. `A` / `B12` / `3C`  D. `AB12` / `12C`

  **2.** What is printed?

  ```java
  double d = 14 / 4;
  int k = (int) (d * 2 + 0.5);
  System.out.println(d + " " + k);
  ```

  A. `3.5 7`  B. `3 6`  C. `3.0 6`  D. `3.0 7`

  **3.** What is printed?

  ```java
  int a = 7;
  int b = 3;
  a = a % b;
  b = b * a;
  a += b;
  System.out.println(a + " " + b);
  ```

  A. `4 3`  B. `1 3`  C. `22 21`  D. `8 6`

  **4.** What is printed?

  ```java
  public static int mystery(int x) {
      x = x * 2;
      return x + 1;
  }
  // in main:
  int n = 4;
  int m = mystery(n);
  System.out.println(n + " " + m);
  ```

  A. `8 9`  B. `4 8`  C. `9 9`  D. `4 9`

  **5.** Which expression gives a random integer from 5 to 10, both included?

  A. `(int) (Math.random() * 10) + 5`  B. `(int) (Math.random() * 6) + 5`
  C. `(int) (Math.random() * 5) + 5`  D. `(int) Math.random() * 6 + 5`

  **6.** What is printed?

  ```java
  Rectangle p = new Rectangle(3, 3);
  Rectangle q = new Rectangle(3, 3);
  Rectangle r = p;
  r.setWidth(6);
  q.setHeight(1);
  System.out.println(p.getArea() + q.getArea());
  ```

  A. `12`  B. `27`  C. `21`  D. `36`

  **7.** What is printed?

  ```java
  String s = "PROGRAM";
  System.out.println(s.substring(s.indexOf("R"), s.length() - 2));
  ```

  A. `OGR`  B. `ROGRA`  C. `ROG`  D. `ROGR`

  **8.** A method is documented like this:

  ```java
  /** Precondition: str.length() >= 3
   *  Returns the first three characters of str. */
  public static String firstThree(String str) {
      return str.substring(0, 3);
  }
  ```

  Which call breaks the precondition?

  A. `firstThree("cat")`  B. `firstThree("   ")`  C. `firstThree("go")`  D. `firstThree("apple")`

  **Key:** 1 B · 2 C · 3 A · 4 D · 5 B · 6 C · 7 D · 8 C.

  | Q | topic | correct | where the wrong options come from |
  |---|---|---|---|
  | 1 | 1.3 | `AB12` / `3C` | A: `"B" + 1 + 2` added first; C: `print` read as `println`; D: `1 + 2 + "C"` read as all-String |
  | 2 | 1.5 | `3.0 6` | A: `14 / 4` as `3.5`; B: a `double` printed without `.0`; D: the cast read as rounding `6.5` up |
  | 3 | 1.4, 1.6 | `4 3` | B: `a += b` skipped; C: `b * a` with `a`'s old value 7; D: `%` read as `/` |
  | 4 | 1.9, 1.10 | `4 9` | A: `n` changed by the method; B: `+ 1` dropped; C: `n` replaced by the return value |
  | 5 | 1.11 | B | A: 5 to 14; C: 5 to 9; D: always 5 — the cast grabs `Math.random()` alone |
  | 6 | 1.13, 1.14 | `21` | A: `r` taken as a copy (9 + 3); B: `q.setHeight(1)` ignored; D: `q` taken as `p`'s alias |
  | 7 | 1.15 | `ROGR` | A: `indexOf` counted from 1; B: end index included; C: `length() - 2` taken as 4 |
  | 8 | 1.8 | C | B is the trap: three spaces are three characters |
- **Student writes:** ✏️ an answer letter for all eight within 15 minutes; then the error log.
- **Convention reminder:** ✏️ marks something written down before running anything.

## 8. Teacher Prep Notes

- **Before class:** `assessments/formative-1.yaml` must exist; it's written once lessons 1–9 exist. Read its
  marking notes. Print or prepare the timed set without its key. Have lesson 3's, 4's and 9's board
  sketches ready for the re-teach.
- **Known gotchas:**
  1. **Question 6 needs `Rectangle`.** Remind the student it's lesson 8's class: `getArea()` is width ×
     height.
  2. **Question 8, option B.** Students say three spaces are "empty". `"   ".length()` is 3; the call is
     fine.
  3. **Running out of time.** At 15 minutes, stop. An unanswered question is information too: note it in
     the log as "ran out of time", and look at where the time went.
- **Likely misconceptions:**
  1. *"I knew it, I just misread it."* Misreading has a reason too — usually not writing the types or the
     indexes down. Log it as that.
  2. *"The error log is for wrong answers only."* Lucky guesses go in as well: a right answer you couldn't
     explain is a wrong answer that hasn't happened yet.
- **Language note:** call the wrong options **"distractors"**, and ask "which mistake makes this one?" for
  each.
- **From the 2024 course:** no legacy project maps to this lesson. Every question here and in the homework
  is original; none is taken or adapted from AP Classroom, a released exam or a question bank.

# Lesson 20 — Unit 2 Checkpoint and FRQ 1 Practice

Unit 2 — Selection and Iteration · Lesson 20 of 43 · 60 minutes

## 1. Lesson Theme

Unit 2 is done, and it's the material of **FRQ 1, Methods and Control Structures**: 7 of the exam's 25
free-response points, in two parts — Part A (4 points) and Part B (3 points, a method that works with a
String). This hour the student writes their first real free-response answer, an original FRQ 1 in the exam's format
(**WeatherStation**, `assets/frq-1-weather-station.txt`), in 22 minutes, typed with no autocomplete and no
compiler, as in Bluebook. Then it's marked together point by point against a 7-point scoring guide built the
way the official ones are, and every lost point goes into the error log.

The lesson turns on one idea: **an FRQ answer is marked against a list of points, not on whether it runs.**
A response that never compiles can still earn most of the points; a response that runs perfectly can lose one
for printing instead of returning, or for changing an instance variable it was told to leave alone. Knowing
what the points are for is worth as much as knowing the Java.

This is the first of four FRQ sessions (lessons 20, 26, 33, 36), all the same shape. The score from today is
the first point on the FRQ trend a parent sees.

- **Comes from:** l06 (methods, returning), l09 (`substring`, `indexOf`), l11–l13 (conditions), l14–l15
  (loops), l16–l17 (loop and String algorithms), l18–l19 (nested loops, counting).
- **Sets up:** l21 (Unit 3 opens with classes: today's FRQ is set inside one), l22 (its homework is the
  2026 released FRQ 1, whose Part A is a constructor, so it waits until constructors are taught), l26 (FRQ 2,
  same shape), l42 (the full mock), l43 (built from the error log).
- **Running threads:** **The error log** (cross-cutting practice 4). **Returns, doesn't print**, now with
  real points attached. **College Board material is linked, never copied** (cross-cutting practice 5): the
  official scoring rules are opened from AP Central, not reproduced here; today's question is written for this
  course.

## 2. Key Activity

**Twenty-two minutes, then the rubric.** The student opens `assets/frq-1-weather-station.txt` and writes
both parts in a plain text editor in 22 minutes — no autocomplete, no compiling, no running. Then, with the
scoring guide in `solutions.md` §4 on the teacher's screen, they mark it one scoring criterion at a time: for each,
the student reads the criterion aloud and says whether their answer earns it, before the teacher says.

The protected takeaway: **FRQ answers are marked point by point against the scoring guidelines; use the
helper methods you're given, return what the header says, leave instance variables alone unless told
otherwise, and every lost point has a named reason.**

## 3. Tools & Materials

- **Tools:** a plain text editor (not VS Code's Java mode) for the timed answer; a timer; the error log.
- **Files (linked from AP Central, not copied):**
  - The question: `assets/frq-1-weather-station.txt` (original, in this lesson). Its model answer and
    7-point scoring guide are in `solutions.md` §4.
  - 2026 scoring guidelines — only the general scoring rules on the first pages, which apply to every FRQ:
    <https://apcentral.collegeboard.org/media/pdf/ap26-sg-computer-science-a.pdf>
  - The Java Quick Reference, which the student has in the exam:
    <https://apcentral.collegeboard.org/media/pdf/ap-computer-science-a-java-quick-reference.pdf>
- **Concept page:** `concepts.md` — how FRQ 1 is built and marked, and a routine for writing an answer.
- **Board sketch:**

  ```
   FRQ 1 — Methods and Control Structures — 7 points
   Part A (4)                         Part B (3)
   a method with a loop and           a method that works through a String
   conditions, using a helper         with substring / indexOf, and
   method you're given                RETURNS what it builds

   each point = one criterion.  "(algorithm)" points = all the steps, in the right order.

   loses points:  printing instead of returning     changing a variable you were told not to
                  not calling the helper given       a loop that stops one early or runs off the end
                  a wrong start value                rewriting the header
  ```

## 4. Learning Outcomes

By the end of the session the student can:

1. Write a complete FRQ 1 answer — both parts — in 22 minutes, typed, with no autocomplete and no compiler.
2. Read a scoring criterion and say whether a given answer earns it, and why.
3. Name the reason behind every lost point and write it in the error log with the rule that would have kept
   it.

## 5. Class Activities

A high-level map of the hour, in the FRQ session shape (curriculum appendix). Protect **the timed write and
the point-by-point marking**. If the student can't finish in 22 minutes (curriculum S20 teacher risk), record
the timed score, then let them finish untimed and mark both; cut the second scoring pass, never the first.

| Phase | Min | What happens | Purpose |
|---|---|---|---|
| Recap | 5 | Homework back: the eight counts. Then: "Next is a 22-minute question with no compiler. What will you check before you stop typing?" Collect their list. | Readiness, in their words. |
| New concept: what loses points | 8 | Board sketch. Open the general scoring rules at the front of the 2026 scoring guidelines: what an "algorithm" point needs, and the short list of errors readers ignore (a missing semicolon where the structure is clear, for example). Then three things FRQ 1 always checks: the helper method is used, the return is a return, nothing is changed that shouldn't be. One minute on the question's shape: a class wrapped around the methods, a helper whose body is "not shown", and the student writes only the bodies. | What the reader is looking for, and how to read the question. |
| The FRQ, timed | 22 | ✏️ WeatherStation, both parts, in a plain text editor. No talking, no compiler, the timer visible. When time is up, save the file as it stands. | Exam conditions. |
| Mark together | 15 | Open the scoring guide (`solutions.md` §4) on your screen only. For each criterion — four in Part A, three in Part B — the student reads it, says earned or not and why, then the teacher confirms. Total out of 7, written at the top of the file. | Marking as the reader does. |
| Reflection: the error log | 5 | A row for every lost point: the question, the criterion, what they wrote, the rule. Read the "why" column back: does anything repeat from lesson 10's log? | The error log grows. |
| Homework brief | 5 | Walk `homework.md`: the Unit 2 practice set, timed, marked from the key and logged; the stretch is a second FRQ 1. | They leave knowing exactly what to do. |

## 6. Differentiation Notes

**If the student is flying** (finishes early, or scores 6 or 7):

- Ask them to write a second answer to Part A that earns every point *except* the algorithm point, and say
  why it loses that one.
- Ask how many times the loop in their Part B runs for a station name of length `n` (lesson 19), and how many
  times `rainfallAt` is called in Part A for `wettestHour(start, end)`.
- Hand them `practice.md` project 1, *Break the rubric* (first choice); project 2 is setting their own FRQ 1.

**If the student is struggling** (can't start, or scores 0 to 3):

- Before the timer, read the question aloud together and underline every "returns", every precondition and
  every helper method. Then start the clock.
- Mark Part A first and stop if time runs out; Part B can be marked at the next recap.
- In the error log, keep the rows to the named rule ("return, don't print"), not "careless".
- **Never cut:** the 22 minutes under exam conditions, and marking against the official criteria.

## 7. Student Templates / Starter Materials

- **Pre-filled:** the question, `assets/frq-1-weather-station.txt` — an original question in the exam's
  format. Nothing else; the student writes from a blank file.
- **Student writes:** ✏️ the whole answer in a plain text editor, in 22 minutes; then their score out of 7
  and the error-log rows.
- **Convention reminder:** ✏️ marks something written down before running anything — today, nothing runs at
  all.

## 8. Teacher Prep Notes

- **Before class:** do the question yourself, timed, and mark it against the scoring guide in
  `solutions.md` §4. Read the general scoring rules at the front of the 2026 scoring guidelines, because the
  guide follows them. Have the question file open, the guide on your screen only, and the student's lesson 10
  error log to hand.
- **Why not a released question today:** the 2026 FRQ 1 is set inside a class, and its Part A is a
  constructor. Classes are lesson 21 and constructors lesson 22, so it is lesson 22's homework instead.
  WeatherStation's methods are `static` and need nothing beyond lessons 1–19.
- **Where WeatherStation answers lose points** (the guide in `solutions.md` §4 has the full decision rules):
  1. Part A: `rainfallAt` must be called with an `int`; the loop must include both `start` and `end`; the
     running best amount *and* its hour must both update; and the algorithm point needs the best to start at
     `start` (not hour 0), ties to go to the earliest, and the hour — not the amount — returned.
  2. Part B: the loop must reach every character; the first word's letter must be included; and the
     algorithm point needs the letters in order, the word count appended, and the code **returned**.
- **Known gotchas:**
  1. **Starting the best at hour 0.** `wettestHour(10, 14)` then returns 0, an hour outside the range.
  2. **`>=` in Part A.** Ties go to the latest hour: `wettestHour(0, 23)` returns 8, not 7.
  3. **Missing the first word.** A loop that only adds the letter after each space gives `"HF3"` for
     `"North Hill Farm"`.
  4. **Counting spaces as words.** `"Kew"` has no spaces, so a count that starts at 0 gives `"K0"`.
  5. **`charAt` or `[]` on a String.** Avoid the question: `substring` throughout.
- **Likely misconceptions:**
  1. *"It has to compile to get marks."* It doesn't; the reader marks each criterion separately, and minor
     syntax slips are on the ignore list.
  2. *"Extra checks can't hurt."* A precondition check that's valid is ignored; one that's wrong, or printing
     as well as returning, can cost the algorithm point.
  3. *"Writing it my own way is fine if it works."* It is — except that the question says to use the helper
     method, and not using it costs points even when the answer is right.
- **Language note:** say **"scoring criterion"** for one point, **"decision rules"** for the can/cannot list
  beside it, and **"algorithm point"** for a criterion marked "(algorithm)".
- **From the 2024 course:** no legacy project maps to this lesson. The old course had no free-response
  practice in this format; the 2026 questions are the first released in the 25-point format, and the 2026
  FRQ 1 is used in lesson 22's homework.

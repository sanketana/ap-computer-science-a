# Lesson 26 — FRQ 2: Class Design Practice

Unit 3 — Class Creation · Lesson 26 of 43 · 60 minutes

## 1. Lesson Theme

Unit 3 is done, and it is the whole of **FRQ 2, Class Design**: 7 of the exam's 25 free-response points for
writing one complete class from a written description and a table of example calls. Nothing is given except
the class's name and behaviour: the student writes the header, chooses the instance variables, and writes
the constructor and every method.

Today's question is the **2026 released FRQ 2** (Question 2 in the 2026 free-response PDF on AP Central),
the first FRQ 2 released in the 2025–26 format. It's linked, never copied. The student writes it in 22
minutes in a plain text editor, then it is marked together against the official scoring guidelines, one
criterion at a time, and every lost point goes into the error log.

The idea the hour turns on: **FRQ 2 points are mostly structure.** Of the seven points, five are for a
correct class header, private instance variables, a constructor header, a constructor that sets the
instance variables, and a method header. Only one is the algorithm. A student who knows lessons 21–25 can
earn five points before they've thought about the problem at all, and can lose them all to one public field
or one `void` constructor. That's what the **class-writing checklist** in `concepts.md` is for, and it is
read before the timer starts.

This is the second of four FRQ sessions (lessons 20, 26, 33, 36), the same shape as lesson 20. The score goes
on the FRQ trend next to lesson 20's.

- **Comes from:** l20 (the FRQ session shape, the error log, "returns, doesn't print"), l21 (class anatomy,
  `private`), l22 (constructors, shadowing), l23 (accessors and mutators), l24 (objects as parameters), l25
  (`static`, scope, `this`).
- **Sets up:** l27 (the second formative check runs in its first 15 minutes; `SurveyRecord` is a Unit 3
  class), l32 (StudentRoster's `Student` class), l33 and l36 (FRQs 3 and 4 call methods on classes like
  today's), l42 (the mock's FRQ 2).
- **Running threads:** **The error log** (cross-cutting practice 4). **College Board material is linked,
  never copied** (cross-cutting practice 5): the question and the scoring guidelines are opened from AP
  Central. **No-autocomplete practice** (cross-cutting practice 3).

## 2. Key Activity

**The checklist, then twenty-two minutes, then the rubric.** Before the timer, the student reads the
class-writing checklist in `concepts.md` aloud: `public class` with no brackets; every instance variable
`private`, declared outside every method; a constructor with no return type and the parameters the question
names; every header exactly as the table shows it; `return`, never print. Then they open Question 2 of the
2026 free-response questions and write the whole class in a plain text editor — no autocomplete, no
compiling, no running. Then, with the official scoring guidelines on the teacher's screen, they mark it one
criterion at a time: for each one, the student reads the criterion and says whether their answer earns it
before the teacher does.

The protected takeaway: **FRQ 2 is marked on the class header, private instance variables, the constructor
header and body, the method header, the algorithm and the return. Five of the seven are structure, and the
checklist protects every one of them.**

## 3. Tools & Materials

- **Tools:** a plain text editor (not VS Code's Java mode) for the timed answer; a timer; the error log.
- **Files (linked from AP Central, not copied):**
  - The question: 2026 AP Computer Science A free-response questions, Question 2:
    <https://apcentral.collegeboard.org/media/pdf/ap26-frq-computer-science-a.pdf>
  - The scoring guidelines, Question 2 and the general rules on the first pages:
    <https://apcentral.collegeboard.org/media/pdf/ap26-sg-computer-science-a.pdf>
  - The Java Quick Reference:
    <https://apcentral.collegeboard.org/media/pdf/ap-computer-science-a-java-quick-reference.pdf>
- **Concept page:** `concepts.md` — how FRQ 2 is built and marked, the class-writing checklist, and a worked
  example (`LapTimer`) with the wrong turns that cost points.
- **Board sketch:**

  ```
   FRQ 2 — Class Design — 7 points           what costs it
   1  public class Name                      private class / Name() / code outside the class
   2  private instance variables             public or static field / declared in the constructor
   3  constructor header                     a return type (void) / static / private
   4  constructor sets the variables         a local copy (double x = ...) / parameter not used
   5  method header, exactly as given        wrong return type, name or parameter type / not public
   6  the algorithm                          a missed case / variable not updated
   7  return the result                      printing instead / returning in only some cases
  ```

## 4. Learning Outcomes

By the end of the session the student can:

1. Write a complete class from a specification and a table of example calls, in 22 minutes, with no
   autocomplete and no compiler.
2. Run the class-writing checklist over an answer and say which scoring criterion each line protects.
3. Mark an answer against the seven FRQ 2 criteria, and log each lost point with the rule that would have kept
   it.

## 5. Class Activities

A high-level map of the hour. The FRQ session shape (curriculum appendix): what loses points, the timed
question, marking together, the error log. Protect **the full 22 minutes** and **the marking**; the recap is
what gives way.

| Phase | Min | What happens | Purpose |
|---|---|---|---|
| Recap | 5 | Homework back: the Pizza App's total and the age calculator's fix. Then: "Lesson 20 was methods. Today you write the whole class. What's the first line?" | From methods to a whole class. |
| New concept: what loses points | 8 | Open the 2026 scoring guidelines at the first pages: algorithm points, and the errors readers ignore. Then the board sketch: the seven FRQ 2 criteria and what costs each. The student reads the class-writing checklist in `concepts.md` aloud. | Know the points before writing. |
| Build: the FRQ, timed | 22 | ✏️ Question 2 of the 2026 free-response questions, in a plain text editor. Timer on; no questions answered about the code, only about the wording. If they finish early: trace every row of the question's table through their own class, then the checklist, line by line. Record the time they stopped. | Exam conditions. |
| Marking | 15 | Official scoring guidelines on the teacher's screen. For each of the seven criteria, the student reads it, then says yes or no for their own answer and why; the teacher checks the decision rules. Total out of 7 at the top of the file. | Marking is learnt by marking. |
| Reflection: the error log | 5 | Every lost point gets a row: the question, the criterion, the rule ("instance variables are private and declared outside the constructor"). Compare with lesson 20's rows. | The log feeds lesson 43. |
| Homework brief | 5 | Walk `homework.md`: the Unit 3 practice set under time, then the error log; the stretch is a second FRQ 2. Tell them the formative check opens next lesson. | They leave knowing what's next. |

## 6. Differentiation Notes

**If the student is flying** (finishes in under 15 minutes, or scores 6 or 7):

- Ask for a second version of the class that earns every point except one, named in advance — "this one
  loses point 4 only" — and check it against the decision rules.
- Ask: "Could any of your instance variables be `static`? What would two objects do to each other if it
  were?" (Lesson 25: they'd share one value, and point 2 is lost.)
- Hand them `practice.md` project 1, *Class from a table* (first choice): a class reverse-engineered from
  nothing but its example calls. Project 2 is setting their own FRQ 2.

**If the student is struggling** (can't start, or scores 0 to 3):

- Before the timer, read the question aloud together and, on paper, list three things: the class name, the
  constructor's parameter, and every method header the table uses. Then start the clock.
- If the algorithm stalls, say: "Write the five structure points first — header, fields, constructor,
  method header, a `return`. Then the algorithm." That's the order the points are listed in.
- In the error log, name the rule ("constructors have no return type"), never "careless".
- **Never cut:** the 22 minutes under exam conditions, and marking against the official criteria.

## 7. Student Templates / Starter Materials

- **Pre-filled:** nothing. The question is opened from AP Central; the student writes from an empty file.
- **Student writes:** ✏️ the whole class in a plain text editor, in 22 minutes; then their score out of 7,
  the time they stopped, and the error-log rows.
- **Convention reminder:** ✏️ marks something written down before running anything — today, nothing runs
  until it's marked.

## 8. Teacher Prep Notes

- **Before class:** do Question 2 yourself, timed, and mark it against the scoring guidelines. Read the
  general rules on the first pages of the guidelines (algorithm points, and the errors to ignore) — the
  student hears them in the second phase. Have the student's lesson 20 score and error log to hand.
- **Why the 2026 question today:** it is the only FRQ 2 released in the 2025–26 format. Older released FRQ 2s
  used inheritance and a different point scale, so they aren't used. The other three 2026 questions are
  placed in lesson 22 (FRQ 1), lesson 33 (FRQ 3) and lesson 36 (FRQ 4).
- **It's short.** The 2026 FRQ 2 has one constructor and one method; many students finish in 10–15 minutes.
  Hold the 22 minutes anyway — the spare time is for tracing the question's table through their own code,
  which is the habit that catches the algorithm errors below.
- **Where answers to this question lose points** (the decision rules in the scoring guidelines are the
  authority; these are the ones to look at first):
  1. **Point 1:** brackets after the class name (`public class Bottle()`), or `private class`.
  2. **Point 2:** an instance variable declared inside the constructor (a local copy), one without
     `private`, or one made `static`. Only one variable for the amount, with nothing remembering the
     capacity, also loses it: the refill needs the capacity long after the constructor has finished.
  3. **Point 3:** `public void Bottle(double c)` — a constructor with a return type is a method, and the
     point is gone.
  4. **Point 4:** the bottle starts **full**, so the constructor must set the capacity from the parameter
     (and the amount too). `double capacity = start;` inside the constructor assigns a local and loses it.
  5. **Point 6, the algorithm:** take the amount used away from the **instance variable**, then compare the
     new amount with a quarter of the capacity — `<`, not `<=` — and refill to the capacity. Comparing the
     amount *used* with 25%, refilling to a hard-coded number, or returning before the refill all lose it.
     `capacity / 4` is fine with a `double`; `1 / 4 * capacity` is 0 and loses it.
  6. **Point 7:** return the amount *after* any refill. Printing it as well as returning it loses the point.
- **Known gotchas:**
  1. **Trusting the first two rows of the table.** Answers that never refill pass rows one and two and fail
     row three. Tracing every row before handing in catches it.
  2. **A second instance variable for the original amount** as well as the capacity. It isn't wrong, but if
     only one of them is updated in the method, the refill uses a stale value.
  3. **`this.` missing on a shadowed name.** `capacity = capacity;` with a parameter of the same name
     (lesson 22) assigns the parameter to itself. Point 4 is lost.
- **Likely misconceptions:**
  1. *"I need getters for every field."* The question asks for one method. Extra correct methods cost
     nothing; extra time does.
  2. *"The method should print the amount so I can see it works."* The rubric penalises printing; return it.
  3. *"Public fields are fine if nobody else uses the class."* Point 2 says `private`, every time.
- **Language note:** keep lesson 20's words — **"scoring criterion"**, **"decision rules"**, **"algorithm
  point"** — and say **"structure points"** for criteria 1–5.
- **From the 2024 course:** no legacy project maps to this lesson. The old course had no class-design
  free-response practice; the homework's practice set and its stretch question are written for this course.

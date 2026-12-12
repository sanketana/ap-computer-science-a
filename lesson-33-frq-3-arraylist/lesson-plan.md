# Lesson 33 — FRQ 3: ArrayList Practice

Unit 4 — Data Collections · Lesson 33 of 43 · 60 minutes

## 1. Lesson Theme

**FRQ 3, Data Analysis with ArrayList,** is 5 of the exam's 25 free-response points. The question gives one
or two classes whose objects hold data — a record with accessor methods, and a class holding an `ArrayList`
of those records — and asks for **one method** that analyses the list: count, total, find, filter, remove, or
compare. The student never writes a class; they write a loop over a list of objects and return an answer.

Today's question is the **2026 released FRQ 3** (Question 3 in the 2026 free-response PDF on AP Central), the
first FRQ 3 released in the 2025–26 format. It's linked, never copied. Older released FRQ 3s used arrays and a
different point scale, so they aren't used (curriculum S33). The student writes it in 22 minutes in a plain
text editor, then marks it against the official scoring guidelines, one criterion at a time.

The idea the hour turns on: **FRQ 3 points are for the parts of a loop, not for the whole answer.** One point
for reaching every element without going out of bounds, one for calling the accessors correctly, one for the
comparison, one for a count or total that's set up once and changed inside a condition, and one for the right
answer. Lessons 31 and 32 supply every piece. The traps are lesson 32's: array syntax on a list (`list[i]`)
costs the access point, and a list traversed the wrong way costs the algorithm.

This is the third of four FRQ sessions (lessons 20, 26, 33, 36), the same shape as lesson 26. The score goes
on the FRQ trend.

- **Comes from:** l20 and l26 (the FRQ session shape, the error log), l24 (calling methods on objects), l29
  (count, find and filter on arrays), l31 (`get`, `size`, `remove`), l32 (traversal, safe removal, lists of
  objects).
- **Sets up:** l36 (FRQ 4: the same loop parts over a 2D array), l37 and l38 (searching and sorting lists),
  l42 (the mock's FRQ 3).
- **Running threads:** **The error log** (cross-cutting practice 4). **College Board material is linked,
  never copied** (cross-cutting practice 5). **No-autocomplete practice** (cross-cutting practice 3).

## 2. Key Activity

**The checklist, then twenty-two minutes, then the rubric.** Before the timer, the student reads the FRQ 3
checklist in `concepts.md` aloud, with the one rule the teacher names out loud (curriculum S33 teacher risk):
**an `ArrayList` is read with `get(i)` and `size()` — never `[i]`, never `length`.** Then they open Question 3
of the 2026 free-response questions and write the method in a plain text editor — no autocomplete, no
compiling. Then, with the official scoring guidelines on the teacher's screen, they mark it one criterion at a
time, saying yes or no for their own answer before the teacher does, and trace the question's example through
their code to check the algorithm point.

The protected takeaway: **FRQ 3 is marked on reaching every element, calling the accessors, the comparison,
a count or total set up once and changed inside a condition, and the right answer. `get` and `size`, never
`[ ]`; and trace the question's own example through the code before stopping.**

## 3. Tools & Materials

- **Tools:** a plain text editor (not VS Code's Java mode) for the timed answer; a timer; the error log.
- **Files (linked from AP Central, not copied):**
  - The question: 2026 AP Computer Science A free-response questions, Question 3:
    <https://apcentral.collegeboard.org/media/pdf/ap26-frq-computer-science-a.pdf>
  - The scoring guidelines, Question 3 and the general rules on the first pages:
    <https://apcentral.collegeboard.org/media/pdf/ap26-sg-computer-science-a.pdf>
  - The Java Quick Reference:
    <https://apcentral.collegeboard.org/media/pdf/ap-computer-science-a-java-quick-reference.pdf>
- **Concept page:** `concepts.md` — how FRQ 3 is built and marked, the common shapes of the method, the FRQ 3
  checklist, and a worked example (`TripLog`).
- **Board sketch:**

  ```
   FRQ 3 — Data Analysis with ArrayList — 5 points        what costs it
   1  reach every element, no bounds errors               list[i] or list.length / i <= size() / one list missed
   2  call the accessors correctly                        a method called on the list, not the element / wrong name
   3  the comparison                                      >= for "more than" / == between Strings
   4  set up a count (or total) once; change it           no starting value / reset inside the loop /
      inside a condition, inside the loop                    count++ with no if
   5  the right answer (algorithm)                        a skipped element / an early return / the wrong things counted

   list.get(i).getMark()      list.size()      for (Record r : list)
  ```

## 4. Learning Outcomes

By the end of the session the student can:

1. Write one method that analyses an `ArrayList` of objects from a specification, in 22 minutes, with no
   autocomplete and no compiler.
2. Run the FRQ 3 checklist over an answer and say which scoring criterion each line protects.
3. Mark an answer against the five FRQ 3 criteria, and log each lost point with the rule that would have kept
   it.

## 5. Class Activities

A high-level map of the hour. The FRQ session shape (curriculum appendix): what loses points, the timed
question, marking together, the error log. Protect **the full 22 minutes** and **the marking**; the recap is
what gives way.

| Phase | Min | What happens | Purpose |
|---|---|---|---|
| Recap | 5 | Homework back: `removeDuplicates` on `[5, 5, 5, 5]` — which way did the inner loop go, and why? Then: "Lesson 32's bug. Say it in one sentence." | The skip, fresh before the timer. |
| New concept: what loses points | 8 | Open the 2026 scoring guidelines at the first pages: algorithm points, and the errors readers ignore. Then the board sketch: the five FRQ 3 criteria and what costs each. The student reads the FRQ 3 checklist in `concepts.md` aloud. Name the rule: `get` and `size`, never `[ ]`. | Know the points before writing. |
| Build: the FRQ, timed | 22 | ✏️ Question 3 of the 2026 free-response questions, in a plain text editor. Timer on; questions about the wording only. If they finish early: trace the question's example through their own method, writing down the count after every comparison; then the checklist, line by line. Record the time they stopped. | Exam conditions. |
| Marking | 15 | Official scoring guidelines on the teacher's screen. For each of the five criteria, the student reads it, then says yes or no for their own answer and why; the teacher checks the decision rules. Total out of 5 at the top of the file. | Marking is learnt by marking. |
| Reflection: the error log | 5 | Every lost point gets a row: the question, the criterion, the rule ("a count is set to 0 once, before the loop"). Compare with the rows from lessons 20 and 26: is any rule the same? | The log feeds lesson 43. |
| Homework brief | 5 | Walk `homework.md`: a second FRQ 3 under time — removing from a list while collecting what was removed — then the error log. | They leave knowing what's next. |

## 6. Differentiation Notes

**If the student is flying** (finishes in under 15 minutes, or scores 5):

- Ask for the same method written with the other kind of loop (indexed instead of enhanced, or the other way
  round), and for which criterion each version could most easily lose.
- Ask: "What would change if the postcondition didn't say the lists are unchanged? Could you remove each
  match as you find it — and would that make the answer faster or just riskier?"
- Hand them `practice.md` project 1, *Rainfall Log* (first choice): a list of records loaded from a file,
  and four FRQ 3-style methods over it. Project 2 is setting their own FRQ 3.

**If the student is struggling** (can't start, or scores 0 to 2):

- Before the timer, read the question aloud together and, on paper, list: the list (or lists) the method
  works on, the accessor methods the record class gives, and what the method returns. Then start the clock.
- If the algorithm stalls, say: "Write the loop first, with `get` and `size`. Then call one accessor inside it.
  Then the `if`. Then the count." That's the order the points are listed in.
- In the error log, name the rule ("an `ArrayList` uses `get`, not `[ ]`"), never "careless".
- **Never cut:** the 22 minutes under exam conditions, and marking against the official criteria.

## 7. Student Templates / Starter Materials

- **Pre-filled:** nothing. The question is opened from AP Central; the student writes from an empty file.
- **Student writes:** ✏️ the method in a plain text editor, in 22 minutes; then their score out of 5, the time
  they stopped, and the error-log rows.
- **Convention reminder:** ✏️ marks something written down before running anything — today, nothing runs
  until it's marked.

## 8. Teacher Prep Notes

- **Before class:** do Question 3 yourself, timed, and mark it against the scoring guidelines. Trace the
  question's example through your answer: it should give the answer the question states. Have the student's
  lesson 20 and 26 scores and error log to hand.
- **Why the 2026 question today:** it is the only FRQ 3 released in the 2025–26 format. Older released FRQ 3s
  used arrays, so they aren't used.
- **This question uses two lists.** It's the shape lesson 32 didn't show directly: for each record in one
  list, look through the other list for the record with the same student ID. Students who have only ever
  walked one list freeze at the start. If they do, the hint is the question's own wording — "enrolled in
  both" — and nothing more.
- **Where answers to this question lose points** (the decision rules in the scoring guidelines are the
  authority; these are the ones to look at first):
  1. **Point 1:** `historyList[i]` or `historyList.length` — array syntax on an `ArrayList` loses the access
     point outright. So does walking only one of the two lists, or an inner loop bounded by the wrong list's
     size.
  2. **Point 2:** calling `getStudentID()` or `getAbsences()` on the list instead of on an element, or
     misspelling either method anywhere.
  3. **Point 3:** "more absences" is `>`. `>=` loses it, and so does comparing the absences with `==` or `!=`.
  4. **Point 4:** the count set to 0 **inside** the outer loop (so it resets for every history record), or
     `count++` outside any `if`.
  5. **Point 5, the algorithm:** the classic error is assuming the two lists line up — comparing
     `historyList.get(i)` with `mathList.get(i)`, the same index in both. The same student is usually at a
     different position in each list, so this counts the wrong pairs (and runs off the end of the shorter
     list). Comparing IDs with `==` instead of `equals` is the other one to check: Strings are compared with
     `equals` (lesson 9).
- **Known gotchas:**
  1. **Removing matches** from one of the lists to "speed it up". The postcondition says both lists are
     unchanged; an answer that changes them doesn't do what the question asks.
  2. **Returning inside the loop** — `return count;` one brace too far in. The method returns after the first
     history record.
  3. **Trusting the first match.** The preconditions say no ID appears twice in a list, so stopping the inner
     loop after a match is fine — but it isn't needed, and a `break` is outside the course's subset.
- **Likely misconceptions:**
  1. *"I need to write the `CourseRecord` class."* It's given; only the method is written. Its accessors are
     the only way to the data.
  2. *"An enhanced `for` can't be used — the rubric wants indexes."* Either loop earns the access point.
  3. *"Printing the count is fine if I also return it."* Return only.
- **Language note:** keep lessons 20 and 26's words — **"scoring criterion"**, **"decision rules"**,
  **"algorithm point"** — and say **"accessor"** for `getStudentID()` and `getAbsences()`.
- **From the 2024 course:** no legacy project maps to this lesson. The old course had no `ArrayList`
  free-response practice; the homework's question, both practice projects and the worked example are written
  for this course.

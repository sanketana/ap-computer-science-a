# Lesson 27 — Data Ethics and Data Sets

Unit 4 — Data Collections · Lesson 27 of 43 · 60 minutes

## 1. Lesson Theme

Unit 4 is about storing many values at once — arrays, files, lists, grids. Before any code stores a data
set, this lesson decides what a data set **should** hold. The exam now asks about it directly (topics 4.1 and
4.2, 2–10% of the multiple-choice section), and every data set in the rest of the course is about people:
marks, attendance, a class survey.

A **data set** is a collection of **records** (rows), each with the same **fields** (columns). Four ideas
decide what goes in one:

- **Purpose and consent:** a data set is collected to answer a question, and the people in it agreed to that
  use — not to every use.
- **Privacy:** collect only what the question needs. A field that's never stored can't leak.
- **Re-identification:** removing the name doesn't make a record anonymous. A few ordinary fields together
  — grade, birth month, how someone gets to school — can point at exactly one person.
- **Bias:** who is in the data set depends on how it was collected. A poll that only reaches some people
  answers a different question from the one it asked.

The lesson's prediction is the re-identification one: `assets/class-survey.txt`, fourteen students with
names removed. Is anyone identifiable? Then the student is told three facts about one student and finds her
row — and with it, a sensitive field she never meant to share. The build turns that into a design decision:
`SurveyRecord.java`, a Unit 3 class holding **only** the fields one question needs.

The second formative check (`assessments/formative-2.yaml`) runs in the first 15 minutes, on paper.

- **Comes from:** l21 (who a design leaves out), l21–l25 (writing a class), l26 (writing one quickly from a
  description).
- **Sets up:** l28 (an array of values is one field across many records), l30 (a data file about people —
  its reflection question), l32 (the StudentRoster: a list of records), l38 (sorting records, and what sorting
  by a field reveals).
- **Running threads:** **Ethics in reflection** (cross-cutting practice 6: "what to collect"). **Predict →
  Observe → Explain**, without code: can three fields identify someone? **The error log**: the formative
  check's misses go in it.

## 2. Key Activity

**Fourteen rows, no names.** The student opens `assets/class-survey.txt` — grade, birth month, travel,
height, sleep, screen time, and whether the student sees the school counsellor. ✏️ They predict: *with no
names, can anyone be identified?* Most say no. Then: "Your friend Kavya is in grade 11, was born in March,
and cycles to school. Which row is hers?" There's exactly one. They now know her height, her sleep, her
screen time, and that she sees the counsellor — the one thing she'd least want shared. Then the count that
lands it: **every one of the 14 rows is unique on those three fields**, and 8 of them are unique on grade
and birth month alone.

The protected takeaway: **a data set should hold only what its question needs; removing names doesn't make
it anonymous, because a few ordinary fields together can identify a person; and who is in a data set
depends on how it was collected.**

## 3. Tools & Materials

- **Tools:** paper for the formative check; VS Code and the terminal for the build.
- **Files:** `assessments/formative-2.yaml` (the check, printed or on screen without the answers);
  `assets/class-survey.txt` (the fictional survey); `code/SignUpForm.java` (a form that collects everything,
  for the build). No starter for `SurveyRecord`: the student writes it from an empty file, as in lesson 26.
  Reference version in `solutions.md`.
- **Concept page:** `concepts.md` — records and fields, consent and purpose, re-identification, bias in
  collection, and collecting only what you need.
- **Board sketch:**

  ```
   a DATA SET = records (rows) x fields (columns)
        grade  month  travel  ...  sees_counsellor      <- fields
        11     Mar    cycle   ...  yes                  <- one record = one person

   before storing a field, ask:
     1 PURPOSE   which question needs it?
     2 CONSENT   did they agree to THIS use?
     3 IDENTIFY  with 2 or 3 other fields, does it point at one person?
     4 WHO'S MISSING   who couldn't answer, the way it was collected?
   no question needs it -> don't store it
  ```

## 4. Learning Outcomes

By the end of the session the student can:

1. Describe a data set as records and fields, and say what question it can and can't answer.
2. Show how a record with no name can identify a person from a few ordinary fields.
3. Name who is missing from a data set and how the way it was collected put them there.
4. Write a class for one record that holds only the fields its question needs, and justify every field
   dropped.

## 5. Class Activities

A high-level map of the hour. The formative check and the discussion crowd out the build (curriculum S27
teacher risk): if they do, the build moves to homework. **The discussion is never cut.**

| Phase | Min | What happens | Purpose |
|---|---|---|---|
| Recap: formative check | 15 | `formative-2`, on paper, no compiler, 15 minutes. Collect it; mark it after the lesson with `assessments/formative-2-solutions.md`. Lesson 26's practice set is marked from the key at the next recap. | Where Units 2 and 3 stand. |
| New concept | 10 | Board sketch. A data set as records and fields. Then the four questions: purpose, consent, identifiability, who's missing. One example each, out loud: a fitness app's step count (purpose), a photo shared with friends then used for advertising (consent), a late-night online poll (who's missing). | The four questions to ask before storing a field. |
| Predict → Observe → Explain | 10 | ✏️ "No names: can anyone be identified?" Then Kavya's three facts; find her row. Count with the student how many rows are unique on grade, month and travel (all 14), then on grade and month (8). Explain: each field is common; the combination isn't. | Re-identification, felt rather than told. |
| Build | 15 | Open `SignUpForm.java`; run it. The survey's question: *does screen time go with less sleep, in grades 9–12?* For each of the nine fields, the student says keep or drop and why. Then they write `SurveyRecord.java` from an empty file with the kept fields: constructor, getters, `isShortOfSleep()`, `toString()`, and a `main` making three records. | A Unit 3 class that holds only what it needs. |
| Reflection | 5 | ✏️ One paragraph at the top of `SurveyRecord.java`, as a comment: what was dropped and why. Then explain to me: "Grade is kept. Could grade plus sleep hours identify someone in a class of 14?" | What to collect (cross-cutting practice 6). |
| Homework brief | 5 | Walk `homework.md`: one app's data practices; finish `SurveyRecord` if the build was cut. | They leave knowing exactly what to do. |

## 6. Differentiation Notes

**If the student is flying:**

- Ask: "Grade 11 and 6.0 hours of sleep — is that combination unique in the survey?" (It is; even the kept
  fields can identify, which is why real surveys report averages over groups, not rows.)
- Ask them to find the smallest set of fields that identifies every row (two fields are enough for 8 rows;
  three for all 14).
- Hand them `practice.md` project 1, *Anonymise it* (first choice): turning exact values into bands, and a
  record class that never stores the raw value. Project 2 simulates the biased late-night poll.

**If the student is struggling:**

- Cut: writing `SurveyRecord` in class — it moves to homework. Keep the keep-or-drop decision for every field
  of `SignUpForm`, said out loud.
- Slow down on: **the combination.** Filter the survey one fact at a time: grade 11 leaves 4 rows; March
  leaves 2; cycle leaves 1. Write the count after each step.
- **Never cut:** the formative check, the Kavya prediction, and the keep-or-drop discussion.

## 7. Student Templates / Starter Materials

- **Pre-filled:** `assets/class-survey.txt` (fictional: no real student is in it) and `code/SignUpForm.java`,
  read-only.
- **Student writes:** ✏️ the prediction (can anyone be identified?) before Kavya's facts are given; the
  keep-or-drop list; `SurveyRecord.java` from an empty file; the paragraph on what was dropped.
- **Convention reminder:** ✏️ marks something written down before looking or running anything.

## 8. Teacher Prep Notes

- **Before class:** print or prepare `formative-2` without the answers, and read
  `assessments/formative-2-solutions.md` so you can mark it the same day. Count the survey's unique rows
  yourself: all 14 rows are unique on (grade, birth month, travel); 8 are unique on (grade, birth month).
  Kavya's row is the only one with grade 11, March and cycle. Run `SignUpForm.java`. The reference
  `SurveyRecord`'s `main` prints three lines, ending `short of sleep: true`, `false`, `true`.
- **Known gotchas:**
  1. **"It's only a class survey."** The data set is small, which is exactly why it identifies people:
     fewer rows, fewer matches. Large data sets aren't safe either — the Sweeney study in the resources found
     most Americans unique on ZIP code, birth date and sex.
  2. **Keeping a field "just in case".** Ask which question it answers. If there isn't one, it goes.
  3. **Sensitive versus identifying.** The counsellor field is *sensitive* (harm if known); birth month is
     *identifying* (helps point at someone). A data set is risky when it has both. Name both words.
  4. **The formative check overruns.** Stop at 15 minutes; unanswered questions are information too.
- **Likely misconceptions:**
  1. *"No name means anonymous."* The prediction is there for this one.
  2. *"Data is just facts, so it can't be biased."* Who answered is a fact about how the data was
     collected. The late-night poll gets a different answer from the one the whole school would give.
  3. *"If people agreed once, any use is fine."* Consent is for a purpose. A survey about sleep isn't consent
     to share the results with parents or teachers by name.
- **Language note:** say **"record"** and **"field"** (the exam's words), not "row" and "column" alone; say
  **"identifying"** and **"sensitive"** as two different properties of a field.
- **From the 2024 course:** no legacy project maps to this lesson. The 2024 course had no data ethics session
  and no Survey Record code; the project is new.

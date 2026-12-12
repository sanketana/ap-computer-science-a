# Lesson 32 — ArrayList Traversal and Algorithms

Unit 4 — Data Collections · Lesson 32 of 43 · 60 minutes

## 1. Lesson Theme

Lesson 31 changed a list one call at a time. Today the list is walked with a loop, and changed while it's
being walked. That's where FRQ 3 is won and lost: **removing from a list in a forward loop skips the element
after every one removed**, because that element shifts into the index the loop has just finished with. It's
the most common FRQ 3 bug, and it doesn't crash. The answer looks right on most data, and the rubric takes
the algorithm point.

Four ideas:

- **Traversing** a list with an indexed `for` (`i < list.size()`, `list.get(i)`) or an enhanced `for`
  (`for (Student s : students)`), exactly as with arrays.
- **Removing while traversing.** A forward loop skips. Two fixes: **walk backwards**, so a remove only shifts
  elements already checked; or **step the index back** (`i--`) after each remove.
- **An enhanced `for` can't change the list's size.** Adding or removing inside one throws a
  `ConcurrentModificationException`. Use it for reading, filtering and totalling; use an indexed loop to
  remove.
- **Lists of objects.** FRQ 3 always gives a list of objects with accessor methods:
  `students.get(i).getMark()`. **Filtering** builds a new list of the ones that pass a test and leaves the
  original alone.

The project is **StudentRoster**, the anchor for Unit 4: a `Student` class (a name and a mark) and a
`StudentRoster` that loads lesson 30's `marks.txt` into an `ArrayList<Student>`, reports the average,
returns a new list of everyone below a threshold, and removes them safely. Lessons 37 and 38 search and sort
it.

- **Comes from:** l24 (objects in variables), l27 (records about people), l29 (array algorithms: count,
  find, filter), l30 (`marks.txt` and the reading loop), l31 (the six methods; shifting).
- **Sets up:** l33 (FRQ 3), l37 (searching a list), l38 (sorting student records), l42 (the mock).
- **Running threads:** **Predict → Observe → Explain** in exam shape: the forward-removal bug. **Returns,
  doesn't print**: `below` returns a list, `removeBelow` returns a count. **Projects grow**: the anchor
  starts here and comes back in lessons 37 and 38.

## 2. Key Activity

**What's left?** `PredictRemoveEvens.java` removes every even number from `[2, 4, 5, 6]` with a forward loop
that never adjusts `i`. The student chooses from four options (§7) before running. It prints `[4, 5]`. Most
choose `[5]`, the intended answer. Then the student traces it in a table — `i`, the list, what's at `i` — and
finds the moment the 4 slid into index 0 just after the loop left index 0. The 6 is removed only because the
5 happened to be between them. With the cause found, the student writes both fixes and runs them: the
backward loop and the `i--`.

The protected takeaway: **removing in a forward loop skips the next element; walk backwards or step `i` back
after each remove; never remove inside an enhanced `for`; and filter into a new list when the original must
stay as it was.**

## 3. Tools & Materials

- **Tools:** VS Code and the terminal.
- **Code files:** `code/PredictRemoveEvens.java` (the key prediction) and `code/PredictSkip.java` (the
  self-check). No starter for `Student.java` or `StudentRoster.java`; reference versions in `solutions.md`.
- **Data file:** lesson 30's `assets/marks.txt`. The student copies it into the folder with
  `StudentRoster.java`.
- **Concept page:** `concepts.md` — the two loops, removing safely, why an enhanced `for` can't remove,
  filtering, and lists of objects.
- **Board sketch:**

  ```
   i   list            list.get(i)   even?   after
   0   [2, 4, 5, 6]    2             yes     [4, 5, 6]     <- 4 slides into index 0...
   1   [4, 5, 6]       5             no                    <- ...but i is already 1. 4 is never checked.
   2   [4, 5, 6]       6             yes     [4, 5]
   3   stop (size 2)

   FIX 1: walk backwards             FIX 2: step back
   for (int i = list.size() - 1;     for (int i = 0; i < list.size(); i++) {
        i >= 0; i--) {                   if (...) { list.remove(i); i--; }
       if (...) list.remove(i);      }
   }

   for (Student s : students)  -> read, total, filter into a NEW list.   Never add or remove here.
  ```

## 4. Learning Outcomes

By the end of the session the student can:

1. Traverse an `ArrayList` with an indexed `for` and an enhanced `for`, calling accessor methods on its
   objects.
2. Explain, with a trace, why removing in a forward loop skips elements, and fix it in two ways.
3. Say why removing inside an enhanced `for` fails, and choose the right loop for reading, filtering and
   removing.
4. Build a list of objects from a file, and write methods that return a total, a filtered list and a count
   of removals.

## 5. Class Activities

A high-level map of the hour. Protect **the `PredictRemoveEvens` prediction and its trace** and
**`removeBelow` walking backwards**. Loading from the file can eat the Build (curriculum S32 teacher risk):
if `loadFrom` isn't working by minute 35, start from a hard-coded list of the eight students and move file
loading to the homework.

| Phase | Min | What happens | Purpose |
|---|---|---|---|
| Recap | 5 | Homework back: `moveUp` with `set`, and drill 1 (`[1, 3]`). Then: "`remove(i)` — what happens to the element that was at `i + 1`?" | The shift, said aloud before it matters. |
| New concept | 10 | The two loops over an `ArrayList<String>`: `get(i)` with `size()`, then the enhanced `for`. Then a list of objects: `for (Student s : students)` and `students.get(i).getMark()`. Filtering: a new list, `add` the ones that pass, return it. | Walking a list, and the objects in it. |
| Predict → Observe → Explain | 10 | ✏️ `PredictRemoveEvens.java`, as a four-option question (§7). Run it. The student fills the board's trace table and names the moment the 4 was skipped. Then they write fix 1 and fix 2 and run each. Then 1 minute: a `remove` inside an enhanced `for`, run, and the exception's name read aloud. | The FRQ 3 bug, found by tracing. |
| Build | 22 | `Student.java` (name, mark, accessors, `toString`), then `StudentRoster.java`: an `ArrayList<Student>` field; `loadFrom("marks.txt")` reading lesson 30's file — the count line is skipped, because a list doesn't need it; `average`; `below(60)` returning a new list; `removeBelow(60)` walking backwards and returning how many went. `main` prints each. | The StudentRoster anchor. |
| Reflection | 8 | Explain to me: "Why does walking backwards fix it? What would the forward loop have done to `removeBelow(80)`?" (Divya and Sam survive.) Then: "`below` and `removeBelow` give the same names. When would you want each?" | Two fixes, and filter versus remove. |
| Homework brief | 5 | Walk `homework.md`: remove duplicates from a list, in place; stretch, merge two sorted lists. If file loading was cut, it's task 2. | They leave knowing exactly what to do. |

## 6. Differentiation Notes

**If the student is flying:**

- Add `topStudents()`, returning a new list of everyone who has the top mark (Meera and Arjun, 94), in one
  pass if they can: when a higher mark appears, start a new list.
- Ask: "Why is `removeBelow(80)` with a forward loop wrong on this file but `removeBelow(60)` right?" (Kabir
  and Neha aren't next to another student below 60. The bug needs two to be removed in a row — so tests on
  friendly data pass.)
- Hand them `practice.md` project 1, *School Gradebook* (first choice): every student holds their own
  `ArrayList<Integer>` of grades. Project 2 filters a list of words.

**If the student is struggling:**

- Cut: `loadFrom`. Hard-code the eight students in `main` with `roster.add(new Student("Asha", 87));` and so on;
  file loading becomes homework task 2.
- Slow down on: **the trace table.** Write the list out again on every row; circle the element at index
  `i`; draw an arrow for the one that slides in.
- If `students.get(i).getMark()` is too much at once, split it: `Student s = students.get(i);` then
  `s.getMark()`.
- **Never cut:** the `PredictRemoveEvens` trace and `removeBelow` walking backwards.

## 7. Student Templates / Starter Materials

- **Pre-filled:** `PredictRemoveEvens.java` and `PredictSkip.java`, read-only until each prediction is
  written; `marks.txt` from lesson 30. Show this question before running `PredictRemoveEvens.java`:

  > `nums` holds `[2, 4, 5, 6]`. What does this print?
  >
  > ```java
  > for (int i = 0; i < nums.size(); i++) {
  >     if (nums.get(i) % 2 == 0) {
  >         nums.remove(i);
  >     }
  > }
  > System.out.println(nums);
  > ```
  >
  > A. `[5]`
  > B. `[4, 5, 6]`
  > C. An `IndexOutOfBoundsException`
  > D. `[4, 5]`

  Key: **D**, checked on JDK 21. A is what the loop was meant to do. B thinks only the first remove happens.
  C thinks the shrinking list makes `get(i)` run past the end — it doesn't, because `i < nums.size()` is
  checked again every time round. `PredictSkip.java` prints `[Ravi, Meera, Sam]`.
- **Student writes:** ✏️ an answer letter, and `PredictSkip`'s list, before running; the trace table;
  `Student.java` and `StudentRoster.java` from empty files.
- **Convention reminder:** ✏️ marks something written down before running anything.

## 8. Teacher Prep Notes

- **Before class:** copy lesson 30's `assets/marks.txt` next to the reference `Student` and `StudentRoster`
  from `solutions.md` and run it: `8 students`, `Below 60: [Kabir (45), Neha (55)]`, `Average: 73.125`,
  `Removed 2, 6 left`. Run both predict files from `code/`.
- **Known gotchas:**
  1. **`ConcurrentModificationException`.** A remove (or add) inside an enhanced `for`. The exception comes on
     the loop's *next* step, so the stack trace points at the `for` line, not the `remove`. Use an indexed loop.
  2. **The count line in `marks.txt`.** With a list there's no need for it, but it's still in the file. If
     the loop reads it as a record, `split(",")` gives one piece and `parts[1]` throws
     `ArrayIndexOutOfBoundsException`. Read it once with `in.nextLine();` before the loop.
  3. **`below` that removes.** A student filters by removing from `students` itself. The method returns the
     right names but the roster is damaged — the next call sees fewer students. "Filter" means a new list.
  4. **Average of an empty roster.** `(double) 0 / 0` is `NaN`, not an exception. Return `0.0` when the size
     is 0.
  5. **`int` division in `average`.** `sum / students.size()` gives 73. Cast first.
- **Likely misconceptions:**
  1. *"The forward loop works — I tested it."* It works whenever no two removed elements are next to each
     other. Test with two in a row.
  2. *"An enhanced `for` gives me a copy, so I can remove from the real list."* It walks the real list, which
     notices the change and throws.
  3. *"Filtering and removing are the same."* One leaves the original alone and returns a new list; the other
     changes the original. FRQ 3 says which, often in a postcondition.
- **Language note:** say **"traverse"** for walking a list, **"filter"** for building a new list of the ones
  that pass, and **"skip"** for the forward-removal bug.
- **From the 2024 course:** two legacy files feed this lesson.
  - The School and Student grade book (old L3 S2 extra, `L3S2E1`), **refined** into practice project 1,
    School Gradebook. Changes: it didn't compile (`School` called `getName()`, which `Student` lacked) — the
    accessor is added; `Student` is renamed `Pupil` so it can sit beside the roster's `Student`; the average
    of a pupil with no grades printed `NaN` and now returns `0.0`; `addGrade` for an unknown name was silently
    ignored and now returns `false`; one class per file with a header comment; `topPupil` and
    `removeUngraded` are the stretch. Its list of student objects searched by name is also the pattern behind
    the StudentRoster anchor, which is otherwise new.
  - Filter Words (old L5 S8, `L5S8C`) **moves** to the Java DSA course for its streams and lambdas; its plain
    loop half — words starting with "A" — becomes practice project 2, Word Filter, rewritten with
    `substring` and lists.

# Lesson 17 — String Algorithms

Unit 2 — Selection and Iteration · Lesson 17 of 43 · 60 minutes

## 1. Lesson Theme

Last lesson's algorithms worked on numbers. This hour they work on the **characters of a String**, one at a
time, with a `for` loop and `substring(i, i + 1)`. Counting a letter, reversing a word, building a new String
with some characters changed: almost every FRQ 1 Part B answer has this shape, and the exam's Java has no
`charAt` to lean on — `substring` is the tool.

The lesson turns on the **index boundary**. A String of length 4 has indexes 0 to 3. A loop that runs
`i <= word.length()` reaches `i = 4` and asks for `substring(4, 5)`, which doesn't exist: the program
crashes on the last pass, after printing every letter. Knowing exactly where a String loop must stop is the
difference between full marks and a crash.

The project is the **Palindrome Checker**: reverse a word by building a new String, then compare with
`equals`. The 2024 course's version compared with `==` and never found a palindrome — lesson 13's warning,
now with a real program behind it.

- **Comes from:** l09 (`substring`, `indexOf`, `length`), l13 (`equals` against `==`), l15 (`for`), l16
  (counting and accumulating).
- **Sets up:** l18 (loops inside loops, over substrings too), l19 (counting passes), l20 (FRQ 1 Part B),
  l39 (recursion, where a palindrome check comes back).
- **Running threads:** **Predict → Observe → Explain** on a crash. **Boundaries**: every String loop tested on
  the empty String and a one-letter String. **Returns, doesn't print**: `reverse` returns the new String.

## 2. Key Activity

**One pass too many.** `PredictLastPass.java` prints `"code"` one letter per line with
`for (int i = 0; i <= word.length(); i++)` and `substring(i, i + 1)`. The student writes what it prints, and
what happens on the last pass, before running. It prints `c`, `o`, `d`, `e`, then throws
`StringIndexOutOfBoundsException: begin 4, end 5, length 4` — and `done` never prints. Reading the message
together (begin 4, length 4) and fixing the condition to `<` is the moment.

Then they build `Palindrome.java`.

The protected takeaway: **a String's indexes run from 0 to `length() - 1`; a loop that looks at
`substring(i, i + 1)` stops at `i < length()`, and building a new String means starting from `""` and adding
to it.**

## 3. Tools & Materials

- **Tools:** VS Code and the terminal. Paper, with a String's letters written in numbered boxes.
- **Code files:** `code/PredictLastPass.java` (predict the output and the crash *before* running).
  `code/PredictBuild.java` belongs to the self-check. No starter: `Palindrome.java` starts from an empty file.
  Reference versions in `solutions.md`.
- **Concept page:** `concepts.md` — traversing with `substring(i, i + 1)`, counting, building and reversing,
  finding and replacing, the boundary.
- **Board sketch:**

  ```
     index:   0   1   2   3
             [c] [o] [d] [e]        length() is 4

   for (int i = 0; i < word.length(); i++)     i: 0, 1, 2, 3   -> stops in time
       word.substring(i, i + 1)                   "c" "o" "d" "e"

   i <= word.length()   ->  i reaches 4: substring(4, 5)  CRASH

   reverse:  result = letter + result      ""  "c"  "oc"  "doc"  "edoc"
   copy:     result = result + letter      ""  "c"  "co"  "cod"  "code"
  ```

## 4. Learning Outcomes

By the end of the session the student can:

1. Visit every character of a String with `substring(i, i + 1)` and a loop that stops at `i < length()`.
2. Count how many times a letter or a short word appears in a String.
3. Build a new String one piece at a time, including a reversed copy.
4. Compare a built String with `equals`, and explain why `==` fails.

## 5. Class Activities

A high-level map of the hour. Protect **the boundary prediction**: index boundaries are where String answers
lose their points. Index boundaries can take the whole build (curriculum S17 teacher risk): if the hour runs
short, find-and-replace moves to the homework, which already has it; the prediction and `reverse` are never
cut.

| Phase | Min | What happens | Purpose |
|---|---|---|---|
| Recap | 5 | Homework back: Oddish or Evenish, and what `-43 % 10` turned out to be. Then write `"code"` in numbered boxes and ask for `substring(1, 2)` and `substring(3, 4)`. | Lesson 9's indexes, ready for a loop. |
| Predict → Observe → Explain | 12 | ✏️ The output and the last pass of `PredictLastPass.java`, as a four-option question (§7). Run it. Read the message: begin 4, end 5, length 4. The student fixes the condition and runs it again. | Where a String loop must stop. |
| New concept | 10 | Board sketch. Count the `"o"`s in `"look at the moon"` together. Then build a copy, then a reversed copy, and say which side the letter goes on. Last: count `"an"` in `"banana"` with `substring(i, i + 2)` — where does *that* loop stop? | Counting and building; the boundary moves with the width. |
| Build | 23 | `Palindrome.java`: `reverse(String word)` builds and returns the reversed word; `isPalindrome` compares with `equals`; `main` reads a word and reports. Test `racecar`, `level`, `code`, `a` and the empty line, predicting each. Last five minutes: swap `equals` for `==` and run `racecar` — the 2024 bug. | A String built and compared; the `==` trap seen. |
| Reflection | 5 | Explain to me: the empty line said "is a palindrome". Is that right? What did `reverse` return for it? | Teach-back on the empty-String boundary. |
| Homework brief | 5 | Walk `homework.md`; write the vowel test with `"aeiou".indexOf(letter)` together. | They leave knowing exactly what to do. |

## 6. Differentiation Notes

**If the student is flying:**

- A warm-up from the 2024 course: `isSafeBridge(String bridge)` returns `false` if a bridge such as
  `"## ####"` has a gap (a space) in it. One line with `indexOf`, or a loop — ask for both.
- Ask for `isPalindrome` without building anything: compare the letter at `i` with the letter at
  `length() - 1 - i`, and stop halfway.
- Hand them `practice.md` project 1, *Word count* (first choice); project 2 is Hangman; project 3 is title
  case.

**If the student is struggling:**

- Cut: the `"an"` count in New concept (the homework stretch covers overlapping matches); find-and-replace.
- Slow down on: **the boxes.** Write the word in numbered boxes for every loop, and put a finger on box `i`
  for each pass.
- Build `reverse` by tracing on paper first: the board sketch's `""`, `"c"`, `"oc"` column, one row per pass.
- **Never cut:** the boundary prediction, and a `reverse` method that returns.

## 7. Student Templates / Starter Materials

- **Pre-filled:** `PredictLastPass.java`, read-only. Show this question before opening the file:

  > What happens?
  >
  > A. It prints `c`, `o`, `d`, `e`, then `done`.
  > B. It prints `c`, `o`, `d`, `e`, then crashes with `StringIndexOutOfBoundsException`.
  > C. It crashes before printing anything.
  > D. It prints `c`, `o`, `d`, `e`, an empty line, then `done`.

  Key: **B**, checked on JDK 21. A misses the extra pass; C thinks Java checks the bounds before the loop
  starts; D thinks `substring` past the end gives an empty String.
- **Student writes:** ✏️ an answer letter before running; `Palindrome.java` from an empty file.
- **Convention reminder:** ✏️ marks something written down before running anything.

## 8. Teacher Prep Notes

- **Before class:** run `PredictLastPass.java` (`c`, `o`, `d`, `e`, then `StringIndexOutOfBoundsException:
  begin 4, end 5, length 4` at line 10) and `PredictBuild.java` (`spots`, `2`).
- **Known gotchas:**
  1. **`i <= length()`.** The crash in the prediction. The message gives begin, end and length — read them.
  2. **`substring(i, i + 2)` with `i < length()`.** A two-letter window must stop at `i < length() - 1` (or
     `i + 2 <= length()`), or it crashes on the last pass.
  3. **`result` declared inside the loop.** It's reset every pass, and `reverse` returns one letter.
  4. **`==` on a built String.** `word == reverse(word)` is `false` for every word, because `reverse` builds
     a new object. That's the 2024 bug.
  5. **`charAt`.** Students who know Python or have read ahead reach for it. It works, but it returns a
     `char`, which isn't on the exam: keep to `substring` (lesson 9's Quick Reference list).
- **Likely misconceptions:**
  1. *"The last index is `length()`."* It's `length() - 1`. The crash is the evidence.
  2. *"`result + letter` and `letter + result` are the same."* One copies; the other reverses.
  3. *"Strings are changed by `+=`."* A new String is built each time and the variable points at it; the old
     one is untouched (lesson 9: Strings can't be changed).
- **Language note:** say **"traverse"** for visiting every character, and **"build"** for making a new String
  with `+`. Read `substring(i, i + 1)` as "the letter at `i`".
- **From the 2024 course:** six projects feed this lesson.
  - Reverse printer (old L2 S8, `L2S8C`), **refined** into `reverse`. Changes: `charAt` becomes
    `substring(i, i + 1)` (`char` is outside the AP subset); it returns the reversed String instead of
    printing it.
  - Palindrome word finder (old L2 S8 homework, `L2S8H`), **refined** into the Palindrome Checker. Changes:
    the comparison was `==`, so `"racecar"` was never a palindrome; it's now `equals`, and the bug is shown at
    the end of Build.
  - Safe bridge (old L3 S3 extra, `L3S3E1`), **refined** into the §6 warm-up. Changes: it didn't compile (the
    method was written inside `main`); `charAt` becomes `indexOf(" ")`.
  - Word count (old L3 S5 extra, `L3S5E1`), **refined** into practice project 1. Changes: the in/out-of-word
    state machine over `charAt` becomes a check on the previous character with `substring`; a `longestWord`
    stretch is added.
  - Hangman (old L3 S6 extra, `L3S6E1`), **refined** into practice project 2. Changes: `contains`,
    `replace` and `char` arrays are gone (outside the AP subset), replaced by `indexOf` and a `mask` method
    that builds the display; guessing a letter you've already found no longer counts as a miss.
  - Capitalise and count duplicates (old L3 S7 extra, `L3S7E1`), **refined** into practice project 3.
    Changes: `toUpperCase` and `String.join` are outside the AP subset, so a letter is capitalised by finding
    its position in `"abc…z"` and taking the same position in `"ABC…Z"`; the old crash on one-letter words
    (`substring(1, 0)`) is gone; the duplicate-word count is the stretch.
  - Every palindrome inside a word (old L3 S7 extra, `L3S7E2`) is **refined** in lesson 18's practice, where
    its two nested loops belong.

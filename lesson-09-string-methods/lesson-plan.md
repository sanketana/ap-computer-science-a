# Lesson 9 — String Methods

Unit 1 — Using Objects and Methods · Lesson 9 of 43 · 60 minutes

## 1. Lesson Theme

Strings are objects, and their methods are the most-used methods on the exam. The Java Quick Reference
lists them: `length`, `substring` (two versions), `indexOf`, `equals` and `compareTo`. FRQ 1 Part B always
calls some of them, and the multiple-choice section tests their **edges**: where an index starts, where
`substring` stops, and what `indexOf` returns when there's nothing to find.

Two ideas carry the hour. First, **indexes run from 0 to `length() - 1`**, and `substring(a, b)` includes
`a` but stops *before* `b` — so it gives `b - a` characters. Second, **Strings can't be changed**. Every
method that looks like it changes a String returns a new one, and the original is left as it was. That
also explains why lesson 8's `==` trap matters here: two Strings with the same letters can be two
different objects, so Strings are compared with `equals`.

String concatenation with `+`, moved here from lesson 3, gets its proper treatment.

- **Comes from:** l05 (reading a line of text), l08 (objects, references, `==` on objects).
- **Sets up:** l13 (comparing objects with `equals`), l17 (String algorithms with loops — reversing,
  counting), l20 (FRQ 1 Part B).
- **Running threads:** **Predict → Observe → Explain**, as a four-option card. **Number the characters
  first** — before any `substring`, write the indexes under the letters.

## 2. Key Activity

**COMPUTER, numbered.** `PredictSubstring.java` calls five methods on `"COMPUTER"`. The student writes
0–7 under the letters, then predicts each line as a four-option question (§7): `length()` is `8`,
`substring(2, 5)` is `MPU`, `substring(5)` is `TER`, `indexOf("P")` is `3`, `indexOf("Z")` is `-1`.
`substring(2, 5)` decides the lesson: most answer `MPUT`.

Then they build `UsernameGenerator.java`: from a full name, the first initial, the surname and the name's
length.

The protected takeaway: **indexes start at 0, `substring(a, b)` stops before `b`, and `indexOf` returns
`-1` when it finds nothing.**

## 3. Tools & Materials

- **Tools:** VS Code and the terminal. Paper — squared paper helps for numbering letters.
- **Code files:** `code/PredictSubstring.java` (predict all five *before* running).
  `code/PredictEquals.java` belongs to the self-check. No starter: `UsernameGenerator.java` is written from
  empty. Reference version in `solutions.md`.
- **Concept page:** `concepts.md` — indexes, `length`, `substring`, `indexOf`, immutability, `equals` vs
  `==`, `compareTo`, concatenation.
- **Board sketch:**

  ```
      C   O   M   P   U   T   E   R
      0   1   2   3   4   5   6   7        length() = 8, last index = 7

      substring(2, 5)   ->  from 2, stop BEFORE 5  ->  M P U    (5 - 2 = 3 characters)
      substring(5)      ->  from 5 to the end      ->  T E R
      indexOf("P")      ->  3
      indexOf("Z")      ->  -1   (not there)
  ```

## 4. Learning Outcomes

By the end of the session the student can:

1. Number the characters of a String and give its `length()` and last index.
2. Predict the result of `substring(a, b)` and `substring(a)`, and the exception when an index is out of
   range.
3. Use `indexOf` to find a character or word, and predict `-1` when it isn't there.
4. Compare Strings with `equals`, say why `==` can give `false` for the same letters, and read the sign of
   `compareTo`.
5. Explain why calling a String method doesn't change the String it's called on.

## 5. Class Activities

A high-level map of the hour. Protect **the substring prediction**. If time is short, `compareTo` moves to
the concepts page (curriculum S9 teacher risk).

| Phase | Min | What happens | Purpose |
|---|---|---|---|
| Recap | 8 | Homework back: the five aliasing snippets. Then: `String name = "Asha";` — is `name` an object? What could its methods be? | Strings as objects, from lesson 8. |
| New concept | 10 | Number the letters of `"COMPUTER"` on the board. `length()`, `substring` with one and two arguments, `indexOf`. Then immutability: `word.substring(1);` on its own line, then print `word` — unchanged. | The methods and their edges. |
| Predict → Observe → Explain | 12 | ✏️ The five-question card from §7. Run `PredictSubstring.java` and mark it. For each miss, point at the board sketch. Then `"COMPUTER".substring(2, 9)` — predict, run, read `StringIndexOutOfBoundsException`. | The off-by-one at the end, met on purpose. |
| Build | 20 | `UsernameGenerator.java` from empty: read a full name with `nextLine()`, find the space with `indexOf`, build initial + surname + length. Test `Asha Rao` → `ARao8`. Last five minutes: try a name with no space. Predict first. | The methods together, through a real task. |
| Reflection | 5 | Explain to me: why do we compare Strings with `equals`, not `==`? Use lesson 8's arrows. | Teach-back joining lessons 8 and 9. |
| Homework brief | 5 | Walk `homework.md`; find the `@` in an address together. | They leave knowing exactly what to do. |

## 6. Differentiation Notes

**If the student is flying:**

- Ask for `"1" + 2 + 3` and `1 + 2 + "3"` — and why they differ.
- Ask for the last character of any String, using only `length()` and `substring`.
- Hand them `practice.md` project 1, *Three initials*.

**If the student is struggling:**

- Cut: `compareTo` (concepts page only); concatenation beyond one example.
- Slow down on: **numbering first, every time.** No `substring` answer without the numbers written under
  the letters. `substring(a, b)` gives `b - a` characters — count them as a check.
- **Never cut:** the substring prediction and `indexOf` returning `-1`.

## 7. Student Templates / Starter Materials

- **Pre-filled:** `PredictSubstring.java`, read-only. Show the card with `String word = "COMPUTER";` before
  opening the file. Keys checked on JDK 21.

  | # | expression | A | B | C | D | key |
  |---|---|---|---|---|---|---|
  | 1 | `word.length()` | 7 | 8 | 9 | 6 | B |
  | 2 | `word.substring(2, 5)` | `MPUT` | `OMPU` | `MPU` | `OMP` | C |
  | 3 | `word.substring(5)` | `UTER` | `TER` | `T` | `ER` | B |
  | 4 | `word.indexOf("P")` | 4 | 2 | 3 | -1 | C |
  | 5 | `word.indexOf("Z")` | 0 | 8 | an error | -1 | D |

  The distractors: counting from 1 (1C, 3A, 4A), including the end index (2A), both (2B), and "not found
  is an error" (5C).
- **Student writes:** ✏️ an answer letter for all five before running; `UsernameGenerator.java` from empty.
- **Convention reminder:** ✏️ marks something written down before running anything.

## 8. Teacher Prep Notes

- **Before class:** run `PredictSubstring.java` (`8`, `MPU`, `TER`, `3`, `-1`) and `PredictEquals.java`
  (`true`, `false`, `-2`, `true`).
- **Known gotchas:**
  1. **`StringIndexOutOfBoundsException`.** `"COMPUTER".substring(2, 9)` reads `begin 2, end 9, length 8`.
     `substring(8)` on an 8-letter word is *not* an error — it returns `""`. The end index may equal the
     length; it may not exceed it.
  2. **No space in the name.** `indexOf(" ")` is `-1`, so `substring(space + 1)` is `substring(0)`, the
     whole name: `Asha` → `AAsha4`. Not a crash — a wrong answer. Lesson 11's `if` fixes it.
  3. **`compareTo`'s value.** `"car".compareTo("cat")` is `-2` (`r` is two letters before `t`). The exam
     only asks about the sign: negative, zero or positive.
  4. **Capital letters.** `"Apple".compareTo("apple")` is `-32`: every capital comes before every
     lower-case letter. Students expect dictionary order.
- **Likely misconceptions:**
  1. *"`substring(2, 5)` gives five characters"* or *"…includes index 5."* It gives `5 - 2` characters,
     stopping before 5.
  2. *"`word.substring(1);` changes `word`."* Strings are immutable; the result is thrown away unless
     stored: `word = word.substring(1);`.
  3. *"`==` works on Strings."* Sometimes it seems to — two identical String literals can share an object
     — which makes it worse. Always `equals`.
- **Language note:** say **"index"** (plural **"indexes"**), and read `substring(2, 5)` as **"from 2, up to
  but not including 5"** — the same words as `Math.random()` in lesson 7.
- **From the 2024 course:** no legacy project maps to this lesson. `UsernameGenerator.java` is new, from
  the spine.
- **Note on the homework:** `if` and the comparison operators arrive in lesson 11, so the email checker
  prints the positions `indexOf` finds and the student judges them. Lesson 11 turns it into a real check.

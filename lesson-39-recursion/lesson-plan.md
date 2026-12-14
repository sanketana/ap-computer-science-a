# Lesson 39 — Recursion

Unit 4 — Data Collections · Lesson 39 of 43 · 60 minutes

## 1. Lesson Theme

A **recursive** method calls itself. That sounds like a loop that never ends, and without care it is one. It
works because each call is given a **smaller** version of the problem, and the smallest version — the **base
case** — is answered directly, without another call. Everything else is the **recursive case**: do a little
work, and hand the rest to a call on something smaller.

The exam asks students to **trace** recursion, not to write it. So the hour is about one skill: following the
calls exactly. The tool is the **call stack**, drawn as a pile of frames. Every call gets its own frame with
its own parameters and local variables. A new call goes on top; when a call returns, its frame comes off, and
the frame below carries on **from the line after the call**, with its own values untouched. That last part is
what students miss: code written *after* the recursive call runs on the way back up, in the reverse order of
the calls.

- Work done **before** the call happens on the way down: `mystery(3)` prints 3, 2, 1.
- Work done **after** the call happens on the way back up: 1, 2, 3.
- Forget the base case, or write a recursive case that never reaches it, and the frames pile up until Java
  runs out of room: `StackOverflowError`.

Recursion works on Strings (call on `s.substring(1)`, a shorter String, until it's empty) and on arrays (call
with `start + 1`, until `start` reaches the length).

The project is **Tile Counter**: how many ways can a wall 2 units high and `n` long be covered with 2 × 1 tiles?
The leftmost tile is either upright, leaving `n − 1` to cover, or lying flat with a second one above it,
leaving `n − 2`. So `ways(n) = ways(n − 1) + ways(n − 2)`, and the program prints every call, indented by how
deep it is. Each call makes two more, so it's traced by hand only up to `n = 5`.

- **Comes from:** l6 (methods, parameters, return values, calling one method from another), l14 (trace
  tables), l17 (String algorithms with `substring`).
- **Sets up:** l40 (recursive binary search and merge sort), l42 (the mock's recursion-tracing questions).
- **Running threads:** **Predict → Observe → Explain** in exam shape: a method that prints before and after its
  call. **Returns, doesn't print**: `countWays` returns its count; the printing is a separate traced version.

## 2. Key Activity

**Before and after.** `PredictBeforeAfter.java` has a method that prints `n`, calls itself with `n − 1`, then
prints `n` again — for `n > 0`. The student chooses the output of `mystery(3)` from four options (§7) before
running. It prints `3 2 1 1 2 3`. The common wrong answer is `3 2 1 3 2 1`: "it prints them again". The teacher
draws the stack: four frames, `n = 3, 2, 1, 0`, each with its own `n`. Going down, each frame prints before it
calls. Frame `0` does nothing and returns. Then each frame finishes its **own** second print as it comes off —
1, then 2, then 3.

The protected takeaway: **every call gets its own frame with its own copy of the parameters. Work before the
recursive call happens on the way down; work after it happens on the way back up, in reverse order. A base
case, reached every time, is what stops it.**

## 3. Tools & Materials

- **Tools:** VS Code and the terminal; paper for the stack frames.
- **Code files:** `code/PredictBeforeAfter.java` (the key prediction) and `code/PredictNoBase.java` (the
  self-check: no base case). No starter for `TileCounter.java`; the reference version is in `solutions.md`.
- **Concept page:** `concepts.md` — base and recursive cases, the call stack, before and after the call,
  recursion on Strings and arrays, `StackOverflowError`, and a worked trace.
- **Board sketch:**

  ```
   mystery(3)                                        the call stack, as frames
     print 3                                         | mystery  n = 0 |  base: nothing; returns
     mystery(2)                                      | mystery  n = 1 |  waiting after its call
       print 2                                       | mystery  n = 2 |  waiting after its call
       mystery(1)                                    | mystery  n = 3 |  waiting after its call
         print 1                                     | main           |
         mystery(0)   -> n > 0 is false: returns
         print 1      <- back in n = 1's frame       way down: 3 2 1      way up: 1 2 3
       print 2        <- back in n = 2's frame
     print 3

   countWays(4)                          ways(n) = ways(n - 1) + ways(n - 2)      base: n <= 1 -> 1
     countWays(3)          countWays(2)
     countWays(2) cW(1)    cW(1)  cW(0)                 5 ways, 9 calls
     cW(1)  cW(0)
  ```

## 4. Learning Outcomes

By the end of the session the student can:

1. Name the base case and the recursive case of a recursive method, and say how the recursive case gets closer
   to the base case.
2. Trace a recursive call with the call stack drawn as frames, giving its return value.
3. Give the full output of a recursive method that prints before and after its recursive call.
4. Trace recursion on a String with `substring`, and on an array with a start index.
5. Explain why a missing or unreachable base case ends in `StackOverflowError`.

## 5. Class Activities

A high-level map of the hour. Protect **the before-and-after prediction** and **the stack drawn as frames**. If
time runs short, recursion on arrays gives way — Strings are enough (curriculum S39 teacher risk) — and then
the call counter in Tile Counter.

| Phase | Min | What happens | Purpose |
|---|---|---|---|
| Recap | 5 | Homework back: insertion sort on already-sorted data — how many shifts, and why. Then: "A method can call another method (lesson 6). Can it call itself? What would stop it?" | Set up the question. |
| New concept | 10 | `factorial(4)` on the board: base case `n == 1`, recursive case `n * factorial(n - 1)`. The student draws one frame per call, each with its own `n`, then fills in the return values from the top frame down. Then `countA("banana")` on a String: the call on `s.substring(1)`. | Base, recursive case, frames. |
| Predict → Observe → Explain | 8 | ✏️ `PredictBeforeAfter.java`, as a four-option question (§7). Run it. Draw the stack: four frames, and the arrows back. Then swap the two prints' order in their head: what would `mystery(3)` print with only the second print? (`1 2 3`.) | Before and after the call. |
| Build | 25 | `TileCounter.java` from an empty file. First on paper: every tiling of walls 1, 2 and 3 long (1, 2 and 3 tilings). Then `countWays(int n)`: base case, recursive case. Run it for 1 to 10. Then `countWaysTraced(int n, String indent)`, printing each call and its return value with the indent growing by four spaces per level; run it for 4 and match it to the board tree. Then a `static` call counter. Last: `countWays(-3)` — what does the base case need? | The Tile Counter. |
| Reflection | 7 | Explain to me: "`countWays(10)` makes 177 calls, but there are only 11 different questions it can ask. Why so many?" Then: "What would happen without the `n <= 1` line?" — and run `PredictNoBase.java` to see it. | Repeated work; the stack's limit. |
| Homework brief | 5 | Walk `homework.md`: Tower of Hanoi for three discs, traced on paper before it's run; GCD and LCM traced frame by frame; stretch, the number of moves for n discs. | They leave knowing exactly what to do. |

## 6. Differentiation Notes

**If the student is flying:**

- Ask for the output of `mystery(3)` with the two prints swapped and a second recursive call added after the
  first print — and only then run it.
- Ask: "`countWays(30)` takes a noticeable moment. Could you count the tilings for 1, 2, 3, … 30 with a loop and
  two variables instead?" (Yes: each answer is the sum of the two before it.)
- Hand them `practice.md` project 1, *Permutations* (first choice): every ordering of a word's letters, built
  recursively into an `ArrayList`. Project 2 is a toolkit of short recursive methods on Strings, numbers and
  arrays.

**If the student is struggling:**

- Cut: recursion on arrays, and the call counter. Strings and Tile Counter's traced version are enough.
- Slow down on: **the frames.** A sticky note per call, stacked on the desk. Write `n` on each note. When a call
  returns, peel off the top note and write its return value on the note below, next to the call.
- Don't try to "see" the whole tree at once (curriculum S39 teacher risk). Trace one frame at a time: what is
  `n` here, what does this frame do next?
- **Never cut:** the before-and-after prediction, and the stack drawn as frames.

## 7. Student Templates / Starter Materials

- **Pre-filled:** `PredictBeforeAfter.java` and `PredictNoBase.java`, read-only until each prediction is
  written. Show this question before running `PredictBeforeAfter.java`:

  > ```java
  > public static void mystery(int n) {
  >     if (n > 0) {
  >         System.out.print(n + " ");
  >         mystery(n - 1);
  >         System.out.print(n + " ");
  >     }
  > }
  > ```
  >
  > What does `mystery(3)` print?
  >
  > A. `3 2 1 1 2 3`
  > B. `3 2 1 3 2 1`
  > C. `3 3 2 2 1 1`
  > D. `3 2 1 0 0 1 2 3`

  Key: **A**, checked on JDK 21. B treats the second prints as happening in the same order as the first; C
  runs each call's two prints together, as if the call in between did nothing; D prints for `n = 0`, which the
  `if` stops. `PredictNoBase.java` prints nothing and ends with `java.lang.StackOverflowError`.
- **Student writes:** ✏️ an answer letter, and what `PredictNoBase` does, before running; the tilings for
  n = 1, 2, 3 on paper; `TileCounter.java` from an empty file.
- **Convention reminder:** ✏️ marks something written down before running anything.

## 8. Teacher Prep Notes

- **Before class:** run both predict files from `code/` and the reference `TileCounter.java` from
  `solutions.md`. Draw the call tree for `countWays(4)` (9 calls) and practise drawing the stack for
  `mystery(3)`.
- **Known gotchas:**
  1. **One shared `n`.** Students imagine a single variable `n` that counts down to 0 and stays there, so every
     second print prints 0. Each frame has its own.
  2. **A recursive call whose result is thrown away.** `countWays(n - 1);` on its own line, then
     `return 1;` — the call runs and its answer is lost. The result must be used: returned, added, stored.
  3. **The base case after the recursive call.** `return countWays(n - 1) + countWays(n - 2);` above the
     `if (n <= 1)` never reaches the check: `StackOverflowError`.
  4. **Tile Counter on a negative `n`.** With only `n == 0 || n == 1` as the base case (the 2024 version),
     `countWays(-1)` counts down for ever. The reference returns 0 for a negative wall — there are no ways to
     tile it — and uses `n <= 1` for the rest.
  5. **The traced version's indent.** Pass `indent + "    "` to the call, rather than changing a shared
     variable; each frame keeps its own indent the same way it keeps its own `n`.
- **Likely misconceptions:**
  1. *"Recursion is a loop."* It can replace one, but each call is a separate method call with its own frame,
     and the calls come back.
  2. *"The base case runs first."* It's checked first in each call, but it's reached last, at the bottom.
  3. *"`StackOverflowError` means the answer was too big."* It means there were too many calls waiting at
     once — usually because the base case is never reached.
- **Language note:** say **"base case"** and **"recursive case"**, **"frame"** for one call's space on the
  stack, **"on the way down"** and **"on the way back up"**, and **"returns to"** — a call always returns to the
  line that made it.
- **From the 2024 course:** four projects feed this lesson.
  - Tile Counter (old L6 S9 classwork, `L6S9C`), **refined** into the Build. Changes: it printed only the final
    answer — it now prints every call and its return value, indented by depth, and counts the calls; a negative
    wall size recursed until `StackOverflowError` and now returns 0; the base case is `n <= 1`. The spine was
    corrected to describe the old task, 2 × N tiling.
  - Tower of Hanoi (old L6 S2 classwork, `L6S2C`), **refined** into homework task 1 — it moved here from the
    old binary search session, because it needs recursion. Changes: `char` rod names become `String`s; the base
    case is now "no discs: do nothing" instead of "one disc", so `hanoi(0, …)` no longer recurses for ever; the
    stretch counts the moves.
  - GCD and LCM (old L4 S1 extra, `L4S1E`, and old L6 S2 extra, `L6S2E` — the same project twice), **merged and
    refined** into homework task 2. Changes: `a * b` overflowed before dividing — `lcm(50000, 60000)` came out
    as −129496 — and is now `a / gcd(a, b) * b`, giving 300000; `lcm(0, 0)` divided by zero and now returns 0;
    the copied `class GFG` and its comments are gone.
  - Permutations (old L5 S5 classwork, `L5S5C`, and old L8 S9 homework, `L8S9H` — the same task), **refined**
    into practice project 1. Changes: the `substring` version is the one ported; `List<>` becomes
    `ArrayList<String>`; `charAt` becomes `substring(i, i + 1)`; the char-array swapping version is dropped;
    leaving out repeats is the stretch.

# Lesson 8 — Objects: Instances of Classes

Unit 1 — Using Objects and Methods · Lesson 8 of 43 · 60 minutes

## 1. Lesson Theme

The student has been using objects since lesson 5 without the word for them: `new Scanner(System.in)`
made one. This hour names the idea. A **class** is a blueprint; an **object** is one thing built from it,
with its own values. `new` builds one and calls its **constructor**. An **instance method** like
`r.getArea()` is called on one particular object, where `Math.sqrt` was called on a class.

The hour's centre is the one idea that recurs through Units 2–4: a variable of a class type doesn't hold the
object, it holds a **reference** — where the object is. So `Rectangle r2 = r1;` doesn't copy a rectangle. It
gives one rectangle a second name, and a change made through either name shows up in both. Lesson 6 showed
that an `int` passed to a method is copied; an object isn't. Getting this right now saves marks in lessons
24, 28 and 31.

The `Rectangle` class is provided. The student reads its method headers — not its insides — and uses it.
Writing classes starts in lesson 21.

- **Comes from:** l05 (`new Scanner(...)`, documentation), l06 (calling methods, pass by value), l07
  (static methods called on a class).
- **Sets up:** l09 (`String` is a class, and its objects can't be changed), l13 (comparing objects), l21
  (writing a class), l24 (passing objects to methods).
- **Running threads:** **Predict → Observe → Explain** on aliasing, as a four-option question. **Read the
  documentation, not the code** — the `Rectangle` headers are its API.

## 2. Key Activity

**One rectangle, two names.** In `PredictAlias.java`, `r2 = r1`, then `r2.setWidth(10)`. Separately, `r3`
is a new rectangle with the same size, and gets `setWidth(7)`. The student predicts four lines: `r1`'s width,
`r3`'s width, `r1 == r2` and `r1 == r3`. Most expect `r1`'s width to still be `4`. It's `10` — and
`r1 == r3` is `false` even though they started identical.

Then they build `RectangleDemo.java`: three rectangles made with `new`, their areas, and which is largest.

The protected takeaway: **a class-type variable holds a reference to an object; assigning it copies the
reference, so both variables now point at the same object.**

## 3. Tools & Materials

- **Tools:** VS Code and the terminal. Paper for the four predictions and one memory sketch.
- **Code files:** `code/Rectangle.java` (provided — read the headers, don't edit it).
  `code/PredictAlias.java` (predict all four lines *before* running). `code/PredictObjects.java` belongs to
  the self-check. The student's `RectangleDemo.java` goes in the same folder as `Rectangle.java`. Reference
  version in `solutions.md`.
- **Concept page:** `concepts.md` — class and object, `new` and constructors, references, aliasing, `null`,
  instance vs static methods.
- **Board sketch:**

  ```
     Rectangle r1 = new Rectangle(4, 5);
     Rectangle r2 = r1;
     Rectangle r3 = new Rectangle(4, 5);

       r1 ──┐
            ├──>  [ width 4  height 5 ]      one object, two arrows
       r2 ──┘

       r3 ─────>  [ width 4  height 5 ]      a different object

     r2.setWidth(10)  changes the object r1 also points at.
     r1 == r2   asks "same arrow target?"  ->  true
     r1 == r3   same sizes, different objects  ->  false
  ```

## 4. Learning Outcomes

By the end of the session the student can:

1. Say what a class is and what an object is, and create an object with `new` and constructor arguments.
2. Call an instance method on an object and use what it returns.
3. Predict the effect of assigning one reference variable to another, and of changing the object through
   either one.
4. Say what `null` means and predict the line that throws a `NullPointerException`.
5. Tell an instance method call (`r.getArea()`) from a static one (`Math.sqrt(16)`).

## 5. Class Activities

A high-level map of the hour. Protect **the aliasing prediction**. If the hour turns into a lecture on
memory, stop after the first diagram (curriculum S8 teacher risk) — one sketch is enough.

| Phase | Min | What happens | Purpose |
|---|---|---|---|
| Recap | 8 | Homework back: the distance calculator. Then point at `Scanner input = new Scanner(System.in);` in their lesson 5 code: what's `new` doing? We've been making objects for three lessons. | Names what they've already used. |
| New concept | 10 | Open `Rectangle.java` and read only the headers: the constructor, the getters and setters, `getArea`. Make one rectangle together, call two methods. Then `Math.sqrt(16)` vs `r.getArea()`: a class vs one object. | Class, object, constructor, instance method. |
| Predict → Observe → Explain | 12 | ✏️ Four lines of `PredictAlias.java`, as the four-option question in §7 plus the two `==` lines. Run it. Draw the board sketch *after* the run, from their explanation. | Aliasing, met before it's explained. |
| Build | 20 | `RectangleDemo.java` from empty: a desk, a door and a rug as `Rectangle` objects with real sizes in cm; print each with its area, then use `isLargerThan` to print three comparisons and say which is largest. Last five minutes: `Rectangle nothing = null;` then `nothing.getArea()` — predict, run, read the exception. | Using a class through its API; `null`. |
| Reflection | 5 | Explain to me why `r1 == r3` was false when both rectangles were 4 by 5. What would you need to compare instead? | Teach-back on references. |
| Homework brief | 5 | Walk `homework.md`; trace snippet 1 together with a sketch. | They leave knowing exactly what to do. |

## 6. Differentiation Notes

**If the student is flying:**

- Ask what a method `static void doubleSize(Rectangle r)` that calls `r.setWidth(...)` does to the caller's
  rectangle — and how that fits with lesson 6's `addTen`, which changed nothing.
- Ask them to find, in `Rectangle.java`, the line that makes `println(r1)` print `10 x 5`.
- Hand them `practice.md` project 1, *Change it or copy it*.

**If the student is struggling:**

- Cut: the `null` demonstration (keep one sentence); static vs instance beyond the one comparison.
- Slow down on: **one arrow per variable.** Every time a line runs, redraw the arrows. `new` draws a new box;
  `=` between two references moves an arrow, never copies a box.
- **Never cut:** the aliasing prediction.

## 7. Student Templates / Starter Materials

- **Pre-filled:** `Rectangle.java` (provided, read-only — the API they build on) and `PredictAlias.java`,
  read-only. Ask this before opening the predict file:

  > ```java
  > Rectangle r1 = new Rectangle(4, 5);
  > Rectangle r2 = r1;
  > r2.setWidth(10);
  > System.out.println(r1.getWidth());
  > ```
  > What is printed?
  >
  > A. `4`  B. `10`  C. `5`  D. Nothing — it doesn't compile

  Key: **B**, checked on JDK 21. A is "`r2` is a copy"; C confuses width with height; D is "you can't
  assign one object to another". Then ask for the other three lines of the file: `7`, `true`, `false`.
- **Student writes:** ✏️ an answer letter and three more lines before running; `RectangleDemo.java` from
  empty.
- **Convention reminder:** ✏️ marks something written down before running anything.

## 8. Teacher Prep Notes

- **Before class:** compile the folder (`javac code/*.java`) and run `PredictAlias` (`10`, `7`, `true`,
  `false`) and `PredictObjects` (`10`, `false`, `false`, `true`). Read `Rectangle.java` so you can point at
  each header without scrolling.
- **Known gotchas:**
  1. **`RectangleDemo.java` must sit beside `Rectangle.java`** — same folder — or `cannot find symbol` on
     `Rectangle`. Compile both together: `javac Rectangle.java RectangleDemo.java`.
  2. **Running the wrong `main`.** `Rectangle.java` has its own small `main` (every file in `code/` runs).
     `java Rectangle` prints `3 x 4 has area 12`; they want `java RectangleDemo`.
  3. **The `NullPointerException` text.** It reads `Cannot invoke "Rectangle.getArea()" because "<local1>"
     is null` — the variable's name may show as `<local1>` or similar. The method name is the clue.
  4. **"Which is largest" without `if`.** `if` arrives in lesson 11, so the build prints three `true`/`false`
     comparisons and the student reads off the winner. Say that lesson 11 lets the program decide.
- **Likely misconceptions:**
  1. *"`r2 = r1` makes a copy."* It copies the reference. For `int`s (lesson 2) `=` copied the value; for
     objects it copies the arrow.
  2. *"`==` compares the contents."* For objects it asks whether two references point at the same object.
     Lesson 9 meets the same trap with Strings and `equals`.
  3. *"`null` is zero or an empty rectangle."* It's no object at all; calling a method on it crashes.
- **Language note:** say **"`r1` refers to a rectangle"**, not "`r1` is a rectangle". Say **"instance"** and
  **"object"** interchangeably; say **"constructor"** for what `new` calls.
- **From the 2024 course:** no legacy project maps to this lesson. `Rectangle.java` and the Rectangle
  Comparer are new, from the spine.

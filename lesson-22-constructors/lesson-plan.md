# Lesson 22 — Constructors

Unit 3 — Class Creation · Lesson 22 of 43 · 60 minutes

## 1. Lesson Theme

Last lesson the student wrote a constructor by copying a pattern. This hour they learn what it is for: **a
constructor gives every new object a valid starting state**. It has the class's name, no return type, and
runs exactly once, when `new` makes the object. A class can have several, with different parameters, so an
account can be opened with an owner and a balance, or with nothing at all.

The lesson turns on a bug that costs FRQ 2 points every year: **shadowing**. When a constructor's parameter
has the same name as the instance variable, `balance = balance;` assigns the parameter to itself. The
instance variable is never touched and keeps its **default value**: 0, 0.0, `false` or `null`. The program
compiles, runs and is wrong. `this.balance = balance;` says "this object's `balance`" and fixes it. (`this` is
covered properly in lesson 25; today it's the fix.)

The project is the **Bank Account**, the course's anchor for Unit 3. `BankAccount.java` starts today with an
owner, a balance and two constructors, and grows every lesson until lesson 25. Working code is kept, never
replaced.

- **Comes from:** l02 (variable types, so the default values make sense), l08 (`new`, and `null` as "no
  object"), l21 (instance variables, `private`, the first constructor).
- **Sets up:** l23 (deposit, withdraw and `toString` on the same `BankAccount`), l24 (passing accounts to
  methods), l25 (`this` and `static`; account numbers), l26 (FRQ 2's constructor point). The homework's 2026
  FRQ 1 is the released question lesson 20 left until constructors had been taught.
- **Running threads:** **Predict → Observe → Explain** on a bug that compiles. **Anchor project**:
  `BankAccount` version 1. **The error log**: the 2026 FRQ 1 homework is marked and logged.

## 2. Key Activity

**The player with no name.** `Player.java` has a constructor whose parameters are called `name` and `score`,
like the instance variables, and whose body is `name = name; score = score;`. `PredictShadow.java` makes
`new Player("Asha", 12)` and prints `getName()` and `getScore()`. The student writes both lines first. Most
write `Asha` and `12`. It prints `null` and `0`. Inside the constructor, `name` means the parameter, so the
line copies the parameter into itself; the instance variable is never assigned and keeps its default. Then
the student fixes it with `this.name = name;` and runs it again.

Then they start `BankAccount.java`.

The protected takeaway: **a constructor must give every instance variable a value; when a parameter has the
same name as an instance variable, the parameter hides it, and `this.` is how you reach the instance
variable.**

## 3. Tools & Materials

- **Tools:** VS Code and the terminal.
- **Code files:** `code/Player.java` (provided, buggy on purpose) and `code/PredictShadow.java` (write the
  output *before* running). `code/Settings.java` and `code/PredictDefaults.java` belong to the self-check. No
  starter: `BankAccount.java` and `BankTest.java` start from empty files. Reference versions in
  `solutions.md`.
- **Concept page:** `concepts.md` — what a constructor is, default values, several constructors, the default
  constructor Java writes for you, and shadowing.
- **Board sketch:**

  ```
   public BankAccount(String owner, double balance) {     <- no return type; the class's name
       this.owner = owner;                                 <- this.owner: the field
       this.balance = balance;                                owner:      the parameter
   }

   balance = balance;          parameter = parameter     field untouched -> stays 0.0
   this.balance = balance;     field     = parameter     right

   defaults:  int 0    double 0.0    boolean false    String (any object) null

   new BankAccount()                 -> the no-parameter constructor
   new BankAccount("Asha", 500.0)    -> the (String, double) constructor
  ```

## 4. Learning Outcomes

By the end of the session the student can:

1. Write a constructor that gives every instance variable a value, and say when it runs.
2. Write two or more constructors for one class, and say which one a given `new` calls.
3. Say the default value of an `int`, `double`, `boolean` and object instance variable that is never
   assigned.
4. Find and fix a shadowed parameter with `this.`.

## 5. Class Activities

A high-level map of the hour. It's a short session (curriculum S22): if the build finishes early, start
lesson 23's `deposit` method. Protect **the prediction** — it's the FRQ 2 point.

| Phase | Min | What happens | Purpose |
|---|---|---|---|
| Recap | 5 | Homework back: `canMakeTrip(300)` after `run(300)` — `<` or `<=`? Then: "In `Car`, what job did the constructor do? What would `getDistance()` return if it never set `distance`?" | From last lesson's pattern to this lesson's idea. |
| New concept | 12 | Board sketch. A constructor: the class's name, no return type, runs once at `new`. Default values, by type. Two constructors on one class, and how Java picks one from the arguments. If a class has no constructor, Java supplies an empty one; write any constructor and that free one is gone. | What constructors do and how many a class can have. |
| Predict → Observe → Explain | 10 | ✏️ Both lines of `PredictShadow.java`, as a four-option question (§7). Run it. Open `Player.java`: the student says which `name` each side of `name = name;` means. Fix with `this.`, run again. | Shadowing, and why the defaults appear. |
| Build | 20 | `BankAccount.java` version 1: `private String owner; private double balance;`. Constructor 1, no parameters: owner `"Unknown"`, balance 0.0. Constructor 2, `(String owner, double balance)`, with `this.`. `getOwner()` and `getBalance()`. Then `BankTest.java`: one account from each constructor, printed. Predict both lines before running. | The anchor project starts. |
| Reflection | 5 | Explain to me: "If I delete both constructors, does `new BankAccount()` still compile? What does `getOwner()` return? And if I delete only the first one?" | The default constructor, and when it disappears. |
| Homework brief | 8 | Walk `homework.md`. Part 1 grows `BankAccount`. Part 2 is the 2026 released FRQ 1, timed: open the question PDF together (don't read the question), find Question 1 and the scoring guidelines, agree when the 22 minutes will happen. | They leave knowing exactly what to do. |

## 6. Differentiation Notes

**If the student is flying:**

- Start lesson 23 early: `deposit(double amount)`, which ignores an amount of 0 or less.
- Ask what happens with `public BankAccount(String o, double b) { String owner = o; }` — no `this`, no
  shadowing, and still wrong (a local variable called `owner`).
- Hand them `practice.md` project 2, *Math problem* (first choice): two constructors, one random and one
  given, and a reason to have both. Project 1 fixes the 2024 `Draw` class's empty constructor.

**If the student is struggling:**

- Cut: the reflection's second question; `BankTest`'s second account.
- Slow down on: **which name is which.** Draw the object box with `owner` and `balance` inside, and the
  constructor's two parameters as separate boxes beside it. `this.owner` points into the object box; `owner`
  points at the parameter box.
- Let them write constructor 2 first with different parameter names (`String o, double b`) so it works, then
  rename to `owner` and `balance` and watch it break, then add `this.`.
- **Never cut:** the prediction and the `this.` fix.

## 7. Student Templates / Starter Materials

- **Pre-filled:** `Player.java` and `PredictShadow.java`, read-only until the prediction is written. Show
  this question before running:

  > What does `PredictShadow.java` print?
  >
  > A. `Asha` then `12`
  > B. `null` then `0`
  > C. It doesn't compile: `name = name;` is an error.
  > D. `""` (an empty line) then `0`

  Key: **B**, checked on JDK 21. A is what the constructor was meant to do; C expects the compiler to catch
  a statement that is legal (it assigns a variable to itself); D thinks a `String` defaults to the empty
  String rather than `null`.
- **Student writes:** ✏️ an answer letter before running; `BankAccount.java` and `BankTest.java` from empty
  files.
- **Convention reminder:** ✏️ marks something written down before running anything.

## 8. Teacher Prep Notes

- **Before class:** run `PredictShadow.java` (`null`, `0`) and `PredictDefaults.java` (`0`, `0.0`, `false`,
  `null`). Delete the no-parameter constructor from a copy of the reference `BankAccount` and compile
  `new BankAccount()` to see the error yourself: `constructor BankAccount in class BankAccount cannot be
  applied to given types`. For the homework, do the 2026 FRQ 1 yourself, timed, and read its scoring
  guidelines; the marking notes are in `solutions.md` §2.
- **Known gotchas:**
  1. **Shadowing.** `balance = balance;` compiles and does nothing. It's the prediction; expect to see it
     again in lesson 26's FRQ 2 and in the mock.
  2. **A local variable with the field's name.** `double balance = b;` in the constructor declares a new
     variable. Same symptom: the field stays 0.0.
  3. **The free constructor disappears.** A class with no constructor gets an empty one from Java. Write any
     constructor and `new BankAccount()` stops compiling unless you also write the no-parameter one.
  4. **Two constructors with the same parameter types.** `(String owner)` and `(String type)` can't both
     exist: Java picks a constructor by the types of the arguments, not their names. `already defined`.
  5. **Forgetting a field in one constructor.** Every constructor must set every field (or leave it on
     purpose at a default). In the homework, the third field must be set in all three constructors.
- **Likely misconceptions:**
  1. *"A constructor returns the object."* It has no return type and no `return` value; `new` makes the
     object and the constructor sets it up.
  2. *"An unset String is empty."* It's `null`: no object at all. Calling a method on it later is a
     `NullPointerException` — which is exactly what the 2024 `Draw` class did (practice project 1).
  3. *"`this` is only for constructors."* It means "the object this code is running on" anywhere in an
     instance method. Lesson 25 uses it properly.
- **Language note:** say **"parameterised constructor"** and **"no-argument constructor"**; save **"default
  constructor"** for the one Java writes when there are none, as the CED does.
- **From the 2024 course:** three projects feed this lesson.
  - Bank Account (old L3 S3 class project, `L3S3C`), **refined** into the build. Changes: the fields were
    `public`, so any code could set the balance; now they are `private`. The `long` account number from
    `Math.random()` is gone (outside the AP subset, and random numbers can repeat); lesson 25 brings it back
    as a `static` counter. `deposit` and `withdraw` move to lesson 23, where `withdraw` returns a `boolean`
    instead of printing "Insufficient balance!". A no-argument constructor is added so there are two.
  - Draw (old L3 S3 extra, `L3S3E2`), **refined** into practice project 1. Changes: the constructor body was
    empty, so `shapeType` stayed `null` and the first `drawShape` call crashed — the bug is now the lesson.
    `equalsIgnoreCase` (not on the Java Quick Reference) becomes `equals`; the picture is returned as a String
    instead of printed; the circle, a stub, becomes the stretch.
  - Math Problem (old L3 S4 extra, `L3S4E2`), **refined** into practice project 2. Changes: `java.util.Random`
    becomes `Math.random()`; the `switch` becomes `if`/`else if`; a second constructor takes a given problem so
    the class can be tested; random division always comes out exact and never divides by 0 (the old version
    crashed on `x / 0` about one problem in four hundred).

# Lesson 25 — static, Scope and this

Unit 3 — Class Creation · Lesson 25 of 43 · 60 minutes

## 1. Lesson Theme

Every instance variable so far has belonged to **one object**: each account has its own balance. Some
information belongs to the **class as a whole**: how many accounts the bank has opened, the next account
number to hand out, an interest rate every account shares. That's a **`static`** variable — one copy, shared
by every object, there before any object exists. A **`static` method** belongs to the class too; it has no
"this object", so it can use static variables but not instance variables.

The second half is **scope**: which variable a name means. A name can be a **local** variable (declared in a
method, gone when the method ends), a **parameter**, an **instance** variable or a **static** variable. When a
local variable or parameter has the same name as an instance variable, the nearer one wins — lesson 22's
shadowing, from the other side. **`this`** is the current object: `this.score` always means the instance
variable, and `this` can be passed to another method as "me".

The project finishes the **Bank Account**: a `static` count of accounts opened, and account numbers
`1001`, `1002`, `1003`… handed out automatically by the constructors. Java has no global variables; this
replaces the old course's "global variables" session with what Java actually has. After today, `BankAccount`
is complete.

- **Comes from:** l06 (static methods in the Calculator, without the word explained), l22 (shadowing and
  `this.`), l23 (accessors), l24 (`transfer`, the first static method in `BankAccount`).
- **Sets up:** l26 (FRQ 2: a complete class), l32 (the StudentRoster), l42 (the mock's static-counter and
  scope questions).
- **Running threads:** **Predict → Observe → Explain**, twice: a static counter, and a local variable that
  shadows. **Anchor project**: `BankAccount`, complete. **The error log**: the scope bug from the 2024 age
  calculator.

## 2. Key Activity

**Three visitors, one count.** `Visitor.java` has `private static int count = 0;` and an instance variable
`number`; the constructor does `count++; number = count;`. `PredictStatic.java` makes three visitors and
prints the first's number, the third's number and `Visitor.getCount()`. The student writes three lines
first. Students who read `count` as an instance variable write `1 1 1`. It prints `1`, `3`, `3`: there is one
`count` for the whole class, and each visitor copied its value into its own `number` on the way in.

Then the second prediction: `Scoreboard.addPoints` declares `int score = 0;` and adds to that. After
`addPoints(5)` and `addPoints(3)`, `getScore()` returns `0`. The local `score` hid the instance variable,
and disappeared when the method ended.

Then they finish `BankAccount`.

The protected takeaway: **a `static` variable has one copy shared by the whole class; an instance variable
has one copy per object; a local variable or parameter with an instance variable's name hides it, and
`this.` reaches the instance variable.**

## 3. Tools & Materials

- **Tools:** VS Code and the terminal.
- **Code files:** `code/Visitor.java` and `code/PredictStatic.java`; `code/Scoreboard.java` (buggy on
  purpose) and `code/PredictScope.java`. Write each output *before* running. No starter: the student's own
  `BankAccount.java` from lesson 24. Reference versions in `solutions.md`.
- **Concept page:** `concepts.md` — static variables and methods, the four kinds of variable and their
  scope, `this`, `public` and `private`.
- **Board sketch:**

  ```
                  one per...     lives...                    example
   static var     CLASS          as long as the program      accountsOpened, interestRate
   instance var   OBJECT         as long as the object       balance, accountNumber
   parameter      CALL           until the method returns    amount
   local var      CALL           until its block ends        needed, i

   static method:   no "this object" -> can use static vars, NOT instance vars
                    BankAccount.getAccountsOpened()

   int score = 0;  inside a method  -> a NEW local; this.score is untouched
   this            -> the object the method was called on
  ```

## 4. Learning Outcomes

By the end of the session the student can:

1. Declare a `static` variable and say why every object sees the same value.
2. Write a `static` method, call it on the class, and say why it can't use an instance variable.
3. Say the scope of a local variable, a parameter, an instance variable and a static variable, and which one
   a name means when two share it.
4. Use `this` to reach an instance variable, and pass `this` to another method.

## 5. Class Activities

A high-level map of the hour. Protect **both predictions**: static against instance needs more than one
example (curriculum S25 teacher risk), and the scope bug is lesson 22's bug from the other side. Cut access
modifiers beyond `public` and `private` — none are on the exam.

| Phase | Min | What happens | Purpose |
|---|---|---|---|
| Recap | 5 | Homework back: drills 4 and 6. Then: "Every account needs a different number. Where could the next number live? Not in an account — which one would it be in?" | A variable that belongs to no single object. |
| New concept | 12 | Board sketch. `static` variable: one per class. `static` method: called on the class, no "this object". Then the four kinds of variable, how long each lives and where its name works. `this` as the current object. | The class's state, and scope. |
| Predict → Observe → Explain | 12 | ✏️ `PredictStatic.java`, as a four-option question (§7). Run it; the student explains `1 3 3` with a drawing: one `count` box beside the class, a `number` box in each object. ✏️ Then `PredictScope.java`'s one line. Run it, open `Scoreboard.java`, fix `addPoints` (delete `int`, or write `this.score`), run again. | Static against instance; local against instance. |
| Build | 20 | In `BankAccount.java`: `private static int accountsOpened = 0;`, a constant `FIRST_NUMBER = 1001`, an instance variable `accountNumber`, and a private static helper `nextNumber()` that every constructor calls first. `getAccountNumber()`, `static getAccountsOpened()`, and the number added to `toString`. Test: three accounts from three constructors are numbered 1001, 1002, 1003, and `getAccountsOpened()` is 0 before and 3 after. | `BankAccount`, complete. |
| Reflection | 6 | Explain to me: "Could `getAccountsOpened()` return `this.balance` as well? Why not?" Then: "Why is the count `private`, with a getter, rather than `public static`?" | Static methods have no object; encapsulation applies to the class's state too. |
| Homework brief | 5 | Walk `homework.md`. Compile the 2024 age calculator together and read its error aloud. | They leave knowing exactly what to do. |

## 6. Differentiation Notes

**If the student is flying:**

- Start the homework stretch now: a `static` interest rate and `addInterest()`.
- Ask: "Can a `static` method call an instance method? Can an instance method use a `static` variable?" (No
  without an object; yes.)
- Hand them `practice.md` project 2, *Scope detective* (first choice): four variables called `count`. Project
  1 is a raffle with static ticket numbers and `this` passed to another class.

**If the student is struggling:**

- Cut: the `nextNumber()` helper — put `accountNumber = FIRST_NUMBER + accountsOpened; accountsOpened++;` in
  each constructor; the reflection's second question.
- Slow down on: **where each variable lives.** Draw the class as a box beside the objects, holding the
  static variables; each object box holds its own instance variables; each method call gets a small box for
  its parameters and locals that is thrown away when it returns.
- Run `PredictStatic` with `count` changed to non-static (and `getCount` made non-static) to see `1 1 1`,
  then change it back.
- **Never cut:** both predictions, and the static counter in `BankAccount`.

## 7. Student Templates / Starter Materials

- **Pre-filled:** `Visitor.java`, `PredictStatic.java`, `Scoreboard.java`, `PredictScope.java`, read-only
  until each prediction is written. Show this question before running `PredictStatic.java`:

  > What does `PredictStatic.java` print?
  >
  > A. `1` / `3` / `3`
  > B. `1` / `1` / `1`
  > C. `0` / `2` / `3`
  > D. `1` / `3` / `1`

  Key: **A**, checked on JDK 21. B treats `count` as an instance variable (each visitor counts only itself);
  C puts `number = count` before `count++`; D reads `getCount()` as the first visitor's count.
  `PredictScope.java` prints `0`.
- **Student writes:** ✏️ an answer letter, and the one line of `PredictScope`, before running; the
  numbering in their own `BankAccount.java`.
- **Convention reminder:** ✏️ marks something written down before running anything.

## 8. Teacher Prep Notes

- **Before class:** run `PredictStatic.java` (`1`, `3`, `3`) and `PredictScope.java` (`0`). Compile the
  2024 age calculator (it's printed in the homework) to see `cannot find symbol … variable todayYear`. The
  reference `BankAccount`'s `main` prints `0`, then `#1001 Asha (Savings): 500.0`, `#1002 Ravi (Current):
  100.0`, `#1003 Unknown (Savings): 0.0`, `3`, and `1001 350.0 250.0`. Lesson 24's `Bank.java` still compiles
  and runs against it, with the numbers added to each line.
- **Known gotchas:**
  1. **An instance variable in a static method.** `return balance;` inside `static getAccountsOpened()`:
     `non-static variable balance cannot be referenced from a static context`. A static method has no object
     to take a balance from.
  2. **Numbering in only one constructor.** Three constructors means three places to number the account —
     or one helper they all call. The unnumbered account gets `0`.
  3. **Counting in the wrong order.** The reference works out `FIRST_NUMBER + accountsOpened` and *then*
     adds one, so the first account is 1001. Add one first and the first account is 1002. Order matters — the
     same mistake as option C in the prediction.
  4. **A static variable re-declared locally.** `int accountsOpened = 0;` in a constructor makes a local
     variable; the static one never moves. The same bug as `PredictScope`.
  5. **The count never goes down.** Accounts aren't "closed" in this class; if the student adds a close,
     decide whether the count means "opened" or "open" — and name it to match.
- **Likely misconceptions:**
  1. *"`static` means it can't change."* That's `final`. A static variable changes; there's just one of it.
     `static final` is a constant shared by the class.
  2. *"Each object gets a copy of the static variable when it's made."* There's only ever one; every object
     reads and writes the same one.
  3. *"`this` is the class."* It's the object the method was called on. A static method has no `this`.
- **Language note:** say **"belongs to the class"** for static and **"belongs to each object"** for instance;
  **"scope"** for where a name can be used, and **"hides"** or **"shadows"** for a nearer name winning.
- **From the 2024 course:** three projects feed this lesson.
  - Bank Account (old L3 S3, `L3S3C`), **refined** across lessons 22–25; today's part brings back its account
    number. Changes: the random `long` from `Math.random()` (which could repeat, and isn't in the AP subset)
    becomes a `static` counter giving 1001, 1002, 1003…
  - Pizza Ordering App (old L3 S5 homework, `L3S5H`), **refined** into the homework. Changes: a `static`
    order counter numbers every pizza; the toppings array that grew with `System.arraycopy` (arrays are lesson
    28) becomes a String and a count, with a limit of four; `printOrder()` becomes `toString()` and a
    `getPrice()` that returns. The three constructors are kept.
  - Age Calculator (old L3 S1 extra, `L3S1E2`), **refined** into the homework's bug hunt. Changes: it never
    compiled — today's date was declared in `main` and used in `calculateAge`, out of scope. The fix makes
    today's date `static final` constants of the class (or passes it in), and the dates are updated to
    8 December 2026.

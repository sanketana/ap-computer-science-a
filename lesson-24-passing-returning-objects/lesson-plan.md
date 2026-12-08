# Lesson 24 — Passing and Returning Objects

Unit 3 — Class Creation · Lesson 24 of 43 · 60 minutes

## 1. Lesson Theme

In lesson 6 the student learned that a method gets a **copy** of each argument: change the parameter and the
caller's variable doesn't change. In lesson 8 they learned that an object variable holds a **reference** — an
arrow to the object, not the object. This hour the two facts meet. When an object is passed to a method, the
method gets a copy of the **arrow**. Both arrows point at the same object. So:

- if the method **changes the object** through its parameter (`from.withdraw(amount)`), the caller sees the
  change — there's only one object;
- if the method **reassigns its parameter** (`w = new Wallet(100)`), only its own copy of the arrow moves.
  The caller's variable still points where it did, and nothing changes for the caller.

That pair is one of the most reliable traps on the multiple-choice section, and the reason every collection
question in Unit 4 works. Then the other direction: a method can **return** an object — sometimes a new one,
sometimes one of the objects it was given, and sometimes `null`, "no object", which the caller must check
before using.

The project grows the **Bank Account**: a `transfer` that is given two accounts and changes both, and
`Bank.java`, which holds three accounts, moves money between them, and asks for "the richest account" and
"the account with this owner" — methods that return an account, or `null`.

- **Comes from:** l06 (pass-by-value with `int`s, `PredictPassByValue.java`), l08 (references and aliases,
  `PredictAlias.java`), l23 (`withdraw` returning a `boolean`).
- **Sets up:** l25 (`static`: `transfer` is the first static method in `BankAccount`), l31–l32 (an
  `ArrayList` of objects: the list holds references, and changing an object through the list changes it),
  l42 (the mock's aliasing questions).
- **Running threads:** **Predict → Observe → Explain**: changing against reassigning. **Anchor project**:
  `BankAccount` version 3. **Boundaries**: every method checks for `null`.

## 2. Key Activity

**Pay, then replace.** `PredictTransfer.java` has two methods. `pay(from, to, amount)` calls `from.take` and
`to.add`. `replace(w)` does `w = new Wallet(100);`. `main` makes `mine` with 50 and `yours` with 20, pays 15,
prints both; replaces `mine` and prints it; replaces `yours`, adds 1, prints it. The student writes the three
lines first. Many get the first line (`35 35`) and then write `100` for the second — "it replaced it". It
prints `35`, and the third line is `36`. `replace` pointed its own arrow at a new wallet that nobody else can
see and that vanished when the method ended. Draw both moments, arrows and boxes, before running anything
else.

Then they write `transfer`.

The protected takeaway: **a method given an object can change that object, and the caller sees it; a method
that reassigns its parameter changes only its own copy of the reference, and the caller sees nothing.**

## 3. Tools & Materials

- **Tools:** VS Code and the terminal. Paper, for boxes and arrows.
- **Code files:** `code/Wallet.java` (provided) and `code/PredictTransfer.java` (write the output *before*
  running). `code/PredictRicher.java` belongs to the self-check. No starter: the student's own
  `BankAccount.java` from lesson 23, and `Bank.java` from an empty file. Reference versions in `solutions.md`.
- **Concept page:** `concepts.md` — references passed by value, changing against reassigning, returning
  objects, `null`.
- **Board sketch:**

  ```
   main:   mine ──────►[ Wallet  cash 50 ]
   pay(mine, yours, 15):
           from ──────┘                         from.take(15)  -> the SAME wallet: 35

   main:   mine ──────►[ Wallet  cash 35 ]
   replace(mine):
           w ─────────┘   then  w = new Wallet(100):
           w ──────►[ Wallet  cash 100 ]        mine still points at 35; the new one is lost

   returning:  richest(a, b, c)  -> one of a, b, c   (not a copy)
               findOwner(...)    -> an account, or null  -> CHECK before using
  ```

## 4. Learning Outcomes

By the end of the session the student can:

1. Predict the effect on the caller when a method changes an object it was passed, and when it reassigns the
   parameter.
2. Write a method that takes two objects and changes both, checking for `null` first.
3. Write a method that returns an object, and say whether the caller gets a new object or an alias of an
   existing one.
4. Check a returned reference for `null` before calling a method on it.

## 5. Class Activities

A high-level map of the hour. Protect **the prediction**: changing an object and reassigning a parameter blur
together (curriculum S24 teacher risk), and only boxes and arrows separate them. If time runs short, cut the
third account in `Bank.java`, not the prediction.

| Phase | Min | What happens | Purpose |
|---|---|---|---|
| Recap | 5 | Homework back: the transaction count — 2, not 4? Then lesson 6's `PredictPassByValue`: "a method added 1 to its `int` parameter and `main`'s variable didn't change. Will it be the same for an object?" Collect a guess. | Both earlier ideas, side by side. |
| New concept | 12 | Board sketch. An object variable holds an arrow; a method gets a copy of the arrow. Two things a method can do with it: follow it and change the object (the caller sees it), or point it somewhere else (the caller doesn't). Then returning: a method can hand back one of its arguments, a new object, or `null`. | The rule, drawn. |
| Predict → Observe → Explain | 12 | ✏️ The three lines of `PredictTransfer.java`, as a four-option question (§7). The student draws boxes and arrows for `pay` and for `replace` first. Run it. They explain `35` with the drawing. | Changing against reassigning. |
| Build | 21 | In `BankAccount.java`: `public static boolean transfer(BankAccount from, BankAccount to, double amount)` — `false` if either is `null` or they're the same account; otherwise `from.withdraw(amount)` and, only if that worked, `to.deposit(amount)`. (`static` because it belongs to neither account; lesson 25 explains.) Then `Bank.java`: three accounts, two transfers (one refused), `richest(a, b, c)` returning an account, and `findOwner(name, a, b, c)` returning an account or `null`. Deposit 1 into the richest and print the original variable: it changed. | The anchor grows; objects in and out of methods. |
| Reflection | 5 | Explain to me: "`richest` returned Meera's account. Then we deposited into what it returned. Why did `meera`'s balance change — was it copied?" | Returned objects are aliases unless `new` made them. |
| Homework brief | 5 | Walk `homework.md`; do drill 1 together with boxes and arrows. | They leave knowing exactly what to do. |

## 6. Differentiation Notes

**If the student is flying:**

- Ask them to write `swap(BankAccount a, BankAccount b)` that swaps two variables in `main` — and to find out
  why it can't be done, then write one that swaps the two accounts' **balances** instead.
- Ask: "`transfer(a, a, 50)` — what would happen without the `from == to` check?" (Nothing visible: it
  withdraws and deposits the same 50. But it counts two transactions.)
- Hand them `practice.md` project 2, *Library checkout* (first choice): objects that refer to other objects.
  Project 1 is points and midpoints.

**If the student is struggling:**

- Cut: `findOwner` (the homework stretch covers returning a new object); the third account.
- Slow down on: **the drawing.** Every variable is a label with an arrow; every `new` is a new box. A method
  call makes new labels pointing at the same boxes. Reassigning moves a label; calling a method follows it.
- Let them test `transfer` with fixed numbers before writing `Bank.java`.
- **Never cut:** the prediction, drawn before it's run.

## 7. Student Templates / Starter Materials

- **Pre-filled:** `Wallet.java` and `PredictTransfer.java`, read-only. Show this question before running:

  > What does `PredictTransfer.java` print?
  >
  > A. `35 35` / `100` / `101`
  > B. `50 20` / `50` / `21`
  > C. `35 35` / `35` / `36`
  > D. `35 35` / `35` / `101`

  Key: **C**, checked on JDK 21. A believes `replace` reaches the caller's variable; B believes objects are
  copied into methods like `int`s; D gets `replace(mine)` right and then forgets it for `yours`.
- **Student writes:** ✏️ boxes and arrows and an answer letter before running; `transfer` in their own
  `BankAccount.java`; `Bank.java` from an empty file.
- **Convention reminder:** ✏️ marks something written down before running anything.

## 8. Teacher Prep Notes

- **Before class:** run `PredictTransfer.java` (`35 35`, `35`, `36`) and `PredictRicher.java` (`15`, `true`,
  `8`). The reference `Bank.java` prints `false` (Ravi can't send 400), the three balances `250.0`, `200.0`,
  `400.0`, `Richest: Meera`, `401.0`, `true`, `true`, `false`, `No account for Kiran.`
- **Known gotchas:**
  1. **Calling a method on `null`.** `findOwner("Kiran", …).getBalance()` throws a `NullPointerException`.
     Store the result, check `!= null`, then use it.
  2. **`==` against `equals` on objects.** `found == ravi` asks "same object?", which is what `findOwner`
     should give; `getOwner().equals(name)` compares the Strings inside. Lesson 13's rule, again.
  3. **Depositing before checking the withdrawal.** `from.withdraw(amount); to.deposit(amount);` without the
     `if` makes money when the withdrawal is refused.
  4. **`transfer` as an instance method called on the class.** If the student writes it without `static`,
     `BankAccount.transfer(a, b, 50)` won't compile (`non-static method … cannot be referenced from a static
     context`). Either make it `static` or call `a.transferTo(b, 50)` — both are fine; the reference uses
     `static`.
  5. **The same account twice.** `transfer(a, a, 50)` should be refused; otherwise it counts two transactions
     for nothing.
- **Likely misconceptions:**
  1. *"Objects are passed by reference, so a method can change the caller's variable."* It can change the
     object, never the variable. Java passes everything by value; for an object, the value is the reference.
  2. *"Returning an object returns a copy."* It returns the reference. `richest` hands back one of the three
     accounts themselves, and changing it changes that account.
  3. *"`null` is an empty object."* It's no object at all; there's nothing to call a method on.
- **Language note:** say **"reference"** and **"alias"** (two variables, one object) as in lesson 8, and
  **"changing the object"** against **"reassigning the variable"** every time — never just "changing it".
- **From the 2024 course:** no legacy project maps to this lesson. The old course passed objects to methods
  without singling out the idea; `transfer` and `Bank.java` are new, built on the student's own
  `BankAccount`.

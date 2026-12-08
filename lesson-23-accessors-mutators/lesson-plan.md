# Lesson 23 — Accessors, Mutators and Encapsulation

Unit 3 — Class Creation · Lesson 23 of 43 · 60 minutes

## 1. Lesson Theme

A `BankAccount` with a private balance is safe, and useless: nothing can put money in or take it out. This
hour the student writes the methods that read and change an object's state — **accessors** (getters), which
return a value and change nothing, and **mutators**, which change the state — and the rule that makes
encapsulation worth having: **a mutator checks before it changes**. `withdraw` won't take out more than the
balance; `deposit` won't accept a negative amount.

The lesson turns on how a method tells its caller what happened. A `void` method returns nothing, so a
refused `deposit(-40)` just quietly does nothing. A method that returns a `boolean` can say "I refused".
`withdraw` returns `true` or `false`, and the **caller** decides what to print. The class doesn't print
"Insufficient balance!" — the old course's version did, and the rubric penalises printing where a return was
asked for. Then **`toString`**, which turns an object into a String so `System.out.println(account)` shows
something useful. And the question students rarely ask: **when not to write a setter.** `BankAccount` has
`getBalance()` but no `setBalance()`, because the only honest ways to change a balance are deposits and
withdrawals.

The project grows the **Bank Account** anchor: `deposit`, `withdraw` and `toString`, then `ATM.java`, a
PIN check and a menu loop that drives the account. It's the old course's ATM System.

- **Comes from:** l05 (`Scanner`), l11–l12 (conditions for validation), l14 (`while` with a condition), l22
  (`BankAccount` version 1, `this`).
- **Sets up:** l24 (transfers use `withdraw`'s `boolean`), l25 (account numbers in `toString`), l26 (FRQ 2's
  method points), l32 (a roster of objects with accessors).
- **Running threads:** **Predict → Observe → Explain** on a refused mutator. **Returns, doesn't print**:
  `withdraw` returns whether it worked. **Anchor project**: `BankAccount` version 2.

## 2. Key Activity

**The overspent gift card.** `GiftCard.java` has a private balance, `spend(int)` that returns `true` or
`false`, and `addValue(int)` that returns nothing and ignores amounts of 0 or less. `PredictSpend.java` makes
a card with 50, spends 30, spends 30 again, spends −5, then prints the two `boolean`s, the balance and the
card. The student writes the three lines first. Some expect the second spend to leave −10; some expect `-5`
to add 5. It prints `true false`, `20` and `Card G-7: 20`. The class refused twice, said so once (the second
spend returned `false`) and stayed valid throughout. The `-5` was refused silently, because nobody read
`spend`'s answer.

Then they give `BankAccount` the same protection.

The protected takeaway: **accessors return state and change nothing; mutators check before they change; a
method that can refuse returns a `boolean` and lets the caller decide what to print.**

## 3. Tools & Materials

- **Tools:** VS Code and the terminal.
- **Code files:** `code/GiftCard.java` (provided) and `code/PredictSpend.java` (write the output *before*
  running). `code/PredictVoid.java` belongs to the self-check. No starter: the student's own `BankAccount.java`
  from lesson 22, and `ATM.java` from an empty file. Reference versions in `solutions.md`.
- **Concept page:** `concepts.md` — accessors and mutators, validation, `void` against returning, `toString`,
  and when not to write a setter.
- **Board sketch:**

  ```
   ACCESSOR   public double getBalance()           returns state; changes nothing
   MUTATOR    public void deposit(double amount)   changes state; checks first
              public boolean withdraw(double amt)  changes state, and says whether it did

   withdraw(700) on 750   -> balance 50,  returns true
   withdraw(1000) on 750  -> balance 750, returns false     <- the CALLER prints "Refused."

   toString()  ->  "Asha (Savings): 750.0"      println(account) calls it for you

   no setBalance:  the only honest ways to change a balance are deposit and withdraw
  ```

## 4. Learning Outcomes

By the end of the session the student can:

1. Write accessors that return an instance variable and mutators that change one, and tell them apart.
2. Validate inside a mutator, so the object never holds a state that breaks its rules.
3. Choose between a `void` mutator and one that returns a `boolean`, and use the returned value in the
   caller.
4. Write `toString` and say when Java calls it.

## 5. Class Activities

A high-level map of the hour. Protect **the prediction** and **`withdraw` returning a `boolean`**. The ATM
menu loop is the part that eats the hour (curriculum S23 teacher risk): if it does, the menu moves to the
homework, which already finishes it, and the account methods stay.

| Phase | Min | What happens | Purpose |
|---|---|---|---|
| Recap | 5 | Homework back: the 2026 FRQ 1 score and its error-log rows — check one of the student's marking decisions against the scoring guidelines. Then the third constructor: what does `getType()` return if a constructor forgets `type`? | The FRQ trend, and defaults again. |
| New concept | 12 | Board sketch. Accessor and mutator, with `GiftCard` as the example. Validation: what the class refuses. `void` against `boolean`: who finds out that a change was refused? `toString`, and that `println` calls it. Then: "Should `BankAccount` have `setBalance`?" Let the student argue it, then: no — a balance changes by deposits and withdrawals, and a setter would let any code skip both. | The vocabulary, and why encapsulation needs mutators that say no. |
| Predict → Observe → Explain | 10 | ✏️ The three lines of `PredictSpend.java`, as a four-option question (§7). Run it. The student explains each refusal and says which one the program found out about. | A mutator that refuses keeps the object valid. |
| Build | 23 | Open the student's `BankAccount.java`; keep everything. Add `deposit(double)` (ignores 0 or less), `withdraw(double)` returning `boolean` (refuses 0 or less, or more than the balance), and `toString()`. Test in `BankTest` with a refused withdrawal. Then `ATM.java`: one `Scanner`, a PIN check with three tries in a `while` with a condition, then a menu loop — `1 Balance`, `4 Exit` — that runs `while (choice != 4)`. | The anchor grows; a program drives the class from outside. |
| Reflection | 5 | Explain to me: "Why does `withdraw` return a `boolean` instead of printing 'Insufficient balance'? Who should decide what the screen says?" | Returns, doesn't print — the reason, not the rule. |
| Homework brief | 5 | Walk `homework.md`; trace together what the full menu should print for deposit 200, then withdraw 1000. | They leave knowing exactly what to do. |

## 6. Differentiation Notes

**If the student is flying:**

- Ask them to add deposit and withdraw to the menu now, then start the homework's transaction count.
- Ask: "`deposit` is `void`. Should it return a `boolean` too? What would the ATM do with it?" There's no
  single right answer; a good one is consistent.
- Hand them `practice.md` project 2, *User authentication* (first choice): the class with no
  `getPassword()`. Project 1 is the help desk ticket.

**If the student is struggling:**

- Cut: the PIN check; the ATM becomes a `BankTest` with three calls. The menu goes to the homework.
- Slow down on: **who prints.** Put `withdraw` and the ATM side by side. `withdraw` answers yes or no; the ATM
  turns the answer into words.
- Write `withdraw`'s two checks as two separate `if`s first, then combine them with `||`.
- **Never cut:** the prediction, and `withdraw` returning a `boolean`.

## 7. Student Templates / Starter Materials

- **Pre-filled:** `GiftCard.java` and `PredictSpend.java`, read-only. Show this question before running:

  > What does `PredictSpend.java` print?
  >
  > A. `true true` / `-10` / `Card G-7: -10`
  > B. `true false` / `20` / `Card G-7: 20`
  > C. `true false` / `25` / `Card G-7: 25`
  > D. `true false` / `20` / `GiftCard@` followed by a code

  Key: **B**, checked on JDK 21. A ignores the check in `spend`; C thinks `spend(-5)` adds 5 (minus a minus);
  D doesn't know `GiftCard` has a `toString`, so `println` would show the default — which it would, without
  one.
- **Student writes:** ✏️ an answer letter before running; the new methods in their own `BankAccount.java`;
  `ATM.java` from an empty file.
- **Convention reminder:** ✏️ marks something written down before running anything.

## 8. Teacher Prep Notes

- **Before class:** run `PredictSpend.java` (`true false`, `20`, `Card G-7: 20`) and `PredictVoid.java`
  (`false`, `Card G-3: 30`). Run the reference `ATM` with the input `1111`, `1234`, `1`, `7`, `4` piped in:
  one wrong PIN, the balance, "Not an option.", "Goodbye." Then with `1`, `2`, `3`: three wrong PINs and the
  card kept.
- **Known gotchas:**
  1. **A new `Scanner` inside the loop.** The 2024 ATM made one on every pass; with typed input it works, with
     piped input the second one finds nothing and crashes (`NoSuchElementException`). One `Scanner`, made
     before any loop.
  2. **`while (true)` and `break`.** The old ATM looped forever and broke out. Write the loop's real
     condition: `while (!unlocked && tries < 3)`, `while (choice != 4)`.
  3. **Printing inside `withdraw`.** Works, and loses the rubric's point when the question says "returns".
     The ATM prints.
  4. **`toString` misspelled or with a parameter.** `tostring()` or `toString(BankAccount a)` is just another
     method, and `println(account)` shows `BankAccount@` and a hexadecimal code.
  5. **Validation with `&&` instead of `||`.** `if (amount <= 0 && amount > balance)` can never be true, so
     nothing is ever refused.
- **Likely misconceptions:**
  1. *"Every field needs a getter and a setter."* Only the ones the class's users need. A setter for the
     balance would let any code skip `deposit` and `withdraw`.
  2. *"A `void` method can't change anything."* `void` is about what it returns; `deposit` is `void` and
     changes the balance.
  3. *"`toString` prints."* It returns a String; `println` does the printing.
- **Language note:** say **"accessor"** and **"mutator"** (the CED's words) alongside "getter" and
  "setter"; a mutator needn't be called `set…` — `deposit` is one.
- **From the 2024 course:** four projects feed this lesson.
  - ATM System and ATM Full (old L3 S4 class project and homework, `L3S4C`, `L3S4H`), **refined** and merged
    into the build and the homework. Changes: one `Scanner` instead of one per pass (the old version crashed
    on the second PIN with piped input); `while (true)` + `break` become loops with real conditions; three PIN
    tries instead of unlimited; the menu `switch` becomes `if`/`else if`; the old separate `Account` class
    with an `int` balance becomes the student's own `BankAccount`, so the anchor grows instead of starting
    again. Deposit and withdraw, left empty in 2024, are the homework.
  - Bank Account Advanced (old L3 S3 homework, `L3S3H`), **refined** into the homework. Changes: it didn't
    compile (`duoble`); the last-deposit and last-withdrawal getters are kept, renamed in camelCase, and only
    updated when a transaction actually happens.
  - Help Desk ticket (old L3 S5 extra, `L3S5E2`), **refined** into practice project 1. Changes: it had no
    constructor and a setter that accepted any priority; now the constructor and `setPriority` both validate.
    `equalsIgnoreCase` (not on the Java Quick Reference) becomes `equals`.
  - User Authentication (old L3 S7 class project, `L3S7C`), **refined** into practice project 2. Changes: the
    login always crashed on piped input (a second `Scanner` on `System.in`); `getPassword()` and
    `setPassword()` are gone, replaced by `checkPassword` and `changePassword`; three login tries. Storing a
    plain-text password is the ethics question in its stretch.

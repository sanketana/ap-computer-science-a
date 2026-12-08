# Homework — Lesson 22

## 1. A third constructor

Grow your `BankAccount.java`. Keep everything that works; add to it.

1. Add a third instance variable, `private String type;`, for the kind of account: `"Savings"` or
   `"Current"`, and a `getType()` method.
2. Make both constructors you already have set `type` to `"Savings"`.
3. Add a third constructor that takes all three:

   ```java
   public BankAccount(String owner, double balance, String type)
   ```

4. In `BankTest.java`, make one account with each constructor and print each one's owner, balance and type.

Before you run it, write down the three lines you expect. Then check that every constructor sets every
field: if one of them forgets `type`, what will `getType()` return?

## 2. The 2026 FRQ 1, under time

In lesson 20 you wrote an FRQ 1 that was set as `static` methods. The real 2026 exam's FRQ 1 is set inside a
class, and its Part A is a **constructor** — so it waited until today.

1. Open the 2026 free-response questions from AP Central and find **Question 1**. Don't read it until the
   timer starts: <https://apcentral.collegeboard.org/media/pdf/ap26-frq-computer-science-a.pdf>
2. Set a timer for **22 minutes**. Type both parts in a plain text editor. Don't compile, don't run, don't
   look anything up.
3. When the time is up, save the file as it is. If you didn't finish, you may finish it afterwards — but
   mark the timed version first.
4. Open the 2026 scoring guidelines, Question 1:
   <https://apcentral.collegeboard.org/media/pdf/ap26-sg-computer-science-a.pdf>. For each scoring
   criterion, decide whether your answer earns it. Write your score out of 7 at the top of your file.
5. Add a row to your error log for every point you lost: the criterion, what you wrote, and the rule that
   would have kept the point.

Bring the file to the next lesson; your teacher will check your marking.

## 3. Stretch — no negative opening balance

A bank won't open an account with a negative balance. Change the two constructors that take a balance so that
a negative one is replaced by `0.0`. Test it: `new BankAccount("Meera", -50.0, "Current")` should report a
balance of `0.0`.

Then answer in a sentence: is replacing it with 0 the right thing to do, or would something else be better?
What would the account holder want to know?

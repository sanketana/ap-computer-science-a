# Lesson 6 — Writing and Calling Methods

Unit 1 — Using Objects and Methods · Lesson 6 of 43 · 60 minutes

## 1. Lesson Theme

Every program so far has been one long `main`. This hour the student breaks it into **methods**: named
pieces that take values in through **parameters** and hand one value back with `return`. FRQ 1 on the exam
is "write two methods", and every free-response question after it is a method with a header already given.
If this lesson doesn't land, nothing after it does.

The lesson turns on one distinction: a method that **returns** a value has produced something the caller
can use; a method that **prints** has only shown it. The FRQ rubric takes marks off for printing where the
question says "returns". The second idea is met by doing, not lectured: when a method gets an `int`, it gets
a **copy**. Changing the parameter changes nothing in the caller.

The **Pocket Calculator** anchor grows here. The student's own `Calculator.java` from lesson 3 gets one
method per operation, and its two numbers now come from the keyboard (lesson 5). The arithmetic lines are
**moved** into methods, not rewritten. Nothing that works gets deleted.

- **Comes from:** l03 (`Calculator.java` version 1), l05 (`Scanner`, preconditions).
- **Sets up:** l07 (calling another class's static methods: `Math`), l08 (instance methods), l20 (FRQ 1),
  and every free-response question.
- **Running threads:** **Predict → Observe → Explain** on pass-by-value. **Returns, doesn't print** — said
  in this lesson and in every lesson after it. Each new method gets a `/** */` comment with its
  precondition (lesson 5).

## 2. Key Activity

**The method that can't reach back.** `PredictPassByValue.java` hands `score` (5) to a method that adds 10
to its parameter and prints it. The student writes both lines before running: `inside: 15`, then
`outside: 5`. Most predict `outside: 15`. Explaining why the caller's `score` didn't change — the method got
a copy of the value, not the variable — is the moment.

Then they grow `Calculator.java`: five methods that **return** their answers, and a `main` that reads two
numbers and prints what the methods give back.

The protected takeaway: **a method gets copies of its arguments and gives back one value with `return`; the
caller decides what to do with that value.**

## 3. Tools & Materials

- **Tools:** VS Code and the terminal. Paper.
- **Code files:** `code/PredictPassByValue.java` (predict both lines *before* running).
  `code/PredictReturn.java` belongs to the self-check. No starter: the student opens their own
  `Calculator.java` from lesson 3. Reference version in `solutions.md`.
- **Concept page:** `concepts.md` — signatures, parameters and arguments, `return` vs `void`, calling a
  static method, overloading, pass-by-value.
- **Board sketch:**

  ```
     return type   name    parameters
          |          |         |
   public static  int   add (int a, int b) {     <- header (signature: add(int, int))
       return a + b;                               <- hands one int back
   }

   int total = add(17, 5);      17 and 5 are the ARGUMENTS
                 \______/       a = 17, b = 5 are COPIES
                    22  -> stored in total

   void = gives nothing back. You can't store it, print it or add it.
  ```

## 4. Learning Outcomes

By the end of the session the student can:

1. Name the parts of a method header — return type, name, parameter list — and say which make up the
   signature.
2. Write a static method that takes parameters and returns a value, and call it from `main`.
3. Predict that changing an `int` parameter inside a method doesn't change the caller's variable.
4. Choose between returning and printing, and say why a method that should return mustn't print.
5. Say which overloaded method a call runs, from the types of its arguments.

## 5. Class Activities

A high-level map of the hour. Protect **returning**: every operation in the calculator returns its answer.
If the hour runs short, overloading moves to the homework (curriculum S6 teacher risk); returning is never
cut.

| Phase | Min | What happens | Purpose |
|---|---|---|---|
| Recap | 8 | Homework back: the three contracts. Then open last lesson's `Calculator.java` and `ReceptionistBot.java` side by side: "the calculator does the same kind of line five times. What if each line had a name?" | Motivates methods from their own code. |
| New concept | 10 | Draw the board sketch. Write `add` together, call it, store the result. Then `void`: a method that prints. Ask: can you do `int x = show(3);`? Compile it and read the error. | Return vs `void`, before the trap. |
| Predict → Observe → Explain | 12 | ✏️ Both lines of `PredictPassByValue.java`, as a four-option question (§7). Run it. They explain `outside: 5` in their own words: the method got a copy. | Pass-by-value, met by doing. |
| Build | 20 | `Calculator.java` version 2: move each operation's arithmetic into `add`, `subtract`, `multiply`, `divide`, `remainder` — each returning an `int`, with a `/** */` precondition on the last two. Replace the fixed numbers with `Scanner` input. Last five minutes: overload `add` with a three-`int` version and call both. | The anchor grows; working lines are moved, not rewritten. |
| Reflection | 5 | Explain to me: if `divide` printed its answer instead of returning it, what couldn't `main` do any more? | Teach-back on returning. |
| Homework brief | 5 | Walk `homework.md`; write the `double` version of `add` together. | They leave knowing exactly what to do. |

## 6. Differentiation Notes

**If the student is flying:**

- Ask them to call `add` from a *second* class: `Calculator.add(2, 3)` from a new `CalcTest.java`.
- Ask what `add(2, 3.5)` calls once there's an `int` and a `double` version, and why it isn't an error.
- Hand them `practice.md` project 1, *The unit converter*.

**If the student is struggling:**

- Cut: overloading (it moves to the homework) and the `/** */` comments beyond one.
- Slow down on: **where the value goes.** Draw an arrow from `return a + b;` back to the call, and write
  the number on the arrow. Then ask what's on the left of the `=` at the call.
- If they write `System.out.println` inside a method, don't correct it yet: ask them to use that method's
  answer in a sum. They'll find they can't.
- **Never cut:** the pass-by-value prediction and at least three returning methods.

## 7. Student Templates / Starter Materials

- **Pre-filled:** `PredictPassByValue.java`, read-only. Show this question before opening the file:

  > What does the program print?
  >
  > A. `inside: 15` then `outside: 15`
  > B. `inside: 15` then `outside: 5`
  > C. `inside: 5` then `outside: 5`
  > D. `inside: 15` then `outside: 10`

  Key: **B**, checked on JDK 21. A is the misconception the lesson is for; C is "the method didn't run";
  D adds 10 twice in the reader's head.
- **Student writes:** ✏️ an answer letter before running; methods added to their own `Calculator.java`.
- **Convention reminder:** ✏️ marks something written down before running anything.

## 8. Teacher Prep Notes

- **Before class:** run `PredictPassByValue.java` (`inside: 15`, `outside: 5`) and `PredictReturn.java`
  (`n is 4`, `6`). Have the student's lesson 3 `Calculator.java` open, and lesson 5's `Scanner` code to copy
  from.
- **Known gotchas:**
  1. **`missing return statement`.** A method with a return type and no `return` won't compile. That error
     is the compiler enforcing the postcondition.
  2. **Calling a `void` method where a value is needed.** `int x = show(3);` gives `incompatible types:
     void cannot be converted to int`; `println(show(3))` gives `'void' type not allowed here`.
  3. **Method inside `main`.** Methods go inside the class but outside every other method. Indentation
     makes this visible; keep it tidy.
  4. **Code after `return` won't compile:** `unreachable statement`. `return` ends the method.
  5. **Dividing by zero.** `divide(17, 0)` still crashes. That's why `divide` has a precondition; lesson 11
     adds the check.
- **Likely misconceptions:**
  1. *"Printing is returning."* Both show a number on screen when you test them. Only one gives `main` a
     value to use.
  2. *"The parameter is the caller's variable."* It's a copy. `PredictPassByValue.java` is the evidence.
  3. *"The parameter names must match the argument names."* `add(num1, num2)` fills `a` and `b` in order;
     names don't matter.
- **Language note:** say **"parameter"** for the variable in the header and **"argument"** for the value in
  the call. Say **"returns"**, never "outputs", for `return`.
- **From the 2024 course:** three projects feed this lesson, all **refined**.
  - Calculator with input (old S7 homework, `L1S7H`) — its `Scanner` lines are the model for reading the
    two numbers. Changes: `%` included; the `Scanner` is closed.
  - Calculator with methods and a menu (old S7, `L2S7H+C`) — its one-method-per-operation shape is the
    build. Changes: the `switch` menu is removed (outside the AP subset, and `if` isn't taught until lesson
    11), so `main` prints all five results; `double` becomes `int` so integer division stays visible;
    `remainder` added; preconditions on `divide` and `remainder`.
  - Overloaded Calculator (old L3 S5, `L3S5C`) — overloading moves into the homework as static methods.
    Changes: instance methods become `static`, a `main` is added.

# Lesson 16 — Loop Algorithms

Unit 2 — Selection and Iteration · Lesson 16 of 43 · 60 minutes

## 1. Lesson Theme

The student can write a loop. This hour they learn the handful of things loops are *for* — the **standard
algorithms** that FRQ 1 expects them to write without stopping to think: a running **sum** and **average**,
a running **minimum** and **maximum**, **counting** the values that pass a test, testing **divisibility**,
and taking a number apart **digit by digit**.

Every one of them has the same shape: a variable declared and started *before* the loop, updated *inside*
it, and used *after* it. The lesson turns on the start value. A sum starts at 0. A count starts at 0. A
maximum does **not** start at 0: start it at 0, feed it only negative numbers, and it reports a 0 that was
never there. That's the prediction, and it's the mistake behind a whole family of exam questions.

The project is the **Prime Checker**: an `isPrime` method that returns, then a loop that uses it to list and
count every prime below a number. It's the first program where one loop calls a method that has a loop of its
own.

- **Comes from:** l03 (`%` and `/` on `int`s), l04 (the average's integer division), l06 (methods that
  return), l12 (compound conditions), l14 (`while`), l15 (`for`).
- **Sets up:** l17 (the same algorithms over the characters of a String), l19 (counting how many times a loop
  runs), l20 (FRQ 1), l29 (the same algorithms over an array).
- **Running threads:** **Predict → Observe → Explain** on a start value. **Returns, doesn't print**:
  `isPrime` returns a `boolean`. **Boundaries**: every algorithm tested on 0, 1 and negatives.

## 2. Key Activity

**The warmest night that never happened.** `PredictMax.java` keeps the warmest of four night-time
temperatures. The temperatures are `-2`, `-5`, `-8` and `-11`, and the running maximum starts at `0`. The
student writes the four temperatures and the printed line before running. Many say `warmest: -2`. It prints
`warmest: 0`: no temperature is ever greater than 0, so the maximum never moves from its start. Then the
student fixes it two ways — start at the first value, or at `Integer.MIN_VALUE` — and runs both.

Then they build `PrimeChecker.java`.

The protected takeaway: **an algorithm's variable is started before the loop, updated inside it, and used
after it; a running maximum or minimum starts at a real value (or the most extreme `int`), never at 0.**

## 3. Tools & Materials

- **Tools:** VS Code and the terminal. Paper.
- **Code files:** `code/PredictMax.java` (write the output *before* running). `code/PredictAverage.java`
  belongs to the self-check. No starter: `PrimeChecker.java` starts from an empty file. Reference versions in
  `solutions.md`.
- **Concept page:** `concepts.md` — sum and average, count, min and max and their start values, divisibility,
  digit extraction.
- **Board sketch:**

  ```
   BEFORE the loop     INSIDE the loop              AFTER the loop
   int sum = 0;        sum += value;                average = sum / (double) count
   int count = 0;      if (test) count++;           count
   int max = first;    if (value > max) max = value; max          <- NOT 0
   int min = first;    if (value < min) min = value; min          <- NOT 0

   digits of 4072:     n % 10  -> 2     last digit
                       n / 10  -> 407   the rest
                       repeat while n > 0
  ```

## 4. Learning Outcomes

By the end of the session the student can:

1. Keep a running sum and count, and turn them into an average without integer division.
2. Keep a running maximum or minimum, starting it at a value that can't produce a wrong answer.
3. Count the values that pass a test, and test divisibility with `%`.
4. Take a number apart digit by digit with `% 10` and `/ 10`.
5. Write `isPrime` as a method that returns a `boolean`, and call it from another loop.

## 5. Class Activities

A high-level map of the hour. Protect **the maximum prediction** (curriculum S16 teacher risk). There are too
many algorithms for one hour: if it runs short, digit extraction moves to the homework, which already has it
in Oddish or Evenish; the prediction and `isPrime` are never cut.

| Phase | Min | What happens | Purpose |
|---|---|---|---|
| Recap | 5 | Homework back: the FizzBuzz bug hunt (why 15 printed `Fizz`). Then: "add up 1 to 100 with a loop." Write it together. | The first algorithm, from last lesson's loops. |
| New concept | 12 | Board sketch, left to right: before, inside, after. Sum and count of the multiples of 3 below 20, then their average — and `/ (double) count` against `/ count`. Then digits: `4072 % 10`, `4072 / 10`, and a `while` that adds them up. | The algorithms' shared shape; average and digits. |
| Predict → Observe → Explain | 12 | ✏️ The four temperatures and the printed line of `PredictMax.java`, as a four-option question (§7). Run it. The student explains `0`, then fixes it both ways and runs each. | Start values decide whether min and max work. |
| Build | 21 | `PrimeChecker.java`: `isPrime(int n)` — `false` below 2, otherwise try every divisor from 2 while `d * d <= n` and return `false` at the first that divides. Test it on 0, 1, 2, 9, 13 and 25, predicting each. Then `main` reads a number and lists and counts the primes below it. | Divisibility and counting, in a method that returns. |
| Reflection | 5 | Explain to me: why does `isPrime` only need to try divisors up to the square root? Use 36 as the example. | Teach-back on the loop bound. |
| Homework brief | 5 | Walk `homework.md`; work out the digit sum of 4433 together, and ask what the loop does with `-43`. | They leave knowing exactly what to do. |

## 6. Differentiation Notes

**If the student is flying:**

- Ask for the smallest prime above 1000, using `isPrime` and a `while` loop.
- Ask what `isPrime` returns for `Integer.MAX_VALUE` (it's prime), and why `d * d <= n` could cause trouble
  for numbers that big (`d * d` can overflow; lesson 4).
- Hand them `practice.md` project 1, *Days between two dates* (first choice); project 2 is Armstrong numbers.

**If the student is struggling:**

- Cut: digit extraction (it's in the homework); the second fix in the prediction.
- Slow down on: **the three places.** For each algorithm, point at the line before the loop, the line inside
  and the line after, and say what each one is for.
- Let `isPrime` try every divisor up to `n - 1` first. The square-root bound can come once it works — it's
  lesson 19's question anyway.
- **Never cut:** the maximum prediction and a working `isPrime`.

## 7. Student Templates / Starter Materials

- **Pre-filled:** `PredictMax.java`, read-only. Show this question before opening the file:

  > What does the program print?
  >
  > A. `warmest: -2`
  > B. `warmest: -11`
  > C. `warmest: 0`
  > D. `warmest: 1`

  Key: **C**, checked on JDK 21. A is what the code was meant to do; B confuses warmest with coldest (`>`
  read as `<`); D takes the `1` in `1 - 3 * night` as a temperature (night 0).
- **Student writes:** ✏️ an answer letter before running; `PrimeChecker.java` from an empty file.
- **Convention reminder:** ✏️ marks something written down before running anything.

## 8. Teacher Prep Notes

- **Before class:** run `PredictMax.java` (`warmest: 0`) and `PredictAverage.java` (`count: 5`, `sum: 17`,
  `3`, `3.4`). `isPrime` results to check against: 0, 1, 9 and 25 are not prime; 2 and 13 are. Primes below
  30: `2 3 5 7 11 13 17 19 23 29`, ten of them; below 100, 25.
- **Known gotchas:**
  1. **The sum declared inside the loop.** `int sum = 0;` inside the body resets it every pass, and `sum`
     doesn't exist after the loop: `cannot find symbol`. Before, inside, after.
  2. **Integer division in the average.** `sum / count` with two `int`s drops the decimal: `17 / 5` is `3`.
     Cast one of them (lesson 4).
  3. **Dividing by a count of zero.** An average of no values divides by 0. Check `count > 0` first (lesson
     12's guard).
  4. **`isPrime` returning `true` too early.** `else return true;` inside the loop returns after testing
     only the first divisor: 9 comes out prime. The `return true` belongs after the loop.
  5. **Digits of a negative number.** `-43 % 10` is `-3` in Java. The homework's Oddish or Evenish turns on
     this; `Math.abs` first is the fix.
- **Likely misconceptions:**
  1. *"Every variable starts at 0."* Sums and counts do. Maximums and minimums don't. `PredictMax.java` is the
     evidence.
  2. *"A method with a loop must loop all the way."* `return` inside the loop ends the method at once — that's
     what makes `isPrime` quick for even numbers.
  3. *"`%` is only for even and odd."* It answers "does `d` divide `n`?" for any `d`, and takes the last digit
     with `% 10`.
- **Language note:** say **"running"** sum, count or maximum for a variable updated on every pass, and
  **"start value"** for what it holds before the loop.
- **From the 2024 course:** two projects feed this lesson.
  - Oddish or Evenish (old L6 S2 homework, `L6S2H`), **refined** into the homework. Changes: the `?:`
    operator becomes an `if` (outside the AP subset); the digit sum becomes its own method that returns;
    negative numbers were always "Evenish", because `-43 % 10` is `-3` — fixed with `Math.abs`.
  - Days between two dates (old L6 S1 extra, `L6S1E`), **refined** into practice project 1. Changes:
    `java.util.Date`, `TimeUnit` and `long` are gone (outside the AP subset); the days are counted in `int`
    arithmetic with a days-in-month method and lesson 13's leap-year rule. Same task, same answer: 1 to 7
    March is 6 days.

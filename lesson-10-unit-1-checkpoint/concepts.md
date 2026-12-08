# Working a Multiple-Choice Question

## The Idea

The multiple-choice section of the AP exam is 42 questions in 90 minutes, each with four options, A to D.
That's a little over two minutes a question. Most are code-tracing: here's some code, what does it print
or return?

Every wrong option is there for a reason. It's the answer you get if you make one particular, common
mistake: doing integer division as if it were decimal, putting a cast in the wrong place, counting a
`substring` one too far. So a multiple-choice question is really asking "which mistake would you make
here?" The way to get it right is to work it on paper, slowly enough that the mistake can't sneak in.

And when you do get one wrong, the mistake has a name. Writing that name down — in an **error log** — is
how you stop making it.

## How It Works

**A routine for a code-tracing question.**

1. **Read the types first.** Write `int`, `double`, `String` or the class name beside each variable. Half
   of Unit 1's traps are decided here: `14 / 4` between two `int`s is `3`, and stored in a `double` it's
   `3.0`.
2. **Trace on paper.** A trace table for variables (lesson 2), numbered letters for Strings (lesson 9),
   arrows for objects (lesson 8). Never hold more than one value in your head.
3. **Work it out before you look at the options.** If you read the options first, a plausible wrong one
   will pull you towards it.
4. **Match your answer to an option.** If yours isn't there, you've made a mistake — go back to step 1.
5. **Check the near-misses.** If two options differ by one detail — `3` vs `3.0`, `ROGR` vs `ROGRA` — that
   detail is the question. Check it twice.

**Keeping an error log.** One row for every question you got wrong, or got right without being sure:

| column | what goes in it |
|---|---|
| date and source | when, and which set: "L10 timed set, Q3" |
| topic | the CED topic or the lesson: `1.6` or "compound assignment" |
| your answer, the right answer | the letters |
| why | the mistake, in your own words: "used `a`'s old value" |
| the rule | the thing to remember next time: "each line uses the values the line before left" |

The "why" column is the one that matters. "Careless" isn't a reason. "Didn't write the indexes under the
letters" is.

## Worked Example

What is printed?

```java
int a = 9;
int b = 4;
double c = a / b;
System.out.println(c + a % b);
```

A. `3.25`  B. `3.0`  C. `3`  D. `2.01`

**Types first.** `a` and `b` are `int`; `c` is `double`.

**Trace.** `a / b` is between two `int`s: `9 / 4` is `2`. Stored in a `double`: `c` is `2.0`. Then
`a % b` is `9 % 4`, which is `1`. `c + a % b`: `%` before `+`, so `2.0 + 1` — a `double` plus an `int` —
is `3.0`.

**Match.** `3.0` is option **B**.

**The distractors.** A is `9 / 4` done as `2.25`, plus 1. C forgets that `c` is a `double`, so the answer
must have a decimal point. D reads `+` as joining text — but neither side is a String.

## Vocabulary

| term | meaning |
|---|---|
| **distractor** | a wrong option, built from a common mistake |
| **trace** | working through code line by line on paper, tracking every value |
| **error log** | your record of every miss: the question, the topic, the reason and the rule |
| **CED topic** | a numbered topic from the AP Course and Exam Description, like `1.15` for String methods |

## Common Mistakes

**Reading the options first.** The distractors are designed to look right. Work out your own answer, then
find it.

**Tracing in your head.** It works for two lines, and fails on the third. Write the values down.

**Writing "careless" in the error log.** It tells you nothing next time. Write the actual mistake:
"forgot `substring` stops before the end index".

**Logging only wrong answers.** A right answer you guessed goes in too. You'll need that rule again.

## Where This Shows Up

This routine is the whole of the multiple-choice section: 55% of the exam score. Every unit ends with a
checkpoint like this one and a practice set in the same format, and each adds to the error log. Lesson 43,
the last before the exam, is built from what the log shows you get wrong most.

## Key Takeaways

- The exam gives you about two minutes a question. Spend them on paper, not in your head.
- Read the types first; trace; answer before you look at the options.
- Every wrong option is a specific mistake. Ask which one each option is.
- Every miss, and every guess, goes in the error log with a real reason and the rule to remember.

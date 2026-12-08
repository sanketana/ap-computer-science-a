# while Loops

## The Idea

To print the numbers 1 to 100, you could write a hundred `println`s. Or you could write one, and tell Java to
run it again and again until the job is done. That's a **loop**:

```java
int n = 1;
while (n <= 100) {
    System.out.println(n);
    n++;
}
```

A `while` loop works like an `if` that keeps going back to check again. If the condition is `true`, the body
runs, and then Java returns to the top and checks once more. The first time the condition is `false`, the
loop is over and the program carries on below it.

## How It Works

**Three parts.** Almost every loop has the same three pieces, and a loop missing one of them is usually a
bug:

| part | in the example | job |
|---|---|---|
| start | `int n = 1;` | sets up the variable before the loop |
| condition | `n <= 100` | checked before every pass; `false` ends the loop |
| update | `n++;` | changes the variable, so the condition will one day be `false` |

**The condition is checked before every pass — including the first.** If it's `false` to begin with, the
body runs zero times. And it's checked *only* at the top: once a pass has started, the whole body runs, even
if the condition became `false` halfway through.

**Tracing.** You can't see what a loop does by reading it once. Trace it: one row for each check, writing the
variables after each pass.

```java
int i = 0;
while (i < 10) {
    i += 3;
}
```

| check | true? | `i` after the pass |
|---|---|---|
| `0 < 10` | yes | 3 |
| `3 < 10` | yes | 6 |
| `6 < 10` | yes | 9 |
| `9 < 10` | yes | 12 |
| `12 < 10` | no | stop |

Four passes. When the loop ends, `i` is `12`: the first value that made the condition `false`.

**Sentinel loops.** Sometimes you don't know how many passes there'll be: the user decides. A **sentinel** is
a special value that means "stop", like typing `0`:

```java
int next = input.nextInt();        // read once before the loop
while (next != 0) {
    // ...use next...
    next = input.nextInt();        // read again, last thing in the body
}
```

The read before the loop means a `0` typed first gives zero passes. The read at the end of the body means the
sentinel is checked before it's ever used.

**Infinite loops.** If the condition never becomes `false`, the loop never ends. Usually the update is
missing, or it moves the variable the wrong way. To stop a program that's stuck, press **Ctrl + C** in the
terminal.

## Worked Example

What does this print?

```java
int n = 5;
while (n > 0) {
    System.out.print(n + " ");
    n -= 2;
}
System.out.println("n is " + n);
```

| check | true? | prints | `n` after |
|---|---|---|---|
| `5 > 0` | yes | `5 ` | 3 |
| `3 > 0` | yes | `3 ` | 1 |
| `1 > 0` | yes | `1 ` | -1 |
| `-1 > 0` | no | | stop |

It prints `5 3 1 n is -1`. The loop never prints `-1`, but `n` still ends up there: the update ran at the end
of the last pass, before the check that stopped the loop.

Change the condition to `n != 0`, and `n` goes 5, 3, 1, -1, -3... It never equals `0`, so the loop never
ends. A `!=` condition is only safe when you're certain the variable will land exactly on the value.

## Vocabulary

| term | meaning |
|---|---|
| **loop** | code that runs its body repeatedly |
| **body** | the block of statements a loop repeats |
| **pass** (or **iteration**) | one run of the body |
| **loop condition** | the boolean expression checked before every pass |
| **update** | the statement that changes the loop variable, so the loop can end |
| **trace table** | a table with one row per pass, tracking every variable |
| **sentinel** | a special input value that means "stop" |
| **infinite loop** | a loop whose condition never becomes `false` |
| **off-by-one error** | a loop that runs one pass too many or too few |

## Common Mistakes

**Forgetting the update.**

```java
int n = 5;
while (n > 0) {
    System.out.println(n);         // prints 5 forever: n never changes
}
```

**A semicolon after the condition.**

```java
while (n > 0);                     // the ; is the whole body: an empty loop
{
    n--;                           // never reached
}
```

If `n` is positive, the program hangs with no output at all. If a loop seems to do nothing and never ends,
look for this first.

**Off by one at the boundary.** `while (n < 10)` and `while (n <= 10)` differ by exactly one pass. Trace the
last two passes every time, and check the value that ends the loop.

**Using the sentinel as data.** If you read inside the loop at the top, the `0` that should stop the loop gets
counted or added first. Read before the loop, and again at the end of the body.

## Where This Shows Up

On the multiple-choice section, "how many times does this loop run?" and "what is the value of `x` after the
loop?" are among the most common questions in the whole exam. The wrong options are the off-by-one answers:
one pass short, one too many, or the last value that passed instead of the one that failed. On the
free-response section, Question 1 Part A usually needs a loop, and so do Questions 3 and 4.

Next lesson writes the same three parts — start, condition, update — on a single line, with `for`.

## Key Takeaways

- A `while` loop checks its condition before every pass, and stops the first time it's `false`.
- A loop needs a start, a condition and an update.
- If the condition starts `false`, the body runs zero times.
- After the loop, the variable holds the first value that failed the condition.
- Trace loops in a table, one row per check, including the check that fails.
- Stuck in a loop? Ctrl + C.

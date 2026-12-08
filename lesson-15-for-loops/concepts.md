# for Loops

## The Idea

Most loops count: 1 to 10, every number up to `n`, 10 down to 0 in steps of 2. A counting `while` loop has its
three parts in three different places — the start above the loop, the condition at the top, the update at the
bottom of the body — and forgetting the update is how infinite loops happen.

A **`for` loop** puts all three on one line:

```java
for (int i = 1; i <= 10; i++) {
    System.out.println(i);
}
```

It does exactly what this `while` loop does:

```java
int i = 1;
while (i <= 10) {
    System.out.println(i);
    i++;
}
```

Same loop, written two ways. Use `for` when you know how many passes you want before the loop starts.

## How It Works

**The header has three parts, separated by semicolons.**

```java
for (int i = 1; i <= 10; i += 2)
//   start      condition update
```

They run in this order:

1. The **start** runs once, before anything else.
2. The **condition** is checked. If it's `false`, the loop is over.
3. The **body** runs.
4. The **update** runs. Then back to step 2.

So the update always runs *after* the body. On the first pass, `i` is the start value.

**Counting down, and stepping by more than one.** Any start, condition and update will do:

```java
for (int i = 10; i >= 1; i--)        // 10, 9, 8, ... 1
for (int i = 0; i <= 100; i += 5)    // 0, 5, 10, ... 100
for (int i = 1; i < 50; i *= 2)      // 1, 2, 4, 8, 16, 32
```

**Converting `for` to `while`.** Move the start above the loop, keep the condition in the `while`, and make
the update the last line of the body. To go the other way, collect those three pieces from a counting `while`
and put them in a header.

**Counting passes.** For `for (int i = a; i < b; i++)` the body runs `b - a` times. With `<=` it's
`b - a + 1`. For anything else — steps bigger than one, counting down, `*=` — trace it.

**Scope: the loop variable is gone after the loop.** A variable declared in the header exists only inside the
loop:

```java
for (int i = 1; i <= 10; i++) {
    System.out.println(i);
}
System.out.println(i);     // cannot find symbol
```

If you need the value afterwards, declare the variable before the loop. That's also why you can write two
`for (int i = ...)` loops one after the other: each has its own `i`.

## Worked Example

How many lines does this print, and what is the last one?

```java
for (int i = 1; i <= 10; i += 2) {
    System.out.println(i);
}
```

| `i` | `i <= 10`? | prints |
|---|---|---|
| 1 | yes | 1 |
| 3 | yes | 3 |
| 5 | yes | 5 |
| 7 | yes | 7 |
| 9 | yes | 9 |
| 11 | no | stop |

Five lines, and the last is `9`. The condition says `<= 10`, but `i` never lands on 10: it jumps from 9 to 11.
The same loop as a `while`:

```java
int i = 1;
while (i <= 10) {
    System.out.println(i);
    i += 2;
}
```

This version prints the same five lines, and afterwards `i` still exists and holds `11`.

## Vocabulary

| term | meaning |
|---|---|
| **`for` loop** | a loop with its start, condition and update in one header |
| **header** | the part in brackets after `for`: start; condition; update |
| **loop variable** | the variable the header counts with, often `i` |
| **scope** | the part of the program where a variable exists and can be used |
| **`i++`** | adds one to `i`; the same as `i += 1` |
| **`i--`** | takes one from `i` |

## Common Mistakes

**Commas instead of semicolons.** `for (int i = 1, i <= 10, i++)` won't compile. The three parts are
separated by `;`.

**A semicolon after the header.**

```java
for (int i = 1; i <= 10; i++);     // the ; is the whole body
{
    System.out.println("hello");   // runs once, after the loop
}
```

**Using the loop variable after the loop.** `cannot find symbol` means the variable doesn't exist at that
point. It was declared in the header, and the loop is over.

**Expecting the last value to be the boundary.** `i <= 10` in steps of 2 from 1 stops at 9. Work out the
values, don't assume them.

**Changing the loop variable in the body as well as the header.** It compiles, and the loop skips values you
didn't expect. Let the header do the counting.

## Where This Shows Up

On the multiple-choice section, expect questions that give a `for` loop and ask which of four `while` loops
prints the same thing, and the other way round — the wrong options have the update in the wrong place or the
boundary off by one. "How many times does this run?" and "what is the last value printed?" are standard too.
On the free-response section, `for` is the loop you'll write most: over the characters of a String (lesson
17), over an array (lesson 28), and twice nested over a 2D array (lesson 34).

## Key Takeaways

- A `for` header is start; condition; update.
- The start runs once; the condition is checked before every pass; the update runs after every pass.
- Every `for` loop can be written as a `while` loop by moving those three parts.
- `for (int i = a; i < b; i++)` runs `b - a` times; anything else, trace it.
- A variable declared in the header doesn't exist after the loop.

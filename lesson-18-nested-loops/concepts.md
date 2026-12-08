# Nested Loops

## The Idea

A loop's body can contain any statement — including another loop. That's a **nested loop**:

```java
for (int row = 1; row <= 3; row++) {
    for (int col = 1; col <= 4; col++) {
        System.out.print("*");
    }
    System.out.println();
}
```

```
****
****
****
```

The outer loop runs 3 times. On **each** of those passes, the inner loop runs all the way through, from its
start: 4 times. So the inner body runs 3 × 4 = 12 times. Rows and columns, every pair of things, every
starting point and ending point — all of them are a loop inside a loop.

## How It Works

**The inner loop restarts every time.** When the outer loop starts a new pass, the inner loop's header runs
again from the beginning: `col` goes back to 1. The inner loop finishes completely before the outer loop moves
on. The two loops don't take turns.

**`print` inside, `println` after.** In a pattern, the inner loop prints one row's worth on the same line;
the `println` after it ends that row. Put the `println` inside the inner loop and every item lands on its own
line.

**Counting with a fixed inner bound.** If the outer loop runs `m` times and the inner loop runs `n` times
on every pass, the inner body runs `m × n` times.

**Counting when the inner bound is the outer variable.** Then each row is a different length:

```java
for (int i = 1; i <= 4; i++) {
    for (int j = 1; j <= i; j++) {
        System.out.print("*");
    }
    System.out.println();
}
```

Row 1 runs the inner body once, row 2 twice, and so on: 1 + 2 + 3 + 4 = 10 stars, in a triangle. Lesson 19
turns this sum into a formula.

**Where variables live.** A variable declared before both loops keeps its value across every pass of both. A
variable declared inside the outer loop starts again on every row. Choose deliberately:

```java
int number = 1;                          // before both loops: keeps counting across rows
for (int row = 1; row <= 3; row++) {
    for (int j = 1; j <= row; j++) {
        System.out.print(number + " ");
        number++;
    }
    System.out.println();
}
```

```
1
2 3
4 5 6
```

## Worked Example

What does this print?

```java
for (int i = 1; i <= 3; i++) {
    for (int j = i; j <= 3; j++) {
        System.out.print(i * j + " ");
    }
    System.out.println();
}
```

| `i` | `j` takes | prints |
|---|---|---|
| 1 | 1, 2, 3 | `1 2 3` |
| 2 | 2, 3 | `4 6` |
| 3 | 3 | `9` |

Here the inner loop **starts** at the outer variable, so the rows get shorter: 3, then 2, then 1 — six numbers
in all. Tracing one row at a time, with the outer variable fixed, is the way to read any nested loop.

## Vocabulary

| term | meaning |
|---|---|
| **nested loop** | a loop inside the body of another loop |
| **outer loop** | the loop on the outside; one pass of it is usually one row |
| **inner loop** | the loop inside; it runs completely on every pass of the outer loop |
| **row** | in a pattern, everything printed on one pass of the outer loop |
| **inner bound** | the value the inner loop's condition compares with, like the `i` in `j <= i` |

## Common Mistakes

**`println` in the wrong loop.** Inside the inner loop, every item gets its own line. After the inner loop, it
ends the row.

**Using the same variable name twice.**

```java
for (int i = 0; i < 3; i++) {
    for (int i = 0; i < 4; i++) {      // variable i is already defined in method main(String[])
```

The outer `i` is still alive inside the inner loop. Call the inner one `j`.

**Multiplying when the bound isn't fixed.** `j <= i` doesn't run `n` times per row. Trace the first rows and
add them up.

**Declaring a running variable in the wrong place.** A counter meant to keep going across rows must be
declared before the outer loop.

## Where This Shows Up

On the multiple-choice section, "what does this print?" and "how many times does this statement run?" about
nested loops are standard Unit 2 questions; the wrong options come from multiplying when you should add, or
starting the inner loop at 0 instead of `i`. Nested loops are the whole of lesson 34's 2D arrays and FRQ 4,
and the heart of the two sorts in lesson 38.

## Key Takeaways

- The inner loop runs all the way through, from its start, on every pass of the outer loop.
- A fixed inner bound gives outer × inner passes; a bound of `i` gives 1 + 2 + 3 + …
- `print` inside the inner loop, `println` after it.
- Use a different variable name for each loop.
- A variable declared before both loops keeps going; one declared inside the outer loop restarts every row.

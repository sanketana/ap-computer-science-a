# The Math Class

## The Idea

Java comes with a library of classes that already do common jobs. One of them is `Math`, which holds
mathematical methods. They're **static** methods — the same kind you wrote last lesson — so you call them
with the class name in front:

```java
Math.sqrt(16)        // 4.0
```

That's the whole trick: class name, dot, method name, arguments. Four `Math` methods are on the exam's Java
Quick Reference, and one of them, `Math.random()`, comes with a formula you'll use for the rest of the
course.

## How It Works

**The four methods.**

| call | returns | example | value |
|---|---|---|---|
| `Math.abs(x)` | the distance of `x` from zero; same type as `x` | `Math.abs(-7)` | `7` |
| `Math.pow(base, exp)` | `base` to the power `exp`, as a `double` | `Math.pow(2, 3)` | `8.0` |
| `Math.sqrt(x)` | the square root, as a `double` | `Math.sqrt(16)` | `4.0` |
| `Math.random()` | a `double` from 0.0 up to but not including 1.0 | `Math.random()` | `0.7310...` |

`Math.abs` gives back an `int` for an `int` and a `double` for a `double`. `Math.pow` and `Math.sqrt` always
give back a `double` — even when the answer is a whole number. To store one in an `int`, cast it:

```java
int square = (int) Math.pow(5, 2);    // 25
```

**`Math.random()`.** Each call gives a different `double` that is at least `0.0` and less than `1.0`. It can
be `0.0`. It is never `1.0`.

**A random whole number in a range.** Stretch, truncate, shift:

```java
(int) (Math.random() * 6) + 1
```

| step | smallest | largest |
|---|---|---|
| `Math.random()` | `0.0` | `0.999...` |
| `* 6` | `0.0` | `5.999...` |
| `(int) (...)` | `0` | `5` |
| `+ 1` | `1` | `6` |

Six possible values, 1 to 6, each equally likely. In general:

```java
(int) (Math.random() * count) + lowest      // count = highest - lowest + 1
```

For a number from 10 to 20, the count is `20 - 10 + 1`, which is 11: `(int) (Math.random() * 11) + 10`.

## Worked Example

Which values can `(int) (Math.random() * 5) + 3` produce?

- `Math.random() * 5` runs from `0.0` up to `4.999...`.
- `(int)` truncates that to one of `0, 1, 2, 3, 4`.
- `+ 3` shifts them: `3, 4, 5, 6, 7`.

So 3 to 7, five values. The wrong turn is answering "3 to 8", by adding 3 to the 5. The `5` is how many
values there are, not the largest one.

And `(int) Math.random() * 5 + 3`? The cast applies to `Math.random()` alone (lesson 4), which truncates to
`0` every time. `0 * 5 + 3` is always `3`.

## Vocabulary

| term | meaning |
|---|---|
| **library** | classes that come with Java, ready to use; `Math` is one |
| **static method** | a method called on the class itself: `Math.sqrt(16)` |
| **`Math.random()`** | returns a random `double`, at least 0.0 and less than 1.0 |
| **inclusive** | the end value can come up: "1 to 6 inclusive" includes 6 |
| **exclusive** | the end value can't come up: `Math.random()` is exclusive of 1.0 |
| **`NaN`** | "not a number" — what `Math.sqrt` of a negative returns |

## Common Mistakes

**Storing `Math.pow` or `Math.sqrt` in an `int`.**

```java
int x = Math.pow(2, 3);           // possible lossy conversion from double to int
int x = (int) Math.pow(2, 3);     // 8
```

**Casting too early.** `(int) Math.random() * 6 + 1` is always `1`. The brackets must hold the
multiplication: `(int) (Math.random() * 6) + 1`.

**Getting the count wrong.** A random number from 3 to 8 needs `* 6`, not `* 8` and not `* 5`.

**Expecting `Math.random()` to reach 1.0.** It never does, so the `(int)` of `Math.random() * 6` is never 6.

**`Math.sqrt` of a negative.** `Math.sqrt(-4)` prints `NaN`. There's no error, just a value that ruins any
calculation it touches.

## Where This Shows Up

On the multiple-choice section, the range question comes in two shapes: "which values can this expression
produce?" and "which expression produces a random integer from *a* to *b*?" Both are answered by the step
table above. `Math.abs` and `Math.sqrt` turn up inside methods in FRQ 1.

`Math.random()` comes back in lesson 14, where a number-guessing game picks its secret number with this
formula and a loop keeps asking until you find it.

## Key Takeaways

- Call a static method with its class name: `Math.sqrt(16)`.
- `Math.pow` and `Math.sqrt` always return a `double`; `Math.abs` returns the type it's given.
- `Math.random()` gives a `double` from 0.0 up to but not including 1.0.
- `(int) (Math.random() * count) + lowest` gives `count` whole numbers, from `lowest` to
  `lowest + count - 1`. The brackets go round the multiplication.

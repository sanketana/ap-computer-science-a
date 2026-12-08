# Nested ifs and Compound Booleans

## The Idea

Most real rules ask more than one question. "You can use the main line if you're 18 or over **and** under
60." "You fail if **any** subject is under 40." Java has three operators for building one condition out of
several:

| operator | read it as | true when |
|---|---|---|
| `&&` | and | both sides are true |
| `\|\|` | or | at least one side is true |
| `!` | not | the condition after it is false |

```java
if (age >= 18 && age < 60) {
    System.out.println("Main line.");
}
```

A condition built from these is a **compound condition**. Its value is still a single `true` or `false`.

## How It Works

**Truth tables.** A truth table lists every combination of inputs and the answer for each. For two
`boolean`s there are four rows:

| `a` | `b` | `a && b` | `a \|\| b` | `!a` |
|---|---|---|---|---|
| true | true | true | true | false |
| true | false | false | true | false |
| false | true | false | true | true |
| false | false | false | false | true |

`||` is true when both sides are true. In everyday English "or" sometimes means "one but not both"; in Java it
never does.

**Order of operations.** `!` is worked out first, then `&&`, then `||`. So

```java
a > 3 || b > 15 && a == 4
```

means `a > 3 || (b > 15 && a == 4)`. With `a` as `5`, that's `true || ...`, which is `true`. Brackets make
your meaning plain, and they're never wrong.

All the relational operators (`<`, `==` and the rest) come before `&&` and `||`, so `age >= 18 && age < 60`
needs no brackets. `!` comes before them, though: write `!(age < 18)`, not `!age < 18`.

**Short-circuit evaluation.** Java works out the left side of `&&` or `||` first. If that already decides
the answer, the right side is **never worked out at all**:

- `false && anything` is `false`, so the right side is skipped.
- `true || anything` is `true`, so the right side is skipped.

That turns the left side into a guard:

```java
if (count != 0 && total / count > 50) { ... }   // safe: when count is 0, the division never happens
if (total / count > 50 && count != 0) { ... }   // crashes when count is 0: the division comes first
```

**Nested `if`.** An `if` can sit inside another `if`'s block. The inner one is only checked when the outer
one was true:

```java
if (age >= 18) {
    if (age >= 60) {
        System.out.println("Senior line.");
    } else {
        System.out.println("Main line.");
    }
}
```

Many nested `if`s can be written as one compound condition, and many compound conditions as nested `if`s.
Choose whichever someone else can read more easily. When the inner `if` has its own `else`, nesting is usually
clearer.

## Worked Example

Three marks; a student fails if any mark is under 40. What does `result(90, 85, 39)` return?

```java
public static String result(int m1, int m2, int m3) {
    if (m1 < 40 || m2 < 40 || m3 < 40) {
        return "fail";
    }
    double average = (m1 + m2 + m3) / 3.0;
    if (average >= 60) {
        return "merit";
    }
    return "pass";
}
```

- `m1 < 40`: `90 < 40` is `false`. `||` has to look further.
- `m2 < 40`: `85 < 40` is `false`. Still undecided.
- `m3 < 40`: `39 < 40` is `true`. The whole condition is `true`; it returns `"fail"`.

The average, about 71.3, is never worked out. Now try `result(30, 85, 90)`: `30 < 40` is `true` straight
away, so `||` short-circuits and the other two marks aren't even looked at.

## Vocabulary

| term | meaning |
|---|---|
| **compound condition** | a condition built from others with `&&`, `\|\|` or `!` |
| **logical operator** | `&&`, `\|\|` or `!` |
| **truth table** | a table of every combination of inputs and the result for each |
| **short-circuit evaluation** | skipping the right side of `&&` or `\|\|` when the left side already decides |
| **guard** | the left side of `&&` that keeps the right side from running when it would fail |
| **nested `if`** | an `if` statement inside the block of another |
| **precedence** | which operator is worked out first: `!`, then `&&`, then `\|\|` |

## Common Mistakes

**Chaining comparisons like maths.**

```java
if (18 <= age < 60)              // bad operand types for binary operator '<'
if (18 <= age && age < 60)       // right
```

Java works out `18 <= age` first, gets a `boolean`, then can't ask whether a `boolean` is less than `60`.

**Leaving out half a condition.** `age >= 18 && < 60` won't compile. Each side of `&&` must be a whole
condition, so `age` is written twice.

**The guard on the wrong side.** `total / count > 50 && count != 0` crashes when `count` is `0`, because the
division comes first. The check that makes the rest safe goes on the left.

**Mixing up "and" and "or".** "Fails if any subject is under 40" is `||`. "Passes if every subject is 40 or
over" is `&&`. Say the rule aloud before you write it.

**Single `&` or `|`.** They compile, and they don't short-circuit. Always double them.

## Where This Shows Up

Short-circuit evaluation is one of the most common multiple-choice traps in Unit 2: the question shows a
compound condition and asks whether the code crashes, or what it prints. Expect precedence questions too, with
`&&` and `||` mixed and no brackets. On the free-response section, compound conditions are in almost every
method that checks something, and a guard on the wrong side can turn a correct answer into a crash.

Next lesson asks when two different-looking conditions mean exactly the same thing.

## Key Takeaways

- `&&` is true only when both sides are; `||` when at least one is; `!` flips a value.
- `!` first, then `&&`, then `||`. Use brackets when in doubt.
- `&&` and `||` skip the right side when the left side has decided; put the guard on the left.
- `18 <= age < 60` doesn't work in Java; write `18 <= age && age < 60`.
- A truth table checks a compound condition on every possible input.

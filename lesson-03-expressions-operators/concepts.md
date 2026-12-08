# Expressions and Operators

## The Idea

An **expression** is anything Java can work out to a single value: `3 + 4`, `price * 2`, `total / count`.
Most of what a program does is evaluate expressions and store the results.

Java's arithmetic looks like a calculator's, with one difference that catches almost everyone: **the types
of the numbers decide the answer.**

```java
System.out.println(7 / 2);      // 3
System.out.println(7.0 / 2);    // 3.5
```

Between two `int`s, `/` gives an `int`. There is nowhere to put the `.5`, so it's thrown away — not rounded,
dropped. As soon as one side is a `double`, the answer is a `double` and the decimal part survives.

So the first question about any division is not "what are the numbers?" but "what are the types?".

## How It Works

**The arithmetic operators.**

| operator | meaning | `int` example | value |
|---|---|---|---|
| `+` | add | `17 + 5` | `22` |
| `-` | subtract | `17 - 5` | `12` |
| `*` | multiply | `17 * 5` | `85` |
| `/` | divide | `17 / 5` | `3` |
| `%` | remainder ("mod") | `17 % 5` | `2` |

**Integer division and remainder are a pair.** `17 / 5` asks how many whole 5s fit in 17: three. `17 % 5`
asks what's left over: two. Together they always rebuild the original number:

```
17 == 5 * (17 / 5) + (17 % 5)        17 == 5 * 3 + 2
```

**What `%` is for.**

```java
n % 2          // 0 if n is even, not 0 if n is odd
n % 10         // the last digit of n
n / 10 % 10    // the second-last digit
```

**Precedence.** `*`, `/` and `%` are done before `+` and `-`. Operators of the same level go **left to
right**. Brackets override both.

```java
2 + 3 * 4       // 14, not 20
(2 + 3) * 4     // 20
10 - 4 - 3      // (10 - 4) - 3 = 3, not 10 - (4 - 3) = 9
17 % 5 * 2      // (17 % 5) * 2 = 4
```

**Compound assignment.** A shorter way to change a variable using its own value:

| you write | means |
|---|---|
| `total += 5;` | `total = total + 5;` |
| `total -= 5;` | `total = total - 5;` |
| `total *= 2;` | `total = total * 2;` |
| `total /= 2;` | `total = total / 2;` |
| `total %= 3;` | `total = total % 3;` |
| `count++;` | `count = count + 1;` |
| `count--;` | `count = count - 1;` |

**`+` with a String.** If either side of `+` is a `String`, it joins rather than adds. Evaluation still goes
left to right, so where the String appears matters:

```java
1 + 2 + "3"     // 3 + "3"   -> "33"
"1" + 2 + 3     // "12" + 3  -> "123"
"1" + (2 + 3)   // "1" + 5   -> "15"
```

## Worked Example

Evaluate `20 - 7 % 4 * 3 + 10 / 4`.

1. **Types first.** Every number is an `int`, so every `/` drops its decimal part.
2. **`*`, `/`, `%`, left to right:**
   - `7 % 4` is `3`
   - `3 * 3` is `9`
   - `10 / 4` is `2` (not `2.5`)
3. Now it's `20 - 9 + 2`. **`+` and `-`, left to right:** `20 - 9` is `11`, then `11 + 2` is `13`.

The value is `13`. The tempting wrong answers are `13.5` (keeping `2.5`) and `7` (doing `9 + 2` first, then
`20 - 11`). Both are on the exam as distractors, because both are what people actually do.

## Vocabulary

| term | what it means |
|---|---|
| expression | Code that works out to one value. |
| operator | A symbol that does something to values: `+`, `%`, `+=`. |
| operand | A value an operator works on: in `7 / 2`, the operands are `7` and `2`. |
| integer division | `/` between two `int`s — the decimal part is dropped. |
| remainder (mod) | What `%` gives: what's left after integer division. |
| precedence | Which operators are done first. |
| compound assignment | `+=`, `-=` and the rest: change a variable using its own value. |
| concatenation | Joining Strings with `+`. |

## Common Mistakes

**Expecting `/` to round.**

```java
int average = 17 / 5;     // 3, not 3.4 and not 4
```

**Storing in a `double` and expecting that to help.**

```java
double half = 7 / 2;      // 3.0 — the division happened between two ints, before storing
double half = 7.0 / 2;    // 3.5
```

The type of the variable doesn't reach back into the expression. Lesson 4 shows how to get the decimal back
on purpose.

**Dividing by zero.** `17 / 0` with `int`s stops the program:

```
Exception in thread "main" java.lang.ArithmeticException: / by zero
```

This compiles fine — the error only appears when that line runs. (`17.0 / 0` doesn't crash; it gives
`Infinity`, which is rarely what you wanted either.)

**`%` with a negative number.** The answer takes the sign of the left side: `-7 % 2` is `-1`, not `1`. So
`n % 2 == 1` is a broken test for "odd" — it misses every negative odd number.

**Reading `%` as percent.** `50 % 100` is `50` (the remainder), not half of anything.

## Where This Shows Up

Every "what is printed?" question with arithmetic in it. Integer division and `%` are among the most
reliable traps on the multiple-choice section, so it's worth being slow and sure with them now.

`%` and `/` together take numbers apart digit by digit — this lesson's homework does it for three digits,
and lesson 16 does it for any number with a loop. `%` also decides even and odd in lesson 11, and lesson 7
uses `*` and `+` with a cast to make random numbers in a range.

## Key Takeaways

- Check the types before the numbers: `int / int` is an `int`, with the decimal part dropped.
- `%` is the remainder. `a / b` and `a % b` together rebuild `a`.
- `* / %` come before `+ -`; equal levels go left to right; brackets beat both.
- `x += 5` means `x = x + 5`, and `x++` means `x = x + 1`.
- `+` joins as soon as a String is involved, still reading left to right.
- `int` division by zero crashes when it runs, not when it compiles.

# Casting and Range of Variables

## The Idea

Java won't quietly lose information. It will turn an `int` into a `double` for you, because `5` becomes
`5.0` and nothing is lost. It won't turn a `double` into an `int`, because `3.7` would have to lose its
`.7` — unless you tell it to.

Telling it to is called **casting**. You write the type you want in brackets, in front of the value:

```java
int whole = (int) 3.7;          // 3
double share = (double) 7 / 2;  // 3.5
```

A cast is an instruction to change one value's type, right now. Most of what goes wrong with casts comes
from not noticing which value it applies to, or when.

## How It Works

**Widening is automatic.** An `int` fits inside a `double` with nothing lost, so Java converts it without
being asked:

```java
double d = 5;           // d holds 5.0
double avg = 7 / 2;     // 7 / 2 is worked out first, as ints: 3. Then stored as 3.0
```

The second line is the trap from lesson 3. Widening happens to the *result*. By then the `.5` is gone.

**Narrowing needs a cast.**

```java
int x = 3.7;            // won't compile: possible lossy conversion from double to int
int x = (int) 3.7;      // 3
```

**`(int)` truncates towards zero.** It drops everything after the decimal point. It never rounds.

| expression | value |
|---|---|
| `(int) 3.99` | `3` |
| `(int) -3.99` | `-3` |
| `(int) 0.5` | `0` |

**A cast applies to the one value straight after it.** A cast binds more tightly than `*`, `/` and `%`, so
it acts on the next value — or the next bracketed expression — and nothing else.

```java
(double) (7 / 2)    // brackets first: 7 / 2 is 3. Then cast: 3.0
(double) 7 / 2      // cast first: 7.0. Then 7.0 / 2 is 3.5
(int) (7 / 2.0)     // 7 / 2.0 is 3.5. Then cast: 3
```

To get a decimal answer from two `int`s, cast **one operand**, before the division happens:

```java
int total = 100;
int people = 3;
double share = (double) total / people;     // 33.333333333333336
```

**Rounding with a cast.** Add `0.5`, then truncate. Anything from `x.5` upwards gets pushed over the next
whole number before the decimal part is dropped:

```java
(int) (2.5 + 0.5)       // 3
(int) (2.4 + 0.5)       // 2
```

This only works for positive numbers. `(int) (-2.7 + 0.5)` is `(int) -2.2`, which is `-2` — but `-2.7`
rounds to `-3`. For a negative number you subtract `0.5` instead: `(int) (-2.7 - 0.5)` is `-3`.

**The range of an `int`.** An `int` is stored in 32 bits, so there are only so many values it can hold:

```java
Integer.MAX_VALUE      // 2147483647
Integer.MIN_VALUE      // -2147483648
```

Go past either end and the value **overflows**: it wraps round to the other end. There's no error.

```java
Integer.MAX_VALUE + 1      // -2147483648
Integer.MIN_VALUE - 1      // 2147483647
```

**`double`s are close, not exact.** A `double` stores numbers in binary, and most decimals can't be written
exactly in binary, just as 1/3 can't be written exactly in decimal. So `0.1 + 0.2` prints
`0.30000000000000004`, and `100.0 / 3` ends in a `6`. It's why programs that handle money often count whole
cents in an `int`.

## Worked Example

Three friends share a bill of 100.00. Each pays the same whole number of cents; whatever can't be split
is left over.

```java
double total = 100.00;
int friends = 3;

System.out.println((double) friends);                 // 3.0
System.out.println(total / friends);                  // 33.333333333333336

int totalCents = (int) (total * 100 + 0.5);           // 10000
int shareCents = totalCents / friends;                // 3333
int leftoverCents = totalCents % friends;             // 1

System.out.println(shareCents / 100.0);               // 33.33
System.out.println(leftoverCents / 100.0);            // 0.01
```

- `total / friends` is a `double` divided by an `int`, so the `int` widens and the answer keeps its decimal.
- `(int) (total * 100 + 0.5)` converts to cents. The `+ 0.5` is there because `total * 100` might come out
  as `9999.999999999998`, and truncating that would lose a cent.
- `totalCents / friends` and `totalCents % friends` are the lesson 3 pair: how many each, and what's left.
- `/ 100.0`, not `/ 100`. With `/ 100` the answer would be `33` — integer division again.

## Vocabulary

| term | meaning |
|---|---|
| **cast** | `(type) value` — converting one value to another type on purpose |
| **widening** | the automatic conversion from `int` to `double`; nothing is lost |
| **truncate** | drop everything after the decimal point; what `(int)` does |
| **`Integer.MAX_VALUE`** | the largest `int`, 2147483647 |
| **`Integer.MIN_VALUE`** | the smallest `int`, -2147483648 |
| **overflow** | going past the range of a type, so the value wraps round to the other end |

## Common Mistakes

**Casting the answer instead of an operand.**

```java
double avg = (double) (sum / count);    // the division already threw the decimal away
double avg = (double) sum / count;      // cast first, then divide
```

**Expecting `(int)` to round.** `(int) 9.99` is `9`. To round a positive number, add `0.5` first.

**Using `+ 0.5` on a negative number.** `(int) (-2.7 + 0.5)` is `-2`. Rounding a negative needs `- 0.5`.

**Dividing by `100` instead of `100.0`.** `3333 / 100` is `33`. `3333 / 100.0` is `33.33`.

**Assuming overflow is an error.** `Integer.MAX_VALUE + 1` runs without complaint and gives a large negative
number. If a total suddenly turns negative, overflow is the first suspect.

## Where This Shows Up

On the multiple-choice section, casting questions are short and common: a line or two of code, and four
answers that differ only by a decimal point or a sign. They test exactly this page — where the cast goes,
truncation, and `Integer.MAX_VALUE`.

In free-response questions, the most common use is an average: a sum of `int`s divided by a count, which
must be cast to come out as a `double`. You'll write that line in every unit from here on.

## Key Takeaways

- Java widens `int` to `double` by itself; going the other way needs `(int)`.
- A cast applies to the one value straight after it: `(double) 7 / 2` is `3.5`, `(double) (7 / 2)` is `3.0`.
- `(int)` truncates towards zero. `(int) (x + 0.5)` rounds a positive `x`.
- An `int` runs from `-2147483648` to `2147483647`. Past either end it wraps round, silently.

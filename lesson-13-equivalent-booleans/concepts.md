# Equivalent Boolean Expressions

## The Idea

Two boolean expressions are **equivalent** if they give the same answer for every possible input. They can
look completely different:

```java
!(age >= 13 && age <= 19)        // not a teenager
age < 13 || age > 19             // too young, or too old
```

These two mean exactly the same thing. And two expressions can look almost identical and *not* be
equivalent. You need a way to tell, and guessing from how they look isn't it.

There are two tools. **De Morgan's laws** tell you how to rewrite a condition that has `!` in front of
brackets. A **truth table** tries every input and settles the question for certain.

## How It Works

**De Morgan's laws.** To move a `!` inside brackets, flip each part **and** swap `&&` with `||`:

| this | is equivalent to |
|---|---|
| `!(a && b)` | `!a \|\| !b` |
| `!(a \|\| b)` | `!a && !b` |

In English: "not (rich and famous)" means "not rich, or not famous". Missing either one is enough.
"Not (late or lost)" means "not late, and not lost". You need both.

**Flipping a comparison.** When a part is a comparison, "not" it by using the opposite operator:

| condition | its opposite |
|---|---|
| `x < y` | `x >= y` |
| `x > y` | `x <= y` |
| `x == y` | `x != y` |

The opposite of `<` is `>=`, not `>`. Of `x < 5` and `x > 5`, neither is true when `x` is 5, so they can't be
opposites. Putting both together:

```java
!(x < 0 || x > 100)     // De Morgan: !(x < 0) && !(x > 100)
x >= 0 && x <= 100      // then flip each comparison
```

**Proving two expressions are equivalent.** Make a truth table with a row for every combination of inputs
— four rows for two `boolean`s, eight for three — and work out both expressions on every row. If they agree on
**every** row, they're equivalent. If they disagree on **even one** row, they aren't, and that row is your
proof.

For conditions about numbers, you can't try every number. Instead, think about which parts are true or false,
and try one number for each combination — plus the boundary values.

**Comparing objects: `==` against `equals`.** For `int`, `double` and `boolean`, `==` compares values. For
objects, including Strings, a variable holds a **reference** — an arrow to the object (lesson 8). So `==` asks
"do these two arrows point at the same object?", and `equals` asks "do these two objects hold the same
contents?"

```java
String a = "lab";
String b = "l";
b = b + "ab";                    // a new String, built while the program runs
a.equals(b)                      // true: same letters
a == b                           // false: two different objects
```

Compare Strings, and any other objects, with `equals`. `==` on objects is only right when you really mean
"the very same object".

## Worked Example

Is `!(a && b)` equivalent to `!a && !b`? Make the table:

| `a` | `b` | `a && b` | `!(a && b)` | `!a` | `!b` | `!a && !b` |
|---|---|---|---|---|---|---|
| true | true | true | **false** | false | false | **false** |
| true | false | false | **true** | false | true | **false** |
| false | true | false | **true** | true | false | **false** |
| false | false | false | **true** | true | true | **true** |

They disagree on the middle two rows, so they are **not** equivalent. The row `a = true, b = false` is the
proof. Now try `!a || !b` on the same four rows: `false`, `true`, `true`, `true`. That matches `!(a && b)` on
every row, as De Morgan's law says.

## Vocabulary

| term | meaning |
|---|---|
| **equivalent** | giving the same result for every possible input |
| **De Morgan's laws** | `!(a && b)` is `!a \|\| !b`, and `!(a \|\| b)` is `!a && !b` |
| **negate** | put "not" in front of a condition; flip its value |
| **counterexample** | one input on which two expressions disagree; it proves they aren't equivalent |
| **reference** | what an object variable holds: an arrow to the object, not the object itself |
| **`equals`** | the method that compares two objects' contents |

## Common Mistakes

**Flipping the parts but not the operator.**

```java
!(x > 3 && y < 5)
!(x > 3) && !(y < 5)        // wrong: the && should have become ||
x <= 3 || y >= 5            // right
```

**Flipping `<` to `>`.** The opposite of `x < 0` is `x >= 0`. If you write `x > 0`, the two expressions
disagree when `x` is `0`.

**Trusting a few examples.** Two expressions that agree on three rows of a four-row table aren't equivalent.
Check every row, or think through every combination.

**`==` on Strings.**

```java
if (name == "asha") { ... }        // may be false even when name holds "asha"
if (name.equals("asha")) { ... }   // right
```

It compiles, and it sometimes even works, which makes it worse. A String typed at the keyboard or built with
`+` is a new object, and `==` says `false`.

## Where This Shows Up

On the multiple-choice section, "which of the following is equivalent to...?" is a standard Unit 2 question.
The wrong options are the mistakes above: the parts flipped but `&&` kept, or `<` flipped to `>`. Questions
about `==` against `equals` turn up all through the exam. On the free-response section, use `equals` every
time you compare Strings: the Strings in those questions are passed in or built by the program, and `==` can
give the wrong answer for every one of them.

In lesson 17 you'll meet a palindrome checker that never finds a palindrome. The bug is one `==`.

## Key Takeaways

- Equivalent means the same answer on every input, not "looks similar".
- De Morgan: flip each part and swap `&&` with `||`.
- The opposite of `<` is `>=`; of `>` is `<=`; of `==` is `!=`.
- One row where two expressions disagree proves they aren't equivalent.
- `==` on objects asks "same object?"; `equals` asks "same contents?". Compare Strings with `equals`.

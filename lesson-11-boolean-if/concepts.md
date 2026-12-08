# Boolean Expressions and if

## The Idea

Every program you've written so far runs every line, top to bottom, whatever it's given. A real program has
to **choose**: vote or not yet, pass or fail, divide or refuse to.

Choosing takes two things. First, a question with a yes-or-no answer:

```java
age >= 18
```

That's an expression, just like `age + 1`. Its value isn't a number, though: it's `true` or `false`, a
`boolean`. Second, a statement that runs a block of code only when the answer is `true`:

```java
if (age >= 18) {
    System.out.println("You can vote.");
}
```

## How It Works

**Relational operators** compare two values and give a `boolean`.

| operator | means | `7 ? 5` gives |
|---|---|---|
| `==` | equal to | `false` |
| `!=` | not equal to | `true` |
| `<` | less than | `false` |
| `>` | greater than | `true` |
| `<=` | less than or equal to | `false` |
| `>=` | greater than or equal to | `true` |

A comparison can be printed, stored in a `boolean` variable, or returned, like any other value:

```java
boolean canVote = age >= 18;
System.out.println(canVote);       // true or false
```

**`if`** runs its block when the condition is `true` and skips it when it's `false`.

**`if-else`** chooses between two blocks. Exactly one of them runs.

```java
if (num2 != 0) {
    System.out.println(num1 / num2);
} else {
    System.out.println("Can't divide by zero.");
}
```

**An `else-if` chain** chooses between more than two. Java checks the conditions **from the top** and runs
**the first branch whose condition is true**. Then the chain is finished; nothing below is even checked. The
final `else`, if there is one, runs only when every condition was `false`.

```java
if (mark >= 90) {
    grade = "A";
} else if (mark >= 80) {       // only checked if mark >= 90 was false
    grade = "B";
} else {
    grade = "C or below";
}
```

That's why `mark >= 80` is enough for a B: by the time Java gets there, it already knows the mark is under 90.

**Order matters when conditions overlap.** Swap the first two branches and a mark of `95` gets a B, because
`95 >= 80` is true and that branch is now first. No error, no warning: just a wrong answer.

**Separate `if`s are not a chain.** Each separate `if` is checked, whatever happened to the one before it:

```java
if (n > 10) { System.out.println("big"); }      // n is 12: prints
if (n % 2 == 0) { System.out.println("even"); } // checked anyway: prints
```

An `else` belongs to the `if` directly above it, and to nothing further up.

**Always use braces.** Without `{ }`, only the next single statement belongs to the `if`.

## Worked Example

What does `describe(30)` return?

```java
public static String describe(int temp) {
    if (temp > 15) {
        return "warm";
    } else if (temp > 25) {
        return "hot";
    } else {
        return "cool";
    }
}
```

- `temp > 15`: is `30 > 15`? Yes. The first branch runs and returns `"warm"`.
- The chain is finished. `temp > 25` is never checked.

So `describe(30)` is `"warm"`. In fact the `"hot"` branch can **never** run: any number over 25 is also over
15, and the first branch catches it. The fix is to put the narrower condition first:

```java
if (temp > 25) {
    return "hot";
} else if (temp > 15) {
    return "warm";
}
```

A good test: for every condition, try the number on each side of it. Here that's 25 and 26, then 15 and 16.

## Vocabulary

| term | meaning |
|---|---|
| **boolean expression** | an expression whose value is `true` or `false`, like `age >= 18` |
| **relational operator** | one of `== != < > <= >=`; compares two values |
| **condition** | the boolean expression in the brackets after `if` |
| **branch** | one of the blocks an `if` statement can run |
| **block** | the statements between a `{` and its `}` |
| **`else-if` chain** | `if`, then one or more `else if`, optionally ending in `else`; at most one branch runs |
| **boundary** | the value where a condition switches from `false` to `true`, like 18 in `age >= 18` |

## Common Mistakes

**One `=` where you meant two.**

```java
if (age = 18) { ... }      // incompatible types: int cannot be converted to boolean
if (age == 18) { ... }     // right: "is age equal to 18?"
```

`=` puts a value in a variable. `==` asks a question. The error means Java got a number where it needed a
`true` or `false`.

**A semicolon after the condition.**

```java
if (age >= 18);            // the ; is the whole if statement
{
    System.out.println("You can vote.");     // runs every time
}
```

This compiles, and runs the block for everybody. If a block runs when it shouldn't, look for this first.

**Overlapping conditions in the wrong order.** The wider condition catches everything first, and the
narrower branch below it is dead. Put the narrower one higher.

**`missing return statement` from a chain that covers everything.**

```java
if (x > 0) {
    return 1;
} else if (x <= 0) {
    return 0;
}                          // missing return statement
```

You can see that one branch always runs. Java doesn't look that closely: a chain without a final `else` might
run no branch at all. End it with `else`.

**`'else' without 'if'`.** Something sits between the end of the `if` block and the `else` — usually a second
statement under an `if` with no braces.

## Where This Shows Up

Everywhere. On the multiple-choice section, "what does this print for this input?" about a chain is one of the
most common questions in Unit 2, and the wrong options are the branches you'd reach by reading the chain in the
wrong order. On the free-response section, Question 1 Part A almost always has a chain inside the method you
write.

Next lesson joins conditions together: "18 or over **and** under 60" as one condition, with `&&`.

## Key Takeaways

- A comparison is an expression with a `boolean` value.
- `=` stores; `==` compares.
- An `else-if` chain runs only its first true branch; the `else` runs if none was true.
- When conditions overlap, put the narrower one first.
- Test every condition on the number either side of its boundary.

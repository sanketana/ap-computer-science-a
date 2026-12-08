# Variables and Primitive Types

## The Idea

A program that can only print text it was given is a very expensive piece of paper. To do anything useful,
it needs to remember values — a mark, a price, whether a door is locked — and change them as it goes.

A **variable** is a named place that holds one value. In Java, every variable also has a **type**, which
says what kind of value it is allowed to hold, and the type is fixed when the variable is created:

```java
int marks = 82;
double price = 4.75;
boolean isLocked = true;
```

If you've written Python, this looks like extra typing. It buys something: Java checks every value against
its variable's type *before the program runs*. Try to put `9.5` into an `int` and the compiler refuses, so
that mistake never reaches anyone using your program.

## How It Works

**Declaring and assigning.** Creating a variable is a *declaration*. Giving it a value is an *assignment*.
You can do them separately or together:

```java
int score;          // declaration: a variable called score that holds an int
score = 12;         // assignment: score now holds 12
int bonus = 3;      // both at once
```

**Assignment copies a value.** The right-hand side is worked out first, and the result is stored on the
left. The old value is gone:

```java
score = score + bonus;    // right side: 12 + 3 = 15. Then score holds 15.
```

**The three primitive types on the exam:**

| type | holds | example | can't hold |
|---|---|---|---|
| `int` | whole numbers | `-4`, `0`, `2026` | `2.5` — no fractional part |
| `double` | numbers with a decimal part | `3.14`, `-0.5`, `100.0` | `true` |
| `boolean` | `true` or `false` | `true` | `1`, or `"true"` in quotes |

A `double` always prints with a decimal point: `double total = 262;` prints `262.0`.

**`String`** — text such as `"Asha"` — is not a primitive type. It's an object, and lesson 9 is about what
that means. You can still store one in a variable now: `String subject = "Maths";`.

**`final` constants.** A variable declared `final` can be assigned once and never changed. By convention its
name is in capitals:

```java
final int MAX_MARKS = 100;
MAX_MARKS = 90;    // compile error: cannot assign a value to final variable MAX_MARKS
```

**Naming rules.** A name can contain letters, digits, `_` and `$`, but can't start with a digit or be a Java
keyword (`int`, `class`, `public`…). Names are case-sensitive: `total` and `Total` are different variables.
The convention is *camelCase* for variables (`mathScore`) and *UPPER_CASE* for constants.

## Worked Example

Somebody wants to swap two values:

```java
int x = 3;
int y = 7;
x = y;
y = x;
```

Fill a **trace table** — a column per variable, a row per line, one value per cell:

| line | x | y |
|---|---|---|
| `int x = 3;` | 3 | – |
| `int y = 7;` | 3 | 7 |
| `x = y;` | 7 | 7 |
| `y = x;` | 7 | 7 |

The 3 was destroyed on the third line. By the time `y = x;` runs, there's no 3 left to copy. Both end up 7.

The fix is somewhere to keep the 3 while you overwrite it:

```java
int temp = x;    // temp: 3
x = y;           // x: 7
y = temp;        // y: 3
```

Trace tables feel slow. They're the fastest reliable way to answer a "what is printed?" question, and every
trace you do this year — loops, objects, arrays — is this table with more rows.

## Vocabulary

| term | what it means |
|---|---|
| variable | A named place holding one value. |
| type | What kind of value a variable can hold: `int`, `double`, `boolean`, `String`… |
| primitive type | A basic type built into Java: `int`, `double`, `boolean` (and others not on the exam). |
| declaration | Creating a variable: `int score;` |
| assignment | Storing a value in it: `score = 12;` |
| initialise | Give a variable its first value. |
| constant | A `final` variable: assigned once, never changed. |
| trace table | A table of every variable's value after each line. |

## Common Mistakes

**Putting a decimal into an `int`.**

```java
int marks = 9.5;
```

```
error: incompatible types: possible lossy conversion from double to int
```

"Lossy" means the `.5` would be lost. Java won't do that silently. Use a `double`, or see lesson 4.

**Reading a variable before giving it a value.**

```java
int total;
System.out.println(total);
```

```
error: variable total might not have been initialized
```

**Reading `=` as "equals".** `x = y;` doesn't say they're equal — it copies `y`'s value into `x`, once. If
`y` changes later, `x` doesn't follow.

**Quotes around `true`.** `boolean done = "true";` doesn't compile: `"true"` is a `String`, not a `boolean`.

**Declaring the same variable twice.** `int score = 5;` and later `int score = 6;` in the same method is
`variable score is already defined`. The second time, leave off the type: `score = 6;`.

## Where This Shows Up

Every program from here on uses variables. Lesson 3 combines them in expressions, and lesson 4 shows what
happens when an `int` and a `double` meet. Trace tables come back the moment there are loops (lesson 14),
where a variable changes many times and the table is the only way to keep up.

On the exam, many multiple-choice questions come down to a careful trace table, and a common wrong answer
is a value someone forgot had changed.

## Key Takeaways

- A variable holds one value of one type. A new value replaces the old one completely.
- `int` holds whole numbers, `double` numbers with a decimal part, `boolean` only `true` or `false`.
- `x = y;` copies `y`'s value into `x`. It doesn't link them.
- `final` makes a constant: assigned once, never changed.
- A trace table — a column per variable, a row per line — is how you predict code exactly.

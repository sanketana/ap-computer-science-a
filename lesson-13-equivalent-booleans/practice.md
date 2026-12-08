# Practice — Equivalent Boolean Expressions

Two projects for when `LeapYear.java` shows both versions agreeing, and there's time left. Take either one.

## Practice Projects

### 1. Are they the same?

Loops arrive next lesson, so this one checks every row the long way — and that's the point: you'll see
exactly how many rows there are.

Write `Equivalence.java` with two methods, each taking three `boolean`s and returning a `boolean`:

```java
public static boolean left(boolean a, boolean b, boolean c)     // returns !(a || b) && c
public static boolean right(boolean a, boolean b, boolean c)    // returns !a && !b && c
```

Then a method `row(boolean a, boolean b, boolean c)` that prints one row of the truth table — the three
inputs, both results, and whether they agree — and **returns** `true` if they agree. `main` calls `row` once
for each of the eight combinations, and finishes by printing `equivalent: true` or `equivalent: false`,
worked out from the eight returned values with `&&`.

**The stretch:** change `right` to each of these in turn and run it again. Which ones are equivalent to
`left`? For each one that isn't, which row is the counterexample?

```
!(a || b || !c)
!a || !b && c
!(a || b) || c
```

**Done when:** the program prints eight rows and `equivalent: true` for the original pair, and you have a
counterexample row written down for every rewrite in the stretch that isn't equivalent.

### 2. The login check

Write `Login.java`. It stores one username in a `final String` and asks the user to type theirs with
`nextLine()`. If they match, it says welcome back; if not, it says the name wasn't found.

First write the check with `==` and run it, typing the stored name exactly. Write down what happens and why.
Then fix it with `equals`.

**The stretch:** when the name isn't found, use `compareTo` (lesson 9) to say whether the typed name comes
before or after the stored one alphabetically.

**Done when:** typing the stored name exactly prints the welcome with `equals`, the `==` version fails on the
same input, and two wrong names — one before, one after — each give the right "before" or "after" message.

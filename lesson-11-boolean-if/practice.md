# Practice — Boolean Expressions and if

Two projects for when the Voting Bot handles every kind of age, and there's time left. Take either one.

## Practice Projects

### 1. How many solutions?

A quadratic equation `ax² + bx + c = 0` has two real solutions when its discriminant `b² - 4ac` is positive,
one when it's zero, and none when it's negative.

Write `QuadraticSolutions.java` with a method that **returns** how many real solutions there are:

```java
public static int solutions(int a, int b, int c)
```

`main` calls it with `(1, 0, -1)`, `(1, 0, 0)`, `(1, 0, 1)` and `(1, -3, 2)` and prints each answer.

**The stretch:** if `a` is `0`, it isn't a quadratic at all; return `-1`. Add that branch, and work out
before you run it why it has to come before every other check. Try `(0, 2, 1)` with the new branch at the
bottom instead to find out.

**Done when:** the four calls print `2`, `1`, `0` and `2`, the method has no `println`, and the comment above
it says what `-1` means.

### 2. The email checker decides

In lesson 9 you printed where `indexOf` found the `@` and the `.` and judged the address yourself. Now the
program judges it. Write `EmailChecker.java` with:

```java
public static boolean isSensible(String email)
```

It returns `true` only if the address has an `@` that isn't the first character, and a `.` somewhere after
the `@` with at least one character between them. Use `indexOf` and `substring` from lesson 9.

**The stretch:** an address ending in a dot, like `asha@school.`, isn't sensible either. Add the check
without breaking the other four.

**Done when:** `asha.rao@school.org` gives `true`, and `asha.rao.school.org`, `asha@school` and `@.` all
give `false` — the four addresses from lesson 9 — and `asha@.org` gives `false` too.

# Practice — Nested ifs and Compound Booleans

Two projects for when `ReportCard.java` passes every boundary test, and there's time left. Take either one.

## Practice Projects

### 1. Does it fit?

Three side lengths make a triangle only if each pair of sides adds up to more than the third: 3, 4, 5 is a
triangle; 1, 2, 3 is not.

Write `TriangleFit.java` with two methods that **return** a `boolean`:

```java
public static boolean isTriangle(int a, int b, int c)
public static boolean fits(int a1, int b1, int c1, int a2, int b2, int c2)
```

`fits` says whether triangle 1 fits inside triangle 2: both must be real triangles, and each side of the
first must be no longer than the matching side of the second. **Precondition:** each triangle's sides are
given shortest first. Write that in a `/** */` comment above `fits`.

**The stretch:** write each method's body as a single `return` statement, with no `if` at all.

**Done when:** `fits(1, 1, 1, 2, 2, 2)` and `fits(3, 4, 5, 4, 5, 6)` are `true`; `fits(2, 3, 4, 2, 3, 3)` and
`fits(1, 2, 3, 5, 5, 5)` are `false`; and you can say which rule each `false` broke.

### 2. The cinema ticket

Write `CinemaTicket.java` with a method that **returns** a ticket price in rupees:

```java
public static int price(int age, int day, boolean student)
```

`day` is 1 for Monday up to 7 for Sunday. The rules:

- Every ticket on a Tuesday is 100, whoever you are.
- Otherwise, children under 12 and adults of 65 and over pay 120.
- Otherwise, students pay 150 on a weekday.
- Otherwise, a weekend ticket (Saturday or Sunday) is 250, and a weekday ticket is 200.

Before writing any code, make a table of seven test cases — one for each rule, plus a student at the weekend
and a pensioner on a Tuesday — with the price you expect.

**The stretch:** the manager adds a rule: on a Sunday, children go free. Where in your method does it go, and
which of your test cases change?

**Done when:** all seven of your test cases print the price in your table, and the method has no `println`.

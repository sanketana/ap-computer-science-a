# Homework — Lesson 11

## 1. Grade Checker

Write `GradeChecker.java` with a method that **returns** the letter grade for a mark out of 100:

```java
public static String grade(int mark)
```

| mark | grade |
|---|---|
| 90 to 100 | `"A"` |
| 80 to 89 | `"B"` |
| 70 to 79 | `"C"` |
| 60 to 69 | `"D"` |
| 0 to 59 | `"F"` |
| below 0, or above 100 | `"invalid"` |

`main` reads a mark with a `Scanner` and prints `Grade: ` followed by what `grade` returns. `grade` itself
contains no `println`.

Before you run anything, write down what `grade` should return for each of these:

```
100   90   89   60   59   0   -10   150
```

Then run your program eight times, once for each, and tick off your list. If one is wrong, find which
condition caught it.

## 2. Why the order?

In one or two sentences: why do the `"invalid"` checks have to come before the `"A"` check? Try it the other
way round with `150` to see.

## 3. Stretch — no magic numbers

The numbers 90, 80, 70 and 60 each appear once in your chain, and if the school changes its boundaries,
someone has to find them. Make each one a `final` constant at the top of the class — `A_MIN`, `B_MIN` and so
on — and use the names in the chain. Then change `A_MIN` to `85` and check that `88` is now an A.

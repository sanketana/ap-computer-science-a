# Homework — Lesson 6

## 1. Two of everything

Your `Calculator.java` has five methods that work on `int`s. Add a `double` version of each — same name,
`double` parameters, returning a `double`. Keep the `int` versions.

Before you run anything, write down which version each of these calls, and what it returns:

```java
add(7, 2)
add(7.0, 2.0)
divide(7, 2)
divide(7.0, 2)
add(1, 2.5)
```

Then add the five calls to `main`, print them, and check your answers.

## 2. Stretch — max3

Here is a method that returns the larger of two `int`s. It uses `if`, which arrives in lesson 11 — copy it
in as it is:

```java
public static int max(int a, int b) {
    if (a > b) {
        return a;
    }
    return b;
}
```

Write `max3(int a, int b, int c)`, which returns the largest of three numbers. The catch: its body is one
line, and the only thing it may call is `max`. No `if` of your own.

Test it with `(4, 9, 2)`, `(9, 9, 2)` and `(-5, -1, -3)`.

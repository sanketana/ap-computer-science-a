# Homework — Lesson 5

## 1. Three contracts

Here are three method headers. You won't write their code — you'll write their documentation. For each
one, write a `/** */` comment with:

- one sentence saying what the method does,
- a **Precondition:** line — what the caller must make true,
- a **Postcondition:** line — what the method returns.

```java
public static double average(int a, int b, int c)

public static String initials(String first, String last)

public static int splitShare(int totalCents, int people)
```

Think about what could go wrong with each one if it were called carelessly. For `initials`, what if a name
is empty? For `splitShare`, what if `people` is `0`?

## 2. Stretch — a surprising precondition

Open the Java Quick Reference from AP Central (the link is in this lesson's resources). Find one method
whose precondition — written or implied — surprised you, or that you'd have got wrong. Write down the
method, the precondition, and one line of code that would break it.

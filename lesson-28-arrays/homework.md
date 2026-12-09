# Homework — Lesson 28

## 1. Max Min Finder

Write `MaxMinFinder.java` with three `static` methods that **return** their answers:

```java
/** Returns the largest value. Precondition: arr.length > 0. */
public static int max(int[] arr)

/** Returns the smallest value. Precondition: arr.length > 0. */
public static int min(int[] arr)

/** Returns the values in square brackets, separated by ", ": {3, 1} gives "[3, 1]", and {} gives "[]". */
public static String toText(int[] arr)
```

In `main`, test them on `{34, 12, 56, 78, 21, 45, 89, 67}`, on `{-4, -9, -1}`, on `{7}`, and `toText` on an
empty array, `new int[0]`. Before running, write down what each call should return.

## 2. Arrays are objects — three predictions

Write down what each snippet prints **before** you run it. Then put all three in one `main` and check.

```java
int[] a = {1, 2, 3};
int[] b = a;
b[0] = 99;
System.out.println(a[0] + " " + b[0]);
```

```java
String[] names = new String[3];
names[1] = "Ravi";
System.out.println(names[0] + " " + names[1] + " " + names.length);
```

```java
double[] d = {2.5, 4.0, 1.5};
int last = d.length - 1;
System.out.println(last + " " + d[last] + " " + d[d.length / 2]);
```

For each one you got wrong, write the rule in your error log.

## 3. Stretch — the second-highest value, in one pass

Write `secondHighest(int[] arr)`, which returns the second-highest **different** value: for
`{5, 9, 9, 3}` it returns 5, because the two 9s are the same value. The precondition: `arr` holds at least two
different values.

Do it in **one** loop through the array — no sorting, and no second pass to find the maximum first. Keep two
variables, the highest so far and the second highest so far, and decide what happens to both when a new value
is bigger than the highest, equal to it, or in between.

Test it on `{34, 12, 56, 78, 21, 45, 89, 67}` (78), `{5, 9, 9, 3}` (5), `{9, 5}` (5), `{-2, -8, -2, -5}` (−5) and
`{4, 4, 1}` (1).

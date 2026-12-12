# Homework — Lesson 32

## 1. Remove duplicates

Write `Dedupe.java` with

```java
public static int removeDuplicates(ArrayList<Integer> list)
```

It keeps the **first** copy of every value, removes every later copy from `list` itself, and returns how many
it removed. The order of what's left doesn't change.

```
[3, 1, 3, 2, 1, 3]       ->  returns 3, list is [3, 1, 2]
[5, 5, 5, 5]             ->  returns 3, list is [5]
[1000, 7, 1000, -2, 7]   ->  returns 2, list is [1000, 7, -2]
[]                       ->  returns 0, list is []
```

- For each element, look at every element **after** it and remove the ones equal to it. You're removing
  while you walk — choose your loop direction on purpose.
- Store the value you're comparing against in an `int` first: `int value = list.get(i);`. Then compare
  `list.get(j) == value`, which compares two numbers.
- Write a helper that turns an `int[]` into an `ArrayList<Integer>`, so each test is one line.

Test all four lists above. The third one matters: check your answer on it.

## 2. If loading was cut in class

If your `StudentRoster` started from a hard-coded list, add `loadFrom(String fileName)` now: skip the count
line, then read each `name,mark` line into a new `Student`. `main` should print `8 students`, and everything
else should come out as before.

## 3. Stretch — merge two sorted lists

Write

```java
public static ArrayList<Integer> merge(ArrayList<Integer> a, ArrayList<Integer> b)
```

`a` and `b` are each in ascending order. Return **one new list**, in ascending order, holding every element of
both — without sorting, and without changing `a` or `b`. Keep an index into each list; each time, take the
smaller of the two elements they point at.

```
merge([1, 4, 9], [2, 4, 10, 12])   ->  [1, 2, 4, 4, 9, 10, 12]
merge([], [2, 4, 10, 12])          ->  [2, 4, 10, 12]
merge([5, 6], [1, 2])              ->  [1, 2, 5, 6]
```

When one list runs out, what's left of the other still has to go on the end.

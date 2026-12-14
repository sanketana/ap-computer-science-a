# Homework — Lesson 37

## 1. Value Checker

Write `ValueChecker.java`. It holds this array, in which 56 appears three times:

```java
int[] numbers = {34, 12, 56, 78, 21, 56, 89, 56};
```

and three methods:

```java
public static int indexOf(int[] data, int target)        // the first index of target, or -1
public static int lastIndexOf(int[] data, int target)    // the LAST index of target, or -1
public static boolean contains(int[] data, int target)   // true if target is anywhere in data
```

and, for the stretch, `allIndexesOf` (below). Write `contains` in one line, by calling `indexOf`.

There are two ways to write `lastIndexOf`. One walks from the front and remembers the most recent match it has
seen; the other walks from the back and returns the first match it meets. Write the one that looks at fewer
elements, and say in a comment why it does.

`main` asks for a value with a `Scanner` and prints what it found:

```
Enter a value to check: 56
56 is there: first at 2, last at 7
```

```
Enter a value to check: 7
7 is not there
```

Test it with 56, with 12 (first and last are the same), with 34 and with 7.

## 2. Binary search by hand

✏️ On paper, with no computer, trace binary search (the version on the concepts page) on this sorted array:

```
index   0   1   2   3   4   5   6   7   8   9
data    4   9  15  22  30  37  41  56  63  70
```

For each of the four targets **56**, **4**, **33** and **70**, fill in one row per pass — `low`, `high`, `mid`,
`data[mid]` — and then write what the method returns and how many elements it looked at. For 33, also write
where `low` ends up, and what that number means for the array.

Then check: add a `System.out.println` of `low`, `high` and `mid` inside the loop of your `Search.java` from
class, and run the four searches. Every row should match yours.

## 3. Stretch — every match

Add

```java
public static ArrayList<Integer> allIndexesOf(int[] data, int target)
```

which returns **every** index where `target` appears, in order — `[2, 5, 7]` for 56, and an empty list for 7.
Change `main` to print it as well:

```
56 is there: first at 2, last at 7, all at [2, 5, 7]
```

Then answer in a sentence: could binary search find all three 56s, if the array were sorted first? Where would
they be?

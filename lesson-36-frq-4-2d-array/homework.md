# Homework — Lesson 36

## 1. The Unit 4 practice set

Twelve questions in the exam's format, on everything in Unit 4 so far: arrays, text files, `ArrayList` and 2D
arrays. (Searching, sorting and recursion come in the next four lessons, and in the summative.) Set a timer for
**25 minutes** and work on paper, with no compiler — just like the exam. Write an answer letter for every
question, even if you have to guess (and mark the guesses). Code that isn't inside a class runs inside a
`main`, with `java.util.ArrayList`, `java.util.Scanner`, `java.io.File` and `java.io.IOException` imported.

### Question 1

```java
int[] a = new int[4];
String[] s = new String[2];
System.out.println(a[3] + " " + s[1]);
```

What is printed?

A. `0 null`
B. `null null`
C. Nothing: an `ArrayIndexOutOfBoundsException` is thrown.
D. Nothing: the code does not compile, because the arrays were never filled.

### Question 2

```java
int[] nums = {3, 5, 7};
for (int n : nums) {
    n = n * 2;
}
for (int i = 0; i < nums.length; i++) {
    nums[i] += 1;
}
System.out.println(nums[0] + " " + nums[2]);
```

What is printed?

A. `7 15`  B. `4 8`  C. `6 14`  D. `3 7`

### Question 3

The code below was meant to shift every element one place to the right.

```java
int[] a = {1, 2, 3, 4, 5};
for (int i = 1; i < a.length; i++) {
    a[i] = a[i - 1];
}
for (int v : a) {
    System.out.print(v + " ");
}
```

What is printed?

A. `2 3 4 5 5`
B. `1 1 2 3 4`
C. `1 1 1 1 1`
D. Nothing: an `ArrayIndexOutOfBoundsException` is thrown.

### Question 4

```java
int[] temps = {-4, -9, -2, -7};
int max = 0;
for (int t : temps) {
    if (t > max) {
        max = t;
    }
}
System.out.println(max);
```

What is printed?

A. `-2`  B. `-9`  C. `-4`  D. `0`

### Question 5

The file `data.txt` holds these four lines:

```
3
Ana 12
Bo 7
Cy 20
```

```java
Scanner in = new Scanner(new File("data.txt"));
int n = in.nextInt();
String first = in.nextLine();
System.out.println(n + "[" + first + "]");
```

What is printed?

A. `3[Ana 12]`
B. `3[]`
C. `3[Ana]`
D. Nothing: an `InputMismatchException` is thrown.

### Question 6

```java
String result = Integer.parseInt("12") + Integer.parseInt("3") + "4";
System.out.println(result);
```

What is printed?

A. `154`  B. `1234`  C. `19`  D. `15 4`

### Question 7

```java
ArrayList<String> words = new ArrayList<String>();
words.add("cat");
words.add("dog");
words.add(1, "eel");
words.set(2, "fox");
words.remove(0);
System.out.println(words);
```

What is printed?

A. `[eel, fox, dog]`  B. `[dog, fox]`  C. `[eel, fox]`  D. `[cat, eel, fox]`

### Question 8

The code below was meant to remove every mark below 50.

```java
ArrayList<Integer> marks = new ArrayList<Integer>();
marks.add(40);
marks.add(35);
marks.add(80);
marks.add(20);
marks.add(90);
for (int i = 0; i < marks.size(); i++) {
    if (marks.get(i) < 50) {
        marks.remove(i);
    }
}
System.out.println(marks);
```

What is printed?

A. `[80, 90]`
B. `[35, 80, 20, 90]`
C. Nothing: an `IndexOutOfBoundsException` is thrown.
D. `[35, 80, 90]`

### Question 9

```java
int[][] g = new int[3][5];
g[2][4] = 7;
System.out.println(g.length + " " + g[0].length + " " + g[1][4]);
```

What is printed?

A. `3 5 0`  B. `5 3 0`  C. `3 5 7`  D. `2 4 0`

### Question 10

```java
int[][] m = {{1, 2, 3}, {4, 5, 6}};
String s = "";
for (int c = m[0].length - 1; c >= 0; c--) {
    for (int r = 0; r < m.length; r++) {
        s += m[r][c];
    }
}
System.out.println(s);
```

What is printed?

A. `654321`  B. `362514`  C. `321654`  D. `142536`

### Question 11

```java
public static boolean isInside(int[][] g, int r, int c) {
    return r >= 0 && r < g.length && c >= 0 && c < g[0].length;
}
```

```java
int[][] g = {{1, 0, 1}, {0, 1, 0}, {1, 1, 1}};
int r = 2;
int c = 0;
int count = 0;
if (isInside(g, r - 1, c) && g[r - 1][c] == 1) { count++; }
if (isInside(g, r + 1, c) && g[r + 1][c] == 1) { count++; }
if (isInside(g, r, c - 1) && g[r][c - 1] == 1) { count++; }
if (isInside(g, r, c + 1) && g[r][c + 1] == 1) { count++; }
System.out.println(count);
```

What is printed?

A. `2`
B. `3`
C. `1`
D. Nothing: an `ArrayIndexOutOfBoundsException` is thrown.

### Question 12

A fitness app records each user's exact location every minute. The only feature that uses it shows the user
their weekly step count. Which change best protects the users?

A. Record only the step count, since the feature doesn't need the location.
B. Keep recording the location, but store it in a `private` instance variable.
C. Record the location every hour instead of every minute.
D. Keep the location, but show it only to the user it belongs to.

## 2. Mark it and log it

Mark your answers against the key your teacher sends. Every wrong answer — and every guess, even a lucky
one — gets a row in the error log: the question, the topic (for example "4.10 removing while traversing"), and
**why** you got it wrong, as a rule you'd tell someone else ("after `remove(i)`, the next element slides into
index `i`"). Then look back at your lesson 20 and 26 rows: is any reason the same?

## 3. Stretch — a second FRQ 4, under time

Set a timer for **22 minutes**. Write the method in a plain text editor, with no autocomplete and no compiling,
and run the FRQ 4 checklist from the concepts page before you stop.

> **Warehouse**
>
> The `Crate` class represents one crate on a warehouse shelf. A partial definition is shown.
>
> ```java
> public class Crate
> {
>     /** Returns the name of what the crate holds */
>     public String getItem()
>     { /* implementation not shown */ }
>
>     /** Returns the crate's weight in kilograms, a positive integer */
>     public int getWeight()
>     { /* implementation not shown */ }
>
>     /* There may be instance variables, constructors, and methods that are not shown. */
> }
> ```
>
> The `Warehouse` class keeps its crates in a 2D array, one crate in every place on the shelves. A partial
> definition is shown.
>
> ```java
> public class Warehouse
> {
>     /** The crates; contains no null elements, and has at least one row and one column */
>     private Crate[][] shelves;
>
>     /**
>      * Returns the index of the column whose crates have the greatest total weight.
>      * If two or more columns share the greatest total, returns the smallest of their indexes.
>      * Postcondition: shelves is unchanged.
>      */
>     public int heaviestColumn()
>     { /* to be implemented */ }
>
>     /* There may be instance variables, constructors, and methods that are not shown. */
> }
> ```
>
> When an element of `shelves` is accessed, the first index is the row and the second is the column.
>
> For example, suppose `shelves` holds crates with these weights:
>
> | | column 0 | column 1 | column 2 | column 3 |
> |---|---|---|---|---|
> | **row 0** | 2 | 3 | 6 | 5 |
> | **row 1** | 4 | 5 | 4 | 6 |
> | **row 2** | 1 | 2 | 3 | 2 |
>
> The column totals are 7, 10, 13 and 13. Columns 2 and 3 share the greatest total, so `heaviestColumn()`
> returns `2`.
>
> Write the `Warehouse` method `heaviestColumn`.

When the timer stops, write down how long you took. Then make it run: write a small `Crate` class (a
constructor, the two accessors) and a `Warehouse` class with a constructor that takes the 2D array, and your
`heaviestColumn`. In `main`, build the example and print what `heaviestColumn()` returns. Then test it on a
single crate, and on a grid where every column weighs the same. Bring the timed answer to the next lesson to
mark it against the 6-point guide.

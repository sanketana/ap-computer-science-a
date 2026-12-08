# Homework — Lesson 10

## 1. The Unit 1 practice set

Twelve questions in the exam's format. Set a timer for **25 minutes** and work on paper, with no
compiler — just like the exam. Write an answer letter for every question, even if you have to guess (and
mark the guesses).

`Rectangle` is the class from lesson 8: `new Rectangle(w, h)`, `getWidth()`, `getArea()`, `setWidth(w)`,
`setHeight(h)`, and printing one shows `w x h`.

### Question 1

What is printed?

```java
System.out.println("Say \"hi\"\\n");
```

A. `Say "hi"` followed by a blank line  B. `Say \"hi\"\n`  C. `Say "hi"\n`  D. `Say "hi"\\n`

### Question 2

What is printed?

```java
int x = 10;
x -= 3;
x *= 2;
x %= 5;
x++;
System.out.println(x);
```

A. `3`  B. `4`  C. `5`  D. `15`

### Question 3

What is printed?

```java
int total = 17;
int n = 4;
double avg = total / n;
System.out.println(avg);
```

A. `4.0`  B. `4.25`  C. `4`  D. `5.0`

### Question 4

What is printed?

```java
int big = Integer.MAX_VALUE;
big = big + 2;
System.out.println(big);
```

A. `2147483649`  B. `-2147483648`  C. An `ArithmeticException` is thrown.  D. `-2147483647`

### Question 5

Which line does **not** compile?

A. `double d = 5;`  B. `int k = 5.0;`  C. `double e = 5 / 2;`  D. `int m = (int) 5.9;`

### Question 6

What is printed?

```java
public static int f(int a, int b) {
    return a * 10 + b;
}
// in main:
System.out.println(f(f(1, 2), 3));
```

A. `15`  B. `123`  C. `1213`  D. `12`

### Question 7

What is printed?

```java
public static String kind(int x) {
    return "int";
}

public static String kind(double x) {
    return "double";
}
// in main:
System.out.println(kind(5 / 2) + " " + kind(5 / 2.0));
```

A. `double double`  B. `int int`  C. `int double`  D. `double int`

### Question 8

What is printed?

```java
System.out.println(Math.pow(2, 3) + Math.abs(-2));
```

A. `10`  B. `8.02`  C. `6.0`  D. `10.0`

### Question 9

What is printed?

```java
Rectangle a = new Rectangle(2, 2);
Rectangle b = null;
b = a;
a = null;
System.out.println(b.getArea());
```

A. `4`  B. `null`  C. A `NullPointerException` is thrown.  D. `0`

### Question 10

What is printed?

```java
String w = "keyboard";
String t = w.substring(3) + w.substring(0, 3);
System.out.println(t);
```

A. `keyboard`  B. `oardkey`  C. `boardkey`  D. `boardke`

### Question 11

What is printed?

```java
String a = "java";
String b = a.substring(0, 2) + "va";
System.out.println(a.equals(b) + " " + a.indexOf("v") + " " + b.length());
```

A. `false 2 4`  B. `true 2 4`  C. `true 3 4`  D. `true 2 3`

### Question 12

After this code runs, how many `Rectangle` objects have been created?

```java
Rectangle a = new Rectangle(1, 2);
Rectangle b = a;
Rectangle c = new Rectangle(1, 2);
Rectangle d = c;
```

A. 4  B. 1  C. 3  D. 2

## 2. Mark it and log it

When the timer's done, mark your answers against the key your teacher gives you. For every miss, and
every guess that came out right, add a row to your error log: the question, the topic, your answer, the
right answer, **why** you went wrong, and the rule to remember.

Then look down the "why" column. If the same reason appears twice, write it at the top of the log.

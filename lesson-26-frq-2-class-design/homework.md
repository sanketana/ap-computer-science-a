# Homework — Lesson 26

## 1. The Unit 3 practice set

Twelve questions in the exam's format. Set a timer for **25 minutes** and work on paper, with no compiler —
just like the exam. Write an answer letter for every question, even if you have to guess (and mark the
guesses). Code that isn't inside a class runs inside a `main` in another class.

### Question 1

```java
public class Lamp {
    private boolean on;

    public Lamp() {
        on = false;
    }

    public void toggle() {
        on = !on;
    }

    public boolean isOn() {
        return on;
    }
}
```

A different class has `Lamp desk = new Lamp();`. Which of these statements, written in that class, compiles?

A. `desk.on = true;`
B. `boolean b = desk.isOn;`
C. `if (desk.isOn()) { desk.toggle(); }`
D. `Lamp.toggle();`

### Question 2

```java
public class Plant {
    private String name;
    private int height;

    public Plant(String name, int h) {
        name = name;
        height = h;
    }

    public String toString() {
        return name + " " + height;
    }
}
```

What does `System.out.println(new Plant("Fern", 30));` print?

A. `Fern 30`  B. `null 30`  C. `null 0`  D. `Fern 0`

### Question 3

```java
public class Jar {
    private int cookies;

    public Jar(int c) {
        cookies = c;
    }

    public boolean take(int n) {
        if (n <= cookies) {
            cookies -= n;
            return true;
        }
        return false;
    }

    public int getCookies() {
        return cookies;
    }
}
```

What is printed?

```java
Jar j = new Jar(10);
j.take(4);
boolean ok = j.take(7);
j.take(6);
System.out.println(ok + " " + j.getCookies());
```

A. `false 6`  B. `true -7`  C. `true 0`  D. `false 0`

### Question 4

```java
public class Rect {
    private int w;
    private int h;

    public Rect(int w, int h) {
        this.w = w;
        this.h = h;
    }

    public int area() {
        return w * h;
    }

    public void grow(int d) {
        w += d;
        h += d;
    }
}
```

What is printed?

```java
Rect r = new Rect(2, 3);
r.grow(1);
int a = r.area();
r.grow(1);
System.out.println(a + " " + r.area());
```

A. `12 20`  B. `20 20`  C. `6 12`  D. `12 12`

### Questions 5 to 7 use this class.

```java
public class Counter {
    private int count;

    public Counter() {
        count = 0;
    }

    public void increment() {
        count++;
    }

    public int getCount() {
        return count;
    }
}
```

### Question 5

What is printed?

```java
Counter a = new Counter();
Counter b = a;
a.increment();
b.increment();
Counter c = new Counter();
c.increment();
System.out.println(a.getCount() + " " + b.getCount() + " " + c.getCount());
```

A. `1 1 1`  B. `1 2 1`  C. `2 2 1`  D. `2 2 2`

### Question 6

```java
public static void reset(Counter c) {
    c.increment();
    c = new Counter();
    c.increment();
}
```

What is printed?

```java
Counter k = new Counter();
k.increment();
reset(k);
System.out.println(k.getCount());
```

A. `1`  B. `2`  C. `3`  D. `0`

### Question 7

```java
public static Counter bigger(Counter x, Counter y) {
    if (x.getCount() > y.getCount()) {
        return x;
    }
    return y;
}
```

What is printed?

```java
Counter p = new Counter();
Counter q = new Counter();
p.increment();
Counter r = bigger(p, q);
r.increment();
System.out.println(p.getCount() + " " + q.getCount() + " " + (r == p));
```

A. `1 0 false`  B. `2 0 false`  C. `1 1 false`  D. `2 0 true`

### Questions 8 and 9 use this class.

```java
public class Ticket {
    private static int sold = 0;
    private int seat;

    public Ticket() {
        sold++;
        seat = sold * 10;
    }

    public int getSeat() {
        return seat;
    }

    public static int getSold() {
        return sold;
    }
}
```

### Question 8

What is printed?

```java
Ticket t1 = new Ticket();
Ticket t2 = new Ticket();
Ticket t3 = t2;
System.out.println(t1.getSeat() + " " + t3.getSeat() + " " + Ticket.getSold());
```

A. `10 20 2`  B. `10 20 3`  C. `10 10 2`  D. `20 20 2`

### Question 9

Which of these methods could be added to `Ticket` and compile?

A. `public static int nextSeat() { return seat + 10; }`
B. `public static void reset() { sold = 0; }`
C. `public static int mySeat() { return this.seat; }`
D. `public static int doubled() { return getSeat() * 2; }`

### Question 10

```java
public class Score {
    private int total = 0;

    public void add(int points) {
        int total = this.total + points;
        if (total > 10) {
            total = 10;
        }
    }

    public void addTo(int points) {
        total = total + points;
    }

    public int getTotal() {
        return total;
    }
}
```

What is printed?

```java
Score s = new Score();
s.add(4);
s.addTo(5);
s.add(7);
s.addTo(3);
System.out.println(s.getTotal());
```

A. `13`  B. `19`  C. `8`  D. `0`

### Question 11

```java
public class Dog {
    private String name;
    private int age;

    public Dog(String name, int age) {
        this.name = name;
        age = this.age;
    }

    public String toString() {
        return name + " (" + age + ")";
    }
}
```

What does `System.out.println(new Dog("Bruno", 4));` print?

A. `Bruno (4)`  B. `null (0)`  C. Nothing: the class does not compile.  D. `Bruno (0)`

### Question 12

A school's sign-up app has a `Student` class with the instance variable `private boolean isBoy;`, and its
sign-up form offers exactly two choices for it. Which change best deals with the students this design leaves
out?

A. Replace it with a `String` the student fills in for themselves — or remove it, if nothing in the app needs it.
B. Make `isBoy` `public`, so other classes can correct it when it's wrong.
C. Add a `static` count of how many students have `isBoy` set to `true`.
D. Store it as an `int`, 0 or 1, instead of a `boolean`.

## 2. Mark it and log it

Mark your answers against the key your teacher sends. Every wrong answer — and every guess, even a lucky
one — gets a row in the error log: the question, the topic (for example "3.6 aliasing"), and **why** you got
it wrong, as a rule you'd tell someone else ("a parameter that's given a new object no longer points at the
caller's object"). Then compare with your lesson 20 rows: is any reason the same?

## 3. Stretch — a second FRQ 2, under time

Set a timer for **22 minutes**. Write the class in a plain text editor, with no autocomplete and no compiling,
and run the class-writing checklist from the concepts page before you stop.

> **StreakCounter**
>
> The `StreakCounter` class, which you will write, keeps track of a daily habit, such as reading or practising
> an instrument. A `StreakCounter` is made with a `String` parameter, the name of the habit. At the start, the
> current streak and the best streak are both 0.
>
> The `logDay` method has one `boolean` parameter: `true` if the habit was done that day, `false` if not. If it
> was done, the current streak goes up by 1; if not, the current streak goes back to 0. Whenever the current
> streak is longer than the best streak so far, the best streak becomes the current streak. `logDay` returns
> the current streak after the update.
>
> The `getBest` method returns the longest streak so far.
>
> | Statement | Returns |
> |---|---|
> | `StreakCounter reading = new StreakCounter("reading");` | |
> | `reading.logDay(true);` | `1` |
> | `reading.logDay(true);` | `2` |
> | `reading.logDay(false);` | `0` |
> | `reading.getBest();` | `2` |
> | `reading.logDay(true);` | `1` |
> | `reading.logDay(true);` | `2` |
> | `reading.logDay(true);` | `3` |
> | `reading.getBest();` | `3` |
> | `StreakCounter piano = new StreakCounter("piano");` | |
> | `piano.logDay(false);` | `0` |
> | `piano.getBest();` | `0` |
>
> Write the complete `StreakCounter` class.

When the timer stops, write down how long you took. Then type it into VS Code, add a `main` that runs every
row of the table, and check each answer. Bring it to the next lesson to mark it against the 7-point guide.

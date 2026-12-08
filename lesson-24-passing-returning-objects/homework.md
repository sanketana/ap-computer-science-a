# Homework — Lesson 24

## 1. Eight trace drills

Every drill uses this class:

```java
public class Counter {
    private int value;

    public Counter(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public void increment() {
        value++;
    }
}
```

and these four methods:

```java
public static void bump(Counter c) {
    c.increment();
    c.increment();
}

public static void reset(Counter c) {
    c = new Counter(0);
    c.increment();
}

public static void bumpInt(int n) {
    n++;
}

public static Counter copy(Counter c) {
    return new Counter(c.getValue());
}
```

For each drill, draw boxes and arrows, then write down exactly what is printed. Work on paper, with no
compiler.

1. ```java
   Counter a = new Counter(5);
   Counter b = a;
   b.increment();
   System.out.println(a.getValue());
   ```
2. ```java
   Counter a = new Counter(5);
   Counter b = new Counter(5);
   b.increment();
   System.out.println(a.getValue() + " " + (a == b));
   ```
3. ```java
   Counter a = new Counter(0);
   bump(a);
   bump(a);
   System.out.println(a.getValue());
   ```
4. ```java
   Counter a = new Counter(9);
   reset(a);
   System.out.println(a.getValue());
   ```
5. ```java
   int x = 3;
   bumpInt(x);
   System.out.println(x);
   ```
6. ```java
   Counter a = new Counter(2);
   Counter b = copy(a);
   Counter d = a;
   b.increment();
   d.increment();
   d.increment();
   System.out.println(a.getValue() + " " + b.getValue());
   ```
7. ```java
   Counter a = new Counter(1);
   Counter b = new Counter(1);
   a = b;
   a.increment();
   System.out.println(b.getValue() + " " + (a == b));
   ```
   And: what happened to the Counter that `a` pointed at first?
8. ```java
   Counter a = null;
   Counter b = a;
   System.out.println(b == null);
   b = new Counter(4);
   System.out.println((a == null) + " " + b.getValue());
   ```

Then check: put `Counter` in `Counter.java` and the drills in the `main` of a file called `AliasDrills.java`,
and run it. For every drill you got wrong, write one sentence in your error log saying which arrow you drew
wrong.

## 2. Stretch — merge two accounts

Add to `BankAccount`:

```java
/** Returns a NEW account for both owners, holding both balances, with a's type.
 *  The money is moved, not copied: a and b are left with 0.
 *  Returns null if either is null, or if a and b are the same account. */
public static BankAccount merge(BankAccount a, BankAccount b)
```

For accounts Asha (500.0, Savings) and Ravi (120.0, Current), `merge` returns an account for
`"Asha & Ravi"` with 620.0, type Savings, and Asha's and Ravi's accounts both show 0.0 afterwards. This one
method does both things from today: it **returns a new object** and it **changes the objects it was given**.
Test the two `null` cases too.

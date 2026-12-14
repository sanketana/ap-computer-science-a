# Homework — Lesson 39

## 1. Tower of Hanoi

Three rods, A, B and C. On rod A sit `n` discs, the biggest at the bottom. Move them all to rod C, one disc at
a time, never putting a bigger disc on a smaller one.

The recursive idea: to move `n` discs from A to C, first move the top `n − 1` out of the way onto B; then move
the biggest disc from A to C; then move the `n − 1` from B onto C, on top of it. Moving `n − 1` discs is the
same problem, one disc smaller. Moving 0 discs is nothing at all.

```java
public static void hanoi(int n, String from, String spare, String to) {
    if (n > 0) {
        hanoi(n - 1, from, to, spare);
        System.out.println("Move disc " + n + " from " + from + " to " + to);
        hanoi(n - 1, spare, from, to);
    }
}
```

✏️ Before running anything, trace `hanoi(3, "A", "B", "C")` on paper:

1. Draw the calls as a tree: `hanoi(3, A, B, C)` at the top, its two calls below it, and so on down to the
   calls with `n = 0`. Write the parameters of every call — notice how `spare` and `to` swap places.
2. Write down the seven lines it prints, in order.
3. Mark which call prints each line.

Then put the method in `Hanoi.java` with a `main`, run it, and check your seven lines.

## 2. GCD and LCM

The **greatest common divisor** of two numbers is the biggest number that divides both: the GCD of 48 and 18
is 6. Euclid's method says: the GCD of `a` and `b` is the GCD of `b` and `a % b`, and the GCD of `a` and 0 is
`a`.

```java
public static int gcd(int a, int b) {
    if (b == 0) {
        return a;
    }
    return gcd(b, a % b);
}
```

✏️ Trace `gcd(48, 18)` as frames: one row per call, with `a`, `b`, `a % b`, and what the call returns. Then do
the same for `gcd(18, 48)`. What does the first call do when `a` is smaller than `b`?

Then write `GcdLcm.java` with `gcd` and

```java
public static int lcm(int a, int b)   // the least common multiple: the smallest number both divide
```

using the rule LCM = a × b ÷ GCD. Test it on 48 and 18 (144), 20 and 30 (60), and 17 and 11 (187). Then test it
on **50000 and 60000** (the answer is 300000) and on **0 and 0** (make it return 0). If either goes wrong,
find out why, and fix it — the order you multiply and divide in matters.

## 3. Stretch — how many moves?

Write

```java
public static int countMoves(int n)
```

which returns how many moves `hanoi` makes for `n` discs, **recursively and without printing anything**: moving
`n` discs is moving `n − 1`, plus one move, plus moving `n − 1` again. Print `countMoves` for 0 to 10, find the
pattern, and write it as a formula. If a monk moved one disc every second, how long would 64 discs take?

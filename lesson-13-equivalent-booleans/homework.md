# Homework — Lesson 13

## 1. Ten rewrites

Rewrite each condition so that it has **no `!` in front of brackets**. Use De Morgan's laws, and flip
comparisons where you need to. `a`, `b`, `c` and `done` are `boolean`s; `x`, `y`, `age` and `count` are
`int`s.

```
1.  !(a && b)
2.  !(a || b)
3.  !(x > 5)
4.  !(x == y)
5.  !(x < 0 || x > 100)
6.  !(age >= 18 && age < 60)
7.  !(done || count == 10)
8.  !(x != 3 && y != 3)
9.  !(!a || b)
10. !(a && (b || c))
```

Then check three of them — your choice, but include number 6 — in a small program: set the variables, and
print the original and your rewrite side by side. Try at least three values for each, including the boundary.

## 2. Stretch — catch the wrong rewrite

Each of these rewrites is wrong. For each, find one input that proves it — values for the variables that
make the original and the rewrite give different answers — and run it to check.

```
A.  !(x > 5 && y > 5)       rewritten as    x < 5 || y < 5
B.  !(a || b)               rewritten as    !a || !b
C.  !(x >= 1 && x <= 9)     rewritten as    x < 1 && x > 9
```

Then write the correct rewrite of each. One of the wrong ones is never true for any `x`. Which one, and why?

## 3. `==` or `equals` (if your teacher sets it)

Write down the five lines this prints. Then type it into a `main` and run it.

```java
String s = "cat";
String t = s;
String u = "ca";
u = u + "t";
System.out.println(s == t);
System.out.println(s == u);
System.out.println(s.equals(u));
System.out.println(!s.equals(u) || s == t);
t = "dog";
System.out.println(s);
```

For the last line: `t` and `s` were pointing at the same object. Did changing `t` change `s`? Draw the arrows
before and after `t = "dog";` to show why.

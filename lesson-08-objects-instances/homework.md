# Homework — Lesson 8

## 1. Five aliasing snippets

Each snippet uses the `Rectangle` class from this lesson's `code/` folder. For each one, draw the arrows
and write down what it prints — on paper first. Then paste each into a `main` in a file next to
`Rectangle.java`, run it, and mark yourself.

```java
// Snippet 1
Rectangle a = new Rectangle(2, 3);
Rectangle b = a;
b.setHeight(10);
System.out.println(a.getArea());
```

```java
// Snippet 2
Rectangle a = new Rectangle(2, 3);
Rectangle b = new Rectangle(2, 3);
b.setHeight(10);
System.out.println(a.getArea());
```

```java
// Snippet 3
Rectangle a = new Rectangle(2, 3);
Rectangle b = a;
b = new Rectangle(5, 5);
System.out.println(a.getArea() + " " + b.getArea());
```

```java
// Snippet 4
Rectangle a = new Rectangle(1, 1);
Rectangle b = a;
Rectangle c = b;
c.setWidth(4);
a.setHeight(3);
System.out.println(b);
```

```java
// Snippet 5
int x = 4;
int y = x;
y = 9;
Rectangle p = new Rectangle(x, x);
Rectangle q = p;
q.setWidth(y);
System.out.println(x + " " + p.getWidth());
```

For every one you got wrong, write one sentence on what you missed.

## 2. Stretch — where does it crash?

Assume each numbered line below runs on its own, straight after these two:

```java
Rectangle r = null;
Rectangle s = new Rectangle(3, 3);
```

```java
1.  System.out.println(r);
2.  System.out.println(r.getWidth());
3.  System.out.println(s == null);
4.  r = s;  System.out.println(r.getArea());
5.  s = r;  System.out.println(s.getArea());
```

Mark each line that throws a `NullPointerException`, and write what the others print.

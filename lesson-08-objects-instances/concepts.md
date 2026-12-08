# Objects: Instances of Classes

## The Idea

A **class** describes a kind of thing: what each one knows and what it can do. An **object** is one actual
thing made from that description. `Rectangle` is a class; a 4 by 5 rectangle is an object, and a 120 by 60
rectangle is another object of the same class.

You've used objects already. `Scanner input = new Scanner(System.in);` made a `Scanner` object, and every
String is an object. This lesson names what was going on, and shows the one thing about objects that
catches everyone out: a variable doesn't hold the object, only a way to find it.

## How It Works

**Creating an object.** `new` builds an object and runs the class's **constructor** with the arguments you
give it:

```java
Rectangle desk = new Rectangle(120, 60);     // width 120, height 60
```

The constructor's header in `Rectangle.java` is `public Rectangle(int w, int h)`: same name as the class, no
return type. Its documentation says `Precondition: w > 0 and h > 0`.

**Calling instance methods.** An instance method belongs to one object. Call it on that object with a dot:

```java
desk.getArea()          // 7200 — this desk's area
desk.setWidth(100);     // changes this desk only
```

Compare a static method: `Math.sqrt(16)` is called on the class `Math`. `desk.getArea()` is called on one
`Rectangle`, and the answer depends on which one.

**A variable holds a reference.** `desk` doesn't contain the rectangle. It contains a **reference** —
where the rectangle is. Picture an arrow from the variable to the object.

```java
Rectangle r1 = new Rectangle(4, 5);
Rectangle r2 = r1;            // copies the arrow, not the rectangle
r2.setWidth(10);
System.out.println(r1.getWidth());     // 10
```

There is only one rectangle here, with two names. That's called **aliasing**. A change made through `r2` is
a change to the object `r1` refers to.

**`==` compares references.** For objects, `==` asks "do these point at the same object?" — not "are they
the same size?"

```java
Rectangle r3 = new Rectangle(10, 5);
r1 == r2        // true: same object
r1 == r3        // false: two different objects, even with the same sizes
```

**`null`.** A reference variable can point at nothing. Its value is then `null`:

```java
Rectangle nothing = null;
System.out.println(nothing);          // prints null
nothing.getArea();                    // crashes: NullPointerException
```

Calling a method on `null` throws a `NullPointerException`: there's no object to run it on.

## Worked Example

Trace this, drawing an arrow for each variable:

```java
Rectangle a = new Rectangle(2, 3);    // a -> [2 x 3]
Rectangle b = a;                      // a, b -> [2 x 3]
b.setHeight(10);                      // a, b -> [2 x 10]
b = new Rectangle(5, 5);              // a -> [2 x 10]    b -> [5 x 5]
System.out.println(a.getArea() + " " + b.getArea());
```

It prints `20 25`.

- After line 2 there's one rectangle with two arrows.
- `b.setHeight(10)` changes that one rectangle, so `a` sees height 10 too.
- `b = new Rectangle(5, 5)` moves `b`'s arrow to a brand-new object. It doesn't touch the old one, and `a`
  still points at it.

The wrong turn is `6 25`: forgetting that `setHeight` changed the object `a` refers to.

## Vocabulary

| term | meaning |
|---|---|
| **class** | the description of a kind of object: its data and its methods |
| **object** / **instance** | one thing made from a class, with its own values |
| **`new`** | creates an object and calls its constructor |
| **constructor** | the code that sets up a new object; same name as the class |
| **reference** | what a class-type variable holds: where the object is |
| **aliasing** | two variables referring to the same object |
| **`null`** | a reference to no object |
| **instance method** | a method called on an object: `desk.getArea()` |
| **`NullPointerException`** | the crash when a method is called on `null` |

## Common Mistakes

**Thinking `=` copies an object.** `Rectangle r2 = r1;` makes `r2` refer to the same rectangle. To get a
second, separate rectangle, use `new`.

**Using `==` to compare contents.** `r1 == r3` is `false` for two different 4 by 5 rectangles. Compare what
you care about: `r1.getArea() == r3.getArea()`.

**Calling a method on `null`.** If a variable might be `null`, a method call on it will throw a
`NullPointerException`. The error names the method that couldn't run.

**Calling an instance method on the class.** `Rectangle.getArea()` doesn't compile — which rectangle? It
must be called on an object: `desk.getArea()`.

**Forgetting `new`.** `Rectangle desk = Rectangle(120, 60);` doesn't compile. The constructor is called
through `new`.

## Where This Shows Up

Aliasing is one of the exam's favourite multiple-choice traps, and it comes back in every unit: passing an
object to a method (lesson 24), arrays (lesson 28) and `ArrayList`s (lesson 31), which are objects holding
references to more objects. `null` and `NullPointerException` appear wherever a reference might point at
nothing.

In lesson 21 you write classes like `Rectangle` yourself. Until then, you use classes through their method
headers and documentation — which is exactly how the exam presents them.

## Key Takeaways

- A class is a blueprint; an object is one instance of it, made with `new`.
- A class-type variable holds a reference to an object, not the object itself.
- `b = a` makes `b` refer to the same object as `a`. A change through either shows up in both.
- For objects, `==` asks "same object?", not "same contents?"
- `null` refers to no object; calling a method on it throws a `NullPointerException`.

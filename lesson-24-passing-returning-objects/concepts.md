# Passing and Returning Objects

## The Idea

Two facts you already know, put together:

1. A method gets a **copy** of each argument (lesson 6). Change an `int` parameter and the caller's variable
   doesn't change.
2. An object variable holds a **reference** — an arrow to the object, not the object itself (lesson 8).

So when you pass an object to a method, the method gets a copy of the **arrow**. Now there are two arrows,
the caller's and the parameter, pointing at **one** object. Whatever the method does by following its arrow
happens to that one object, and the caller sees it. Whatever the method does to the arrow itself — pointing it
at a different object — happens only to the copy.

## How It Works

**Changing the object: the caller sees it.**

```java
public static void pay(Wallet from, Wallet to, int amount) {
    from.take(amount);     // follows the arrow: changes the caller's wallet
    to.add(amount);
}

Wallet mine = new Wallet(50);
Wallet yours = new Wallet(20);
pay(mine, yours, 15);      // mine now has 35, yours 35
```

**Reassigning the parameter: the caller sees nothing.**

```java
public static void replace(Wallet w) {
    w = new Wallet(100);   // moves the method's own arrow to a new wallet
}

replace(mine);             // mine still points at the wallet with 35
```

The new wallet exists only inside `replace`. When the method ends, nothing points at it, and it's gone.

**Returning an object.** A method can return a reference. What the caller gets is an arrow to:

- **one of the objects it was given** — an alias, not a copy:

  ```java
  BankAccount top = richest(asha, ravi, meera);   // top and meera now point at the same account
  top.deposit(1.0);                                // meera's balance changes
  ```

- **a new object** made with `new` inside the method — nothing else points at it yet;
- **`null`** — no object at all.

**`null` checks.** Calling a method on `null` throws a `NullPointerException`. When a reference might be
`null` — a parameter from someone else's code, or a method that returns `null` for "not found" — check first:

```java
BankAccount found = findOwner("Kiran", asha, ravi, meera);
if (found != null) {
    System.out.println(found.getBalance());
} else {
    System.out.println("No account for Kiran.");
}
```

A method that takes objects should check its own parameters the same way:

```java
public static boolean transfer(BankAccount from, BankAccount to, double amount) {
    if (from == null || to == null || from == to) {
        return false;
    }
    if (from.withdraw(amount)) {
        to.deposit(amount);
        return true;
    }
    return false;
}
```

**Private access inside the class.** `private` belongs to the class, not to one object. Code inside `Point`
can read another `Point`'s private fields: `other.x` is fine in `Point`'s own methods.

## Worked Example

What does this print?

```java
public static void bump(Counter c) {
    c.increment();
}

public static void reset(Counter c) {
    c = new Counter(0);
    c.increment();
}

// in main:
Counter a = new Counter(5);
Counter b = a;
bump(b);
reset(a);
System.out.println(a.getValue() + " " + b.getValue() + " " + (a == b));
```

Draw it. `a` and `b` point at one Counter holding 5. `bump(b)` copies the arrow into `c` and follows it: the
one Counter becomes 6. `reset(a)` copies the arrow into `c`, then points `c` at a new Counter and increments
that one to 1 — which nobody outside can see. `a` and `b` still point at the Counter holding 6.

It prints `6 6 true`.

## Vocabulary

| term | meaning |
|---|---|
| **reference** | the arrow to an object that an object variable holds |
| **alias** | a second variable (or parameter) holding a reference to the same object |
| **pass by value** | every argument is copied into its parameter; for an object, the reference is copied |
| **reassigning** | pointing a variable at a different object (or `null`); the object it pointed at is unchanged |
| **`null`** | a reference to no object |
| **`NullPointerException`** | the run-time error from calling a method on `null` |

## Common Mistakes

**Thinking a method can change the caller's variable.** It can change the caller's **object**. It can never
make the caller's variable point somewhere else.

**Thinking a returned object is a copy.** `richest(a, b, c)` returns one of `a`, `b`, `c` themselves. If you
want a copy, the method must make one with `new`.

**Calling a method on a result that can be `null`.**

```java
findOwner("Kiran", a, b, c).getBalance();   // NullPointerException if nobody is called Kiran
```

**Doing the second half of a transfer whether or not the first worked.**

```java
from.withdraw(amount);   // might refuse
to.deposit(amount);      // happens anyway: money from nowhere
```

**Using `==` to compare what's inside two objects.** `==` asks whether two references point at the same
object. To compare contents, compare the fields — for Strings, with `equals`.

## Where This Shows Up

The multiple-choice section has at least one question built on this: a method that changes an object it was
passed, or one that reassigns its parameter, and "what is printed?". In Unit 4, a list holds references, so
changing an object you got from a list changes the object in the list — FRQ 3 depends on it. FRQ 2's
methods often take or return objects, and a missing `null` check can cost the algorithm point.

## Key Takeaways

- Passing an object copies the reference: the method and the caller share one object.
- Changing the object through the parameter is seen by the caller. Reassigning the parameter isn't.
- A returned object is an alias of an existing one unless the method made it with `new`.
- `null` means no object. Check for it before calling a method.
- Draw boxes and arrows whenever objects go into or come out of a method.

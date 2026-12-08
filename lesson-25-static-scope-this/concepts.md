# static, Scope and this

## The Idea

Each bank account has its own balance. But some information doesn't belong to any one account: how many
accounts the bank has opened, or the number the next account should get. Put it in an account and you'd have
to ask "which one?". It belongs to the **class**.

A **`static`** variable belongs to the class. There is exactly one copy, shared by every object, and it
exists before any object is made. An ordinary instance variable belongs to each object: one copy per object.

The other half of this page is **scope**: when you write a name like `score`, which variable does it mean?

## How It Works

**Static variables.**

```java
public class Visitor {
    private static int count = 0;    // one for the whole class
    private int number;              // one for each Visitor

    public Visitor() {
        count++;                     // the shared count goes up
        number = count;              // this visitor keeps its own copy of the value
    }
}
```

Make three visitors and `count` is 3, while their `number`s are 1, 2 and 3. A `static final` variable is a
constant shared by the class: `private static final int FIRST_NUMBER = 1001;`.

**Static methods.** A static method belongs to the class and is called on the class name:

```java
public static int getCount() {
    return count;
}

System.out.println(Visitor.getCount());
```

A static method isn't called on an object, so there is no "this object" inside it. It can use static
variables and other static methods, but **not** instance variables: `return number;` in a static method won't
compile — `non-static variable number cannot be referenced from a static context`. Every `main` you've written
is static, which is why `main` has always needed an object before it could call `getBalance()`.

**Scope: the four kinds of variable.**

| kind | declared | exists | one per |
|---|---|---|---|
| **local** | inside a method or block | until the block ends | call |
| **parameter** | in the method header | until the method returns | call |
| **instance** | in the class, not static | as long as the object | object |
| **static** | in the class, `static` | as long as the program | class |

A local variable can only be used inside the block — the `{ }` — it was declared in, from its declaration
on. A loop variable declared in a `for` header exists only inside that loop.

**When names clash, the nearest wins.** A local variable or parameter with the same name as an instance
variable **hides** it inside that method:

```java
private int score;

public void addPoints(int points) {
    int score = 0;          // a NEW local variable; the instance variable is hidden
    score = score + points; // changes the local one, which disappears at the }
}
```

**`this`.** Inside an instance method or constructor, `this` is the object the method was called on.
`this.score` always means the instance variable, even when a local or parameter is called `score`. You can
also pass `this` to another method, as "me":

```java
Ledger.record(this);        // hands the method this very object
```

**`public` and `private`.** `private` variables and methods can be used only inside the class; `public` ones
from anywhere. Static variables are `private` too, with a `public static` getter if other classes need them,
for the same reason as instance variables: so the class keeps its own rules.

## Worked Example

What does this print?

```java
public class Ticket {
    private static int sold = 0;
    private int seat;

    public Ticket(int seat) {
        this.seat = seat;
        sold++;
    }

    public int getSeat() {
        return seat;
    }

    public static int getSold() {
        return sold;
    }
}

// in main:
System.out.println(Ticket.getSold());
Ticket a = new Ticket(12);
Ticket b = new Ticket(14);
Ticket c = b;
System.out.println(a.getSeat() + " " + c.getSeat() + " " + Ticket.getSold());
```

- Before any ticket exists, `sold` is already there: `0`.
- `new Ticket(12)` and `new Ticket(14)` each add one to the **same** `sold`: 2.
- `c = b` makes an alias; no constructor runs, so `sold` stays 2.
- Each ticket has its own `seat`. `c` is `b`, so `c.getSeat()` is 14.

It prints `0`, then `12 14 2`.

## Vocabulary

| term | meaning |
|---|---|
| **`static` variable** (class variable) | one variable shared by the class and all its objects |
| **`static` method** (class method) | a method called on the class; it has no `this` and can't use instance variables |
| **instance variable** | one per object |
| **local variable** | declared in a method or block; exists until the block ends |
| **scope** | the part of the program where a name can be used |
| **shadowing** | a nearer variable hiding one with the same name |
| **`this`** | the object an instance method or constructor is running on |
| **`static final`** | a constant that belongs to the class |

## Common Mistakes

**Using an instance variable in a static method.** A static method has no object, so `balance` means nothing
there. Make the method non-static, or give it an object to ask.

**Re-declaring a variable that should be updated.**

```java
int score = 0;        // inside a method: a new local variable
score = score + 5;    // the instance variable never changes
```

**Using a local variable outside its block.** A variable declared inside a loop or an `if` doesn't exist
after its closing `}`: `cannot find symbol`.

**Thinking `static` means "can't change".** That's `final`. A static variable changes all the time; there's
just one of it.

**Making a counter an instance variable.** Each object then counts only itself, and every one says 1.

## Where This Shows Up

Multiple-choice questions make several objects and ask for a static counter's value, or trace a method whose
local variable hides an instance variable. FRQ 2 sometimes asks for a class that tracks something across all
its objects — a static variable is the tool. And the scope rules decide what every name in every FRQ answer
means: a variable declared inside a loop can't be returned after it.

## Key Takeaways

- `static` belongs to the class: one copy, shared by every object, there before any object exists.
- Instance variables belong to each object. Locals and parameters belong to one call.
- A static method has no `this` and can't use instance variables.
- When two variables share a name, the nearest one wins; `this.name` reaches the instance variable.
- Keep static variables `private` too, with a static getter.

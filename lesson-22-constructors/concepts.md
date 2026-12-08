# Constructors

## The Idea

An object is only useful if it starts out right. A bank account with no owner, or a car with no make, is an
object waiting to cause a bug. A **constructor** is the code that sets a new object up: it gives every
instance variable its first value, so the object is valid from the moment it exists.

```java
BankAccount a = new BankAccount("Asha", 500.0);
```

`new` makes the object; the constructor runs once, straight away, and fills it in.

## How It Works

**What a constructor looks like.** It has the **same name as the class** and **no return type** — not even
`void`:

```java
public class BankAccount {
    private String owner;
    private double balance;

    public BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }
}
```

**Default values.** An instance variable that no constructor assigns still has a value: its type's
**default**.

| type | default |
|---|---|
| `int` | `0` |
| `double` | `0.0` |
| `boolean` | `false` |
| `String`, or any object type | `null` (no object at all) |

Defaults apply only to instance variables. A local variable inside a method has no default; using it before
assigning it is a compile error.

**Several constructors.** A class can have more than one constructor, as long as their parameter lists are
different. Java picks the one whose parameters match the arguments after `new`:

```java
public BankAccount() {                              // no-argument constructor
    owner = "Unknown";
    balance = 0.0;
}

public BankAccount(String owner, double balance) {  // parameterised constructor
    this.owner = owner;
    this.balance = balance;
}
```

`new BankAccount()` runs the first; `new BankAccount("Asha", 500.0)` runs the second.

**The default constructor.** If you write **no** constructor at all, Java supplies an empty one with no
parameters, and every field keeps its default. As soon as you write any constructor, that free one is gone:
if you want `new BankAccount()` to work, you must write it yourself.

**Shadowing, and `this`.** Inside a constructor or method, a parameter with the same name as an instance
variable **hides** (shadows) it. The name means the parameter:

```java
public BankAccount(String owner, double balance) {
    owner = owner;          // parameter = parameter: the field is never touched
    balance = balance;      // the field stays at its default, 0.0
}
```

This compiles and runs, and every account comes out with owner `null` and balance `0.0`. The fix is
**`this`**, which means "the object being built". `this.balance` is the instance variable; plain `balance` is
the parameter:

```java
this.balance = balance;     // field = parameter
```

You can avoid the problem by giving parameters different names (`String o, double b`), but using the same
names with `this.` is the common style, and the exam uses it.

## Worked Example

What does this print?

```java
public class Pet {
    private String name;
    private int age;
    private boolean fed;

    public Pet(String name, int years) {
        name = name;
        age = years;
    }

    public String toText() {
        return name + " " + age + " " + fed;
    }
}

// in main:
Pet p = new Pet("Biscuit", 3);
System.out.println(p.toText());
```

- `name = name;` assigns the parameter to itself. The field `name` keeps its default: `null`.
- `age = years;` has no shadowing — `years` isn't a field's name — so the field `age` becomes `3`.
- `fed` is never mentioned. It keeps its default: `false`.

It prints `null 3 false`. Fix the first line to `this.name = name;` and it prints `Biscuit 3 false`. If a pet
should start fed, the constructor should say so: `fed = true;`.

## Vocabulary

| term | meaning |
|---|---|
| **constructor** | code with the class's name and no return type that runs once, at `new`, to set up the object |
| **default value** | what an unassigned instance variable holds: `0`, `0.0`, `false` or `null` |
| **no-argument constructor** | a constructor with no parameters |
| **parameterised constructor** | a constructor with parameters, usually copied into the instance variables |
| **default constructor** | the empty no-argument constructor Java supplies when a class has none |
| **shadowing** | a parameter or local variable hiding an instance variable with the same name |
| **`this`** | the object the code is running on; `this.balance` is its instance variable |
| **`null`** | "no object": the default for any object type |

## Common Mistakes

**Shadowing without `this`.**

```java
balance = balance;          // wrong: the field is untouched
this.balance = balance;     // right
```

**Declaring the field again.** `double balance = b;` inside the constructor makes a new local variable; the
field stays `0.0`. Assign the field: `balance = b;`.

**A return type on the constructor.** `public void BankAccount(...)` is a method, not a constructor.

**Losing the no-argument constructor.** Write a parameterised constructor and `new BankAccount()` no longer
compiles, unless you also write the no-argument one.

**Forgetting a field.** If a class has three fields, every constructor should set all three, or leave one at
its default on purpose.

## Where This Shows Up

FRQ 2 always asks for a constructor, and its scoring has a point for one that sets the instance variables
from its parameters. Shadowing without `this` is one of the commonest ways to lose it. FRQ 1 can ask for a
constructor too: the 2026 FRQ 1's Part A was one. Multiple-choice questions show a constructor with a
shadowed parameter, or a class with no constructor, and ask what a getter returns. Every class you write from
now on starts with its constructor.

## Key Takeaways

- A constructor has the class's name, no return type, and runs once, when `new` makes the object.
- It should give every instance variable a value. Any it misses keep their defaults: `0`, `0.0`, `false`,
  `null`.
- A class can have several constructors with different parameter lists; the arguments choose one.
- With no constructor, Java supplies an empty one. Write any constructor, and that one is gone.
- A parameter with a field's name hides the field. `this.name = name;` assigns the field.

# Accessors, Mutators and Encapsulation

## The Idea

An object's instance variables are private, so other code can't touch them. That's only half of
encapsulation. The other half is the public methods that **do** touch them, on the class's terms:

- An **accessor** (a "getter") **returns** part of the object's state and changes nothing.
- A **mutator** **changes** the object's state — and checks first, so the object never ends up in a state
  that breaks its rules.

A bank account's balance is private. `getBalance()` lets anyone read it. `deposit` and `withdraw` let anyone
change it, but only in ways a bank allows: no negative deposits, no taking out more than is there.

## How It Works

**Accessors.** Return a value, take no parameters (usually), change nothing:

```java
public double getBalance() {
    return balance;
}
```

**Mutators, with validation.** Change the state only if the change is allowed:

```java
/** Adds amount to the balance. A zero or negative amount is ignored. */
public void deposit(double amount) {
    if (amount > 0) {
        balance = balance + amount;
    }
}
```

**`void` or returning?** `deposit` is `void`: when it refuses, nobody finds out. When the caller needs to
know, the mutator returns a `boolean`:

```java
/** Takes amount out if the balance covers it. Returns true if it did, false if it refused. */
public boolean withdraw(double amount) {
    if (amount <= 0 || amount > balance) {
        return false;
    }
    balance = balance - amount;
    return true;
}
```

The method doesn't print "Insufficient balance". It answers, and the **caller** decides what to say:

```java
if (account.withdraw(1000.0)) {
    System.out.println("Here's your money.");
} else {
    System.out.println("Refused.");
}
```

A `void` method can still change the object — `void` is only about what comes back.

**`toString`.** A method with exactly this header returns a String describing the object:

```java
public String toString() {
    return owner + " (" + type + "): " + balance;
}
```

`System.out.println(account)` and `"Account: " + account` call it for you. Without one, Java uses a default
that prints the class name, `@`, and a code such as `BankAccount@1b6d3586`.

**When not to write a setter.** Not every instance variable needs a `set` method. `BankAccount` has no
`setBalance`: a balance should only change through deposits and withdrawals, and a setter would let any code
skip both. Write the accessors and mutators the class's users actually need, and no more.

## Worked Example

What does this print?

```java
BankAccount a = new BankAccount("Asha", 500.0);
a.deposit(250.0);                     // 750.0
a.deposit(-40.0);                     // refused silently: still 750.0
boolean first = a.withdraw(1000.0);   // refused: false, still 750.0
boolean second = a.withdraw(700.0);   // allowed: true, now 50.0
System.out.println(first + " " + second);
System.out.println(a);
```

It prints `false true`, then `Asha (Savings): 50.0`. Two changes were refused and the account never held a
value it shouldn't. The program found out about one refusal — the one whose `boolean` it kept.

## Vocabulary

| term | meaning |
|---|---|
| **accessor** (getter) | a method that returns part of an object's state and changes nothing |
| **mutator** | a method that changes an object's state; a setter is one kind |
| **validation** | checking a change is allowed before making it |
| **`void`** | a method that returns no value; it may still change the object |
| **`toString`** | `public String toString()`: returns a String describing the object; used by `println` and `+` |
| **encapsulation** | private state, changed only through methods that keep the class's rules |

## Common Mistakes

**Printing instead of returning.** A `withdraw` that prints "Insufficient balance!" can't tell the caller
anything, and on an FRQ that says "returns", printing loses the point.

**`&&` where `||` is meant.** `amount <= 0 && amount > balance` can never be true — no amount is both — so
nothing is refused. Refuse if *either* is true: `||`.

**A setter that skips the rules.** `setBalance(double b)` lets any code set a balance of −1,000,000. If a value
has rules, change it only through methods that check them.

**`toString` with the wrong header.** `public String tostring()` or `public void toString()` aren't the method
`println` looks for. It must be exactly `public String toString()`.

**Ignoring a returned `boolean`.** `account.withdraw(1000.0);` on its own line compiles, and throws away the
only sign it was refused.

## Where This Shows Up

FRQ 2's method points are for exactly this: an accessor that returns the right instance variable, and a
mutator that checks a condition and updates state correctly, without printing. Multiple-choice questions
trace a sequence of mutator calls, some refused, and ask for the final state, or show a `toString` and ask what
`println` shows. In Unit 4, every object in a list is read through its accessors.

## Key Takeaways

- Accessors return state and change nothing. Mutators change state, and check before they do.
- A mutator that can refuse should return a `boolean`; the caller decides what to print.
- `void` means "returns nothing", not "changes nothing".
- `public String toString()` describes the object; `println(object)` calls it.
- Write only the setters a class should have. A balance has none.

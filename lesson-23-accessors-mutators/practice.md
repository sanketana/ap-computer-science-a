# Practice — Accessors, Mutators and Encapsulation

Two projects for when `BankAccount` refuses what it should and the ATM runs, and there's time left. Take either
one.

## Practice Projects

### 1. Help desk tickets

Write `Ticket.java`. A ticket has an issue (a String) and a priority, which must always be exactly `"Low"`,
`"Medium"` or `"High"`.

```java
public Ticket(String issue, String priority)    // an invalid priority starts the ticket as "Low"
public String getIssue()
public String getPriority()
public boolean setPriority(String newPriority)  // changes it only if valid; returns whether it did
public String getAdvice()                       // "This is a critical issue." for High,
                                                // "This issue will be handled soon." for Medium,
                                                // "This issue will be handled later." for Low
public String toString()                        // e.g. "[High] Printer jammed"
```

Make the constructor use `setPriority`, so the rule is written once. Then write `HelpDesk.java`: read an
issue and a priority, make a ticket and show it with its advice, and repeat until the issue typed is `done`.
Finish with how many tickets there were and how many were High.

**The stretch:** add `escalate()`, which moves Low to Medium and Medium to High and returns `true`, or
returns `false` if the ticket is already High.

**Done when:** `new Ticket("Printer jammed", "medium")` starts as Low (the lower-case `m` isn't valid);
`setPriority("Urgent")` returns `false` and changes nothing; the help desk counts correctly with input typed or
piped in; and there's no way to give a ticket an invalid priority from outside the class.

### 2. User authentication

Write `User.java` for a login system. A user has an id and a password. The obvious design has
`getPassword()` — and then any code can read anyone's password. Write it **without** one:

```java
public User(String userId, String password)
public String getUserId()
public boolean checkPassword(String attempt)                       // is this the password?
public boolean changePassword(String oldPassword, String newPassword)
        // changes it only if oldPassword is right and newPassword has at least 8 characters
```

Then `Authentication.java`, with **one** `Scanner`: sign up (asking again until the password has 8
characters), then log in with up to three tries, printing `Login successful.` or `Locked out after 3 tries.`

**The stretch:** a `User` object still holds the password as plain text, and anyone who can read the object's
memory can read it. Write `SafeUser.java`, which stores a **fingerprint** of the password instead — an `int`
worked out from every character and its position — and compares fingerprints in `checkPassword`. Use a
private helper, `fingerprintOf(String s)`, that finds each character's position in the String
`"abc…xyzABC…XYZ0123456789"` with `indexOf`. Then write two or three sentences: why do real systems never
store passwords, and why is your fingerprint still not good enough for a real one?

**Done when:** `checkPassword` is case-sensitive; `changePassword` refuses a wrong old password and a short new
one; the login works with input piped in (`printf 'asha\nsunflower\nasha\nsunflower\n' | java
Authentication`); and no method anywhere returns the password.

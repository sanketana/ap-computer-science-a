# Solutions — Lesson 24 (teacher only)

## 1. Eight trace drills

| drill | prints | why |
|---|---|---|
| 1 | `6` | `b = a` makes an alias: one Counter, two names |
| 2 | `5 false` | two `new`s, two Counters; `==` compares references |
| 3 | `4` | `bump` follows the arrow and changes the caller's Counter, twice per call |
| 4 | `9` | `reset` moves its own arrow to a new Counter; the caller's is untouched |
| 5 | `3` | an `int` is copied; `n++` changes the copy |
| 6 | `4 3` | `copy` made a new Counter (2 → 3); `d` is an alias of `a` (2 → 4) |
| 7 | `2 true` | after `a = b` both point at `b`'s Counter. The Counter `a` pointed at first has nothing pointing at it: it can never be used again, and Java reclaims it |
| 8 | `true`, then `true 4` | `b = a` copies `null`; pointing `b` at a new Counter doesn't change `a` |

The check program, run on JDK 21:

```java
// Lesson 24 homework — the Counter class the trace drills use.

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

    public static void main(String[] args) {
        Counter c = new Counter(1);
        c.increment();
        System.out.println(c.getValue());
    }
}
```
```java
// Lesson 24 homework — the eight trace drills, run, to check the answers.

public class AliasDrills {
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

    public static void main(String[] args) {
        // 1
        Counter a1 = new Counter(5);
        Counter b1 = a1;
        b1.increment();
        System.out.println("1: " + a1.getValue());

        // 2
        Counter a2 = new Counter(5);
        Counter b2 = new Counter(5);
        b2.increment();
        System.out.println("2: " + a2.getValue() + " " + (a2 == b2));

        // 3
        Counter a3 = new Counter(0);
        bump(a3);
        bump(a3);
        System.out.println("3: " + a3.getValue());

        // 4
        Counter a4 = new Counter(9);
        reset(a4);
        System.out.println("4: " + a4.getValue());

        // 5
        int x = 3;
        bumpInt(x);
        System.out.println("5: " + x);

        // 6
        Counter a6 = new Counter(2);
        Counter b6 = copy(a6);
        Counter d6 = a6;
        b6.increment();
        d6.increment();
        d6.increment();
        System.out.println("6: " + a6.getValue() + " " + b6.getValue());

        // 7
        Counter a7 = new Counter(1);
        Counter b7 = new Counter(1);
        a7 = b7;
        a7.increment();
        System.out.println("7: " + b7.getValue() + " " + (a7 == b7));

        // 8
        Counter a8 = null;
        Counter b8 = a8;
        System.out.println("8: " + (b8 == null));
        b8 = new Counter(4);
        System.out.println("8: " + (a8 == null) + " " + b8.getValue());
    }
}
```
Prints `1: 6`, `2: 5 false`, `3: 4`, `4: 9`, `5: 3`, `6: 4 3`, `7: 2 true`, `8: true`, `8: true 4`.

The drills most often wrong: **4** (expecting `1`, from following `reset` as if it changed the caller's
object) and **6** (expecting `4 4` — treating `copy` as an alias — or `3 3`). Both are the lesson's two cases.

## 2. Stretch — merge two accounts

`BankAccount.java` with `merge` added to the reference version 3:

```java
// Lesson 24 homework stretch — BankAccount version 3 with merge, which returns a NEW account and
// also changes the two accounts it was given.
// The lines to look at: total is worked out before either account is emptied.

public class BankAccount {
    private String owner;
    private double balance;
    private String type;
    private int transactions;
    private double lastDeposit;
    private double lastWithdrawal;

    public BankAccount() {
        owner = "Unknown";
        balance = 0.0;
        type = "Savings";
    }

    public BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
        type = "Savings";
        if (this.balance < 0) {
            this.balance = 0.0;
        }
    }

    public BankAccount(String owner, double balance, String type) {
        this.owner = owner;
        this.balance = balance;
        this.type = type;
        if (this.balance < 0) {
            this.balance = 0.0;
        }
    }

    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    public String getType() {
        return type;
    }

    public int getTransactions() {
        return transactions;
    }

    public double getLastDeposit() {
        return lastDeposit;
    }

    public double getLastWithdrawal() {
        return lastWithdrawal;
    }

    /** Adds amount to the balance. A zero or negative amount is ignored. */
    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            transactions++;
            lastDeposit = amount;
        }
    }

    /** Takes amount out if the balance covers it. Returns true if it did, false if it refused. */
    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance = balance - amount;
        transactions++;
        lastWithdrawal = amount;
        return true;
    }

    /** Moves amount from one account to the other. Returns true if it moved, false if it couldn't:
     *  either account is null, they are the same account, or from can't cover amount.
     *  static: it belongs to the class, not to one account (lesson 25). */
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

    /** Stretch. Returns a new account for both owners holding both balances, with a's type.
     *  The money is moved, not copied: a and b are left with 0. Returns null if either is null
     *  or they are the same account. */
    public static BankAccount merge(BankAccount a, BankAccount b) {
        if (a == null || b == null || a == b) {
            return null;
        }
        double total = a.getBalance() + b.getBalance();
        a.withdraw(a.getBalance());
        b.withdraw(b.getBalance());
        return new BankAccount(a.getOwner() + " & " + b.getOwner(), total, a.getType());
    }

    public String toString() {
        return owner + " (" + type + "): " + balance;
    }

    public static void main(String[] args) {
        BankAccount a = new BankAccount("Asha", 500.0);
        BankAccount r = new BankAccount("Ravi", 120.0, "Current");
        BankAccount joint = merge(a, r);
        System.out.println(joint);
        System.out.println(a + " | " + r);
        System.out.println(merge(joint, null) == null);
        System.out.println(merge(joint, joint) == null);
    }
}
```
Prints `Asha & Ravi (Savings): 620.0`, `Asha (Savings): 0.0 | Ravi (Current): 0.0`, `true`, `true`.

The order matters: `total` is worked out **before** either account is emptied. A student who withdraws first
and adds the balances afterwards opens a joint account with 0.0. `merge` also counts one withdrawal on each
original account — a fair record of what happened.

## 3. Classwork — `BankAccount.java` version 3 and `Bank.java` (reference)

Everything from lesson 23's homework is kept; `transfer` is added. If the student did lesson 23's stretch,
their `MIN_BALANCE` rule stays too, and `transfer` obeys it, because it goes through `withdraw`.

```java
// Lesson 24 — BankAccount, version 3 (reference). Everything from lesson 23 is kept; this lesson
// adds transfer, which is given two accounts and changes both of them.
// The lines to look at: transfer checks for null before it uses either account.

public class BankAccount {
    private String owner;
    private double balance;
    private String type;
    private int transactions;
    private double lastDeposit;
    private double lastWithdrawal;

    public BankAccount() {
        owner = "Unknown";
        balance = 0.0;
        type = "Savings";
    }

    public BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
        type = "Savings";
        if (this.balance < 0) {
            this.balance = 0.0;
        }
    }

    public BankAccount(String owner, double balance, String type) {
        this.owner = owner;
        this.balance = balance;
        this.type = type;
        if (this.balance < 0) {
            this.balance = 0.0;
        }
    }

    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    public String getType() {
        return type;
    }

    public int getTransactions() {
        return transactions;
    }

    public double getLastDeposit() {
        return lastDeposit;
    }

    public double getLastWithdrawal() {
        return lastWithdrawal;
    }

    /** Adds amount to the balance. A zero or negative amount is ignored. */
    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            transactions++;
            lastDeposit = amount;
        }
    }

    /** Takes amount out if the balance covers it. Returns true if it did, false if it refused. */
    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance = balance - amount;
        transactions++;
        lastWithdrawal = amount;
        return true;
    }

    /** Moves amount from one account to the other. Returns true if it moved, false if it couldn't:
     *  either account is null, they are the same account, or from can't cover amount.
     *  static: it belongs to the class, not to one account (lesson 25). */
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

    public String toString() {
        return owner + " (" + type + "): " + balance;
    }

    public static void main(String[] args) {
        BankAccount a = new BankAccount("Asha", 500.0);
        BankAccount r = new BankAccount("Ravi", 100.0);
        System.out.println(transfer(a, r, 200.0));
        System.out.println(transfer(r, a, 1000.0));
        System.out.println(transfer(a, null, 50.0));
        System.out.println(transfer(a, a, 50.0));
        System.out.println(a + " | " + r);
        System.out.println(a.getTransactions() + " " + r.getTransactions());
    }
}
```
Its `main` prints `true`, `false`, `false`, `false`, `Asha (Savings): 300.0 | Ravi (Savings): 300.0`,
`1 1`. The three `false`s are a refused withdrawal, a `null` account and the same account twice.

```java
// Lesson 24 — Bank (reference). Three accounts, money moved between them, and two methods that
// return an account: the richest one, and the one with a given owner (or null if there isn't one).

public class Bank {
    /** Returns the account with the largest balance; the earliest if two tie. */
    public static BankAccount richest(BankAccount a, BankAccount b, BankAccount c) {
        BankAccount best = a;
        if (b.getBalance() > best.getBalance()) {
            best = b;
        }
        if (c.getBalance() > best.getBalance()) {
            best = c;
        }
        return best;
    }

    /** Returns the account whose owner is name, or null if none of the three is. */
    public static BankAccount findOwner(String name, BankAccount a, BankAccount b, BankAccount c) {
        if (a.getOwner().equals(name)) {
            return a;
        } else if (b.getOwner().equals(name)) {
            return b;
        } else if (c.getOwner().equals(name)) {
            return c;
        }
        return null;
    }

    public static void main(String[] args) {
        BankAccount asha = new BankAccount("Asha", 500.0);
        BankAccount ravi = new BankAccount("Ravi", 300.0);
        BankAccount meera = new BankAccount("Meera", 50.0, "Current");

        BankAccount.transfer(asha, meera, 250.0);
        System.out.println(BankAccount.transfer(ravi, meera, 400.0));
        BankAccount.transfer(ravi, meera, 100.0);
        System.out.println(asha + " | " + ravi + " | " + meera);

        BankAccount top = richest(asha, ravi, meera);
        System.out.println("Richest: " + top.getOwner());
        top.deposit(1.0);
        System.out.println(meera.getBalance());

        BankAccount found = findOwner("Ravi", asha, ravi, meera);
        BankAccount missing = findOwner("Kiran", asha, ravi, meera);
        System.out.println(found == ravi);
        System.out.println(missing == null);
        System.out.println(BankAccount.transfer(missing, ravi, 10.0));
        if (missing != null) {
            System.out.println(missing.getBalance());
        } else {
            System.out.println("No account for Kiran.");
        }
    }
}
```
Prints:

```
false
Asha (Savings): 250.0 | Ravi (Savings): 200.0 | Meera (Current): 400.0
Richest: Meera
401.0
true
true
false
No account for Kiran.
```

The prediction, explained with the drawing: after `pay`, `mine` and `from` were arrows to one wallet, so
`take(15)` left 35 there. In `replace(mine)`, `w` started as a copy of that arrow; `w = new Wallet(100)` moved
`w` alone. `mine` still points at 35. `replace(yours)` does the same to `yours`, and `yours.add(1)` makes 36.

The reflection's model answer: `richest` returned a reference to the account `meera` already pointed at. No
`new` happened, so there was nothing to copy into: `top` and `meera` are two names for one account.

## 4. Practice projects

**Points and midpoints**, with the stretch (`closest`):

```java
// Lesson 24 practice — Point. midpoint returns a NEW point and changes nothing;
// moveBy changes this point. closest (stretch) returns one of the points it was given, not a copy.

public class Point {
    private double x;
    private double y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public void moveBy(double dx, double dy) {
        x = x + dx;
        y = y + dy;
    }

    public Point midpoint(Point other) {
        return new Point((x + other.x) / 2, (y + other.y) / 2);
    }

    public double distanceTo(Point other) {
        return Math.sqrt(Math.pow(x - other.x, 2) + Math.pow(y - other.y, 2));
    }

    /** Stretch. Returns whichever of a, b, c is nearest target, skipping nulls;
     *  the earliest on a tie; null if all three are null. */
    public static Point closest(Point target, Point a, Point b, Point c) {
        Point best = null;
        if (a != null) {
            best = a;
        }
        if (b != null && (best == null || target.distanceTo(b) < target.distanceTo(best))) {
            best = b;
        }
        if (c != null && (best == null || target.distanceTo(c) < target.distanceTo(best))) {
            best = c;
        }
        return best;
    }

    public String toString() {
        return "(" + x + ", " + y + ")";
    }

    public static void main(String[] args) {
        Point p = new Point(0, 0);
        Point q = new Point(6, 8);
        Point m = p.midpoint(q);
        System.out.println(m + " " + p + " " + q);
        System.out.println(p.distanceTo(q));

        Point alias = q;
        alias.moveBy(-6, 0);
        System.out.println(q + " " + m);

        Point home = new Point(1, 1);
        Point found = closest(home, null, new Point(5, 5), m);
        System.out.println(found + " " + (found == m));
        found.moveBy(1, 1);
        System.out.println(m);
        System.out.println(closest(home, null, null, null));
    }
}
```
Prints:

```
(3.0, 4.0) (0.0, 0.0) (6.0, 8.0)
10.0
(0.0, 8.0) (3.0, 4.0)
(3.0, 4.0) true
(4.0, 5.0)
null
```

Moving `alias` moved `q` (one object) but not `m`, which `midpoint` made with `new`. `closest` returned `m`
itself — `found == m` is `true` — so moving `found` moved `m`.

**Library checkout**, with the stretch (`whoHas`):

```java
// Lesson 24 practice — Member, for the Library. A member may hold at most two books.

public class Member {
    private String name;
    private int loans;

    public Member(String name) {
        this.name = name;
        loans = 0;
    }

    public String getName() {
        return name;
    }

    public int getLoans() {
        return loans;
    }

    public boolean canBorrow() {
        return loans < 2;
    }

    public void borrowOne() {
        loans++;
    }

    public void returnOne() {
        loans--;
    }

    public static void main(String[] args) {
        Member m = new Member("Asha");
        m.borrowOne();
        System.out.println(m.getName() + " " + m.getLoans() + " " + m.canBorrow());
    }
}
```
```java
// Lesson 24 practice — Book. borrower refers to a Member object, or is null when the book is in.

public class Book {
    private String title;
    private Member borrower;

    public Book(String title) {
        this.title = title;
        borrower = null;
    }

    public String getTitle() {
        return title;
    }

    public Member getBorrower() {
        return borrower;
    }

    public void setBorrower(Member m) {
        borrower = m;
    }

    public String toString() {
        if (borrower == null) {
            return title + " (in)";
        }
        return title + " (out to " + borrower.getName() + ")";
    }

    public static void main(String[] args) {
        Book b = new Book("Holes");
        System.out.println(b);
    }
}
```
```java
// Lesson 24 practice — Library. lend and giveBack are given objects and change them;
// every method checks for null before it uses an object.

public class Library {
    /** Lends b to m. Returns false, changing nothing, if either is null, the book is already out,
     *  or the member already has two books. */
    public static boolean lend(Book b, Member m) {
        if (b == null || m == null || b.getBorrower() != null || !m.canBorrow()) {
            return false;
        }
        b.setBorrower(m);
        m.borrowOne();
        return true;
    }

    /** Takes b back. Returns the member who had it, or null if it wasn't out (or b is null). */
    public static Member giveBack(Book b) {
        if (b == null || b.getBorrower() == null) {
            return null;
        }
        Member had = b.getBorrower();
        had.returnOne();
        b.setBorrower(null);
        return had;
    }

    /** Stretch. Returns the member holding the book with this title among a, b, c, or null. */
    public static Member whoHas(String title, Book a, Book b, Book c) {
        if (a != null && a.getTitle().equals(title)) {
            return a.getBorrower();
        } else if (b != null && b.getTitle().equals(title)) {
            return b.getBorrower();
        } else if (c != null && c.getTitle().equals(title)) {
            return c.getBorrower();
        }
        return null;
    }

    public static void main(String[] args) {
        Member asha = new Member("Asha");
        Member ravi = new Member("Ravi");
        Book holes = new Book("Holes");
        Book wonder = new Book("Wonder");
        Book matilda = new Book("Matilda");

        System.out.println(lend(holes, asha) + " " + lend(holes, ravi));
        System.out.println(lend(wonder, asha) + " " + lend(matilda, asha) + " " + lend(matilda, null));
        System.out.println(holes + " | " + wonder + " | " + matilda);
        System.out.println(asha.getLoans() + " " + ravi.getLoans());

        Member back = giveBack(holes);
        System.out.println(back.getName() + " " + asha.getLoans() + " " + (giveBack(holes) == null));
        System.out.println(lend(matilda, asha));

        System.out.println(whoHas("Matilda", holes, wonder, matilda).getName());
        System.out.println(whoHas("Holes", holes, wonder, matilda) == null);
        System.out.println(whoHas("Dune", holes, wonder, matilda) == null);
    }
}
```
`Library`'s `main` prints:

```
true false
true false false
Holes (out to Asha) | Wonder (out to Asha) | Matilda (in)
2 0
Asha 1 true
true
Asha
true
true
```

Line by line: Asha borrows Holes, Ravi can't (it's out); Asha borrows Wonder, is refused Matilda (two books),
and `lend(matilda, null)` is refused; giving Holes back returns Asha and drops her to 1 loan, and a second
`giveBack` returns `null`; now she can borrow Matilda; `whoHas` finds her with Matilda, nobody with Holes (it's
in), and nobody for a title that isn't there.

# Solutions — Lesson 25 (teacher only)

## 1. The age calculator that never compiled

The first error, on JDK 21:

```
AgeCalculator.java:23: error: cannot find symbol
        int age = todayYear - birthYear;
                  ^
  symbol:   variable todayYear
```

and four errors in all (`todayYear`, `todayMonth` twice, `todayDay`). Why: `todayYear` is a local variable of
`main`. Its scope is `main`'s body, so `calculateAge` — a different method — can't see it.

**Fix 1**, static constants of the class:

```java
// Lesson 25 homework — AgeCalculator, fixed. In the 2024 version, today's date was declared inside
// main, so calculateAge couldn't see it: "cannot find symbol". Fix 1 (here): make today's date
// static constants of the class, which every method can see. Fix 2: pass them in as parameters.

import java.util.Scanner;

public class AgeCalculator {
    private static final int TODAY_YEAR = 2026;
    private static final int TODAY_MONTH = 12;
    private static final int TODAY_DAY = 8;

    public static int calculateAge(int birthYear, int birthMonth, int birthDay) {
        int age = TODAY_YEAR - birthYear;
        if (TODAY_MONTH < birthMonth) {
            age--;
        } else if (TODAY_MONTH == birthMonth && TODAY_DAY < birthDay) {
            age--;
        }
        return age;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Birth year (YYYY): ");
        int year = in.nextInt();
        System.out.print("Birth month (MM): ");
        int month = in.nextInt();
        System.out.print("Birth day (DD): ");
        int day = in.nextInt();
        System.out.println("Your age is: " + calculateAge(year, month, day));
        in.close();
    }
}
```
**Fix 2**, today's date passed in:

```java
// Lesson 25 homework — AgeCalculator, fix 2: today's date stays in main and is passed in.
// The line to look at: calculateAge's header now lists everything the method uses.

import java.util.Scanner;

public class AgeCalculatorParams {
    public static int calculateAge(int birthYear, int birthMonth, int birthDay,
                                   int todayYear, int todayMonth, int todayDay) {
        int age = todayYear - birthYear;
        if (todayMonth < birthMonth) {
            age--;
        } else if (todayMonth == birthMonth && todayDay < birthDay) {
            age--;
        }
        return age;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int todayYear = 2026;
        int todayMonth = 12;
        int todayDay = 8;

        System.out.print("Birth year (YYYY): ");
        int year = in.nextInt();
        System.out.print("Birth month (MM): ");
        int month = in.nextInt();
        System.out.print("Birth day (DD): ");
        int day = in.nextInt();

        System.out.println("Your age is: "
            + calculateAge(year, month, day, todayYear, todayMonth, todayDay));
        in.close();
    }
}
```
The test, from a second class:

```java
// Lesson 25 homework — checks calculateAge on the boundary birthdays, without typing.

public class AgeCheck {
    public static void main(String[] args) {
        System.out.println(AgeCalculator.calculateAge(2010, 12, 8));
        System.out.println(AgeCalculator.calculateAge(2010, 12, 9));
        System.out.println(AgeCalculator.calculateAge(2010, 11, 30));
        System.out.println(AgeCalculator.calculateAge(2011, 1, 1));
    }
}
```
Prints `16`, `15`, `16`, `15`: born 8 December 2010 is 16 today; 9 December 2010 is 15 until tomorrow;
30 November 2010 is 16; 1 January 2011 is 15. With fix 1 and `2008 12 25` typed in, it prints
`Your age is: 17`.

On "which fix": either is a good answer if it's argued. Fix 1 keeps `calculateAge`'s header short, but the
date is fixed in the program and is wrong tomorrow. Fix 2 makes the method usable for any "today" — testable,
and ready for a real date later — at the cost of a longer header. A strong answer notices that fix 2 is the
one that still works tomorrow.

## 2. Pizza Ordering App

```java
// Lesson 25 homework — Pizza, for the Pizza Ordering App. Three constructors, as in 2024, and a
// static counter that gives every pizza an order number.
// The 2024 version kept toppings in an array that grew with System.arraycopy; arrays are lesson 28,
// so the toppings are one String, with a count.
// The lines to look at: ordersPlaced is static; orderNumber, size, crust and toppings are not.

public class Pizza {
    private static int ordersPlaced = 0;
    private static final int MAX_TOPPINGS = 4;

    private int orderNumber;
    private String size;        // "Small", "Medium" or "Large"
    private String crust;
    private String toppings;    // e.g. "Pepperoni, Mushrooms"; "" for none
    private int toppingCount;

    public Pizza() {
        ordersPlaced++;
        orderNumber = ordersPlaced;
        size = "Medium";
        crust = "Regular";
        toppings = "";
        toppingCount = 0;
    }

    public Pizza(String size) {
        ordersPlaced++;
        orderNumber = ordersPlaced;
        this.size = size;
        crust = "Regular";
        toppings = "";
        toppingCount = 0;
    }

    public Pizza(String size, String crust) {
        ordersPlaced++;
        orderNumber = ordersPlaced;
        this.size = size;
        this.crust = crust;
        toppings = "";
        toppingCount = 0;
    }

    public static int getOrdersPlaced() {
        return ordersPlaced;
    }

    public int getOrderNumber() {
        return orderNumber;
    }

    /** Adds a topping unless the pizza already has MAX_TOPPINGS. Returns true if it added it. */
    public boolean addTopping(String topping) {
        if (toppingCount == MAX_TOPPINGS) {
            return false;
        }
        if (toppingCount > 0) {
            toppings = toppings + ", ";
        }
        toppings = toppings + topping;
        toppingCount++;
        return true;
    }

    /** Small 200, Medium 300, Large 400, plus 40 a topping. */
    public int getPrice() {
        int price = 300;
        if (size.equals("Small")) {
            price = 200;
        } else if (size.equals("Large")) {
            price = 400;
        }
        return price + 40 * toppingCount;
    }

    public String toString() {
        String t = toppings;
        if (toppingCount == 0) {
            t = "no toppings";
        }
        return "Order " + orderNumber + ": " + size + ", " + crust + ", " + t + " — " + getPrice();
    }

    public static void main(String[] args) {
        Pizza p = new Pizza();
        System.out.println(p);
    }
}
```
```java
// Lesson 25 homework — PizzaApp. Three pizzas, one from each constructor.

public class PizzaApp {
    public static void main(String[] args) {
        System.out.println("Orders so far: " + Pizza.getOrdersPlaced());

        Pizza p1 = new Pizza();
        Pizza p2 = new Pizza("Large");
        Pizza p3 = new Pizza("Small", "Thin Crust");

        p1.addTopping("Pepperoni");
        p2.addTopping("Mushrooms");
        p2.addTopping("Olives");
        p2.addTopping("Onion");
        p2.addTopping("Paneer");
        boolean fifth = p2.addTopping("Corn");

        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);
        System.out.println("Fifth topping added: " + fifth);
        System.out.println("Orders so far: " + Pizza.getOrdersPlaced());
        System.out.println("Total: " + (p1.getPrice() + p2.getPrice() + p3.getPrice()));
    }
}
```
Prints:

```
Orders so far: 0
Order 1: Medium, Regular, Pepperoni — 340
Order 2: Large, Regular, Mushrooms, Olives, Onion, Paneer — 560
Order 3: Small, Thin Crust, no toppings — 200
Fifth topping added: false
Orders so far: 3
Total: 1100
```

The paper total: 300 + 40 = 340; 400 + 4 × 40 = 560 (the fifth topping refused); 200; 1100 in all. The
first line is `0`: a static variable exists before any object does. Check every constructor numbers the
pizza — a student who numbers only `Pizza()` gets `Order 0` for the other two.

## 3. Stretch — one interest rate for every account

`BankAccount.java`, complete, with the stretch added:

```java
// Lesson 25 — BankAccount, complete (reference). Everything from lessons 22–24 is kept; this lesson
// adds a static count of accounts opened, and an account number each account is given automatically.
// The lines to look at: accountsOpened is static (one for the class); accountNumber is not (one each).

public class BankAccount {
    private static final int FIRST_NUMBER = 1001;
    private static int accountsOpened = 0;
    private static double interestRate = 0.04;     // stretch: one rate for every account

    private int accountNumber;
    private String owner;
    private double balance;
    private String type;
    private int transactions;
    private double lastDeposit;
    private double lastWithdrawal;

    public BankAccount() {
        accountNumber = nextNumber();
        owner = "Unknown";
        balance = 0.0;
        type = "Savings";
    }

    public BankAccount(String owner, double balance) {
        accountNumber = nextNumber();
        this.owner = owner;
        this.balance = balance;
        type = "Savings";
        if (this.balance < 0) {
            this.balance = 0.0;
        }
    }

    public BankAccount(String owner, double balance, String type) {
        accountNumber = nextNumber();
        this.owner = owner;
        this.balance = balance;
        this.type = type;
        if (this.balance < 0) {
            this.balance = 0.0;
        }
    }

    /** Counts one more account opened and returns its number: 1001, 1002, 1003, ... */
    private static int nextNumber() {
        int number = FIRST_NUMBER + accountsOpened;
        accountsOpened++;
        return number;
    }

    public static double getInterestRate() {
        return interestRate;
    }

    /** Stretch. Changes the rate for every account at once. A negative rate is ignored. */
    public static void setInterestRate(double rate) {
        if (rate >= 0) {
            interestRate = rate;
        }
    }

    /** Stretch. Pays one year's interest into this account, at the shared rate. */
    public void addInterest() {
        deposit(balance * interestRate);
    }

    public static int getAccountsOpened() {
        return accountsOpened;
    }

    public int getAccountNumber() {
        return accountNumber;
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
        return "#" + accountNumber + " " + owner + " (" + type + "): " + balance;
    }

    public static void main(String[] args) {
        BankAccount a = new BankAccount("Asha", 500.0);
        BankAccount r = new BankAccount("Ravi", 1000.0);
        a.addInterest();
        r.addInterest();
        System.out.println(a.getBalance() + " " + r.getBalance());
        BankAccount.setInterestRate(0.10);
        a.addInterest();
        r.addInterest();
        System.out.println(a.getBalance() + " " + r.getBalance());
        BankAccount.setInterestRate(-1.0);
        System.out.println(BankAccount.getInterestRate());
    }
}
```
Prints `520.0 1040.0`, `572.0 1144.0`, `0.1`. One call to `setInterestRate(0.10)` changed the rate for both
accounts, because there is only one `interestRate`; the negative rate was ignored.

Why `setInterestRate` can't pay interest into every account: it's static, so it has no account to work on,
and the class keeps no list of its accounts (lists are lesson 31). Accept either half.

## 4. Classwork — `BankAccount.java`, complete (reference)

Everything from lessons 22–24 kept; the static count and the account numbers added. (`MIN_BALANCE` from lesson
23's stretch and `merge` from lesson 24's stretch stay if the student wrote them.)

```java
// Lesson 25 — BankAccount, complete (reference). Everything from lessons 22–24 is kept; this lesson
// adds a static count of accounts opened, and an account number each account is given automatically.
// The lines to look at: accountsOpened is static (one for the class); accountNumber is not (one each).

public class BankAccount {
    private static final int FIRST_NUMBER = 1001;
    private static int accountsOpened = 0;

    private int accountNumber;
    private String owner;
    private double balance;
    private String type;
    private int transactions;
    private double lastDeposit;
    private double lastWithdrawal;

    public BankAccount() {
        accountNumber = nextNumber();
        owner = "Unknown";
        balance = 0.0;
        type = "Savings";
    }

    public BankAccount(String owner, double balance) {
        accountNumber = nextNumber();
        this.owner = owner;
        this.balance = balance;
        type = "Savings";
        if (this.balance < 0) {
            this.balance = 0.0;
        }
    }

    public BankAccount(String owner, double balance, String type) {
        accountNumber = nextNumber();
        this.owner = owner;
        this.balance = balance;
        this.type = type;
        if (this.balance < 0) {
            this.balance = 0.0;
        }
    }

    /** Counts one more account opened and returns its number: 1001, 1002, 1003, ... */
    private static int nextNumber() {
        int number = FIRST_NUMBER + accountsOpened;
        accountsOpened++;
        return number;
    }

    public static int getAccountsOpened() {
        return accountsOpened;
    }

    public int getAccountNumber() {
        return accountNumber;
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
        return "#" + accountNumber + " " + owner + " (" + type + "): " + balance;
    }

    public static void main(String[] args) {
        System.out.println(BankAccount.getAccountsOpened());
        BankAccount a = new BankAccount("Asha", 500.0);
        BankAccount r = new BankAccount("Ravi", 100.0, "Current");
        BankAccount u = new BankAccount();
        System.out.println(a);
        System.out.println(r);
        System.out.println(u);
        System.out.println(BankAccount.getAccountsOpened());
        transfer(a, r, 150.0);
        System.out.println(a.getAccountNumber() + " " + a.getBalance() + " " + r.getBalance());
    }
}
```
Prints `0`, `#1001 Asha (Savings): 500.0`, `#1002 Ravi (Current): 100.0`, `#1003 Unknown (Savings): 0.0`,
`3`, `1001 350.0 250.0`. Lesson 24's `Bank.java` runs against it unchanged, now with numbers: `#1001 Asha
(Savings): 250.0 | #1002 Ravi (Savings): 200.0 | #1003 Meera (Current): 400.0`.

The predictions, fixed: `Scoreboard.addPoints` becomes

```java
public void addPoints(int points) {
    score = score + points;      // or this.score = this.score + points;
}
```

and `PredictScope` prints `8`.

The reflection's model answers: `getAccountsOpened()` is static, so it isn't called on an account; there is no
`this`, so there is no balance to return. The count is `private` so no other class can set it to 0 or skip a
number; `getAccountsOpened()` lets anyone read it, and only the constructors change it.

## 5. Practice projects

**Raffle**, with the stretch (`Ledger`):

```java
// Lesson 25 practice — RaffleTicket. The static variables belong to the raffle as a whole;
// the instance variables belong to one ticket.
// The line to look at (stretch): Ledger.record(this); — the constructor hands over the very
// ticket it is building.

public class RaffleTicket {
    private static final int PRICE = 50;
    private static int nextNumber = 1;
    private static int sold = 0;
    private static int pot = 0;

    private int number;
    private String owner;

    public RaffleTicket(String owner) {
        this.owner = owner;
        number = nextNumber;
        nextNumber++;
        sold++;
        pot = pot + PRICE;
        Ledger.record(this);                 // stretch
    }

    public int getNumber() {
        return number;
    }

    public String getOwner() {
        return owner;
    }

    public static int getSold() {
        return sold;
    }

    public static int getPot() {
        return pot;
    }

    public boolean isSameOwner(RaffleTicket other) {
        return this.owner.equals(other.owner);
    }

    public boolean isWinner(int winningNumber) {
        return number == winningNumber;
    }

    /** Returns a random ticket number among those sold in this raffle; 0 if none were sold. */
    public static int drawWinner() {
        if (sold == 0) {
            return 0;
        }
        int first = nextNumber - sold;
        return first + (int) (Math.random() * sold);
    }

    /** Starts a new raffle: nothing sold, an empty pot, but numbers carry on and are never reused. */
    public static void newRaffle() {
        sold = 0;
        pot = 0;
    }

    public String toString() {
        return "#" + number + " " + owner;
    }

    public static void main(String[] args) {
        RaffleTicket a = new RaffleTicket("Asha");
        RaffleTicket b = new RaffleTicket("Ravi");
        RaffleTicket c = new RaffleTicket("Asha");
        System.out.println(a + " " + b + " " + c);
        System.out.println(getSold() + " " + getPot());
        System.out.println(a.isSameOwner(c) + " " + a.isSameOwner(b));

        int ok = 0;
        for (int i = 0; i < 1000; i++) {
            int w = drawWinner();
            if (w >= 1 && w <= 3) {
                ok++;
            }
        }
        System.out.println("draws in range: " + ok);

        newRaffle();
        System.out.println(drawWinner());
        RaffleTicket d = new RaffleTicket("Meera");
        System.out.println(d + " " + getSold() + " " + getPot() + " " + drawWinner() + " " + d.isWinner(4));
        System.out.println(Ledger.getLog());
    }
}
```
```java
// Lesson 25 practice stretch — Ledger. Keeps a log of every ticket it is handed.

public class Ledger {
    private static String log = "";

    public static void record(RaffleTicket t) {
        log = log + t.getNumber() + ":" + t.getOwner() + " ";
    }

    public static String getLog() {
        return log;
    }

    public static void main(String[] args) {
        new RaffleTicket("Test");
        System.out.println(getLog());
    }
}
```
`RaffleTicket`'s `main` prints:

```
#1 Asha #2 Ravi #3 Asha
3 150
true false
draws in range: 1000
0
#4 Meera 1 50 4 true
1:Asha 2:Ravi 3:Asha 4:Meera 
```

Static: `PRICE`, `nextNumber`, `sold`, `pot` — they describe the raffle, not one ticket. Instance: `number`
and `owner`. `drawWinner` works out the first number of this raffle as `nextNumber - sold`, so after
`newRaffle()` only ticket 4 can win. If `Ledger.record(this)` came before `number = nextNumber`, the log would
show `0:Meera` — the default, because the ticket wasn't finished yet.

**Scope detective**, with the stretch:

| use of `count` | means |
|---|---|
| `this.count = count * 2;` | left: (1) the instance variable; right: (2) the constructor's parameter |
| `total = total + count;` | (2) the parameter |
| `int count = 0;` and `count = count + i;`, `return count;` in `tally` | (3) the local |
| `i <= this.count` in `tally` | (1) |
| `count = count + 1;` in `shout` | (4) the parameter |
| `return count + this.count;` | (4) + (1) |
| `return count;` in `getCount` | (1) — no local or parameter hides it |
| `int count = 10;` and the prints of `count` in `main` | `main`'s own local |

```java
// Lesson 25 practice — Scope detective. Four different variables are all called count.
// Predict every line BEFORE running it; then rename them so no name hides another.

public class ScopeDetective {
    private static int total = 0;

    private int count;                                  // (1) instance variable

    public ScopeDetective(int count) {                  // (2) parameter
        this.count = count * 2;
        total = total + count;
    }

    public int tally() {
        int count = 0;                                  // (3) local variable
        for (int i = 1; i <= this.count; i++) {
            count = count + i;
        }
        return count;
    }

    public int shout(int count) {                       // (4) another parameter
        count = count + 1;
        return count + this.count;
    }

    public int getCount() {
        return count;
    }

    public static void main(String[] args) {
        ScopeDetective a = new ScopeDetective(2);
        ScopeDetective b = new ScopeDetective(3);
        System.out.println(a.getCount() + " " + b.getCount());
        System.out.println(a.tally());
        System.out.println(a.getCount());
        int count = 10;
        System.out.println(b.shout(count));
        System.out.println(count);
        System.out.println(total);
    }
}
```
Prints `4 6`, `10`, `4`, `17`, `10`, `5`. `a`'s instance `count` is 2 × 2 = 4 and `b`'s is 6; `tally` adds 1
to 4 in its local; `shout(10)` makes its parameter 11 and adds `b`'s 6; `main`'s `count` is still 10 because
`shout` changed only its own copy (lesson 6); `total` is 2 + 3.

```java
// Lesson 25 practice — Scope detective, renamed. Every variable has its own name, so no name hides
// another and `this.` is no longer needed. Same output as ScopeDetective.

public class ScopeRenamed {
    private static int total = 0;

    private int limit;                                  // was the instance count

    public ScopeRenamed(int start) {                    // was the parameter count
        limit = start * 2;
        total = total + start;
    }

    public int tally() {
        int sum = 0;                                    // was the local count
        for (int i = 1; i <= limit; i++) {
            sum = sum + i;
        }
        return sum;
    }

    public int shout(int loudness) {                    // was the other parameter count
        loudness = loudness + 1;
        return loudness + limit;
    }

    public int getLimit() {
        return limit;
    }

    public static void main(String[] args) {
        ScopeRenamed a = new ScopeRenamed(2);
        ScopeRenamed b = new ScopeRenamed(3);
        System.out.println(a.getLimit() + " " + b.getLimit());
        System.out.println(a.tally());
        System.out.println(a.getLimit());
        int count = 10;
        System.out.println(b.shout(count));
        System.out.println(count);
        System.out.println(total);
    }
}
```
Prints the same six lines: `4 6`, `10`, `4`, `17`, `10`, `5`.

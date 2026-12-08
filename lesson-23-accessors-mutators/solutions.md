# Solutions — Lesson 23 (teacher only)

## 1. Finish the ATM

```java
// Lesson 23 homework — ATM, finished. The menu now deposits and withdraws, and shows the
// transaction count on exit. Same single Scanner, same loop conditions as in class.

import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {
        final int PIN = 1234;
        BankAccount account = new BankAccount("Asha", 500.0);
        Scanner in = new Scanner(System.in);

        int tries = 0;
        boolean unlocked = false;
        while (!unlocked && tries < 3) {
            System.out.print("PIN: ");
            int guess = in.nextInt();
            tries++;
            if (guess == PIN) {
                unlocked = true;
            } else {
                System.out.println("Wrong PIN.");
            }
        }

        if (!unlocked) {
            System.out.println("Card kept. Please contact the bank.");
        } else {
            int choice = 0;
            while (choice != 4) {
                System.out.println("1 Balance   2 Deposit   3 Withdraw   4 Exit");
                System.out.print("Choice: ");
                choice = in.nextInt();
                if (choice == 1) {
                    System.out.println(account);
                } else if (choice == 2) {
                    System.out.print("Amount: ");
                    double amount = in.nextDouble();
                    account.deposit(amount);
                    System.out.println(account);
                } else if (choice == 3) {
                    System.out.print("Amount: ");
                    double amount = in.nextDouble();
                    if (account.withdraw(amount)) {
                        System.out.println(account);
                    } else {
                        System.out.println("Refused.");
                    }
                } else if (choice != 4) {
                    System.out.println("Not an option.");
                }
            }
            System.out.println(account.getTransactions() + " transactions. Goodbye.");
        }
        in.close();
    }
}
```
With the paper sequence from part 2 piped in — PIN `1234`, deposit 200, withdraw 1000, withdraw 600,
deposit −5, balance, exit — it shows `Asha (Savings): 700.0`, `Refused.`, `Asha (Savings): 100.0`,
`Asha (Savings): 100.0` (the −5 is ignored), the balance again, and `2 transactions. Goodbye.` Run on JDK 21.

The lines to check in the student's version: one `Scanner`, made before the PIN loop; `nextDouble()` for the
amounts; the `if (account.withdraw(amount))` that turns the `boolean` into words. A student who calls
`withdraw` once to test it and again to do it withdraws twice.

## 2. Count the transactions

`BankAccount.java` after the homework, including the stretch's `MIN_BALANCE`:

```java
// Lesson 23 homework — BankAccount, version 2 finished: a transaction count, the last deposit and
// withdrawal (from the 2024 "Bank Account Advanced"), and (stretch) a minimum balance.
// The lines to look at: the counters change only when a deposit or withdrawal actually happens.

public class BankAccount {
    private String owner;
    private double balance;
    private String type;
    private int transactions;
    private double lastDeposit;
    private double lastWithdrawal;

    private final double MIN_BALANCE = 100.0;   // stretch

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

    /** Takes amount out if at least MIN_BALANCE would be left. Returns true if it did. */
    public boolean withdraw(double amount) {
        if (amount <= 0 || balance - amount < MIN_BALANCE) {
            return false;
        }
        balance = balance - amount;
        transactions++;
        lastWithdrawal = amount;
        return true;
    }

    public String toString() {
        return owner + " (" + type + "): " + balance;
    }

    public static void main(String[] args) {
        BankAccount a = new BankAccount("Asha", 500.0);
        a.deposit(250.0);
        a.deposit(-40.0);
        System.out.println(a.withdraw(1000.0));
        System.out.println(a.withdraw(700.0));
        System.out.println(a.withdraw(650.0));
        System.out.println(a);
        System.out.println(a.getTransactions() + " " + a.getLastDeposit() + " " + a.getLastWithdrawal());
    }
}
```
Its `main` prints `false`, `false`, `true`, `Asha (Savings): 100.0`, `2 250.0 650.0`. With the stretch,
withdrawing 700 from 750 is refused (it would leave 50) and 650 is allowed.

The paper answers, for an account opened with 500.0 (the same with or without the stretch, because the 600
withdrawal leaves exactly 100): balance **100.0**, transactions **2**, last deposit **200.0**, last withdrawal
**600.0**. The refused withdrawal of 1000 and the refused deposit of −5 change nothing. A student whose count
is 4 is counting attempts, not transactions: the counter must sit inside the `if` that does the change.

## 3. Stretch — a minimum balance

In the file in section 2: `withdraw` now refuses when `balance - amount < MIN_BALANCE`. It affects every
withdrawal that would leave between 0 and 99.99 — the old rule allowed those. On 750.0, `withdraw(700.0)`
returns `false` and `withdraw(650.0)` returns `true`, leaving `100.0`.

Watch for `<=`: `balance - amount <= MIN_BALANCE` refuses the 650 too, so an account can never get down to
exactly the minimum.

## 4. Classwork — `BankAccount.java` version 2 and `ATM.java` (reference)

```java
// Lesson 23 — BankAccount, version 2 (reference). Lesson 22's fields and three constructors are
// kept as they were; this lesson adds deposit, withdraw and toString.
// The lines to look at: withdraw refuses rather than going below 0, and says so by returning false.

public class BankAccount {
    private String owner;
    private double balance;
    private String type;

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

    /** Adds amount to the balance. A zero or negative amount is ignored. */
    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
        }
    }

    /** Takes amount out if the balance covers it. Returns true if it did, false if it refused. */
    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance = balance - amount;
        return true;
    }

    public String toString() {
        return owner + " (" + type + "): " + balance;
    }

    public static void main(String[] args) {
        BankAccount a = new BankAccount("Asha", 500.0);
        a.deposit(250.0);
        a.deposit(-40.0);
        System.out.println(a.withdraw(1000.0));
        System.out.println(a.withdraw(700.0));
        System.out.println(a);
    }
}
```
Its `main` prints `false`, `true`, `Asha (Savings): 50.0`.

```java
// Lesson 23 — ATM (reference, as far as class gets). A PIN check with three tries, then a menu
// loop with "balance" and "exit". Deposit and withdraw are the homework.
// The lines to look at: ONE Scanner, made before any loop; the loops end on their conditions.

import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {
        final int PIN = 1234;
        BankAccount account = new BankAccount("Asha", 500.0);
        Scanner in = new Scanner(System.in);

        int tries = 0;
        boolean unlocked = false;
        while (!unlocked && tries < 3) {
            System.out.print("PIN: ");
            int guess = in.nextInt();
            tries++;
            if (guess == PIN) {
                unlocked = true;
            } else {
                System.out.println("Wrong PIN.");
            }
        }

        if (!unlocked) {
            System.out.println("Card kept. Please contact the bank.");
        } else {
            int choice = 0;
            while (choice != 4) {
                System.out.println("1 Balance   4 Exit");
                System.out.print("Choice: ");
                choice = in.nextInt();
                if (choice == 1) {
                    System.out.println(account);
                } else if (choice != 4) {
                    System.out.println("Not an option.");
                }
            }
            System.out.println("Goodbye.");
        }
        in.close();
    }
}
```
With `1111`, `1234`, `1`, `7`, `4` piped in: `Wrong PIN.`, then the balance `Asha (Savings): 500.0`,
`Not an option.` and `Goodbye.` With `1`, `2`, `3`: three `Wrong PIN.` lines and
`Card kept. Please contact the bank.`

The reflection's model answer: `withdraw` doesn't know who is calling it. The ATM wants "Refused.", a phone
app wants a red banner, a test wants nothing printed at all. If `withdraw` returns `true` or `false`, every
caller can decide; if it prints, every caller gets the same words whether it wants them or not — and on the
exam, a method that should return but prints loses the point.

## 5. Practice projects

**Help desk tickets**, with the stretch (`escalate`):

```java
// Lesson 23 practice — Ticket, for the HelpDesk. The 2024 version had no constructor and a setter
// that accepted anything; this one starts valid and stays valid.
// The lines to look at: setPriority and escalate refuse a change that would break the ticket.

public class Ticket {
    private String issue;
    private String priority;     // always "Low", "Medium" or "High"

    /** If priority isn't one of the three, the ticket starts as "Low". */
    public Ticket(String issue, String priority) {
        this.issue = issue;
        this.priority = "Low";
        setPriority(priority);
    }

    public String getIssue() {
        return issue;
    }

    public String getPriority() {
        return priority;
    }

    /** Changes the priority if newPriority is "Low", "Medium" or "High". Returns true if it changed it. */
    public boolean setPriority(String newPriority) {
        if (newPriority.equals("Low") || newPriority.equals("Medium") || newPriority.equals("High")) {
            priority = newPriority;
            return true;
        }
        return false;
    }

    /** Stretch. Low becomes Medium, Medium becomes High. Returns false if it's already High. */
    public boolean escalate() {
        if (priority.equals("Low")) {
            priority = "Medium";
            return true;
        } else if (priority.equals("Medium")) {
            priority = "High";
            return true;
        }
        return false;
    }

    public String getAdvice() {
        if (priority.equals("High")) {
            return "This is a critical issue.";
        } else if (priority.equals("Medium")) {
            return "This issue will be handled soon.";
        }
        return "This issue will be handled later.";
    }

    public String toString() {
        return "[" + priority + "] " + issue;
    }

    public static void main(String[] args) {
        Ticket t = new Ticket("Printer jammed", "medium");
        System.out.println(t);
        System.out.println(t.setPriority("Urgent") + " " + t.setPriority("High"));
        System.out.println(t + " — " + t.getAdvice());
        Ticket u = new Ticket("Wi-Fi slow", "Low");
        System.out.println(u.escalate() + " " + u.escalate() + " " + u.escalate() + " " + u);
    }
}
```
Prints `[Low] Printer jammed`, `false true`, `[High] Printer jammed — This is a critical issue.`,
`true true false [High] Wi-Fi slow`.

```java
// Lesson 23 practice — HelpDesk. Reads tickets until the issue typed is "done",
// then reports how many were High.

import java.util.Scanner;

public class HelpDesk {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int total = 0;
        int high = 0;
        System.out.print("Issue (or done): ");
        String issue = in.nextLine();
        while (!issue.equals("done")) {
            System.out.print("Priority (Low/Medium/High): ");
            Ticket t = new Ticket(issue, in.nextLine());
            System.out.println(t + " — " + t.getAdvice());
            total++;
            if (t.getPriority().equals("High")) {
                high++;
            }
            System.out.print("Issue (or done): ");
            issue = in.nextLine();
        }
        System.out.println(total + " tickets, " + high + " High.");
        in.close();
    }
}
```
With `Printer jammed`, `High`, `Mouse`, `low`, `Server down`, `High`, `done` piped in, it shows the three
tickets (the Mouse ticket as `[Low]`, because `low` isn't valid and the ticket starts Low) and ends
`3 tickets, 2 High.`

**User authentication**, with the stretch (`SafeUser`):

```java
// Lesson 23 practice — User. There is no getPassword: the password never leaves the object.
// The only question anyone can ask is "is this the password?", and the only change is through
// changePassword, which needs the old one.

public class User {
    private String userId;
    private String password;

    public User(String userId, String password) {
        this.userId = userId;
        this.password = password;
    }

    public String getUserId() {
        return userId;
    }

    public boolean checkPassword(String attempt) {
        return password.equals(attempt);
    }

    /** Changes the password if oldPassword is right and newPassword has at least 8 characters.
     *  Returns true if it changed it. */
    public boolean changePassword(String oldPassword, String newPassword) {
        if (checkPassword(oldPassword) && newPassword.length() >= 8) {
            password = newPassword;
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        User u = new User("asha", "sunflower");
        System.out.println(u.checkPassword("Sunflower") + " " + u.checkPassword("sunflower"));
        System.out.println(u.changePassword("wrong", "longenough") + " " + u.changePassword("sunflower", "short"));
        System.out.println(u.changePassword("sunflower", "marigold9") + " " + u.checkPassword("marigold9"));
    }
}
```
Prints `false true`, `false false`, `true true`.

```java
// Lesson 23 practice — Authentication. Sign up, then log in with three tries.
// The 2024 version made a new Scanner in each method, so the login read nothing and crashed when
// the input was piped in. Here there is one Scanner, made once and passed nowhere.

import java.util.Scanner;

public class Authentication {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("New user id: ");
        String id = in.nextLine();
        System.out.print("New password (8+ characters): ");
        String pw = in.nextLine();
        while (pw.length() < 8) {
            System.out.print("Too short. New password (8+ characters): ");
            pw = in.nextLine();
        }
        User user = new User(id, pw);
        System.out.println("Signed up as " + user.getUserId() + ".");

        int tries = 0;
        boolean loggedIn = false;
        while (!loggedIn && tries < 3) {
            System.out.print("User id: ");
            String tryId = in.nextLine();
            System.out.print("Password: ");
            String tryPw = in.nextLine();
            tries++;
            if (tryId.equals(user.getUserId()) && user.checkPassword(tryPw)) {
                loggedIn = true;
            } else {
                System.out.println("Invalid credentials.");
            }
        }
        if (loggedIn) {
            System.out.println("Login successful.");
        } else {
            System.out.println("Locked out after 3 tries.");
        }
        in.close();
    }
}
```
With `asha`, `abc`, `sunflower`, `asha`, `nope`, `asha`, `sunflower` piped in: one "Too short", signed up,
one invalid login, then `Login successful.` With three wrong passwords: `Locked out after 3 tries.`

```java
// Lesson 23 practice stretch — SafeUser. Stores a fingerprint of the password, never the password.
// Anyone who reads the field sees a number that doesn't give the password back.
// This is a classroom fingerprint, not real security: real systems use a slow, salted hash.

public class SafeUser {
    private static final String ALPHABET =
        "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    private String userId;
    private int fingerprint;

    public SafeUser(String userId, String password) {
        this.userId = userId;
        fingerprint = fingerprintOf(password);
    }

    /** Returns a number from 0 to 1000002 that depends on every character of s and its position. */
    private static int fingerprintOf(String s) {
        int f = 7;
        for (int i = 0; i < s.length(); i++) {
            int code = ALPHABET.indexOf(s.substring(i, i + 1)) + 1;   // 0 for any other character
            f = (f * 31 + code) % 1000003;
        }
        return f;
    }

    public String getUserId() {
        return userId;
    }

    public boolean checkPassword(String attempt) {
        return fingerprintOf(attempt) == fingerprint;
    }

    public boolean changePassword(String oldPassword, String newPassword) {
        if (checkPassword(oldPassword) && newPassword.length() >= 8) {
            fingerprint = fingerprintOf(newPassword);
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        SafeUser u = new SafeUser("asha", "sunflower");
        System.out.println(u.fingerprint);
        System.out.println(u.checkPassword("sunflower") + " " + u.checkPassword("sunfloewr"));
        System.out.println(fingerprintOf("ab") + " " + fingerprintOf("ba"));
    }
}
```
Prints `494084`, `true false`, `6760 6790`: the same letters in a different order give different
fingerprints, because each step multiplies by 31 before adding.

Model answer to the written part: a stored password can be stolen — by anyone who reads the database, a
backup or a log — and people reuse passwords, so one leak opens their other accounts. Systems store only a
fingerprint (a hash) and compare fingerprints, so a stolen database doesn't reveal the passwords. This one isn't
good enough because it's fast and has only about a million possible values: a program could try every short
password in seconds, and many different passwords share a fingerprint. Real systems use slow hashes with a
random "salt" per user. Accept any answer that names theft or reuse, and the fact that ours is easy to reverse
or collide.

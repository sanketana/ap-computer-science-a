# Homework — Lesson 23

## 1. Finish the ATM

Your `ATM.java` has a PIN check and a menu with `1 Balance` and `4 Exit`. Add the other two options:

```
1 Balance   2 Deposit   3 Withdraw   4 Exit
```

- **2 Deposit:** ask for an amount, deposit it, show the account.
- **3 Withdraw:** ask for an amount, try to withdraw it. If `withdraw` returns `true`, show the account; if it
  returns `false`, print `Refused.` The printing happens in the ATM, not in `BankAccount`.

Keep one `Scanner` for the whole program, and keep the loop's condition `choice != 4`.

## 2. Count the transactions

Grow `BankAccount.java` with three more instance variables and their accessors:

```java
public int getTransactions()        // how many deposits and withdrawals actually happened
public double getLastDeposit()      // the amount of the most recent successful deposit
public double getLastWithdrawal()   // the amount of the most recent successful withdrawal
```

A refused deposit or withdrawal doesn't count and doesn't change the "last" amounts. When the user chooses
`4 Exit`, the ATM prints the number of transactions before `Goodbye.`

Before you run it, work out on paper what an account opened with 500.0 reports after: deposit 200, withdraw
1000, withdraw 600, deposit −5. Write down the balance, the transaction count, the last deposit and the last
withdrawal. Then type exactly those into your ATM and check.

## 3. Stretch — a minimum balance

The bank wants every account to keep at least 100.0 in it. Add a constant to `BankAccount`:

```java
private final double MIN_BALANCE = 100.0;
```

and change `withdraw` so it refuses any withdrawal that would leave less than `MIN_BALANCE`. Which accounts
does this affect that the old rule didn't? Test an account with 750.0: withdrawing 700 should now be refused,
and withdrawing 650 allowed, leaving exactly 100.0.

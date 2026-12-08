# Practice — static, Scope and this

Two projects for when `BankAccount` numbers its accounts, and there's time left. Take either one.

## Practice Projects

### 1. Raffle

Write `RaffleTicket.java`. Tickets cost 50 each. The raffle as a whole keeps track of how many tickets have
been sold and how much money is in the pot; each ticket has its own number and owner. Numbers start at 1 and
are **never reused**, even in a later raffle.

```java
public RaffleTicket(String owner)
public int getNumber()
public String getOwner()
public static int getSold()
public static int getPot()
public boolean isSameOwner(RaffleTicket other)   // compare this.owner with other.owner
public boolean isWinner(int winningNumber)
public static int drawWinner()     // a random number among the tickets sold in this raffle; 0 if none
public static void newRaffle()     // nothing sold, empty pot — but numbering carries on
```

Decide which variables are `static` and which aren't before you write a line. `drawWinner` is the tricky
one: after `newRaffle()`, ticket 1 must never win again. Work out the first number of the current raffle from
the next number and the number sold.

**The stretch:** write `Ledger.java` with a `private static String log` and a static `record(RaffleTicket t)`
that adds the ticket's number and owner to the log. Make `RaffleTicket`'s constructor call
`Ledger.record(this);`, so every ticket records itself the moment it's made. What would `record` get if the
call came before `number` was set?

**Done when:** three tickets are numbered 1, 2, 3 with 150 in the pot; 1,000 draws all land between 1 and 3;
after `newRaffle()` a draw returns 0, and the next ticket is number 4 and the only possible winner; and you can
say, for every variable, whether it's static and why.

### 2. Scope detective

Every one of the commented variables below is called `count`, and they are four different variables. Copy it
into `ScopeDetective.java`.

```java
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

First, without running it: for every use of the name `count`, write which of the four (or `main`'s own local)
it means. Then predict all six lines. Then run it.

**The stretch:** write `ScopeRenamed.java`, the same program with every variable given its own name, so that
no name hides another and `this.` is never needed. It must print exactly the same six lines.

**Done when:** your six predicted lines match the real ones, or you can say which `count` you mixed up;
`ScopeRenamed` prints the same output; and you can say why `main`'s `count` is still 10 after `shout`.

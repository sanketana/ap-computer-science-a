# Practice — FRQ 2: Class Design

Two projects for when the FRQ is marked and logged and there's time left. Take either one.

## Practice Projects

### 1. Class from a table

All you get is a table. Work out the class from it: its name, its constructor's parameters, each method's
header, and what every object must remember. Then write `VendingSlot.java`.

| Statement | Returns |
|---|---|
| `VendingSlot chips = new VendingSlot("Chips", 2, 20);` | |
| `chips.buy(50);` | `30` |
| `chips.buy(10);` | `-1` |
| `chips.getLeft();` | `1` |
| `chips.buy(20);` | `0` |
| `chips.buy(20);` | `-1` |
| `chips.restock(5);` | |
| `chips.getLeft();` | `5` |
| `chips.getTakings();` | `40` |
| `System.out.println(chips);` | prints `Chips: 5 left at 20` |

Before you write any code, write one sentence for each row saying what the call did. Two different rows
return `-1` for two different reasons.

**The stretch:** a slot holds at most 10 items. Add a constant for that; make the constructor and `restock`
respect it, and change `restock` so it returns how many items didn't fit. Add `isSoldOut()`. Write a new table
with at least six rows that tests the limit, including a restock that only partly fits.

**Done when:** a `main` runs every row of the table and prints exactly the values in the Returns column; every
instance variable is `private`; and for the stretch, `restock(8)` on a slot holding 7 returns 5 and leaves 10
in the slot.

### 2. Set an FRQ 2

Write your own FRQ 2 in the exam's format, for someone else to answer:

- a description of a class in words — what it represents, what its constructor is given, and what each
  method does, including any precondition;
- a table of at least eight example calls and what each returns, in which **the last rows test the special
  case** (a reset, a limit, a refill);
- a 7-point scoring guide in the official shape: class header, private instance variables, constructor
  header, constructor body, method header(s), the algorithm, and the return — with at least one "will not
  earn the point if" line for each;
- a model answer.

**The stretch:** write the class so that it needs **two** methods that change the object, and make the second
depend on the first (a bus that's boarded, then arrives). Then write two wrong answers: one that earns every
point except the algorithm, and one that earns the algorithm and loses two structure points.

**Done when:** your model answer compiles and a `main` reproduces every row of your table; each scoring
criterion is something a reader could decide yes or no; and your teacher has answered the question under time
and been marked with your guide.

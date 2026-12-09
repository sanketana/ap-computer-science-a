# Solutions — Lesson 26 (teacher only)

## 1. The Unit 3 practice set

Every question is original. Each snippet was run on JDK 21 and the keyed answer is the actual output;
for questions 1 and 9, each option was compiled separately, and only the keyed one compiles.

**Key:** 1 C · 2 B · 3 D · 4 A · 5 C · 6 B · 7 D · 8 A · 9 B · 10 C · 11 D · 12 A.

| Q | topic | correct | where the wrong options come from |
|---|---|---|---|
| 1 | 3.3 | C | A: `on has private access in Lamp`; B: a method used without `()` — `cannot find symbol`; D: an instance method called on the class — `non-static method toggle() cannot be referenced from a static context` |
| 2 | 3.4 | `null 30` | A: `name = name` read as setting the field; C: both assignments read as shadowed; D: the shadowing applied to the wrong one |
| 3 | 3.5 | `false 0` | A: the third call missed (6 − 6); B: no check in `take`, so 10 − 4 − 7 − 6 = −7, and `ok` true; C: `ok` read as the third call's result |
| 4 | 3.5 | `12 20` | B: `a` taken as a live link to the area; C: the first `grow` missed; D: the second `grow` missed |
| 5 | 3.6 | `2 2 1` | A: `b = a` read as a copy of the object; B: `a` and `b` counted separately; D: `c` taken as the same object too |
| 6 | 3.6 | `2` | A: the method read as changing nothing; C: every `increment` taken to reach `k`; D: `c = new Counter()` taken to replace the caller's object |
| 7 | 3.6 | `2 0 true` | A: `r` read as a copy; B: the increment counted but `==` read as comparing contents of different objects; C: `bigger` read as returning `q` |
| 8 | 3.7 | `10 20 2` | B: `t3 = t2` counted as a third ticket; C: `sold` read as an instance variable; D: `seat` read from `sold` at print time |
| 9 | 3.7 | B | A: an instance variable in a static method; C: `this` in a static method; D: an instance method called from a static method — each a "static context" error |
| 10 | 3.8 | `8` | A: `add` taken to change the field (4, 9, cap 10, 13); B: every call adds and the cap ignored; D: `addTo` read as shadowed too |
| 11 | 3.9 | `Bruno (0)` | A: `age = this.age` read the right way round; B: both read as shadowed; C: it compiles — the assignment is legal, just backwards |
| 12 | 3.2 | A | B: public fields break encapsulation and fix nothing; C: counting the field doesn't change who it leaves out; D: the same two choices in another type |

Question 10 is lesson 25's `Scoreboard` bug in a new place; question 11 is lesson 22's shadowing bug written
backwards. If either is missed, the error-log row should name the rule, not the question.

## 2. Mark it and log it

There's no single answer. Look for "why" entries that name a rule ("`b = a` copies the reference, not the
object") rather than an attitude ("rushed"). Questions 5–7 are one idea — a variable holds a reference — asked
three ways; a student who misses two of them needs lesson 24's box-and-arrow drawing again before lesson 28,
where arrays are objects too.

## 3. Stretch — a second FRQ 2

**Model answer** (the `main` runs the question's table; the exam answer is the class without it):

```java
// Sanketana FRQ 2 practice — StreakCounter, model solution.
// main runs the question's example table; the exam answer is the class without main.

public class StreakCounter {
    private String habit;
    private int current;
    private int best;

    public StreakCounter(String habit) {
        this.habit = habit;
        current = 0;
        best = 0;
    }

    public int logDay(boolean done) {
        if (done) {
            current++;
        } else {
            current = 0;
        }
        if (current > best) {
            best = current;
        }
        return current;
    }

    public int getBest() {
        return best;
    }

    public static void main(String[] args) {
        StreakCounter reading = new StreakCounter("reading");
        System.out.println(reading.logDay(true));    // 1
        System.out.println(reading.logDay(true));    // 2
        System.out.println(reading.logDay(false));   // 0
        System.out.println(reading.getBest());       // 2
        System.out.println(reading.logDay(true));    // 1
        System.out.println(reading.logDay(true));    // 2
        System.out.println(reading.logDay(true));    // 3
        System.out.println(reading.getBest());       // 3
        StreakCounter piano = new StreakCounter("piano");
        System.out.println(piano.logDay(false));     // 0
        System.out.println(piano.getBest());         // 0
    }
}
```

It prints `1 2 0 2 1 2 3 3 0 0`, one per line — every row of the table.

**Scoring guide, 7 points** (Sanketana-written, in the shape of the official guidelines):

| # | Criterion | Will not earn the point if… |
|---|---|---|
| 1 | Class header `public class StreakCounter` | `private class`; brackets after the name; code outside the class |
| 2 | Private instance variables for the current streak and the best streak | either is `public` or `static`; either is declared inside a method; only one streak is kept |
| 3 | Constructor header `public StreakCounter(String ___)` | a return type; `static` or `private`; a parameter other than one `String` |
| 4 | Constructor initialises the state: both streaks start at 0 (explicitly or by default) and the habit is stored if a field for it exists | a local variable is assigned instead of the field; the parameter is assigned to itself |
| 5 | Method headers `public int logDay(boolean ___)` and `public int getBest()` | either is missing `public`; a wrong return or parameter type |
| 6 | **(algorithm)** `logDay` adds 1 to the current streak when the parameter is `true`, sets it to 0 when `false`, and updates the best whenever the current streak is greater | the reset is missing; the best is updated before the increment and never after; the best is set to the current streak even when it's smaller |
| 7 | `logDay` returns the updated current streak and `getBest` returns the best | a value is printed as well as or instead of returned; `logDay` returns the best; a return is missing in one branch |

**Where it goes wrong:**
- `best = current;` on every call. Row four then returns 0, not 2.
- Updating the best only in the `true` branch is **fine**; updating it only in the `false` branch (when a streak
  ends) misses a streak still running: row nine returns 2.
- `piano` must report 0 and 0. An answer that starts the streak at 1 fails both rows.

## 4. Classwork — the 2026 FRQ 2, timed

The question and its scoring guidelines are College Board material: mark from the official PDF
(<https://apcentral.collegeboard.org/media/pdf/ap26-sg-computer-science-a.pdf>, Question 2), which has the
model solution and every decision rule. Don't reproduce them in the student's notes. Marking notes for this
course, in the order of the seven criteria:

1. **Class header.** Brackets after the name or any modifier other than `public` loses it.
2. **Instance variables.** The object has to remember **two** amounts: what's in it now and what it holds
   when full, because the refill happens long after the constructor has run. An answer with only the current
   amount loses this point (and usually point 6). `static`, missing `private`, or a declaration inside the
   constructor each lose it.
3. **Constructor header.** One `double` parameter, no return type.
4. **Constructor body.** The bottle starts full: the capacity comes from the parameter. Assigning a local
   variable, or not using the parameter, loses it.
5. **Method header.** `public`, the return type and parameter type from the table, the exact name.
6. **Algorithm.** Subtract the amount used from the **instance variable**; then, if the new amount is less
   than a quarter of the capacity, set it back to the capacity. Check three things in order: the instance
   variable is changed (not a local copy); the test uses the *new* amount; the refill sets it to the capacity.
   An integer `1 / 4` is 0 — that answer never refills.
7. **Return.** The amount after the update and any refill. Printing it as well loses the point.

Trace the table's last row of each object with the student: it's the one that tests the refill. Record the
timed score and the time they stopped at the top of their file.

## 5. Practice projects

**Class from a table**, `VendingSlot`:

```java
// Practice — Class from a table: VendingSlot, reverse-engineered from its example calls.
// buy returns the change, or -1 if nothing was sold (too little money, or the slot is empty).

public class VendingSlot {
    private String item;
    private int left;
    private int price;
    private int takings;

    public VendingSlot(String item, int left, int price) {
        this.item = item;
        this.left = left;
        this.price = price;
        takings = 0;
    }

    public int buy(int paid) {
        if (left == 0 || paid < price) {
            return -1;
        }
        left--;
        takings += price;
        return paid - price;
    }

    public void restock(int count) {
        left += count;
    }

    public int getLeft() {
        return left;
    }

    public int getTakings() {
        return takings;
    }

    public String toString() {
        return item + ": " + left + " left at " + price;
    }

    public static void main(String[] args) {
        VendingSlot chips = new VendingSlot("Chips", 2, 20);
        System.out.println(chips.buy(50));       // 30
        System.out.println(chips.buy(10));       // -1
        System.out.println(chips.getLeft());     // 1
        System.out.println(chips.buy(20));       // 0
        System.out.println(chips.buy(20));       // -1
        chips.restock(5);
        System.out.println(chips.getLeft());     // 5
        System.out.println(chips.getTakings());  // 40
        System.out.println(chips);               // Chips: 5 left at 20
    }
}
```

It prints `30`, `-1`, `1`, `0`, `-1`, `5`, `40`, `Chips: 5 left at 20`. The two `-1` rows are different:
row three pays too little, row six finds the slot empty. An answer that checks only the money sells a sixth
packet that isn't there and returns `0`.

**The stretch**, with a capacity of 10:

```java
// Practice — Class from a table, the stretch: a slot holds at most CAPACITY items.
// restock adds what fits and returns how many didn't fit.

public class VendingSlot {
    public static final int CAPACITY = 10;

    private String item;
    private int left;
    private int price;
    private int takings;

    public VendingSlot(String item, int left, int price) {
        this.item = item;
        if (left > CAPACITY) {
            this.left = CAPACITY;
        } else {
            this.left = left;
        }
        this.price = price;
        takings = 0;
    }

    public int buy(int paid) {
        if (left == 0 || paid < price) {
            return -1;
        }
        left--;
        takings += price;
        return paid - price;
    }

    public int restock(int count) {
        int space = CAPACITY - left;
        if (count <= space) {
            left += count;
            return 0;
        }
        left = CAPACITY;
        return count - space;
    }

    public boolean isSoldOut() {
        return left == 0;
    }

    public int getLeft() {
        return left;
    }

    public int getTakings() {
        return takings;
    }

    public String toString() {
        return item + ": " + left + " left at " + price;
    }

    public static void main(String[] args) {
        VendingSlot chips = new VendingSlot("Chips", 2, 20);
        System.out.println(chips.buy(50));        // 30
        System.out.println(chips.buy(10));        // -1
        System.out.println(chips.buy(20));        // 0
        System.out.println(chips.isSoldOut());    // true
        System.out.println(chips.buy(20));        // -1
        System.out.println(chips.restock(5));     // 0
        System.out.println(chips.restock(8));     // 3
        System.out.println(chips);                // Chips: 10 left at 20
        System.out.println(chips.getTakings());   // 40
    }
}
```

It prints `30`, `-1`, `0`, `true`, `-1`, `0`, `3`, `Chips: 10 left at 20`, `40`. On a slot holding 7,
`restock(8)` has room for 3, returns 5 and leaves 10.

**Set an FRQ 2.** There's no single answer; check it against the **Done when** line. An example of a finished
question, for comparison: a `ShuttleBus` is made with the number of seats. `board(people)` puts as many
people on as there are free seats and returns how many were left at the stop; `arrive()` empties the bus and
counts one trip if anyone was on board; `getTrips()` returns the trip count. Table: `board(5)` → 0,
`board(9)` → 2, `arrive()`, `getTrips()` → 1, `arrive()` (empty), `getTrips()` → 1, `board(12)` → 0,
`board(1)` → 1. Its algorithm point is "boards only up to the free seats and returns the number left behind";
the last two rows test the bus being full again after an empty arrival. Model answer:

```java
// Practice — Set an FRQ 2: an example question's model answer, ShuttleBus.
// board returns how many people were left at the stop; arrive empties the bus and counts the trip.

public class ShuttleBus {
    private int seats;
    private int onBoard;
    private int trips;

    public ShuttleBus(int seats) {
        this.seats = seats;
        onBoard = 0;
        trips = 0;
    }

    public int board(int people) {
        int free = seats - onBoard;
        if (people <= free) {
            onBoard += people;
            return 0;
        }
        onBoard = seats;
        return people - free;
    }

    public void arrive() {
        if (onBoard > 0) {
            trips++;
        }
        onBoard = 0;
    }

    public int getTrips() {
        return trips;
    }

    public static void main(String[] args) {
        ShuttleBus bus = new ShuttleBus(12);
        System.out.println(bus.board(5));     // 0
        System.out.println(bus.board(9));     // 2
        bus.arrive();
        System.out.println(bus.getTrips());   // 1
        bus.arrive();
        System.out.println(bus.getTrips());   // 1
        System.out.println(bus.board(12));    // 0
        System.out.println(bus.board(1));     // 1
    }
}
```

It prints `0`, `2`, `1`, `1`, `0`, `1`.

**The stretch's two wrong answers**, as a student might write them on paper. The first earns every point
except the algorithm (it boards everyone, so `board(9)` returns 0, not 2):

```java
public class ShuttleBus {
    private int seats;
    private int onBoard;
    private int trips;

    public ShuttleBus(int seats) {
        this.seats = seats;
    }

    public int board(int people) {
        onBoard += people;
        return 0;
    }

    public void arrive() {
        trips++;
        onBoard = 0;
    }

    public int getTrips() {
        return trips;
    }
}
```

The second earns the algorithm and loses two structure points: point 2 (public fields) and point 3 (a
constructor with `void` is a method, so the constructor header is wrong — and `seats` is never set):

```java
public class ShuttleBus {
    public int seats;
    public int onBoard;
    public int trips;

    public void ShuttleBus(int s) {
        seats = s;
    }

    public int board(int people) {
        int free = seats - onBoard;
        if (people <= free) {
            onBoard += people;
            return 0;
        }
        onBoard = seats;
        return people - free;
    }

    public void arrive() {
        if (onBoard > 0) {
            trips++;
        }
        onBoard = 0;
    }

    public int getTrips() {
        return trips;
    }
}
```

The first one's `arrive` also counts empty trips — a second algorithm slip in the same answer, which is what
a reader sees in real responses.

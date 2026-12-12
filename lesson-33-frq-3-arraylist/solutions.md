# Solutions — Lesson 33 (teacher only)

## 1. A second FRQ 3 — `removeUnderAge`

**The exam answer** is the method alone:

```java
public ArrayList<String> removeUnderAge(int minAge)
{
    ArrayList<String> removed = new ArrayList<String>();
    for (int i = 0; i < members.size(); i++)
    {
        if (members.get(i).getAge() < minAge)
        {
            removed.add(members.get(i).getName());
            members.remove(i);
            i--;
        }
    }
    return removed;
}
```

**Runnable version**, with the given class and both correct loop shapes (the stretch is
`removeUnderAgeBackwards`):

```java
// Lesson 33 homework — Member: one member of a club, with a name and an age.
// Given with the question; the student writes only Club's removeUnderAge.

public class Member {
    private String name;
    private int age;

    public Member(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String toString() {
        return name + " " + age;
    }

    public static void main(String[] args) {
        System.out.println(new Member("Ira", 15));
    }
}
```

```java
// Lesson 33 homework — Club, model answer to the Sanketana FRQ 3: removeUnderAge removes every
// member younger than minAge and returns their names in the order they were in the list.
// The exam answer is the removeUnderAge method alone; the rest makes it runnable.

import java.util.ArrayList;

public class Club {
    private ArrayList<Member> members;

    public Club() {
        members = new ArrayList<Member>();
    }

    public void join(Member m) {
        members.add(m);
    }

    public ArrayList<String> removeUnderAge(int minAge) {
        ArrayList<String> removed = new ArrayList<String>();
        for (int i = 0; i < members.size(); i++) {
            if (members.get(i).getAge() < minAge) {
                removed.add(members.get(i).getName());
                members.remove(i);
                i--;
            }
        }
        return removed;
    }

    /** The other correct shape: walk backwards, and add each name at the front. */
    public ArrayList<String> removeUnderAgeBackwards(int minAge) {
        ArrayList<String> removed = new ArrayList<String>();
        for (int i = members.size() - 1; i >= 0; i--) {
            if (members.get(i).getAge() < minAge) {
                removed.add(0, members.get(i).getName());
                members.remove(i);
            }
        }
        return removed;
    }

    public String toString() {
        return members.toString();
    }

    public static Club sample() {
        Club c = new Club();
        c.join(new Member("Ira", 15));
        c.join(new Member("Tom", 12));
        c.join(new Member("Max", 11));
        c.join(new Member("Zoe", 17));
        c.join(new Member("Ana", 13));
        return c;
    }

    public static void main(String[] args) {
        Club chess = sample();
        System.out.println(chess.removeUnderAge(13) + " " + chess);
        System.out.println(chess.removeUnderAge(13) + " " + chess);
        Club again = sample();
        System.out.println(again.removeUnderAgeBackwards(13) + " " + again);
        Club young = sample();
        System.out.println(young.removeUnderAge(18) + " " + young);
        System.out.println(new Club().removeUnderAge(10));
    }
}
```

Output, checked on JDK 21:

```
[Tom, Max] [Ira 15, Zoe 17, Ana 13]
[] [Ira 15, Zoe 17, Ana 13]
[Tom, Max] [Ira 15, Zoe 17, Ana 13]
[Ira, Tom, Max, Zoe, Ana] []
[]
```

Rows: the example; the same call again (nobody left to remove); the backward version on a fresh club; everyone
under age; an empty club.

**Scoring guide, 5 points** (Sanketana-written, in the shape of the official guidelines):

| # | Criterion | Will not earn the point if… |
|---|---|---|
| 1 | Accesses every element of `members`, with no bounds errors and no element skipped by the loop's indexing | `[ ]` or `length` on the list; `i <= members.size()`; an enhanced `for` that removes (it throws) |
| 2 | Calls `getAge()` and `getName()` correctly on a `Member` | either is called on the list or on anything but a `Member`; a misspelling; missing `()` |
| 3 | Compares the age with `minAge` correctly | `<=` (Ana, who is exactly 13, would be removed); comparing the name, or the index, with `minAge` |
| 4 | Creates a new `ArrayList<String>` once, and adds a name to it only when the member is removed | the list is created inside the loop; names are added unconditionally; the `Member` is added instead of the name |
| 5 | **(algorithm)** Removes all and only the members under `minAge`, returns their names in their original order, and leaves the rest in order | a forward loop with no `i--` (Max is skipped and stays); a backward loop that adds names at the end (the names come back reversed); the list is returned before the loop finishes; names are printed |

**Where it goes wrong** (both checked on JDK 21):

- **Forward, no step back:** returns `[Tom]` and leaves `[Ira 15, Max 11, Zoe 17, Ana 13]`. Max slid into
  Tom's index after the remove and was never checked. Points 1–4 can still be earned; point 5 is lost. The
  example puts Tom and Max next to each other on purpose.
- **Backward, `add` at the end:** returns `[Max, Tom]` — every name is found, in the reverse order. Point 5 is
  lost on the order alone. `removed.add(0, name)` fixes it.
- **`removed.add(members.remove(i).getName());`** is correct and neat: `remove` returns the `Member` it took
  out. Credit it.

## 2. Mark it and log it

Look for rows that name a rule tied to a criterion: "point 5: walking forwards I need `i--` after `remove`"
rather than "made a mistake with the loop". A student whose self-mark is more generous than yours on point 5
needs the "Where it goes wrong" traces, run on their own answer in VS Code.

## 3. Stretch — the other way round

- **Backward loop, `add` at the end:** `[Max, Tom]`. The loop meets Max (index 2) before Tom (index 1), so
  Max is added first. Fix: `removed.add(0, name)` puts each name in front of the ones found later, which
  restores the order.
- **Forward loop, no step back:** `[Tom]`. After Tom is removed at index 1, Max moves to index 1, and `i`
  moves on to 2 — Zoe. Max is never checked.

## 4. Classwork — the 2026 FRQ 3, timed

The question and its scoring guidelines are on AP Central (links in the plan's §3); no model answer is copied
here. Mark with the official guidelines on screen. The plan's §8 lists where answers to this question lose
each point; the two that matter most:

- **The same index in both lists.** `historyList.get(i)` beside `mathList.get(i)` assumes each student sits at
  the same position in both lists. Ask the student to trace the question's example with their code: the
  answer won't match the one the question gives, and for lists of different lengths the shorter one runs out.
  For each history record, the whole math list has to be searched for the same ID.
- **`==` on IDs.** IDs are Strings; compare them with `equals`.

Record the score out of 5, and the time the student stopped, at the top of their answer file.

## 5. Practice projects

**Rainfall Log (with the stretch):**

```java
// Lesson 33 practice — DayRecord: one line of rainfall.txt, a date and the rain that fell, in mm.

public class DayRecord {
    private String date;
    private double mm;

    public DayRecord(String date, double mm) {
        this.date = date;
        this.mm = mm;
    }

    public String getDate() {
        return date;
    }

    public double getMm() {
        return mm;
    }

    public String toString() {
        return date + " " + mm;
    }

    public static void main(String[] args) {
        System.out.println(new DayRecord("2026-06-07", 30.5));
    }
}
```

```java
// Lesson 33 practice — Rainfall Log: an ArrayList<DayRecord> loaded from rainfall.txt (date,mm
// lines, no count). wetDays counts, totalMm sums, wettest finds, removeDry removes in place;
// the stretch, longestDryRun, finds the longest run of days in a row with no rain.
// Run it from the folder that holds rainfall.txt.

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class RainLog {
    private ArrayList<DayRecord> days;

    public RainLog() {
        days = new ArrayList<DayRecord>();
    }

    public void loadFrom(String fileName) throws IOException {
        Scanner in = new Scanner(new File(fileName));
        while (in.hasNext()) {
            String[] parts = in.nextLine().split(",");
            days.add(new DayRecord(parts[0], Double.parseDouble(parts[1])));
        }
        in.close();
    }

    public int size() {
        return days.size();
    }

    /** Returns the number of days with more than threshold mm of rain. */
    public int wetDays(double threshold) {
        int count = 0;
        for (DayRecord d : days) {
            if (d.getMm() > threshold) {
                count++;
            }
        }
        return count;
    }

    public double totalMm() {
        double total = 0.0;
        for (DayRecord d : days) {
            total += d.getMm();
        }
        return total;
    }

    /** Returns the day with the most rain (the first if two tie), or null if the log is empty. */
    public DayRecord wettest() {
        if (days.size() == 0) {
            return null;
        }
        DayRecord best = days.get(0);
        for (DayRecord d : days) {
            if (d.getMm() > best.getMm()) {
                best = d;
            }
        }
        return best;
    }

    /** Stretch: the length of the longest run of consecutive days with 0.0 mm. */
    public int longestDryRun() {
        int longest = 0;
        int current = 0;
        for (DayRecord d : days) {
            if (d.getMm() == 0.0) {
                current++;
                if (current > longest) {
                    longest = current;
                }
            } else {
                current = 0;
            }
        }
        return longest;
    }

    /** Removes every day with 0.0 mm; returns how many were removed. */
    public int removeDry() {
        int removed = 0;
        for (int i = days.size() - 1; i >= 0; i--) {
            if (days.get(i).getMm() == 0.0) {
                days.remove(i);
                removed++;
            }
        }
        return removed;
    }

    public static void main(String[] args) throws IOException {
        RainLog june = new RainLog();
        june.loadFrom("rainfall.txt");
        System.out.println(june.size() + " days, " + june.totalMm() + " mm");
        System.out.println("Over 5 mm: " + june.wetDays(5.0) + " days");
        System.out.println("Wettest: " + june.wettest());
        System.out.println("Longest dry run: " + june.longestDryRun() + " days");
        System.out.println("Removed " + june.removeDry() + " dry days, " + june.size() + " left");
        System.out.println("Longest dry run now: " + june.longestDryRun());
        System.out.println(new RainLog().wettest());
    }
}
```

Run from the folder holding `rainfall.txt`:

```
14 days, 82.0 mm
Over 5 mm: 5 days
Wettest: 2026-06-07 30.5
Longest dry run: 3 days
Removed 7 dry days, 7 left
Longest dry run now: 0
null
```

The days over 5 mm are the 3rd, 7th, 8th, 13th and 14th; the 2.5 and 4.5 days are wet but not over 5. After
`removeDry` there are no dry days left, so the longest dry run is 0 — the stretch's "explain the answer". The
`== 0.0` comparisons are safe here because the values come straight from `parseDouble("0.0")`; after
arithmetic, comparing `double`s with `==` would need care (lesson 4).

**Set an FRQ 3 — an example of a finished question.** A student's question will differ; use this to show the
standard expected.

> The `StockItem` class has `getName()`, which returns a `String`, and `getQuantity()`, which returns a
> non-negative `int`. The `Shop` class has `private ArrayList<StockItem> shelf;`. Write
> `public ArrayList<String> restockList(int min)`, which returns the names of every item with fewer than `min`
> left, in shelf order. Postcondition: `shelf` is unchanged.
>
> | name | pens | rulers | glue | erasers | tape |
> |---|---|---|---|---|---|
> | quantity | 40 | 3 | 0 | 12 | 5 |
>
> `restockList(5)` returns `["rulers", "glue"]`.

```java
// Lesson 33 practice, example FRQ 3 — StockItem: an item on a shop's shelf, given with the question.

public class StockItem {
    private String name;
    private int quantity;

    public StockItem(String name, int quantity) {
        this.name = name;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public static void main(String[] args) {
        StockItem s = new StockItem("glue", 0);
        System.out.println(s.getName() + " " + s.getQuantity());
    }
}
```

```java
// Lesson 33 practice, example FRQ 3 — Shop, model answer: restockList returns the names of every
// item with fewer than min left, in shelf order, and leaves the shelf unchanged.

import java.util.ArrayList;

public class Shop {
    private ArrayList<StockItem> shelf;

    public Shop() {
        shelf = new ArrayList<StockItem>();
    }

    public void stock(StockItem item) {
        shelf.add(item);
    }

    public ArrayList<String> restockList(int min) {
        ArrayList<String> names = new ArrayList<String>();
        for (StockItem item : shelf) {
            if (item.getQuantity() < min) {
                names.add(item.getName());
            }
        }
        return names;
    }

    public static void main(String[] args) {
        Shop shop = new Shop();
        shop.stock(new StockItem("pens", 40));
        shop.stock(new StockItem("rulers", 3));
        shop.stock(new StockItem("glue", 0));
        shop.stock(new StockItem("erasers", 12));
        shop.stock(new StockItem("tape", 5));
        System.out.println(shop.restockList(5));
        System.out.println(shop.restockList(1));
        System.out.println(shop.restockList(0));
        System.out.println(shop.restockList(100));
    }
}
```

Output:

```
[rulers, glue]
[glue]
[]
[pens, rulers, glue, erasers, tape]
```

Its scoring guide: (1) every element of `shelf`, no `[ ]`; (2) `getQuantity()` and `getName()` on a
`StockItem`; (3) `< min` — `<=` would add the tape, which has exactly 5; (4) a new list made once, a name added
only inside the `if`; (5) the right names in shelf order, `shelf` unchanged — an answer that removes the items
it reports loses it. Two wrong answers for the stretch: one with `<=` (earns 1, 2, 4; loses 3 and 5), and one
with `shelf[i].getQuantity()` (loses only 1, because the decision rules for the accessor and comparison points
usually forgive array syntax).

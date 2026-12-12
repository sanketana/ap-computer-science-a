# Writing an FRQ 3 Method

## The Idea

**FRQ 3, Data Analysis with ArrayList,** is worth 5 of the exam's 25 free-response points. The question gives
you a small class of records — say, a `Trip` with `getDriver()` and `getKm()` — and a class that holds an
`ArrayList` of them. You write **one method** in that second class: it walks the list, asks each record for
its data through the accessor methods, and returns an answer.

You never see inside the record class. The accessors are the only way to its data. And you never write a
class: the header of your method is given, and everything you need is lesson 31's six `ArrayList` methods and
lesson 32's loops.

The 5 points are for the **parts of the loop**, roughly one point each:

1. reaching **every element** of the list (or lists), with no bounds errors;
2. **calling the accessors** correctly on an element;
3. the **comparison** the question asks for;
4. a **count or total** that's set up once and changed inside a condition, inside the loop;
5. the **right answer** — the algorithm point, for the whole thing working.

A loop that's nearly right can still earn four.

## How It Works

### Read the question in this order

1. **The record class.** Write down each accessor and what type it returns.
2. **The list.** Its name and what it holds: `ArrayList<Trip> trips`.
3. **The method header.** What it returns — an `int` count, a `double` average, a new `ArrayList`, a
   `boolean`? Its parameters?
4. **The pre- and postconditions.** "The list is unchanged" means don't remove anything. "No ID appears
   twice" means you don't need to handle duplicates.
5. **The example.** It's there for you to trace your answer through before you stop.

### The shapes

Most FRQ 3 methods are one of these, or two of them together:

| shape | inside the loop | after the loop |
|---|---|---|
| **count** | `if (test) count++;` | `return count;` |
| **total or average** | `if (test) { total += ...; count++; }` | guard against `count == 0`, then `(double) total / count` |
| **best** | `if (better than best so far) best = ...;` | return the best |
| **filter** | `if (test) result.add(...);` | `return result;` (a new list) |
| **remove** | an indexed loop backwards, `if (test) list.remove(i);` | return what the question asks for |

### The FRQ 3 checklist

Run it before you start and again before you stop.

1. **`get(i)` and `size()`** — never `list[i]`, never `list.length`. This one point is lost more than any
   other.
2. Every index runs from `0` to `size() - 1`: `i < list.size()`, not `<=`.
3. Accessors are called on **an element**: `trips.get(i).getKm()`, never `trips.getKm()`. Names spelled
   exactly as given, with `()`.
4. Strings are compared with **`equals`**, numbers with `<`, `>`, `==`. "More than" is `>`, "at least" is
   `>=` — read the question's words.
5. The count or total is set **once, before the loop** — not inside it.
6. If you remove while looping, walk **backwards** (or `i--` after each remove). Never remove inside an
   enhanced `for`.
7. The `return` is **after** the loop, unless the question wants you to stop early. And it returns — it
   doesn't print.

Then trace the question's example through your code and check you get its answer.

## Worked Example

A question (written for this course, in the exam's style) gives a `Trip` class with `getDriver()`, which
returns a `String`, and `getKm()`, which returns an `int`. The `TripLog` class has a field
`private ArrayList<Trip> trips;`. Write `averageKm(String driver)`, which returns the average distance of that
driver's trips, or `0.0` if the driver has none.

The log holds Lata 12, Omar 30, Lata 7, Lata 20, Omar 5. `averageKm("Lata")` should return 13.0.

**The wrong turns:**

```java
public double averageKm(String driver) {
    for (int i = 0; i < trips.length; i++) {        // length: an array word, loses point 1
        int total = 0;                               // reset on every pass, loses point 4
        if (trips[i].getDriver() == driver) {        // [ ] again; == on Strings
            total += trips[i].getKm();
        }
        return total / 3;                            // inside the loop; int division; 3 is the example's count
    }
}
```

Seven mistakes in nine lines, and every one is a habit, not a gap in knowledge. It doesn't compile, either:
`[ ]` and `length` aren't allowed on a list, and the compiler sees a way through the method — an empty list —
that reaches no `return`.

**The answer:**

```java
public double averageKm(String driver) {
    int total = 0;
    int count = 0;
    for (Trip t : trips) {
        if (t.getDriver().equals(driver)) {
            total += t.getKm();
            count++;
        }
    }
    if (count == 0) {
        return 0.0;
    }
    return (double) total / count;
}
```

| trip | `getDriver().equals("Lata")` | `total` | `count` |
|---|---|---|---|
| Lata 12 | true | 12 | 1 |
| Omar 30 | false | 12 | 1 |
| Lata 7 | true | 19 | 2 |
| Lata 20 | true | 39 | 3 |
| Omar 5 | false | 39 | 3 |

`39 / 3` as a `double` is 13.0. Omar gives 17.5, and a driver with no trips gives 0.0 instead of dividing by
zero.

## Vocabulary

| Term | Meaning |
|---|---|
| **record class** | the given class whose objects hold the data, read through accessors |
| **accessor** | a method that returns part of an object's data, like `getKm()` |
| **precondition** | what's guaranteed true before the method runs — you can rely on it |
| **postcondition** | what must be true afterwards, such as "the list is unchanged" |
| **algorithm point** | the criterion for the method working as a whole |
| **decision rules** | the scoring guidelines' list of what does and doesn't earn each point |

## Common Mistakes

**Array syntax on a list.** `list[i]`, `list.length`. Loses the access point on its own.

**Accessor called on the list.** `trips.getKm()` — the list has no such method; the element does.

**`==` on Strings.** Use `equals`.

**The count reset inside the loop.** Set it once, before.

**`count++` with no `if`.** It counts everything.

**A return inside the loop.** The method stops after the first element.

**Removing forwards.** The element after each removal is skipped (lesson 32).

**Printing the answer.** FRQ methods return.

## Where This Shows Up

Every exam has an FRQ 3 — 5 points, about 22 minutes. Lesson 42's mock has one, and the error log's FRQ 3
rows are what lesson 43 revises. The same loop parts — reach every element, call a method, compare, count,
return — are FRQ 4's points too, over a 2D array instead of a list (lessons 35 and 36).

## Key Takeaways

- FRQ 3 is one method over an `ArrayList` of objects; the record's accessors are your only way in.
- Five points: every element, the accessors, the comparison, the count, the right answer.
- `get(i)` and `size()`, never `[ ]` or `length`.
- Set the count once before the loop; change it inside an `if`; return after the loop.
- Trace the question's example through your code before you stop.

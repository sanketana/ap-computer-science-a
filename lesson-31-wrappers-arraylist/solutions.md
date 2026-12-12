# Solutions — Lesson 31 (teacher only)

## 1. Playlist Manager

The homework task and the stretch in one file (the stretch is `moveTo`):

```java
// Lesson 31 homework — Playlist Manager: an ArrayList<String> of song titles.
// moveUp swaps a song with the one before it; moveToEnd sends a song to the end;
// moveTo (the stretch) moves a song so that it ends up at a given position.

import java.util.ArrayList;

public class Playlist {
    /** Swaps the song at index with the one before it. Does nothing at index 0. */
    public static void moveUp(ArrayList<String> songs, int index) {
        if (index > 0) {
            String above = songs.set(index - 1, songs.get(index));
            songs.set(index, above);
        }
    }

    /** Moves the song at index to the end of the playlist. */
    public static void moveToEnd(ArrayList<String> songs, int index) {
        songs.add(songs.remove(index));
    }

    /** Stretch: moves the song at from so that, afterwards, it is at index to.
     *  Precondition: 0 <= from < songs.size() and 0 <= to < songs.size(). */
    public static void moveTo(ArrayList<String> songs, int from, int to) {
        String song = songs.remove(from);
        songs.add(to, song);
    }

    public static void main(String[] args) {
        ArrayList<String> songs = new ArrayList<String>();
        songs.add("Sunrise");
        songs.add("Blue Train");
        songs.add("Monsoon");
        songs.add("Paper Kites");
        songs.add("Night Bus");
        System.out.println(songs);

        moveUp(songs, 2);
        System.out.println(songs);
        moveUp(songs, 0);
        System.out.println(songs);
        moveToEnd(songs, 0);
        System.out.println(songs);
        System.out.println("Removed " + songs.remove(1) + ": " + songs);

        moveTo(songs, 3, 0);
        System.out.println(songs);
        moveTo(songs, 0, 3);
        System.out.println(songs);
        moveTo(songs, 1, 2);
        System.out.println(songs);
    }
}
```

Output, checked on JDK 21:

```
[Sunrise, Blue Train, Monsoon, Paper Kites, Night Bus]
[Sunrise, Monsoon, Blue Train, Paper Kites, Night Bus]
[Sunrise, Monsoon, Blue Train, Paper Kites, Night Bus]
[Monsoon, Blue Train, Paper Kites, Night Bus, Sunrise]
Removed Blue Train: [Monsoon, Paper Kites, Night Bus, Sunrise]
[Sunrise, Monsoon, Paper Kites, Night Bus]
[Monsoon, Paper Kites, Night Bus, Sunrise]
[Monsoon, Night Bus, Paper Kites, Sunrise]
```

What to look for:

- `moveUp` using `set`'s return value: `String above = songs.set(index - 1, songs.get(index));` puts the song
  up a place and catches the one it displaced in one line. A three-variable swap (lesson 29) is equally right.
- `moveToEnd` as `songs.add(songs.remove(index));` — the return value of `remove` used directly. Students who
  write `songs.add(songs.get(index)); songs.remove(index);` get it right too; students who remove first and
  then `get(index)` add the wrong song.
- The removed song printed from `remove`'s return value, not from a `get` before it.

## 2. Box and unbox

| # | Prints | Why |
|---|---|---|
| 1 | `[1, 3]` | `remove(1)` removes **index** 1, the 2. On the exam, `remove` always takes an index. |
| 2 | `[4, 9, 7] 20 6` | `add(0, 4)` puts 4 in front of 7; `add(1, 9)` puts 9 between them. `get` unboxes for the `+=`. `20 / 3` is `int` division: 6. |
| 3 | `-2147483648` | `big + 1` unboxes, adds as `int` and overflows to `Integer.MIN_VALUE`, then boxes again. A wrapper doesn't protect against overflow. |
| 4 | `6.5` | `set` returns the old value, 2.5; the list now holds 4.0. `2.5 + 4.0`. |
| 5 | doesn't compile | `incompatible types: int cannot be converted to Double`. An `int` boxes only into an `Integer`. Write `5.0`. |

Checked on JDK 21 by running 1–4 in order in one `main`, and compiling 5 on its own.

## 3. Stretch — move a song to any position

`moveTo` is in §1's file. Removing first is what makes it simple: once the song is out, the list is one
shorter, and `add(to, song)` puts it at exactly index `to` of the finished list — moving forwards or
backwards. Students who try to adjust `to` by one when `to > from` end up one place out; ask them to trace
`moveTo(songs, 1, 2)` on `[Monsoon, Paper Kites, Night Bus, Sunrise]` on paper: remove gives
`[Monsoon, Night Bus, Sunrise]`, then `add(2, "Paper Kites")` gives `[Monsoon, Night Bus, Paper Kites, Sunrise]`,
and Paper Kites is at index 2, as asked.

## 4. Classwork — `ShoppingList.java` (reference)

```java
// Lesson 31 — Shopping List: items in an ArrayList<String> and their prices in a parallel
// ArrayList<Double>. Adds, inserts at the front, replaces and removes, printing after each step,
// and keeps the two lists in step. total returns the sum of the prices.

import java.util.ArrayList;

public class ShoppingList {
    /** Returns the sum of all the prices; 0.0 for an empty list. */
    public static double total(ArrayList<Double> prices) {
        double sum = 0.0;
        for (int i = 0; i < prices.size(); i++) {
            sum += prices.get(i);          // unboxing: the Double comes out as a double
        }
        return sum;
    }

    public static void main(String[] args) {
        ArrayList<String> items = new ArrayList<String>();
        ArrayList<Double> prices = new ArrayList<Double>();

        items.add("rice");
        prices.add(85.0);                  // autoboxing: 85.0 goes in as a Double
        items.add("milk");
        prices.add(32.0);
        items.add("eggs");
        prices.add(60.0);
        System.out.println(items + " " + prices);

        items.add(0, "bread");             // insert at the front: everything else moves right
        prices.add(0, 40.0);
        System.out.println(items + " " + prices);

        String old = items.set(2, "oat milk");   // set hands back what it replaced
        prices.set(2, 99.0);
        System.out.println("Replaced " + old + ": " + items + " " + prices);

        String gone = items.remove(3);     // remove hands back what it took out
        prices.remove(3);
        System.out.println("Removed " + gone + ": " + items + " " + prices);

        System.out.println(items.size() + " items, total " + total(prices));
    }
}
```

Output:

```
[rice, milk, eggs] [85.0, 32.0, 60.0]
[bread, rice, milk, eggs] [40.0, 85.0, 32.0, 60.0]
Replaced milk: [bread, rice, oat milk, eggs] [40.0, 85.0, 99.0, 60.0]
Removed eggs: [bread, rice, oat milk] [40.0, 85.0, 99.0]
3 items, total 224.0
```

The step to stop on is the replace: after the insert, milk is at index **2**, not 1. A student who writes
`set(1, "oat milk")` replaces the rice — the shifting mistake, caught by printing after every step.

## 5. Practice projects

**Canteen Queue:**

```java
// Lesson 31 practice — Canteen Queue: an ArrayList<String> used as a queue.
// join adds at the back, serve takes from the front, leave removes the first person with a name,
// positionOf gives a 1-based place in the queue or -1.

import java.util.ArrayList;

public class CanteenQueue {
    public static void join(ArrayList<String> queue, String name) {
        queue.add(name);
    }

    /** Removes and returns the person at the front, or "nobody" if the queue is empty. */
    public static String serve(ArrayList<String> queue) {
        if (queue.size() == 0) {
            return "nobody";
        }
        return queue.remove(0);
    }

    /** Returns the 1-based position of the first person called name, or -1. */
    public static int positionOf(ArrayList<String> queue, String name) {
        for (int i = 0; i < queue.size(); i++) {
            if (queue.get(i).equals(name)) {
                return i + 1;
            }
        }
        return -1;
    }

    /** Removes the first person called name; returns true if someone left. */
    public static boolean leave(ArrayList<String> queue, String name) {
        int place = positionOf(queue, name);
        if (place == -1) {
            return false;
        }
        queue.remove(place - 1);
        return true;
    }

    public static void main(String[] args) {
        ArrayList<String> queue = new ArrayList<String>();
        join(queue, "Asha");
        join(queue, "Ravi");
        join(queue, "Meera");
        join(queue, "Kabir");
        System.out.println(queue);
        System.out.println("Served " + serve(queue));
        System.out.println("Meera is " + positionOf(queue, "Meera"));
        System.out.println(leave(queue, "Ravi") + " " + leave(queue, "Sam") + " " + queue);
        System.out.println("Served " + serve(queue) + ", " + serve(queue) + ", " + serve(queue));
        System.out.println(queue + " " + queue.size());
    }
}
```

Output:

```
[Asha, Ravi, Meera, Kabir]
Served Asha
Meera is 2
true false [Meera, Kabir]
Served Meera, Kabir, nobody
[] 0
```

`serve` must check for an empty queue before `remove(0)`, which otherwise throws
`IndexOutOfBoundsException: Index 0 out of bounds for length 0`. `leave` reusing `positionOf` is the tidy
version; a loop of its own that removes and returns at the first match is just as right. A loop that removes
and *keeps going* is lesson 32's problem: fine here only because it returns at once.

**The stretch — VIP Queue:**

```java
// Lesson 31 practice stretch — VIP Queue: the Canteen Queue with a parallel ArrayList<Boolean>
// that says whether each person is a VIP. A VIP joins behind the last VIP already waiting,
// ahead of every non-VIP. serve and leave keep the two lists in step.

import java.util.ArrayList;

public class VipQueue {
    public static void join(ArrayList<String> queue, ArrayList<Boolean> vip, String name) {
        queue.add(name);
        vip.add(false);
    }

    public static void joinVip(ArrayList<String> queue, ArrayList<Boolean> vip, String name) {
        int place = 0;
        while (place < vip.size() && vip.get(place)) {
            place++;
        }
        queue.add(place, name);
        vip.add(place, true);
    }

    public static String serve(ArrayList<String> queue, ArrayList<Boolean> vip) {
        if (queue.size() == 0) {
            return "nobody";
        }
        vip.remove(0);
        return queue.remove(0);
    }

    public static boolean leave(ArrayList<String> queue, ArrayList<Boolean> vip, String name) {
        for (int i = 0; i < queue.size(); i++) {
            if (queue.get(i).equals(name)) {
                queue.remove(i);
                vip.remove(i);
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        ArrayList<String> queue = new ArrayList<String>();
        ArrayList<Boolean> vip = new ArrayList<Boolean>();
        join(queue, vip, "Asha");
        join(queue, vip, "Ravi");
        joinVip(queue, vip, "Principal");
        joinVip(queue, vip, "Guest");
        join(queue, vip, "Meera");
        System.out.println(queue + " " + vip);
        System.out.println("Served " + serve(queue, vip));
        System.out.println(leave(queue, vip, "Ravi") + " " + queue + " " + vip);
        joinVip(queue, vip, "Coach");
        System.out.println(queue + " " + vip);
    }
}
```

Output:

```
[Principal, Guest, Asha, Ravi, Meera] [true, true, false, false, false]
Served Principal
true [Guest, Asha, Meera] [true, false, false]
[Guest, Coach, Asha, Meera] [true, true, false, false]
```

`vip.get(place)` unboxes a `Boolean` straight into the `while` condition. The bug to look for: a method that
updates `queue` but forgets `vip`, so the two lists drift apart and the wrong people become VIPs. That's why
the output prints both lists.

**Sorted Inserter (with the stretch):**

```java
// Lesson 31 practice — Sorted Inserter: insertSorted keeps an ArrayList<Integer> in ascending
// order by adding each value at the right index. The stretch, removeAll, removes every copy of a
// value and returns how many went.

import java.util.ArrayList;

public class SortedList {
    /** Adds value so the list stays in ascending order; after any equal values already there. */
    public static void insertSorted(ArrayList<Integer> list, int value) {
        int index = 0;
        while (index < list.size() && list.get(index) <= value) {
            index++;
        }
        list.add(index, value);
    }

    /** Stretch: removes every element equal to value; returns how many were removed. */
    public static int removeAll(ArrayList<Integer> list, int value) {
        int removed = 0;
        for (int i = list.size() - 1; i >= 0; i--) {
            if (list.get(i) == value) {
                list.remove(i);
                removed++;
            }
        }
        return removed;
    }

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<Integer>();
        int[] incoming = {7, 3, 9, 3, 1};
        for (int n : incoming) {
            insertSorted(list, n);
            System.out.println(list);
        }
        insertSorted(list, 10);
        insertSorted(list, 0);
        System.out.println(list);

        System.out.println(removeAll(list, 3) + " " + list);
        System.out.println(removeAll(list, 4) + " " + list);
        ArrayList<Integer> empty = new ArrayList<Integer>();
        insertSorted(empty, 5);
        System.out.println(empty);
    }
}
```

Output:

```
[7]
[3, 7]
[3, 7, 9]
[3, 3, 7, 9]
[1, 3, 3, 7, 9]
[0, 1, 3, 3, 7, 9, 10]
2 [0, 1, 7, 9, 10]
0 [0, 1, 7, 9, 10]
[5]
```

The `while` condition checks `index < list.size()` **first**, so `get` is never called past the end (lesson
13's short-circuit). Using `<=` puts an equal value after its twins; `<` would put it before — both keep the
list sorted, but the spec says after. In `removeAll`, a forward loop with no adjustment leaves one of the two
adjacent 3s behind — the student meets lesson 32's bug a lesson early. Walking backwards, as here, or
stepping `i` back after each remove, both fix it. `list.get(i) == value` compares an `Integer` with an `int`,
so the `Integer` is unboxed and the comparison is between numbers.

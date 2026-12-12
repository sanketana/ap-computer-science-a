# Practice — Wrapper Classes and ArrayList

Two projects for when the Shopping List works and there's time left. Take either one.

## Practice Projects

### 1. Canteen Queue

A queue at the canteen is a list where people join at the back and are served from the front. Write
`CanteenQueue.java` with an `ArrayList<String>` of names and these methods:

```java
public static void join(ArrayList<String> queue, String name)      // join at the back
public static String serve(ArrayList<String> queue)                 // remove and return the front person;
                                                                     //   "nobody" if the queue is empty
public static int positionOf(ArrayList<String> queue, String name)  // 1 for the front, 2 for next...; -1 if absent
public static boolean leave(ArrayList<String> queue, String name)   // the first person with that name leaves;
                                                                     //   false if nobody did
```

In `main`, have Asha, Ravi, Meera and Kabir join; serve one; find Meera's position; have Ravi leave and then
Sam (who isn't there); and serve until the queue is empty and beyond.

**The stretch:** VIPs. Keep a second list, an `ArrayList<Boolean>`, beside the names: `true` for a VIP. Add
`joinVip`, which puts a VIP **behind every VIP already waiting but ahead of every non-VIP**. Every other method
must keep the two lists in step. Two VIPs joining a queue of two people go to the front, in the order they
came.

**Done when:** `main` prints `Served Asha`, then `Meera is 2`, then `true false [Meera, Kabir]`, and serving
four times gives `Meera`, `Kabir`, `nobody`, `nobody`; and for the stretch, Asha and Ravi joining, then VIPs
Principal and Guest, then Meera, gives `[Principal, Guest, Asha, Ravi, Meera]`.

### 2. Sorted Inserter

Some lists are kept in order all the time: a leaderboard, an index. Write `SortedList.java` with

```java
public static void insertSorted(ArrayList<Integer> list, int value)
```

which adds `value` at the right place so the list stays in ascending order — no sorting afterwards. Find the
first element bigger than `value`, and `add` at that index. If `value` is equal to something already there, it
goes after it. Starting from an empty list, insert `7, 3, 9, 3, 1` one at a time and print the list after
each.

**The stretch:** write `public static int removeAll(ArrayList<Integer> list, int value)`, which removes
**every** copy of `value` and returns how many it removed. Test it on a list with two copies next to each
other — and if one survives, work out why before you fix it.

**Done when:** the five inserts print `[7]`, `[3, 7]`, `[3, 7, 9]`, `[3, 3, 7, 9]`, `[1, 3, 3, 7, 9]`;
inserting into an empty list works; and for the stretch, `removeAll` of 3 on `[0, 1, 3, 3, 7, 9, 10]` returns
`2` and leaves `[0, 1, 7, 9, 10]`.

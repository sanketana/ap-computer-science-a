# Traversing and Changing an ArrayList

## The Idea

Most things you do with a list need a loop: add up the marks, find the students below 60, remove the ones
who've left. Walking a list is just like walking an array — `size()` instead of `length`, `get(i)` instead of
`[i]`. Reading is easy.

Changing the list while you walk it is where it goes wrong. Lesson 31 showed that removing an element shifts
everything after it one place left. In a loop that's moving right, that means the element after the one you
removed slides into a place the loop has already passed — and it's never checked. Nothing crashes. The answer
is just quietly wrong, and only on some data.

## How It Works

### Two ways to walk a list

```java
// indexed: you have i, so you can get, set or remove at it
for (int i = 0; i < students.size(); i++) {
    System.out.println(students.get(i).getName());
}

// enhanced: each element in turn, no index
for (Student s : students) {
    System.out.println(s.getName());
}
```

In a list of objects, `students.get(i)` *is* a `Student`, so you can call its methods straight away:
`students.get(i).getMark()`. If that's too much in one go, give it a name first:
`Student s = students.get(i);`.

### Removing in a forward loop skips

Remove every even number from `[2, 4, 5, 6]`:

```java
for (int i = 0; i < nums.size(); i++) {
    if (nums.get(i) % 2 == 0) {
        nums.remove(i);
    }
}
```

| `i` | list before | `get(i)` | even? | list after |
|---|---|---|---|---|
| 0 | `[2, 4, 5, 6]` | 2 | yes | `[4, 5, 6]` |
| 1 | `[4, 5, 6]` | 5 | no | `[4, 5, 6]` |
| 2 | `[4, 5, 6]` | 6 | yes | `[4, 5]` |
| 3 | stop: `3 < 2` is false | | | |

It prints `[4, 5]`. When the 2 was removed, the 4 slid into index 0 — but the loop had finished with index 0
and moved on to 1. The 4 was never looked at.

### Two fixes

**Walk backwards.** A remove only shifts the elements *after* `i`, and walking backwards, you've already
checked all of those.

```java
for (int i = nums.size() - 1; i >= 0; i--) {
    if (nums.get(i) % 2 == 0) {
        nums.remove(i);
    }
}
```

**Step back after each remove.** The element that slid into `i` gets checked next.

```java
for (int i = 0; i < nums.size(); i++) {
    if (nums.get(i) % 2 == 0) {
        nums.remove(i);
        i--;
    }
}
```

Both give `[5]`. Walking backwards is harder to get wrong; stepping back keeps the elements in their
original order if you also collect them as you go.

### An enhanced `for` can't change the list

```java
for (String name : names) {
    if (name.length() == 4) {
        names.remove(0);      // ConcurrentModificationException
    }
}
```

An enhanced `for` notices if the list's size changes under it, and throws a
**`ConcurrentModificationException`** on its next step. Use enhanced `for` to read, total, count and filter;
use an indexed loop to remove or insert. (`set` is fine in either, because the size doesn't change — but
an enhanced `for` gives you no index to call it with.)

### Filtering into a new list

Often you don't want to change the list at all — just get the ones that pass a test. Make a new list, add to
it, return it. The original is untouched.

```java
public ArrayList<Student> below(int threshold) {
    ArrayList<Student> result = new ArrayList<Student>();
    for (Student s : students) {
        if (s.getMark() < threshold) {
            result.add(s);
        }
    }
    return result;
}
```

The new list holds references to the same `Student` objects (lesson 24): nothing is copied, and nothing is
removed from the roster.

## Worked Example

`marks.txt` holds eight students (Asha 87, Ravi 62, Meera 94, Kabir 45, Divya 78, Arjun 94, Neha 55, Sam 70).
Remove every student below 80.

**The wrong turn** — a forward loop:

```java
for (int i = 0; i < students.size(); i++) {
    if (students.get(i).getMark() < 80) {
        students.remove(i);
    }
}
```

| `i` | student at `i` | below 80? | what happens |
|---|---|---|---|
| 0 | Asha 87 | no | |
| 1 | Ravi 62 | yes | removed; Meera slides to 1 |
| 2 | Kabir 45 | yes | removed; Divya slides to 2 |
| 3 | Arjun 94 | no | Divya was skipped |
| 4 | Neha 55 | yes | removed; Sam slides to 4 |
| 5 | stop | | Sam was skipped |

What's left: `[Asha (87), Meera (94), Divya (78), Arjun (94), Sam (70)]`. Divya and Sam are still there,
though both are below 80. The same loop with 60 instead of 80 happens to work, because Kabir and Neha aren't
next to each other — which is why a quick test can pass a broken loop.

**The fix** — walk backwards:

```java
public int removeBelow(int threshold) {
    int removed = 0;
    for (int i = students.size() - 1; i >= 0; i--) {
        if (students.get(i).getMark() < threshold) {
            students.remove(i);
            removed++;
        }
    }
    return removed;
}
```

`removeBelow(80)` now returns 5 and leaves Asha, Meera and Arjun.

## Vocabulary

| Term | Meaning |
|---|---|
| **traverse** | visit every element of a list in turn |
| **filter** | build a new list of the elements that pass a test, leaving the original alone |
| **skip** | the forward-removal bug: an element slides into an index the loop has passed |
| **`ConcurrentModificationException`** | thrown when a list's size changes during an enhanced `for` over it |
| **accessor** | a method that returns part of an object's state, like `getMark()` |

## Common Mistakes

**Removing in a forward loop with no `i--`.** Elements after each removal are skipped. Walk backwards.

**Removing inside an enhanced `for`.** `ConcurrentModificationException`.

**Array syntax.** `students[i]` and `students.length` don't compile. `students.get(i)`, `students.size()`.

**Calling a method on the list instead of the element.** `students.getMark()` doesn't exist;
`students.get(i).getMark()` does.

**Filtering by removing.** If the method is meant to return a new list, don't change the old one.

**Testing only on friendly data.** A skip bug needs two matching elements in a row. Test with them.

## Where This Shows Up

FRQ 3 is always a list of objects with accessors, and it often asks you to remove the ones that match — the
scoring guidelines take the algorithm point for a skip. Lesson 33 is FRQ 3 under time. Multiple-choice
questions show the forward loop and ask what's left; the right answer is never the one the code was meant to
produce. Lesson 37 searches this roster, and lesson 38 sorts it.

## Key Takeaways

- Walk a list with `get(i)` and `size()`, or an enhanced `for`.
- Removing in a forward loop skips the next element: walk backwards, or `i--` after each remove.
- Never add or remove inside an enhanced `for`.
- Filter into a new list when the original must stay unchanged.
- In a list of objects, `list.get(i).method()` calls a method on one element.

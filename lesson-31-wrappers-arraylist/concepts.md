# Wrapper Classes and ArrayList

## The Idea

An array's size is fixed when it's made. That's fine for seven days of the week, but most real lists change:
a shopping list gets longer, a queue gets shorter, a playlist is reordered. Java's **`ArrayList`** is a list
that grows when you add to it and shrinks when you remove from it, and keeps everything in order with no
gaps.

There's one catch. An `ArrayList` can only hold **objects** — Strings, Students, and so on — never the
primitive types `int`, `double` and `boolean`. So Java gives every primitive a **wrapper class**: an object
whose only job is to hold one value of that type. For an `int`, it's `Integer`; for a `double`, it's
`Double`. A list of whole numbers is an `ArrayList<Integer>`.

## How It Works

### Making a list

```java
import java.util.ArrayList;

ArrayList<String> items = new ArrayList<String>();     // an ArrayList of String, empty
ArrayList<Integer> marks = new ArrayList<Integer>();   // an ArrayList of Integer, empty
```

Read `ArrayList<Integer>` as "an ArrayList of Integer". The type in the angle brackets is what the list
holds, and it must be a class: `ArrayList<int>` doesn't compile.

### Boxing and unboxing

You don't have to make `Integer` objects yourself. Java does it for you:

```java
marks.add(87);          // autoboxing: the int 87 is wrapped in an Integer
int first = marks.get(0);   // unboxing: the Integer's int comes back out
```

**Autoboxing** turns an `int` into an `Integer` (or a `double` into a `Double`) when an object is needed;
**unboxing** turns it back when a primitive is needed — in arithmetic, in a comparison, or when it's stored in
an `int` variable. Boxing only goes to the matching wrapper: an `int` becomes an `Integer`, never a `Double`,
so `prices.add(5)` on an `ArrayList<Double>` doesn't compile. Write `5.0`.

The wrapper classes also carry some useful tools, all on the Java Quick Reference:

| | |
|---|---|
| `Integer.MAX_VALUE` | the largest `int`: 2147483647 |
| `Integer.MIN_VALUE` | the smallest `int`: -2147483648 |
| `Integer.parseInt(s)` | the `int` written in the String `s` (lesson 30) |
| `Double.parseDouble(s)` | the `double` written in the String `s` |

### The six methods

These are the `ArrayList` methods on the Quick Reference — the only ones the exam uses.

| method | what it does | returns |
|---|---|---|
| `size()` | — | how many elements the list holds |
| `add(obj)` | adds `obj` at the end | `true` |
| `add(index, obj)` | inserts `obj` at `index`; everything from `index` on moves **right** | nothing |
| `get(index)` | — | the element at `index` |
| `set(index, obj)` | replaces the element at `index` with `obj` | **the element that was there before** |
| `remove(index)` | removes the element at `index`; everything after it moves **left** | **the element it removed** |

Indexes run from `0` to `size() - 1`, the same as an array. An index outside that range throws an
`IndexOutOfBoundsException` — except that `add(size(), obj)` is allowed, because it adds at the end.

### Everything shifts

A list never has a gap. Follow one list through four calls:

```java
ArrayList<String> list = new ArrayList<String>();
list.add("rice");
list.add("milk");
list.add("eggs");            // [rice, milk, eggs]
list.add(0, "bread");        // [bread, rice, milk, eggs]     rice, milk, eggs each move right
String old = list.set(2, "oat milk");   // old is "milk"    [bread, rice, oat milk, eggs]
String gone = list.remove(1);           // gone is "rice"   [bread, oat milk, eggs]   both move left
```

After the insert, `"milk"` is at index 2, not 1. After the remove, `"eggs"` is at index 2, not 3. Any time you
insert or remove, every index after that point changes. That's the whole of lesson 32's biggest bug.

### Printing a list

`System.out.println(list)` prints the elements in square brackets, separated by commas: `[bread, oat milk,
eggs]`. It's a quick way to check your work; it isn't how an exam method returns its answer.

### Array or ArrayList?

| | array | `ArrayList` |
|---|---|---|
| make it | `int[] a = new int[5];` | `ArrayList<Integer> b = new ArrayList<Integer>();` |
| size | fixed: `a.length` | changes: `b.size()` |
| read | `a[2]` | `b.get(2)` |
| change | `a[2] = 9;` | `b.set(2, 9);` |
| holds | primitives or objects | objects only |

Use an array when the size is known in advance and won't change. Use an `ArrayList` when it will.

## Worked Example

A program keeps a list of scores. Predict the list after each line, then the final output.

```java
ArrayList<Integer> scores = new ArrayList<Integer>();
scores.add(40);
scores.add(25);
scores.add(1, 30);
int replaced = scores.set(0, 45);
int removed = scores.remove(2);
System.out.println(scores + " " + replaced + " " + removed + " " + scores.size());
```

| line | list after it | handed back |
|---|---|---|
| `add(40)` | `[40]` | |
| `add(25)` | `[40, 25]` | |
| `add(1, 30)` | `[40, 30, 25]` — 25 moved right | |
| `set(0, 45)` | `[45, 30, 25]` | `40` |
| `remove(2)` | `[45, 30]` | `25` |

It prints `[45, 30] 40 25 2`.

**The wrong turn:** reading `remove(2)` as "remove the value 2" (there isn't one) or as "remove the second
element" (that's index 1, the 30). On the exam, the argument of `remove` is always an index.

## Vocabulary

| Term | Meaning |
|---|---|
| **`ArrayList`** | a list of objects that grows and shrinks; `import java.util.ArrayList;` |
| **wrapper class** | a class whose objects hold one primitive value: `Integer` for `int`, `Double` for `double` |
| **autoboxing** | Java wrapping a primitive in its wrapper object automatically |
| **unboxing** | Java taking the primitive back out of its wrapper automatically |
| **element** | one item in a list |
| **shift** | every later element moving one index left (after a remove) or right (after an insert) |
| **`IndexOutOfBoundsException`** | thrown by `get`, `set` or `remove` with an index outside 0 to `size() - 1` |

## Common Mistakes

**`ArrayList<int>`.** `unexpected type … required: reference, found: int`. Use `ArrayList<Integer>`.

**Array syntax on a list.** `list[0]` and `list.length` don't compile. It's `list.get(0)` and `list.size()`.

**`prices.add(5)` on an `ArrayList<Double>`.** `int cannot be converted to Double`. Write `5.0`.

**Forgetting the import.** `cannot find symbol … class ArrayList`.

**Using an index from before an insert or a remove.** It now points at a different element.

**Thinking `set` adds.** It replaces; the size stays the same.

**Ignoring what `remove` and `set` return.** Often it's exactly the value you need: the item you just
removed, the price you just replaced.

## Where This Shows Up

Every FRQ 3 is written with `ArrayList`s of objects — lessons 32 and 33. Multiple-choice questions trace a
sequence of `add`, `set` and `remove` calls exactly like the worked example, and the wrong options are always
the shifting mistakes. Lessons 37 and 38 search and sort lists. Outside the exam, a list that grows and
shrinks is the most-used collection in almost every language: Python's list is one.

## Key Takeaways

- An `ArrayList` holds objects only: `ArrayList<Integer>`, `ArrayList<Double>`, `ArrayList<String>`.
- Java boxes an `int` into an `Integer` going in and unboxes it coming out.
- `add`, `add(index, obj)`, `get`, `set`, `remove`, `size` — the six methods on the Quick Reference.
- `set` returns the element it replaced; `remove` returns the element it removed.
- Inserting shifts later elements right; removing shifts them left. Their indexes change.

# Arrays

## The Idea

Seven temperatures in seven variables — `mon`, `tue`, `wed`… — can't be added up with a loop, because a loop
can't step from one variable name to the next. An **array** solves that: one variable holding a fixed number
of values of the same type, each in a numbered slot. The number is the **index**, and a loop can step through
indexes.

```java
double[] temps = {21.5, 24.0, 19.0, 24.0, 22.5, 18.0, 20.0};
System.out.println(temps[2]);     // 19.0
```

An array's length is fixed when it's made. It can't grow or shrink; lesson 31's `ArrayList` can.

## How It Works

### Creating an array

Two ways:

```java
int[] scores = new int[5];          // five ints, each 0
String[] names = new String[3];     // three Strings, each null
int[] primes = {2, 3, 5, 7};        // an initialiser list: four ints, these values
```

With `new`, every element starts at its type's **default value**: `0` for `int`, `0.0` for `double`,
`false` for `boolean`, and `null` for any object type, including `String`.

### Indexes and length

The first index is **0** and the last is **`length - 1`**. `length` is a field of the array, written with no
brackets:

```java
int[] primes = {2, 3, 5, 7};
primes.length          // 4
primes[0]              // 2
primes[primes.length - 1]   // 7
primes[1] = 13;        // now {2, 13, 5, 7}
```

Strings use `length()`, with brackets; arrays use `length`, without. Mixing them up is a compile error.

### Traversing with an indexed `for`

The loop variable is an **index**. Use it to read an element or to change one:

```java
for (int i = 0; i < scores.length; i++) {
    scores[i] = scores[i] * 2;
}
```

`i < scores.length`, not `<=`: when `i` equals the length, there's no element there.

### Traversing with an enhanced `for`

```java
double sum = 0.0;
for (double t : temps) {
    sum += t;
}
```

Read it as "for each `t` in `temps`". On each pass, `t` is given a **copy** of the next element. That's ideal
for reading every value. But assigning to `t` changes only the copy — the array stays as it was. And there's
no index, so you can't say *where* a value was. When you need to change elements, or need positions, use
the indexed loop.

### `ArrayIndexOutOfBoundsException`

Asking for an index outside 0 to `length - 1` stops the program:

```
Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 4 out of bounds for length 4
```

The message gives the index you asked for and the array's length. If the index equals the length, a loop bound
is `<=` where it should be `<`.

### Arrays are objects

An array variable holds a **reference**, like the objects in Unit 3:

```java
int[] a = {1, 2, 3};
int[] b = a;        // two names, ONE array
b[0] = 99;
System.out.println(a[0]);   // 99
```

Passing an array to a method passes the reference, so a method can change the caller's array. Printing an
array with `println` gives its type and an address, like `[I@1b6d3586`, not its values: loop over it instead.

### Parallel arrays

Two arrays of the same length can describe the same things, index by index: `days[i]` is the name of the day
whose temperature is `temps[i]`. Find the right index in one, and the other gives you the matching value.

## Worked Example

Find the hottest day of the week, with ties going to the earliest day.

```java
String[] days = {"Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"};
double[] temps = {21.5, 24.0, 19.0, 24.0, 22.5, 18.0, 20.0};
```

**The wrong turn.** An enhanced `for` finds the highest *value* easily:

```java
double hottest = temps[0];
for (double t : temps) {
    if (t > hottest) {
        hottest = t;
    }
}
```

That gives `24.0` — but which day? There's no index, so there's no way to look up the name.

**Keep the index instead.** Start with index 0 as the best so far, and compare each later element with the
element *at* the best index:

```java
int best = 0;
for (int i = 1; i < temps.length; i++) {
    if (temps[i] > temps[best]) {
        best = i;
    }
}
System.out.println(days[best] + " " + temps[best]);   // Tue 24.0
```

| `i` | `temps[i]` | `temps[best]` | `best` after |
|---|---|---|---|
| 1 | 24.0 | 21.5 | 1 |
| 2 | 19.0 | 24.0 | 1 |
| 3 | 24.0 | 24.0 | 1 (not greater) |
| 4 | 22.5 | 24.0 | 1 |
| 5 | 18.0 | 24.0 | 1 |
| 6 | 20.0 | 24.0 | 1 |

Thursday ties at 24.0 but isn't *greater*, so Tuesday stays. With `>=`, the answer would move to Thursday.
Starting `best` at index 0 rather than at the value 0 means the method works even if every temperature is
below zero.

## Vocabulary

| Term | Meaning |
|---|---|
| **array** | a fixed number of values of one type, in numbered slots, under one name |
| **element** | one value in an array |
| **index** | an element's position, from 0 to `length - 1` |
| **`length`** | the number of elements; a field, written without brackets |
| **initialiser list** | `{2, 3, 5}` — creates an array holding exactly these values |
| **default value** | what `new` puts in each element: `0`, `0.0`, `false` or `null` |
| **traverse** | visit every element, usually with a loop |
| **enhanced `for`** | `for (type x : array)` — gives a copy of each element in turn |
| **parallel arrays** | arrays of the same length whose elements at the same index belong together |

## Common Mistakes

**`i <= arr.length`.** One pass too many: `ArrayIndexOutOfBoundsException: Index 7 out of bounds for length 7`.
Use `<`.

**`arr.length()`.** `cannot find symbol … method length()`. Arrays have a `length` field, no method.

**Changing the loop variable of an enhanced `for`.** `for (int s : scores) { s = s * 2; }` compiles and runs
and changes nothing. Use an index.

**Starting a maximum at 0.** Wrong when every value is negative. Start at the first element (or index 0).

**Printing the array itself.** `System.out.println(scores)` prints `[I@…`. Loop and print the elements.

**Thinking `b = a` copies the array.** It copies the reference. Changing `b[0]` changes `a[0]`.

**Forgetting that `new String[3]` holds `null`s.** Calling a method on one — `names[0].length()` — throws a
`NullPointerException`.

## Where This Shows Up

Arrays are one of the exam's biggest topics: multiple-choice questions trace loops over arrays, and the
enhanced-for "does the array change?" question turns up in some form most years. Lesson 29 builds the
standard algorithms on them — shifting, reversing, finding duplicates. Lesson 30 fills an array from a file;
lesson 31's `ArrayList` is an array that can grow; lesson 34's 2D arrays are arrays of arrays, and FRQ 4 is a
2D array question. Searching and sorting (lessons 37–40) are all array algorithms.

## Key Takeaways

- An array holds a fixed number of values of one type; indexes run from 0 to `length - 1`.
- `new` fills an array with default values: `0`, `0.0`, `false` or `null`.
- Use an indexed `for` to change elements or to know positions; an enhanced `for` only reads copies.
- `i < arr.length`, never `<=`: the exception message tells you which index was asked for.
- An array is an object: assigning it or passing it shares the same array.

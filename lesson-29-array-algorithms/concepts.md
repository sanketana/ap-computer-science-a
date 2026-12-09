# Array Algorithms

## The Idea

Reading every element of an array is one loop. The algorithms that turn up again and again on the exam do
more: they **compare elements with each other** (are there duplicates? does each value go up from the last?)
or **rearrange the array in place** (shift everything along, rotate it, reverse it).

Rearranging in place has one rule underneath it: **an assignment overwrites.** When `a[2] = a[3]` runs, the
value that was in `a[2]` is gone. If that value hadn't been copied somewhere yet, it's lost. Most in-place
algorithms are about doing the assignments in an order where nothing is lost.

## How It Works

### Duplicates

Compare each element with every element **after** it — or, equally, every element before it:

```java
for (int i = 0; i < arr.length; i++) {
    for (int j = i + 1; j < arr.length; j++) {
        if (arr[i] == arr[j]) {
            return true;
        }
    }
}
return false;
```

Starting `j` at `i + 1` means no element is compared with itself, and no pair is compared twice. To count
**distinct** values, count each `i` whose value doesn't appear at any index before `i`: that's each value's
first appearance.

### Shifting

To shift every element one place **left** (the first value is lost; the last stays as it was):

```java
for (int i = 0; i < a.length - 1; i++) {
    a[i] = a[i + 1];
}
```

It runs **forwards**: each `a[i]` is overwritten only after its old value was copied left, on the previous
pass. Shifting **right** is the mirror image, and must run **backwards**:

```java
for (int i = a.length - 1; i > 0; i--) {
    a[i] = a[i - 1];
}
```

Run either one in the wrong direction and one value is copied into every slot.

### Rotating

A rotation is a shift where the value that falls off one end comes back at the other. Save it first:

```java
int first = a[0];
for (int i = 0; i < a.length - 1; i++) {
    a[i] = a[i + 1];
}
a[a.length - 1] = first;
```

`{1, 2, 3, 4, 5}` becomes `{2, 3, 4, 5, 1}`.

### Swapping and reversing

Swapping two elements needs a third variable to hold one value while the other is copied:

```java
int temp = a[i];
a[i] = a[j];
a[j] = temp;
```

To reverse in place, swap the first and last, then the second and second-last, and **stop at the middle**:

```java
for (int i = 0; i < a.length / 2; i++) {
    int temp = a[i];
    a[i] = a[a.length - 1 - i];
    a[a.length - 1 - i] = temp;
}
```

Go past the middle and each pair is swapped back.

### Adjacent pairs

To compare each element with the next one, the loop stops one early, because the last element has no next:

```java
int rises = 0;
for (int i = 0; i < a.length - 1; i++) {
    if (a[i + 1] > a[i]) {
        rises++;
    }
}
```

### "Is any…?" and "Are all…?"

"Any" can stop at the first yes. "All" can stop at the first no. Each returns its other answer only after the
loop has finished:

```java
// is any score a fail?                 // are all scores passes?
for (int s : scores) {                  for (int s : scores) {
    if (s < 50) {                           if (s < 50) {
        return true;                            return false;
    }                                       }
}                                       }
return false;                           return true;
```

### A new array or the same one?

Some algorithms change the array they're given (in place); others build and return a new one. An array can't
change size, so anything that removes elements — like removing duplicates — has to build a new array, and has
to know its size first. Count, then create, then fill.

## Worked Example

Remove duplicates from `{1, 2, 3, 2, 4, 5, 3, 1, 2}`, keeping each value's first appearance in order.

**Step 1: which elements are first appearances?** For each index `i`, look at every index before it:

| `i` | value | seen before? |
|---|---|---|
| 0 | 1 | no |
| 1 | 2 | no |
| 2 | 3 | no |
| 3 | 2 | yes (index 1) |
| 4 | 4 | no |
| 5 | 5 | no |
| 6 | 3 | yes (index 2) |
| 7 | 1 | yes (index 0) |
| 8 | 2 | yes (index 1) |

Five "no"s, so there are 5 distinct values.

**The wrong turn:** `int[] result = new int[arr.length];` and fill it with the first appearances. That gives
`{1, 2, 3, 4, 5, 0, 0, 0, 0}` — the four zeros look like data, and a real 0 in the input would be
indistinguishable from them.

**Step 2: size the result to the count**, `new int[5]`, and fill it with the "no" rows in order, keeping a
separate `next` index for where the next one goes:

```java
int[] result = new int[countDistinct(arr)];
int next = 0;
for (int i = 0; i < arr.length; i++) {
    if (!seenBefore(arr, i)) {
        result[next] = arr[i];
        next++;
    }
}
```

`result` is `{1, 2, 3, 4, 5}`, and the original array is untouched. Two indexes, `i` for where you're reading
and `next` for where you're writing, is a pattern to remember: it's how every "filter into a new array" works.

## Vocabulary

| Term | Meaning |
|---|---|
| **in place** | changing the array you were given, without making another |
| **overwrite** | an assignment replacing a value — lost if it wasn't copied first |
| **shift** | move every element one index along; one end's value is lost |
| **rotate** | a shift where the value that falls off one end reappears at the other |
| **swap** | exchange two elements, using a temporary variable |
| **adjacent pair** | `a[i]` and `a[i + 1]` |
| **distinct values** | the different values in an array, each counted once |
| **frequency array** | an array of counts, where index `k` counts how often value `k` (or letter `k`) appears |

## Common Mistakes

**Shifting in the wrong direction.** A left shift running backwards (or a right shift running forwards) copies
one value into every slot. Copy each value before it's overwritten.

**Swapping without `temp`.** `a[i] = a[j]; a[j] = a[i];` leaves both holding `a[j]`'s old value.

**Reversing past the middle.** `i < a.length` swaps each pair twice: the array ends where it started. Stop at
`a.length / 2`.

**`a[i + 1]` with `i < a.length`.** The last pass throws `ArrayIndexOutOfBoundsException`. Pairs loops stop at
`a.length - 1`.

**Returning `true` too early in an "all" check.** One passing element doesn't mean all pass.

**Comparing an element with itself.** In duplicate checks, `j = 0` finds every element equal to itself.

**Sizing a new array before counting.** Leftover default values (0 or `null`) look like data.

## Where This Shows Up

These algorithms are named in the exam's course description (topic 4.5) and turn up as multiple-choice
"what does this code do?" questions — often a shift or a reverse with one bound changed. In FRQs, they appear
inside larger questions: FRQ 3 filters a list, FRQ 4 checks rows and columns of a 2D array for "all" or
"any". Lesson 32 does the same things with an `ArrayList`, where `remove` does the shifting for you. Lesson
35 runs them along rows and columns. Selection and insertion sort (lesson 38) are built from swaps and
shifts.

## Key Takeaways

- An assignment overwrites: in-place algorithms copy each value before anything overwrites it.
- Shift left runs forwards; shift right runs backwards; a rotation saves the value that falls off first.
- Swap with a temporary variable; reverse by swapping pairs up to the middle.
- Pairs loops stop at `length - 1`.
- "Any" returns at the first yes; "all" returns at the first no.
- Removing elements means building a new array: count, create, fill.

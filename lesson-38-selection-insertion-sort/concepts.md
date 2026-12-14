# Selection and Insertion Sort

## The Idea

To **sort** an array is to rearrange its elements into order — smallest to largest, or alphabetical. Binary
search needs it (lesson 37); so does printing a class list by rank.

There are many ways to sort. The exam asks about three. Two of them are today's, and both are made from loops
you already know:

- **Selection sort** *selects* the smallest value that's left and puts it in the next place. Like dealing out a
  hand of cards by always picking up the lowest card on the table next.
- **Insertion sort** takes the values one at a time, in the order they come, and *inserts* each one into its
  place among those already taken. Like sorting a hand of cards as you're dealt them.

Both sort **in place**: they move elements around inside the same array, without making a new one. The exam
asks you to trace them — what the array holds after each **pass** — so the details of each pass matter.

## How It Works

### Selection sort

```java
public static void selectionSort(int[] a) {
    for (int i = 0; i < a.length - 1; i++) {
        int minIndex = i;
        for (int j = i + 1; j < a.length; j++) {
            if (a[j] < a[minIndex]) {
                minIndex = j;
            }
        }
        int temp = a[i];
        a[i] = a[minIndex];
        a[minIndex] = temp;
    }
}
```

Pass `i` (counting from 0) looks at everything from index `i` to the end, finds the **index** of the smallest
value, and swaps that value into index `i`. The inner loop only looks and remembers; the swap happens once,
after it.

After pass 1, index 0 holds the smallest value in the whole array. After pass 2, indexes 0 and 1 hold the two
smallest, in order. Those values are **final**: nothing later moves them. The outer loop stops at
`a.length - 1` because when only one element is left, it's already the biggest.

### Insertion sort

```java
public static void insertionSort(int[] a) {
    for (int i = 1; i < a.length; i++) {
        int key = a[i];
        int j = i - 1;
        while (j >= 0 && a[j] > key) {
            a[j + 1] = a[j];
            j--;
        }
        a[j + 1] = key;
    }
}
```

Before pass `i`, the elements at indexes 0 to `i − 1` are sorted among themselves. Pass `i` takes `a[i]` out
into `key`, which leaves a gap. Then, walking left, every element bigger than `key` is **shifted** one place
right, into the gap — which moves the gap left. When the element to the left isn't bigger (or there's nothing
left), `key` drops into the gap.

After pass `i`, indexes 0 to `i` are sorted **among themselves** — but they aren't final. A smaller value
further right will push them along when its turn comes.

`j >= 0` must come first in the `while`: when `j` reaches −1, `&&` stops before `a[j]` is looked at.

### Which sort made this array?

That is how the exam asks about sorts. Start from `{6, 4, 2, 9, 1}`:

| after pass | selection sort | insertion sort |
|---|---|---|
| 1 | `1 4 2 9 6` | `4 6 2 9 1` |
| 2 | `1 2 4 9 6` | `2 4 6 9 1` |
| 3 | `1 2 4 9 6` | `2 4 6 9 1` |
| 4 | `1 2 4 6 9` | `1 2 4 6 9` |

Selection sort puts the **smallest values in the whole array** at the front. Insertion sort puts **the front of
the array, as it was,** in order — and the 1 at the end isn't touched until the last pass. Notice too that a
pass can change nothing: selection's pass 3 (4 was already the smallest left) and insertion's pass 3 (9 was
already bigger than everything before it).

### Sorting objects

Objects can't be compared with `<`, but one of their fields can. To sort lesson 32's `Student` records by
mark, compare `getMark()`s and swap the **references**:

```java
if (list[j].getMark() < list[minIndex].getMark()) {
    minIndex = j;
}
...
Student temp = list[i];
list[i] = list[minIndex];
list[minIndex] = temp;
```

Each `Student` keeps its own name and mark; only their places in the array change. To sort Strings, compare
with `compareTo`: `names.get(j).compareTo(key) > 0` means "comes after `key`". On an `ArrayList`, use `get` and
`set` where the array code uses `[ ]`.

### Counting the work

| | comparisons | swaps / shifts |
|---|---|---|
| **selection sort**, any data | always `n(n − 1) / 2`: 45 for 10 elements | one swap per pass: `n − 1` |
| **insertion sort**, already sorted | `n − 1`: one per pass | none |
| **insertion sort**, sorted backwards | `n(n − 1) / 2` | `n(n − 1) / 2` shifts |

Selection sort can't tell that the data is already sorted: it still looks through everything that's left, on
every pass. Insertion sort notices at once — each new value is bigger than the one before it, so it stops after
one comparison. On data that's **almost** sorted, insertion sort is the quicker of the two.

Both are lesson 19's **triangle** count, `n(n − 1) / 2`, in the worst case: double the data, and they do about
four times the work. Lesson 40's merge sort does much better on large data.

## Worked Example

Sort `{29, 10, 14, 37, 13}` both ways, writing the array after every pass.

**Selection sort:**

| pass | smallest of what's left | swap | array after |
|---|---|---|---|
| 1 | 10, at index 1 | indexes 0 and 1 | `10 29 14 37 13` |
| 2 | 13, at index 4 | indexes 1 and 4 | `10 13 14 37 29` |
| 3 | 14, at index 2 | index 2 with itself | `10 13 14 37 29` |
| 4 | 29, at index 4 | indexes 3 and 4 | `10 13 14 29 37` |

**Insertion sort:**

| pass | `key` | shifted right | array after |
|---|---|---|---|
| 1 | 10 | 29 | `10 29 14 37 13` |
| 2 | 14 | 29 | `10 14 29 37 13` |
| 3 | 37 | nothing | `10 14 29 37 13` |
| 4 | 13 | 37, 29, 14 | `10 13 14 29 37` |

After pass 1 the two sorts happen to agree. After pass 2 they don't: selection sort has found 13, the second
smallest, at the very end; insertion sort hasn't looked at it yet.

## Vocabulary

| Term | Meaning |
|---|---|
| **sort** | rearrange into order — ascending (smallest first) unless said otherwise |
| **in place** | sorted inside the same array, without making a new one |
| **pass** | one run of a sort's outer loop |
| **swap** | exchange two elements, using a temporary variable |
| **shift** | move an element one place right, to make room |
| **key** | in insertion sort, the value being placed on this pass |

## Common Mistakes

**Swapping inside selection sort's inner loop.** Remember the index; swap once, after the inner loop.

**A swap without `temp`.** The first assignment destroys the value the second one needed.

**`while (a[j] > key && j >= 0)`.** Throws when `j` is −1. Check `j >= 0` first.

**Dropping `key` in inside the `while`.** It goes in once, at `j + 1`, after the shifting stops.

**Mixing up the two after a pass.** Smallest values overall at the front: selection. The front, in order:
insertion.

**Comparing objects with `<`.** Compare a field, with `<` for numbers or `compareTo` for Strings.

## Where This Shows Up

The multiple-choice section shows an array part-way through a sort and asks which sort it is, or what the
array holds after a given pass, or how many times a line runs. Sorting is how data is prepared for binary
search, and how every ranked list — exam results, search results, a leaderboard — is made. Lesson 40 adds
merge sort, the third sort on the exam.

## Key Takeaways

- Selection sort: find the smallest of what's left; swap it into the next place. After pass k, the k smallest
  are final.
- Insertion sort: take the next value; shift the bigger ones right; drop it in. After pass k, the first k + 1
  are in order among themselves.
- Selection sort always makes n(n − 1)/2 comparisons. Insertion sort makes n − 1 on sorted data.
- Sort objects by comparing a field and swapping the references.

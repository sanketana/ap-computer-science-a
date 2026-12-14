# Recursive Binary Search and Merge Sort

## The Idea

Two algorithms on the exam are written with recursion. One you know already; one is new.

**Recursive binary search** does exactly what lesson 37's loop did — look at the middle of the range, and
carry on in the half where the target must be — but instead of changing `low` or `high` and going round the
loop again, it **calls itself** on that half.

**Merge sort** sorts by splitting. To sort a piece of an array: if it has only one element, it's already
sorted. Otherwise, split it into two halves, **sort each half** — with merge sort, of course — and then
**merge** the two sorted halves into one sorted piece. The splitting does nothing to the values; all of the
sorting happens in the merges, on the way back up.

Merge sort is much faster than selection and insertion sort on large data. The exam asks you to trace it — in
particular, the **order** in which the calls happen.

## How It Works

### Recursive binary search

```java
/** Precondition: data is sorted. Searches data[low] to data[high]. */
public static int binarySearch(int[] data, int target, int low, int high) {
    if (low > high) {
        return -1;
    }
    int mid = (low + high) / 2;
    if (data[mid] == target) {
        return mid;
    }
    if (data[mid] < target) {
        return binarySearch(data, target, mid + 1, high);
    }
    return binarySearch(data, target, low, mid - 1);
}
```

The first call searches the whole array: `binarySearch(data, target, 0, data.length - 1)`. There are two ways
to stop: the range is empty (`low > high`), so the target isn't there; or `data[mid]` is the target. Otherwise
the method calls itself on one half — and **returns** whatever that call returns, so the answer found deep down
is passed all the way back up.

Each call makes at most one more call, so the calls form a single line. There's one call for each pass the loop
version made, plus — when the target isn't there — one last call with an empty range.

### The merge

Two pieces, each sorted already, side by side in the array: `a[from..mid]` and `a[mid+1..to]`. Merging them is
like combining two sorted piles of cards face up: look at the top card of each, take the smaller, repeat.

```java
public static void merge(int[] a, int from, int mid, int to) {
    int[] temp = new int[to - from + 1];
    int i = from;                 // next value in the left piece
    int j = mid + 1;              // next value in the right piece
    int k = 0;                    // next place in temp
    while (i <= mid && j <= to) {
        if (a[i] <= a[j]) {
            temp[k] = a[i];
            i++;
        } else {
            temp[k] = a[j];
            j++;
        }
        k++;
    }
    while (i <= mid) {            // the right piece ran out: copy the rest of the left
        temp[k] = a[i];
        i++;
        k++;
    }
    while (j <= to) {             // the left piece ran out: copy the rest of the right
        temp[k] = a[j];
        j++;
        k++;
    }
    for (k = 0; k < temp.length; k++) {
        a[from + k] = temp[k];
    }
}
```

Three loops fill `temp`, and only one of the last two ever runs. Then `temp` is copied back into the array, at
`from + k`: the merged piece goes back exactly where the two pieces were.

### Merge sort

```java
public static void mergeSort(int[] a, int from, int to) {
    if (from < to) {
        int mid = (from + to) / 2;
        mergeSort(a, from, mid);
        mergeSort(a, mid + 1, to);
        merge(a, from, mid, to);
    }
}
```

The base case is a piece of one element (`from == to`), which does nothing: one element is sorted. Every other
call splits its piece at `mid`, sorts the left half, sorts the right half, and merges them.

### The order of the calls

The line `mergeSort(a, from, mid)` doesn't return until the **whole left half is sorted** — every split and
merge inside it. Only then does the next line start on the right half. So merge sort goes deep on the left
first. On `{38, 27, 43, 3, 9, 82, 10, 5}`, the merges come in this order:

| merge | joins | into |
|---|---|---|
| 1 | `[38]` and `[27]` | `[27 38]` |
| 2 | `[43]` and `[3]` | `[3 43]` |
| 3 | `[27 38]` and `[3 43]` | `[3 27 38 43]` — the left half, finished |
| 4 | `[9]` and `[82]` | `[9 82]` |
| 5 | `[10]` and `[5]` | `[5 10]` |
| 6 | `[9 82]` and `[5 10]` | `[5 9 10 82]` — the right half |
| 7 | `[3 27 38 43]` and `[5 9 10 82]` | the whole array, sorted |

It is **not** "all the pairs, then all the fours". The right half isn't touched until the left half is done.

### Counting the work

An array of `n` elements needs `n − 1` merges — each one joins two pieces into one, and there are `n` pieces of
one to begin with — and `2n − 1` calls of `mergeSort`, counting the ones on single elements.

The merges at each level of splitting look at every element once, and there are about log₂ `n` levels. So merge
sort makes roughly `n × log₂ n` comparisons. Compared with lesson 38's sorts:

| n | selection sort | merge sort, about |
|---|---|---|
| 8 | 28 | 24 |
| 1,000 | 499,500 | 10,000 |
| 1,000,000 | about 500 billion | 20 million |

The price is the temporary array: merge sort needs extra memory as big as the piece it's merging. Selection and
insertion sort need none.

## Worked Example

Sort `{12, 11, 13, 5, 6}`. Five elements don't split evenly: `mid = (0 + 4) / 2 = 2`, so the left half is
`[12 11 13]` and the right half `[5 6]`.

```
mergeSort [12 11 13 5 6]
    mergeSort [12 11 13]           split at mid = 1
        mergeSort [12 11]          split at mid = 0
            mergeSort [12]         one element: nothing to do
            mergeSort [11]         one element: nothing to do
            merge 1: [12] + [11]  -> [11 12]
        mergeSort [13]             one element: nothing to do
        merge 2: [11 12] + [13]   -> [11 12 13]
    mergeSort [5 6]
        mergeSort [5]
        mergeSort [6]
        merge 3: [5] + [6]         -> [5 6]
    merge 4: [11 12 13] + [5 6]   -> [5 6 11 12 13]
```

Merge 4, step by step:

| left piece | right piece | smaller | `temp` so far |
|---|---|---|---|
| **11** 12 13 | **5** 6 | 5 | 5 |
| **11** 12 13 | **6** | 6 | 5 6 |
| **11** 12 13 | (empty) | — | right ran out: copy 11 12 13 |
| | | | 5 6 11 12 13 |

Nine calls of `mergeSort` (2 × 5 − 1) and four merges (5 − 1).

## Vocabulary

| Term | Meaning |
|---|---|
| **merge** | combine two sorted pieces into one sorted piece |
| **merge sort** | sort by splitting in half, sorting each half recursively, and merging |
| **piece** (or run) | a stretch of the array, `from` to `to`, that a call works on |
| **temporary array** | the extra array the merge fills before copying back |
| **range** | in binary search, the part of the array from `low` to `high` still to be searched |

## Common Mistakes

**The merge with no "what's left" loops.** When one piece runs out, the other's remaining values are lost.

**Copying back to `a[k]`.** It must be `a[from + k]`, where the pieces came from.

**Halves that overlap.** `from..mid` and `mid + 1..to`. Calling `mergeSort(a, mid, to)` can recurse for ever.

**Merging level by level.** The left half is finished before the right half starts.

**A recursive call without `return`.** In binary search, the answer is found deep down and has to be returned
up through every call.

## Where This Shows Up

The exam asks you to trace merge sort — the order of the calls, what a piece looks like after a given merge,
how many times `merge` is called — and to trace recursive binary search: the values of `low` and `high` in each
call, and how many calls it makes. Merge sort's idea — split the problem, solve the halves, combine — is how
the fastest sorts in real libraries work.

## Key Takeaways

- Recursive binary search: base case `low > high`; otherwise one call on the half that's left, and return
  what it returns.
- Merge sort: one element is sorted; otherwise split, sort the left half, sort the right half, merge.
- The merge does the sorting: take the smaller front value each time, then copy what's left.
- The left half is completely sorted before the right half starts.
- n elements: n − 1 merges, 2n − 1 calls, about n log₂ n comparisons.

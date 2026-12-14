# Linear and Binary Search

## The Idea

To **search** a collection is to find where a value is in it — its index — or to find out that it isn't
there, which by custom is reported as **−1**, an index no element can have. You've used a search since
lesson 9: `"banana".indexOf("n")` is 2, and `"banana".indexOf("z")` is −1.

There are two ways to do it.

**Linear search** starts at index 0 and looks at each element in turn until one matches. It works on any
array or list, in any order. But if the value is at the end, or not there at all, it looks at **every**
element.

**Binary search** works only when the data is **sorted**. It looks at the middle element first. If that's too
small, the value can only be in the right half; if it's too big, only in the left half. Either way, half the
data is never looked at again. Then it does the same to the half that's left, and so on. Each look halves
what's left, so it finishes very quickly: a thousand sorted elements need at most 10 looks.

## How It Works

### Linear search

```java
public static int linearSearch(int[] data, int target) {
    for (int i = 0; i < data.length; i++) {
        if (data[i] == target) {
            return i;
        }
    }
    return -1;
}
```

Two returns, in two different places. `return i` is **inside** the loop: the moment a match is found, the
method ends. `return -1` is **after** the loop: it's only reached when every element has been looked at and
none matched.

On an `ArrayList`, the same search uses `get` and `size`, and Strings are compared with `equals`:

```java
public static int linearSearch(ArrayList<String> names, String target) {
    for (int i = 0; i < names.size(); i++) {
        if (names.get(i).equals(target)) {
            return i;
        }
    }
    return -1;
}
```

Walking from the front finds the **first** match. Walking from the back — `i` from `length - 1` down to 0 —
finds the last.

### Binary search

```java
/** Precondition: data is sorted from smallest to largest. */
public static int binarySearch(int[] data, int target) {
    int low = 0;
    int high = data.length - 1;
    while (low <= high) {
        int mid = (low + high) / 2;
        if (data[mid] == target) {
            return mid;
        } else if (data[mid] < target) {
            low = mid + 1;
        } else {
            high = mid - 1;
        }
    }
    return -1;
}
```

`low` and `high` mark the part of the array where the target could still be. At the start, that's all of it.

- `mid` is the middle of that part. `(low + high) / 2` is integer division, so with an even number of
  elements it's the left one of the two middles.
- If `data[mid]` is the target, return `mid`.
- If it's **smaller** than the target, the target can only be to its right: `low = mid + 1`.
- If it's **bigger**, the target can only be to its left: `high = mid - 1`.
- When `low` passes `high`, there's nothing left to look at: return −1.

The `+ 1` and `- 1` matter: `mid` has just been looked at, so it's left out of what remains. Without them, the
range can stop shrinking and the loop runs for ever. And the condition is `low <= high`, not `<`: when `low`
and `high` are equal, there's still one element to look at.

### The sorted precondition

Binary search **assumes** the data is sorted, and nothing checks that it is. On unsorted data it doesn't
crash; it just gives wrong answers. In `{7, 3, 9, 1, 5}`, looking for 3: the middle is 9, which is bigger
than 3, so binary search throws away everything from 9 rightwards and searches `{7, 3}`. Its middle is 7,
bigger than 3 again, so it keeps only the part left of 7 — which is empty. It returns −1, although 3 is at
index 1.

### Counting the looks

Lesson 19 counted how many times a statement runs. Here, count how many elements each search looks at.

| elements | linear search, worst case | binary search, worst case |
|---|---|---|
| 16 | 16 | 5 |
| 1,000 | 1,000 | 10 |
| 1,000,000 | 1,000,000 | 20 |

Linear search's worst case is the value at the end, or not there: every element. Binary search's worst case
is the number of times the size can be halved before one element is left, **plus one** for looking at that
last element: 16 → 8 → 4 → 2 → 1 is four halvings, and five looks.

The worst case isn't every case. Linear search finds the first element in one look; binary search needs
several to get there. But for large data, binary search's worst case is far better — if the data is sorted.
Sorting it has a cost of its own, which is lesson 38.

## Worked Example

Search the sorted array `{3, 8, 12, 19, 25, 31, 40, 47}` for 31, and then for 20.

**Looking for 31:**

| pass | `low` | `high` | `mid` | `data[mid]` | so… |
|---|---|---|---|---|---|
| 1 | 0 | 7 | 3 | 19 | 19 < 31: `low = 4` |
| 2 | 4 | 7 | 5 | 31 | found: return 5 |

Two looks. Linear search would have taken six.

**Looking for 20:**

| pass | `low` | `high` | `mid` | `data[mid]` | so… |
|---|---|---|---|---|---|
| 1 | 0 | 7 | 3 | 19 | 19 < 20: `low = 4` |
| 2 | 4 | 7 | 5 | 31 | 31 > 20: `high = 4` |
| 3 | 4 | 4 | 4 | 25 | 25 > 20: `high = 3` |
| — | 4 | 3 | | | `low > high`: return −1 |

Three looks to be sure 20 isn't there. Linear search would have looked at all eight. Notice where `low` ends
up — 4, exactly the index where 20 would have to go to keep the array sorted.

## Vocabulary

| Term | Meaning |
|---|---|
| **linear search** | looking at each element in turn from one end until one matches |
| **binary search** | repeatedly looking at the middle of what's left of sorted data and discarding the half that can't hold the target |
| **sorted** | in order, smallest to largest (or alphabetical, for Strings) |
| **precondition** | what must be true before a method is called — for binary search, that the data is sorted |
| **pass** | one run of binary search's loop: one `mid`, one look |
| **worst case** | the input that makes an algorithm do the most work |

## Common Mistakes

**`return -1` inside the loop.** An `else return -1;` gives up after looking at one element.

**`while (low < high)`.** The last single element is never looked at.

**`low = mid` or `high = mid`.** The range can stop shrinking; the loop never ends.

**Binary search on unsorted data.** No error — just wrong answers.

**`==` between Strings.** Use `equals` to match, and `compareTo` to decide which half.

**"16 elements, 4 passes."** Halving to one element takes four steps; looking at it is a fifth.

## Where This Shows Up

The exam's multiple-choice section traces both searches: the value of `mid` on the third pass, how many
passes for a given array, what's returned for a value that isn't there, or what goes wrong when the data
isn't sorted. Lesson 38 sorts data, and lesson 40 writes binary search again with recursion instead of a
loop. Every database index and every "search as you type" box rests on the same idea: keep the data in order,
and halve.

## Key Takeaways

- A search returns an index, or −1 for "not there".
- Linear search: any data, one element at a time; up to n looks.
- Binary search: sorted data only; halve what's left with every look; about log₂ n + 1 looks at most.
- `low <= high`, `mid = (low + high) / 2`, and `mid + 1` / `mid - 1` to shrink the range.
- On unsorted data, binary search is quietly wrong.

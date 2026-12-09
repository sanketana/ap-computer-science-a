# Homework — Lesson 29

## 1. Rotate left by k

Write `Rotate.java` with:

```java
/** Moves every element one place left; the first element goes to the end. */
public static void rotateLeftOnce(int[] arr)

/** Rotates arr left by k places, in place. Precondition: k >= 0. */
public static void rotateLeft(int[] arr, int k)
```

Both change the array they're given and return nothing. `rotateLeftOnce` is the rotation from the concepts
page; `rotateLeft` calls it. Think about `k` larger than the array: rotating a 5-element array 5 times puts it
back where it started, so `rotateLeft(arr, 7)` should do only 2 rotations.

| start | `k` | after |
|---|---|---|
| `{1, 2, 3, 4, 5}` | 2 | `{3, 4, 5, 1, 2}` |
| `{1, 2, 3, 4, 5}` | 7 | `{3, 4, 5, 1, 2}` |
| `{1, 2, 3, 4, 5}` | 0 | `{1, 2, 3, 4, 5}` |
| `{}` | 3 | `{}`, with no exception |

## 2. The balance point

The **balance point** of an array is an index where the sum of the elements to its left equals the sum of
the elements to its right (the element itself counts on neither side). Write:

```java
/** Returns the first balance point of arr, or -1 if it has none. */
public static int balanceIndex(int[] arr)
```

| `arr` | returns | why |
|---|---|---|
| `{1, 3, 5, 2, 2}` | `2` | 1 + 3 = 2 + 2 |
| `{1, 2, 3}` | `-1` | no index works |
| `{0}` | `0` | nothing on either side: 0 = 0 |
| `{}` | `-1` | no indexes at all |
| `{2, -2, 7}` | `2` | 2 + −2 = 0, and nothing to the right |

Try to do it in **two** passes, not one pass per index: the first finds the total; in the second, the right sum
is the total minus the left sum minus the element.

## 3. Stretch — reverse in place

Write `reverse(int[] arr)`, which reverses the array it's given, using **no second array** — only a temporary
`int` for swapping. Test it on an even length `{1, 2, 3, 4}`, an odd length `{1, 2, 3, 4, 5}` (what happens to
the middle element?), `{9}` and `{}`. Then explain in one sentence why the loop runs `arr.length / 2` times and
not `arr.length`.

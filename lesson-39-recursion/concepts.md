# Recursion

## The Idea

A **recursive** method is one that calls itself. That only works if each call is given a **smaller** version of
the same problem, and the smallest version is answered straight away, with no further call.

Take 4! ("four factorial"), which is 4 × 3 × 2 × 1. Notice that it's 4 × 3!, and 3! is 3 × 2!, and so on down to
1!, which is just 1. Written as a method:

```java
public static int factorial(int n) {
    if (n == 1) {
        return 1;                       // base case
    }
    return n * factorial(n - 1);        // recursive case
}
```

Every recursive method has these two parts:

- the **base case**: an input small enough to answer directly. Here, `n == 1`.
- the **recursive case**: do a little of the work, and call the method on something **smaller** for the rest.
  Here, `n * factorial(n - 1)` — and `n - 1` is one step closer to 1.

On the exam you're asked to **trace** recursive methods, not write them: what they return, what they print,
and how many times they're called. Tracing is a skill, and it rests on one picture: the call stack.

## How It Works

### The call stack, drawn as frames

Every time a method is called — any method, recursive or not — Java sets up a **frame** for that call: a space
holding its own parameters and local variables. Frames are kept in a pile called the **call stack**. A new call
puts a frame on top; when a call returns, its frame is taken off, and the frame underneath carries on from the
line that made the call.

A recursive method gets **one frame per call**, and each frame has its **own** `n`. Here's `factorial(4)`:

```
 factorial  n = 1   returns 1                                 <- top: the base case
 factorial  n = 2   waiting for factorial(1)   then returns 2 * 1 = 2
 factorial  n = 3   waiting for factorial(2)   then returns 3 * 2 = 6
 factorial  n = 4   waiting for factorial(3)   then returns 4 * 6 = 24
 main               waiting for factorial(4)   gets 24
```

The calls go **down** — 4, 3, 2, 1 — each one waiting, part-way through its `return` line. The base case
returns 1 without calling anything. Then the answers come **back up**: each frame finishes its multiplication
with the value it was waiting for, and returns.

### Before the call and after it

Code in the recursive case can come **before** the recursive call or **after** it, and that decides when it
runs:

```java
public static void mystery(int n) {
    if (n > 0) {
        System.out.print(n + " ");      // before: runs on the way down
        mystery(n - 1);
        System.out.print(n + " ");      // after: runs on the way back up
    }
}
```

`mystery(3)` prints `3 2 1 1 2 3`. On the way down, each frame prints its `n` and then calls: 3, 2, 1. The call
with `n = 0` does nothing — that's the base case, with no `else` needed. Then each frame comes back to the line
after its call and prints its **own** `n` again: first the frame where `n` is 1, then 2, then 3. Work after the
call happens in the **reverse** order of the calls.

### Recursion on Strings

A String gets smaller with `substring`. The usual pattern: deal with the first letter, and call the method on
the rest, `s.substring(1)`, which is one letter shorter. The base case is the empty String.

```java
public static int countA(String s) {
    if (s.length() == 0) {
        return 0;
    }
    int rest = countA(s.substring(1));
    if (s.substring(0, 1).equals("a")) {
        return rest + 1;
    }
    return rest;
}
```

`countA("banana")` calls `countA("anana")`, `countA("nana")`, … down to `countA("")`, which returns 0. Coming
back up, each frame adds 1 if its own first letter is `"a"`: the answer is 3.

### Recursion on arrays

An array doesn't get shorter, so pass a **start index** instead, and move it along by one each call:

```java
public static int sum(int[] data, int start) {
    if (start == data.length) {
        return 0;
    }
    return data[start] + sum(data, start + 1);
}
```

`sum(data, 0)` adds `data[0]` to the sum of everything from index 1 on — and so on until `start` is past the
end, where the sum of nothing is 0. For `{4, 7, 1}`, it's 4 + (7 + (1 + 0)) = 12.

### When the base case is missing

```java
public static int sumTo(int n) {
    return n + sumTo(n - 1);
}
```

Nothing stops this. `sumTo(4)` calls `sumTo(3)`, `sumTo(2)`, …, `sumTo(-1000)`, …, each call adding a frame that
waits for the next. The stack has room for a few thousand frames; when it's full, Java stops the program with
**`StackOverflowError`**. The same happens when there **is** a base case but the recursive case never reaches
it — `countWays(n - 1)` called with a negative `n`, when the base case only checks `n == 0` and `n == 1`.

### A method that calls itself twice

Covering a wall 2 units high and `n` units long with 2 × 1 tiles: the tile at the left end either stands upright,
leaving a wall `n − 1` long, or lies flat with another flat one above it, leaving `n − 2`. So:

```java
public static int countWays(int n) {
    if (n < 0) {
        return 0;
    }
    if (n <= 1) {
        return 1;
    }
    return countWays(n - 1) + countWays(n - 2);
}
```

Each call makes **two** more, so the calls form a tree, not a line: `countWays(4)` makes 9 calls in all, and
`countWays(10)` makes 177, asking the same small questions again and again. Trace trees like this by hand only
for small `n`.

## Worked Example

What does `mirror("abc")` return?

```java
public static String mirror(String s) {
    if (s.length() == 0) {
        return "";
    }
    return s.substring(0, 1) + mirror(s.substring(1)) + s.substring(0, 1);
}
```

**Going down**, one frame per call, each waiting in the middle of its `return` line:

| frame | `s` | first letter | waiting for |
|---|---|---|---|
| 1 | `"abc"` | `"a"` | `mirror("bc")` |
| 2 | `"bc"` | `"b"` | `mirror("c")` |
| 3 | `"c"` | `"c"` | `mirror("")` |
| 4 | `""` | — | base case: returns `""` |

**Coming back up**, each frame puts its own first letter on both sides of what it gets back:

| frame | gets back | returns |
|---|---|---|
| 3 | `""` | `"c" + "" + "c"` = `"cc"` |
| 2 | `"cc"` | `"b" + "cc" + "b"` = `"bccb"` |
| 1 | `"bccb"` | `"a" + "bccb" + "a"` = `"abccba"` |

`mirror("abc")` returns `"abccba"`. Four calls for a three-letter word: one per letter, and one for the empty
String.

## Vocabulary

| Term | Meaning |
|---|---|
| **recursive method** | a method that calls itself |
| **base case** | an input the method answers directly, with no recursive call |
| **recursive case** | the part that calls the method again, on a smaller input |
| **call stack** | the pile of frames for the method calls that haven't finished yet |
| **frame** | one call's space on the stack: its own parameters and local variables |
| **`StackOverflowError`** | the error when the stack runs out of room — usually a base case never reached |

## Common Mistakes

**One `n` for all the calls.** Each frame has its own copy, and keeps it while it waits.

**Work after the call, traced in the wrong order.** It runs on the way back up: last call first.

**No base case, or one that's never reached.** `StackOverflowError`.

**The recursive call's answer thrown away.** `countA(s.substring(1));` on its own line does the work and loses
the result. Return it, add it, or store it.

**Trying to see the whole thing at once.** Trace one frame at a time.

## Where This Shows Up

The multiple-choice section has recursion questions on every exam: what a recursive method returns, what it
prints, how many times it's called, or which input never reaches the base case. Lesson 40 uses recursion for
two algorithms the exam names: binary search written recursively, and merge sort.

## Key Takeaways

- A recursive method needs a base case, answered directly, and a recursive case that moves toward it.
- Every call gets its own frame on the call stack, with its own parameters.
- Work before the recursive call happens on the way down; work after it, on the way back up, in reverse order.
- Strings get smaller with `substring`; arrays with a start index.
- A base case that's missing or never reached ends in `StackOverflowError`.

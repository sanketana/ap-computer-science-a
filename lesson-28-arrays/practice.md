# Practice — Arrays

Three projects for when `TempManager` finds the hottest day and there's time left. Take any one.

## Practice Projects

### 1. Track the Bot

A robot starts at (0, 0), facing north. It's given an array of steps. For each step, it moves that many
units in the direction it's facing, then turns 90° clockwise: north, east, south, west, north… A negative step
moves it backwards.

```java
public static int[] trackBot(int[] steps)    // returns {x, y}, the final position
```

| `steps` | returns |
|---|---|
| `{20, 30, 10, 40}` | `{-10, 10}` |
| `{}` | `{0, 0}` |
| `{-10, 20, 10}` | `{20, -20}` |

Keep the direction as an `int` from 0 to 3, and turn with `% 4`.

**The stretch:** the robot is also given a `String[] turns`, the same length as `steps`, where `turns[i]` is
`"R"` or `"L"` — the way it turns after step `i`. Write `trackBot(int[] steps, String[] turns)`. Turning left
is three right turns.

**Done when:** all three calls return the positions in the table; and for the stretch, steps
`{20, 30, 10, 40}` with turns `{"R", "R", "R", "R"}` give `{-10, 10}` and with `{"L", "L", "R", "R"}` give
`{-70, 10}`.

### 2. Game of Nim

Three piles of stones, `{3, 4, 5}`, in an array. Two players take turns. On each turn a player chooses **one**
pile and takes one or more stones from it — up to all of them. Whoever takes the **last stone** wins.

Write `Nim.java` with a `Scanner` loop for two players, and these methods:

```java
public static boolean allEmpty(int[] piles)
public static boolean isValidMove(int[] piles, int pile, int count)   // pile is numbered from 1
public static String toText(int[] piles)                              // "1:3  2:4  3:5  "
```

An invalid move — a pile that doesn't exist, an empty pile, too many stones, zero stones — is refused, and the
same player tries again.

**The stretch:** make player 2 the computer. If only one pile still has stones, it takes them all and wins;
otherwise it makes a random valid move. Never let it pick an empty pile.

**Done when:** a full two-player game runs to a winner; pile 4, a count of 0 and taking 9 from a pile of 4 are
all refused; and the computer, left with one pile, always takes it all.

### 3. Frogs and Leaves

Leaves are numbered 1 to `n`. Each frog has a jump length `j` and lands on leaves `j`, `2j`, `3j`, … up to `n`.
Return how many leaves **no** frog lands on. A frog with a jump of 0 or less never moves.

```java
public static int unvisited(int leaves, int[] frogs)
```

Use a `boolean[]` to mark leaves as visited. Make it one longer than the number of leaves, so leaf `n` is at
index `n`.

| call | returns |
|---|---|
| `unvisited(4, {3, 2, 4})` | `1` |
| `unvisited(10, {2, 3})` | `3` |
| `unvisited(10, {0, 5})` | `8` |
| `unvisited(6, {})` | `6` |

**The stretch:** write `unvisitedLeaves(int leaves, int[] frogs)`, which returns an `int[]` of the unvisited
leaf numbers, in order. An array can't grow, so count them first, make the array that size, then fill it.

**Done when:** all four calls return the values in the table without looping forever; and
`unvisitedLeaves(10, {2, 3})` returns `{1, 5, 7}`.

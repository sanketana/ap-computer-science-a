# Practice — 2D Array Algorithms

Three projects for when Tic Tac Toe works and there's time left. Take any one.

## Practice Projects

### 1. Rotting Oranges

A crate of oranges is a grid: `0` is an empty space, `1` a fresh orange, `2` a rotten one. Every minute, each
fresh orange directly above, below, left or right of a rotten one goes rotten. Write `RottingOranges.java`
with

```java
public static int minutesToRot(int[][] grid)   // minutes until no fresh orange is left; -1 if some never rot
```

Don't change the grid you're given. Work one minute at a time: make a **new** grid for the next minute,
looking at the old one to decide what rots, so an orange that rotted this minute doesn't spread the rot until
the next. Stop when a minute changes nothing. Write `isFresh(grid, r, c)`, which is false off the grid, and use
it for every neighbour.

```
2 1 0 2 1
1 0 1 2 1     ->   2 minutes
1 0 0 2 1
```

**The stretch:** `public static int stillFresh(int[][] grid)`: how many oranges are still fresh when the rot
stops spreading. Then explain why `minutesToRot` returns −1 exactly when `stillFresh` is more than 0.

**Done when:** the crate above gives `2`; `{{2, 1, 1}, {0, 1, 1}, {1, 0, 1}}` gives `-1`; a crate that's already
all rotten gives `0`; a crate with no rotten orange but some fresh ones gives `-1`; the crate you passed in is
unchanged afterwards; and for the stretch, the second crate has `1` orange still fresh.

### 2. Maze Game

Write `MazeGame.java`, a class for a maze on a `String[][]` grid: `"."` is open, `"#"` is a wall, `"G"` is the
goal. The player starts at `[0][0]`.

```java
public MazeGame(String[] rows)          // each String is one row: "..#.." gives five squares
public boolean move(String direction)   // "up", "down", "left" or "right"; false, without moving,
                                        //   if the step would leave the grid or hit a wall
public boolean atGoal()
public String toString()                // the maze with the player shown as "P"
```

Build the grid in the constructor with `substring` — one square per character. In `main`, use this maze and let
the player type moves, up to 12 tries, until they reach the goal:

```
..#..
#.#.#
...#.
.#..G
```

**The stretch:** fog. Add `toFogString()`, which shows only the player and the up-to-eight squares around them,
and `?` for everything else. Print the foggy maze after each move instead of the whole thing. A square near an
edge has fewer than eight around it — don't crash.

**Done when:** the moves `right, down, left, down, right, down, right, right` reach the goal in 7 steps (the
`left` is refused by a wall and isn't a step); twelve `up`s end the game without crashing; and for the stretch,
the fog after the first move (`right`) shows a 2 × 3 patch in the top-left corner and `?` everywhere else.

### 3. Rotate Matrix

Write `RotateMatrix.java` with

```java
public static void rotateClockwise(int[][] grid)    // turns a square grid 90 degrees clockwise, in place
```

with no second grid. Work one ring at a time from the outside in. In each ring, four squares move round
together: the top one to the right, the right to the bottom, the bottom to the left, and the left to the top —
so save one of them first. Test on a 3 × 3 and a 4 × 4, and check that four turns put a grid back where it
started.

```
1 2 3        7 4 1
4 5 6   ->   8 5 2
7 8 9        9 6 3
```

**The stretch:** `public static int[][] rotatedCopy(int[][] grid)`, which returns a **new** grid, turned
clockwise, for any rectangle: a 2 × 3 becomes a 3 × 2. Work out where `grid[r][c]` ends up before you write the
loop.

**Done when:** the 3 × 3 above turns into the grid shown; the 4 × 4 `1…16` turns into `13 9 5 1` over
`14 10 6 2` and so on; four turns give back `1 2 3 4` on the top row; and for the stretch, `{{1, 2, 3}, {4, 5, 6}}`
becomes `4 1` over `5 2` over `6 3`.

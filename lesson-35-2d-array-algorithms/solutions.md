# Solutions — Lesson 35 (teacher only)

## 1. Row Averages

```java
// Lesson 35 homework — Row Averages (from the 2024 course): read a 3 x 3 grid from the keyboard,
// return the average of each row, and the number of the row with the highest average
// (the first, if two tie).

import java.util.Scanner;

public class RowAverages {
    public static double[] rowAverages(int[][] grid) {
        double[] averages = new double[grid.length];
        for (int r = 0; r < grid.length; r++) {
            int sum = 0;
            for (int c = 0; c < grid[r].length; c++) {
                sum += grid[r][c];
            }
            averages[r] = (double) sum / grid[r].length;
        }
        return averages;
    }

    public static int bestRow(double[] averages) {
        int best = 0;
        for (int i = 1; i < averages.length; i++) {
            if (averages[i] > averages[best]) {
                best = i;
            }
        }
        return best;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[][] grid = new int[3][3];
        System.out.println("Enter 9 whole numbers, row by row:");
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                grid[r][c] = in.nextInt();
            }
        }
        in.close();

        double[] averages = rowAverages(grid);
        for (int r = 0; r < averages.length; r++) {
            System.out.println("Row " + (r + 1) + ": " + averages[r]);
        }
        System.out.println("Highest average: row " + (bestRow(averages) + 1));
    }
}
```

With the input `5 -2 8 7 7 7 0 0 21`, checked on JDK 21:

```
Enter 9 whole numbers, row by row:
Row 1: 3.6666666666666665
Row 2: 7.0
Row 3: 7.0
Highest average: row 2
```

Look for `(double) sum / grid[r].length` (the cast before the division) and `sum` reset to 0 **inside** the
outer loop, once per row — a `sum` declared before both loops gives running totals: 3.67, 10.67, 17.67. The `>`
in `bestRow` keeps the first of a tie; `>=` would report row 3.

## 2. Spiral Matrix

```java
// Lesson 35 homework — Spiral Matrix: spiralOrder returns every element of a grid in spiral order,
// clockwise from the top-left corner, in a new int[]. Four edges close in until they cross.

public class Spiral {
    public static int[] spiralOrder(int[][] grid) {
        if (grid.length == 0) {
            return new int[0];
        }
        int[] result = new int[grid.length * grid[0].length];
        int next = 0;
        int top = 0;
        int bottom = grid.length - 1;
        int left = 0;
        int right = grid[0].length - 1;

        while (top <= bottom && left <= right) {
            for (int c = left; c <= right; c++) {
                result[next] = grid[top][c];
                next++;
            }
            top++;
            for (int r = top; r <= bottom; r++) {
                result[next] = grid[r][right];
                next++;
            }
            right--;
            if (top <= bottom) {
                for (int c = right; c >= left; c--) {
                    result[next] = grid[bottom][c];
                    next++;
                }
                bottom--;
            }
            if (left <= right) {
                for (int r = bottom; r >= top; r--) {
                    result[next] = grid[r][left];
                    next++;
                }
                left++;
            }
        }
        return result;
    }

    public static String join(int[] values) {
        String text = "";
        for (int v : values) {
            text += v + " ";
        }
        return text;
    }

    public static void main(String[] args) {
        int[][] square = {
            {1, 2, 3, 4, 5},
            {16, 17, 18, 19, 6},
            {15, 24, 25, 20, 7},
            {14, 23, 22, 21, 8},
            {13, 12, 11, 10, 9}
        };
        int[][] wide = {
            {1, 2, 3, 4},
            {10, 11, 12, 5},
            {9, 8, 7, 6}
        };
        int[][] tall = {
            {1, 2},
            {8, 3},
            {7, 4},
            {6, 5}
        };
        int[][] row = {{1, 2, 3}};
        int[][] column = {{1}, {2}, {3}};
        System.out.println(join(spiralOrder(square)));
        System.out.println(join(spiralOrder(wide)));
        System.out.println(join(spiralOrder(tall)));
        System.out.println(join(spiralOrder(row)));
        System.out.println(join(spiralOrder(column)));
        System.out.println(spiralOrder(new int[0][0]).length);
    }
}
```

Output:

```
1 2 3 4 5 6 7 8 9 10 11 12 13 14 15 16 17 18 19 20 21 22 23 24 25 
1 2 3 4 5 6 7 8 9 10 11 12 
1 2 3 4 5 6 7 8 
1 2 3 
1 2 3 
0
```

The two `if`s are the whole difficulty. After the top row and the right column, the rectangle may have
collapsed to nothing: on a single row, `top` is now past `bottom`, and without `if (top <= bottom)` the bottom
"row" is walked backwards and `3 2 1` comes out again. The same goes for the left column on a single column.
The 2024 version used `while (true)` with four `break`s for the same four checks. `next` counts how many
elements are in `result` so far — lesson 29's "fill an array as you go".

## 3. Stretch — diagonal wins

`countOnDownDiagonal` and `countOnUpDiagonal` are in §4's file; the up diagonal is `board[i][board.length - 1 - i]`.
The two test games (squares 1, 5, 9 and 3, 5, 7 for X) both end `X wins.`

## 4. Classwork — `TicTacToe.java` (reference)

The full anchor, with the stretch's diagonals in it. Without them, `hasWon` is the loop alone and ends
`return false;`.

```java
// Lesson 35 — Tic Tac Toe (anchor): a board class holding a 3 x 3 String[][], with "-" for an
// empty square. play places the current player's mark; countInRow and countInColumn count one
// player's marks in a line; winner finds the winner by loops over rows, columns and both
// diagonals (the diagonals are the homework stretch). main plays a game: squares are numbered 1 to 9.

import java.util.Scanner;

public class TicTacToe {
    private String[][] board;
    private String turn;
    private int moves;

    public TicTacToe() {
        board = new String[3][3];
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[0].length; c++) {
                board[r][c] = "-";
            }
        }
        turn = "X";
        moves = 0;
    }

    public String getTurn() {
        return turn;
    }

    /** Places the current player's mark at [row][col] and passes the turn.
     *  Returns false, and changes nothing, if the square is off the board or taken. */
    public boolean play(int row, int col) {
        if (row < 0 || row >= board.length || col < 0 || col >= board[0].length) {
            return false;
        }
        if (!board[row][col].equals("-")) {
            return false;
        }
        board[row][col] = turn;
        moves++;
        if (turn.equals("X")) {
            turn = "O";
        } else {
            turn = "X";
        }
        return true;
    }

    /** Returns how many squares in row r hold mark. */
    public int countInRow(int r, String mark) {
        int count = 0;
        for (int c = 0; c < board[0].length; c++) {
            if (board[r][c].equals(mark)) {
                count++;
            }
        }
        return count;
    }

    /** Returns how many squares in column c hold mark. */
    public int countInColumn(int c, String mark) {
        int count = 0;
        for (int r = 0; r < board.length; r++) {
            if (board[r][c].equals(mark)) {
                count++;
            }
        }
        return count;
    }

    /** Stretch: how many squares on the diagonal from top-left to bottom-right hold mark. */
    public int countOnDownDiagonal(String mark) {
        int count = 0;
        for (int i = 0; i < board.length; i++) {
            if (board[i][i].equals(mark)) {
                count++;
            }
        }
        return count;
    }

    /** Stretch: how many squares on the diagonal from top-right to bottom-left hold mark. */
    public int countOnUpDiagonal(String mark) {
        int count = 0;
        for (int i = 0; i < board.length; i++) {
            if (board[i][board.length - 1 - i].equals(mark)) {
                count++;
            }
        }
        return count;
    }

    /** Returns true if mark fills a whole row, column or diagonal. */
    public boolean hasWon(String mark) {
        int size = board.length;
        for (int i = 0; i < size; i++) {
            if (countInRow(i, mark) == size || countInColumn(i, mark) == size) {
                return true;
            }
        }
        return countOnDownDiagonal(mark) == size || countOnUpDiagonal(mark) == size;
    }

    /** Returns "X" or "O" for a winner, "draw" if the board is full with no winner, otherwise "none". */
    public String winner() {
        if (hasWon("X")) {
            return "X";
        }
        if (hasWon("O")) {
            return "O";
        }
        if (moves == board.length * board[0].length) {
            return "draw";
        }
        return "none";
    }

    public String toString() {
        String text = "";
        for (String[] row : board) {
            for (String square : row) {
                text += square + " ";
            }
            text += "\n";
        }
        return text;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        TicTacToe game = new TicTacToe();
        System.out.print(game);
        while (game.winner().equals("none")) {
            System.out.print(game.getTurn() + ", choose a square 1 to 9: ");
            String input = in.nextLine();
            int slot = "123456789".indexOf(input) + 1;
            if (input.length() != 1 || slot == 0) {
                System.out.println("Type one digit from 1 to 9.");
            } else if (!game.play((slot - 1) / 3, (slot - 1) % 3)) {
                System.out.println("That square is taken.");
            } else {
                System.out.print(game);
            }
        }
        String result = game.winner();
        if (result.equals("draw")) {
            System.out.println("It's a draw.");
        } else {
            System.out.println(result + " wins.");
        }
        in.close();
    }
}
```

Played with piped input, checked on JDK 21:

- `1 2 4 5 4 x 12 (empty line) 7`: the second 4 prints `That square is taken.`; `x`, `12` and the empty line each
  print `Type one digit from 1 to 9.`; then X completes column 0 and the game ends `X wins.`
- `3 1 5 2 7`: X wins on the up diagonal.
- `1 2 3 5 4 6 8 7 9`: the board fills as `X O X / X O O / O X X` and ends `It's a draw.`
- `1 4 2 5 9 6`: O wins on the middle row.

Why each check is where it is:

- `play` returns `false` **before** changing anything, so a refused move doesn't pass the turn.
- `winner` checks both players for a win **before** checking for a full board, so a win on the ninth move isn't
  called a draw.
- `"123456789".indexOf(input) + 1` turns the typed square into 1–9, or 0 if it isn't one; the `length() != 1`
  test is needed because `indexOf("12")` and `indexOf("")` both return 0 — they'd pass as square 1.
- Every loop is bounded by `board.length` or `board[0].length`, and a win is `count == size`, so the class
  works unchanged on a bigger board.

## 5. Practice projects

**Rotting Oranges (with the stretch):**

```java
// Lesson 35 practice — Rotting Oranges: 0 is an empty space, 1 a fresh orange, 2 a rotten one.
// Each minute, every fresh orange directly above, below, left or right of a rotten one rots.
// minutesToRot returns how many minutes until no fresh orange is left, or -1 if some never rot.
// The stretch, stillFresh, returns how many oranges are still fresh when the rot stops spreading.
// Neither method changes the caller's grid.

public class RottingOranges {
    public static int[][] copyOf(int[][] grid) {
        int[][] copy = new int[grid.length][grid[0].length];
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                copy[r][c] = grid[r][c];
            }
        }
        return copy;
    }

    /** True if [r][c] is on the grid and holds a fresh orange. */
    public static boolean isFresh(int[][] grid, int r, int c) {
        return r >= 0 && r < grid.length && c >= 0 && c < grid[0].length && grid[r][c] == 1;
    }

    /** One minute: returns the grid after it, and leaves grid unchanged. */
    public static int[][] oneMinute(int[][] grid) {
        int[][] next = copyOf(grid);
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                if (grid[r][c] == 2) {
                    if (isFresh(grid, r - 1, c)) {
                        next[r - 1][c] = 2;
                    }
                    if (isFresh(grid, r + 1, c)) {
                        next[r + 1][c] = 2;
                    }
                    if (isFresh(grid, r, c - 1)) {
                        next[r][c - 1] = 2;
                    }
                    if (isFresh(grid, r, c + 1)) {
                        next[r][c + 1] = 2;
                    }
                }
            }
        }
        return next;
    }

    public static int countFresh(int[][] grid) {
        int count = 0;
        for (int[] row : grid) {
            for (int v : row) {
                if (v == 1) {
                    count++;
                }
            }
        }
        return count;
    }

    /** Returns the grid once the rot has stopped spreading. */
    public static int[][] settle(int[][] grid) {
        int[][] current = copyOf(grid);
        int[][] next = oneMinute(current);
        while (countFresh(next) < countFresh(current)) {
            current = next;
            next = oneMinute(current);
        }
        return current;
    }

    public static int minutesToRot(int[][] grid) {
        int minutes = 0;
        int[][] current = copyOf(grid);
        int[][] next = oneMinute(current);
        while (countFresh(next) < countFresh(current)) {
            minutes++;
            current = next;
            next = oneMinute(current);
        }
        if (countFresh(current) > 0) {
            return -1;
        }
        return minutes;
    }

    /** Stretch. */
    public static int stillFresh(int[][] grid) {
        return countFresh(settle(grid));
    }

    public static void main(String[] args) {
        int[][] crate = {
            {2, 1, 0, 2, 1},
            {1, 0, 1, 2, 1},
            {1, 0, 0, 2, 1}
        };
        int[][] stuck = {
            {2, 1, 1},
            {0, 1, 1},
            {1, 0, 1}
        };
        int[][] allRotten = {{2, 2}, {0, 2}};
        int[][] noRotten = {{1, 1}, {0, 0}};
        System.out.println(minutesToRot(crate) + " " + stillFresh(crate));
        System.out.println(minutesToRot(stuck) + " " + stillFresh(stuck));
        System.out.println(minutesToRot(allRotten) + " " + stillFresh(allRotten));
        System.out.println(minutesToRot(noRotten) + " " + stillFresh(noRotten));
        System.out.println(crate[0][1] + " " + countFresh(crate));
    }
}
```

Output:

```
2 0
-1 1
0 0
-1 2
1 7
```

The last line proves the caller's crate wasn't changed: `crate[0][1]` is still `1`, and 7 oranges are still
fresh in it. Building `next` from `grid` — reading the old grid, writing the new one — is what stops an orange
that rots this minute from passing the rot on in the same minute. A student who changes the grid in place,
scanning left to right, sees the rot race along a row in one "minute" and gets too small an answer.

**Maze Game (with the stretch):**

```java
// Lesson 35 practice — Maze Game: a String[][] grid where "." is open, "#" a wall and "G" the goal.
// The player starts at [0][0]. move takes "up", "down", "left" or "right" and returns false,
// without moving, if the step would leave the grid or hit a wall. The stretch, toFogString, shows
// only the squares next to the player (diagonals too); every other square prints as "?".

import java.util.Scanner;

public class MazeGame {
    private String[][] grid;
    private int row;
    private int col;
    private int steps;

    /** Each String in rows is one row of the maze, one character per square. */
    public MazeGame(String[] rows) {
        grid = new String[rows.length][rows[0].length()];
        for (int r = 0; r < rows.length; r++) {
            for (int c = 0; c < rows[0].length(); c++) {
                grid[r][c] = rows[r].substring(c, c + 1);
            }
        }
        row = 0;
        col = 0;
        steps = 0;
    }

    public boolean canEnter(int r, int c) {
        return r >= 0 && r < grid.length && c >= 0 && c < grid[0].length && !grid[r][c].equals("#");
    }

    public boolean move(String direction) {
        int r = row;
        int c = col;
        if (direction.equals("up")) {
            r--;
        } else if (direction.equals("down")) {
            r++;
        } else if (direction.equals("left")) {
            c--;
        } else if (direction.equals("right")) {
            c++;
        } else {
            return false;
        }
        if (!canEnter(r, c)) {
            return false;
        }
        row = r;
        col = c;
        steps++;
        return true;
    }

    public boolean atGoal() {
        return grid[row][col].equals("G");
    }

    public int getSteps() {
        return steps;
    }

    public String toString() {
        String text = "";
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                if (r == row && c == col) {
                    text += "P ";
                } else {
                    text += grid[r][c] + " ";
                }
            }
            text += "\n";
        }
        return text;
    }

    /** Stretch: only the player and the up-to-eight squares around them are shown. */
    public String toFogString() {
        String text = "";
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                if (r == row && c == col) {
                    text += "P ";
                } else if (Math.abs(r - row) <= 1 && Math.abs(c - col) <= 1) {
                    text += grid[r][c] + " ";
                } else {
                    text += "? ";
                }
            }
            text += "\n";
        }
        return text;
    }

    public static void main(String[] args) {
        String[] layout = {
            "..#..",
            "#.#.#",
            "...#.",
            ".#..G"
        };
        MazeGame game = new MazeGame(layout);
        Scanner in = new Scanner(System.in);
        System.out.print(game);
        int turns = 0;
        while (!game.atGoal() && turns < 12) {
            turns++;
            System.out.print("Move " + turns + " of 12 (up, down, left, right): ");
            String direction = in.nextLine();
            if (game.move(direction)) {
                System.out.print(game.toFogString());
            } else {
                System.out.println("You can't go that way.");
            }
        }
        if (game.atGoal()) {
            System.out.println("You reached the goal in " + game.getSteps() + " steps!");
        } else {
            System.out.println("Out of moves. Game over.");
        }
        in.close();
    }
}
```

With the input `right down left down right down right right`, the `left` prints `You can't go that way.` (a
wall at `[1][0]`), and the game ends `You reached the goal in 7 steps!`. Twelve `up`s each print
`You can't go that way.` and the game ends `Out of moves. Game over.` — no crash, because `canEnter` checks the
bounds before looking at the square. `Math.abs(r - row) <= 1 && Math.abs(c - col) <= 1` picks out the eight
around without any index arithmetic that could go off the grid: it only ever compares numbers.

**Rotate Matrix (with the stretch):**

```java
// Lesson 35 practice — Rotate Matrix (from the 2024 course): rotateClockwise turns a square grid
// 90 degrees clockwise in place, one ring ("layer") at a time, moving four squares round per step.
// The stretch, rotatedCopy, returns a new grid for any rectangle, rows becoming columns.

public class RotateMatrix {
    /** Precondition: grid is square. */
    public static void rotateClockwise(int[][] grid) {
        int n = grid.length;
        for (int layer = 0; layer < n / 2; layer++) {
            int first = layer;
            int last = n - 1 - layer;
            for (int i = first; i < last; i++) {
                int offset = i - first;
                int top = grid[first][i];
                grid[first][i] = grid[last - offset][first];          // left -> top
                grid[last - offset][first] = grid[last][last - offset]; // bottom -> left
                grid[last][last - offset] = grid[i][last];            // right -> bottom
                grid[i][last] = top;                                  // top -> right
            }
        }
    }

    /** Stretch: a new grid, the old one turned 90 degrees clockwise. Works for any rectangle. */
    public static int[][] rotatedCopy(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int[][] result = new int[cols][rows];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                result[c][rows - 1 - r] = grid[r][c];
            }
        }
        return result;
    }

    public static String gridToString(int[][] grid) {
        String text = "";
        for (int[] row : grid) {
            for (int value : row) {
                text += value + " ";
            }
            text += "\n";
        }
        return text;
    }

    public static void main(String[] args) {
        int[][] three = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        rotateClockwise(three);
        System.out.print(gridToString(three));
        int[][] four = {{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}, {13, 14, 15, 16}};
        rotateClockwise(four);
        System.out.print(gridToString(four));
        for (int i = 0; i < 3; i++) {
            rotateClockwise(four);
        }
        System.out.print(gridToString(four));
        int[][] wide = {{1, 2, 3}, {4, 5, 6}};
        System.out.print(gridToString(rotatedCopy(wide)));
    }
}
```

Output:

```
7 4 1 
8 5 2 
9 6 3 
13 9 5 1 
14 10 6 2 
15 11 7 3 
16 12 8 4 
1 2 3 4 
5 6 7 8 
9 10 11 12 
13 14 15 16 
4 1 
5 2 
6 3 
```

The 2024 code is kept nearly as it was: it was correct on 3 × 3 and 4 × 4. Ask the student to trace one ring of
the 3 × 3 by hand, four squares at a time; the saved `top` is lesson 29's swap, stretched to four. In
`rotatedCopy`, `result[c][rows - 1 - r] = grid[r][c]`: the old row `r` becomes column `rows - 1 - r`, counting
from the right.

## 6. The flying student's extra — Celebrity Finder

From the 2024 course. `knows[a][b]` is 1 if person `a` knows person `b`; a celebrity is known by everyone else
and knows nobody.

```java
// Lesson 35 extra (from the 2024 course) — Celebrity Finder: knows[a][b] is 1 if person a knows
// person b. A celebrity is known by everyone else and knows nobody. findCelebrity returns the
// celebrity's number, or -1 if there isn't one (including at an empty party).

public class CelebrityFinder {
    public static boolean knows(int[][] knows, int a, int b) {
        return knows[a][b] == 1;
    }

    public static boolean isCelebrity(int[][] knows, int person) {
        for (int other = 0; other < knows.length; other++) {
            if (other != person && (knows(knows, person, other) || !knows(knows, other, person))) {
                return false;
            }
        }
        return true;
    }

    public static int findCelebrity(int[][] knows) {
        if (knows.length == 0) {
            return -1;
        }
        int candidate = 0;
        for (int i = 1; i < knows.length; i++) {
            if (knows(knows, candidate, i)) {
                candidate = i;
            }
        }
        if (isCelebrity(knows, candidate)) {
            return candidate;
        }
        return -1;
    }

    public static void main(String[] args) {
        int[][] party = {
            {0, 0, 1, 0},
            {0, 0, 1, 0},
            {0, 0, 0, 0},
            {0, 0, 1, 0}
        };
        int[][] noOne = {
            {0, 1, 0},
            {0, 0, 1},
            {1, 0, 0}
        };
        System.out.println(findCelebrity(party) + " " + findCelebrity(noOne) + " " + findCelebrity(new int[0][0]));
    }
}
```

It prints `2 -1 -1`: person 2 at the first party; nobody at the second (each knows someone); and nobody at an
empty party, which the 2024 version reported as person 0. The first loop narrows the candidates to one — if the
candidate knows `i`, the candidate can't be the celebrity, and `i` might be — and the second checks that
candidate against everyone. Ask the student why one pass is enough to find the only possible candidate.

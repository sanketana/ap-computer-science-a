# Solutions — Lesson 28 (teacher only)

## 1. Max Min Finder

```java
// Lesson 28 homework — Max Min Finder: the largest and smallest values in an int array, returned.

public class MaxMinFinder {
    /** Returns the largest value. Precondition: arr.length > 0. */
    public static int max(int[] arr) {
        int best = arr[0];
        for (int n : arr) {
            if (n > best) {
                best = n;
            }
        }
        return best;
    }

    /** Returns the smallest value. Precondition: arr.length > 0. */
    public static int min(int[] arr) {
        int best = arr[0];
        for (int n : arr) {
            if (n < best) {
                best = n;
            }
        }
        return best;
    }

    /** Returns the values in square brackets, separated by ", ": {3, 1} gives "[3, 1]". */
    public static String toText(int[] arr) {
        String result = "[";
        for (int i = 0; i < arr.length; i++) {
            result += arr[i];
            if (i < arr.length - 1) {
                result += ", ";
            }
        }
        return result + "]";
    }

    public static void main(String[] args) {
        int[] numbers = {34, 12, 56, 78, 21, 45, 89, 67};
        System.out.println(toText(numbers) + " max " + max(numbers) + " min " + min(numbers));
        int[] cold = {-4, -9, -1};
        System.out.println(toText(cold) + " max " + max(cold) + " min " + min(cold));
        int[] one = {7};
        System.out.println(toText(one) + " max " + max(one) + " min " + min(one));
        System.out.println(toText(new int[0]));
    }
}
```

It prints:

```
[34, 12, 56, 78, 21, 45, 89, 67] max 89 min 12
[-4, -9, -1] max -1 min -9
[7] max 7 min 7
[]
```

Check that `max` and `min` start at `arr[0]`, not at 0 — the all-negative test fails otherwise (`max` returns
0, a value that isn't in the array). `toText` must not leave a trailing `", "`; the `i < arr.length - 1` test is
one way, adding the separator *before* every element except the first is another.

## 2. Arrays are objects — three predictions

```
99 99
null Ravi 3
2 1.5 4.0
```

- **1:** `b = a` copies the reference; there's one array. `1 99` means the student thinks arrays are copied
  like `int`s — redraw lesson 24's arrows with an array box.
- **2:** `new String[3]` holds three `null`s; `length` is 3 whatever is in it. `" Ravi 3"` (an empty first
  value) means `null` was read as an empty String.
- **3:** the last index is `length - 1`, 2; `d.length / 2` is `3 / 2`, which is 1 (integer division), so
  `d[1]` is 4.0. `1.5` at the end means `3 / 2` was read as 1.5 and rounded.

## 3. Stretch — the second-highest value, in one pass

```java
// Lesson 28 homework stretch — the second-highest different value, in one pass.
// {5, 9, 9, 3} gives 5: the two 9s are the same value.

public class SecondHighest {
    /** Returns the second-highest different value. Precondition: arr holds at least two different values. */
    public static int secondHighest(int[] arr) {
        int highest = arr[0];
        int second = Integer.MIN_VALUE;
        for (int i = 1; i < arr.length; i++) {
            int n = arr[i];
            if (n > highest) {
                second = highest;
                highest = n;
            } else if (n < highest && n > second) {
                second = n;
            }
        }
        return second;
    }

    public static void main(String[] args) {
        int[] a = {34, 12, 56, 78, 21, 45, 89, 67};
        int[] b = {5, 9, 9, 3};
        int[] c = {9, 5};
        int[] d = {-2, -8, -2, -5};
        int[] e = {4, 4, 1};
        System.out.println(secondHighest(a) + " " + secondHighest(b) + " " + secondHighest(c) + " "
            + secondHighest(d) + " " + secondHighest(e));
    }
}
```

It prints `78 5 5 -5 1`. The `n < highest` test is what makes `{5, 9, 9, 3}` give 5: the second 9 is equal to
the highest and is skipped. Without it, the answer is 9. Starting `second` at 0 instead of
`Integer.MIN_VALUE` fails `{-2, -8, -2, -5}` (it returns 0). Starting `second` at `arr[1]` fails `{9, 9, 5}`.

## 4. Classwork — `TempManager.java` (reference)

```java
// Lesson 28 — Temp Manager: a week of temperatures typed in, the average and the hottest day.
// Two arrays side by side: days[i] is the name of the day whose temperature is temps[i].

import java.util.Scanner;

public class TempManager {
    /** Returns the mean of the values. Precondition: values.length > 0. */
    public static double average(double[] values) {
        double sum = 0.0;
        for (double v : values) {
            sum += v;
        }
        return sum / values.length;
    }

    /** Returns the index of the largest value; the earliest one if two tie. Precondition: values.length > 0. */
    public static int hottestIndex(double[] values) {
        int best = 0;
        for (int i = 1; i < values.length; i++) {
            if (values[i] > values[best]) {
                best = i;
            }
        }
        return best;
    }

    public static void main(String[] args) {
        String[] days = {"Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"};
        double[] temps = new double[days.length];
        Scanner in = new Scanner(System.in);

        for (int i = 0; i < temps.length; i++) {
            System.out.print("Temperature on " + days[i] + ": ");
            temps[i] = in.nextDouble();
        }
        in.close();

        System.out.println();
        for (int i = 0; i < temps.length; i++) {
            System.out.println(days[i] + ": " + temps[i]);
        }
        System.out.println("Average: " + average(temps));
        int h = hottestIndex(temps);
        System.out.println("Hottest: " + days[h] + " (" + temps[h] + ")");
    }
}
```

With `21.5 24 19 24 22.5 18 20` typed in, it prints each day, then `Average: 21.285714285714285` and
`Hottest: Tue (24.0)`.

## 5. Practice projects

**Track the Bot:**

```java
// Practice — Track the Bot: the robot starts at (0, 0) facing north. For each step it moves that far,
// then turns 90 degrees clockwise. Returns its final position as {x, y}.

public class TrackTheBot {
    public static int[] trackBot(int[] steps) {
        int x = 0;
        int y = 0;
        int direction = 0;   // 0 north, 1 east, 2 south, 3 west
        for (int step : steps) {
            if (direction == 0) {
                y += step;
            } else if (direction == 1) {
                x += step;
            } else if (direction == 2) {
                y -= step;
            } else {
                x -= step;
            }
            direction = (direction + 1) % 4;
        }
        int[] position = {x, y};
        return position;
    }

    public static void main(String[] args) {
        int[] a = {20, 30, 10, 40};
        int[] b = {};
        int[] c = {-10, 20, 10};
        int[] p = trackBot(a);
        int[] q = trackBot(b);
        int[] r = trackBot(c);
        System.out.println("[" + p[0] + ", " + p[1] + "] [" + q[0] + ", " + q[1] + "] [" + r[0] + ", " + r[1] + "]");
    }
}
```

It prints `[-10, 10] [0, 0] [20, -20]`. Trace the first: north 20 → (0, 20); east 30 → (30, 20); south 10 →
(30, 10); west 40 → (−10, 10).

**The stretch**, with a turn for each step:

```java
// Practice — Track the Bot, the stretch: turns[i] is "R" or "L", the turn made after step i.

public class TrackTheBot {
    public static int[] trackBot(int[] steps, String[] turns) {
        int x = 0;
        int y = 0;
        int direction = 0;   // 0 north, 1 east, 2 south, 3 west
        for (int i = 0; i < steps.length; i++) {
            if (direction == 0) {
                y += steps[i];
            } else if (direction == 1) {
                x += steps[i];
            } else if (direction == 2) {
                y -= steps[i];
            } else {
                x -= steps[i];
            }
            if (turns[i].equals("R")) {
                direction = (direction + 1) % 4;
            } else {
                direction = (direction + 3) % 4;
            }
        }
        int[] position = {x, y};
        return position;
    }

    public static void main(String[] args) {
        int[] steps = {20, 30, 10, 40};
        String[] allRight = {"R", "R", "R", "R"};
        String[] mixed = {"L", "L", "R", "R"};
        int[] p = trackBot(steps, allRight);
        int[] q = trackBot(steps, mixed);
        System.out.println("[" + p[0] + ", " + p[1] + "] [" + q[0] + ", " + q[1] + "]");
    }
}
```

It prints `[-10, 10] [-70, 10]`. `(direction + 3) % 4` is a left turn — three right turns — and avoids a
negative remainder: `(0 - 1) % 4` is −1 in Java.

**Game of Nim:**

```java
// Practice — Game of Nim: piles of stones in an array. Players take turns; each turn takes one or more
// stones from ONE pile. Whoever takes the last stone wins.

import java.util.Scanner;

public class Nim {
    /** Returns true if every pile is empty. */
    public static boolean allEmpty(int[] piles) {
        for (int p : piles) {
            if (p > 0) {
                return false;
            }
        }
        return true;
    }

    /** Returns true if pile (numbered from 1) exists and holds at least count stones, and count >= 1. */
    public static boolean isValidMove(int[] piles, int pile, int count) {
        if (pile < 1 || pile > piles.length) {
            return false;
        }
        return count >= 1 && count <= piles[pile - 1];
    }

    /** Returns the piles as "1:3  2:4  3:5". */
    public static String toText(int[] piles) {
        String result = "";
        for (int i = 0; i < piles.length; i++) {
            result += (i + 1) + ":" + piles[i] + "  ";
        }
        return result;
    }

    public static void main(String[] args) {
        int[] piles = {3, 4, 5};
        Scanner in = new Scanner(System.in);
        int player = 1;
        while (!allEmpty(piles)) {
            System.out.println(toText(piles));
            System.out.print("Player " + player + ", pile and count: ");
            int pile = in.nextInt();
            int count = in.nextInt();
            while (!isValidMove(piles, pile, count)) {
                System.out.print("Not allowed. Pile and count: ");
                pile = in.nextInt();
                count = in.nextInt();
            }
            piles[pile - 1] -= count;
            if (allEmpty(piles)) {
                System.out.println("Player " + player + " takes the last stone and wins!");
            } else if (player == 1) {
                player = 2;
            } else {
                player = 1;
            }
        }
        in.close();
    }
}
```

Tested with the moves `1 3`, `4 1` (refused), `2 9` (refused), `2 4`, `3 5`: player 1 empties pile 1, player 2
is refused twice and then empties pile 2, and player 1 takes the last five stones and wins.

**The stretch**, against the computer:

```java
// Practice — Game of Nim, the stretch: player 2 is the computer. If only one pile has stones, it takes
// them all and wins; otherwise it makes a random valid move.

import java.util.Scanner;

public class Nim {
    public static boolean allEmpty(int[] piles) {
        for (int p : piles) {
            if (p > 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isValidMove(int[] piles, int pile, int count) {
        if (pile < 1 || pile > piles.length) {
            return false;
        }
        return count >= 1 && count <= piles[pile - 1];
    }

    public static String toText(int[] piles) {
        String result = "";
        for (int i = 0; i < piles.length; i++) {
            result += (i + 1) + ":" + piles[i] + "  ";
        }
        return result;
    }

    /** Returns how many piles still hold stones. */
    public static int nonEmpty(int[] piles) {
        int count = 0;
        for (int p : piles) {
            if (p > 0) {
                count++;
            }
        }
        return count;
    }

    /** The computer's move: changes piles and returns a description of it. */
    public static String computerMove(int[] piles) {
        if (nonEmpty(piles) == 1) {
            for (int i = 0; i < piles.length; i++) {
                if (piles[i] > 0) {
                    int taken = piles[i];
                    piles[i] = 0;
                    return "takes all " + taken + " from pile " + (i + 1);
                }
            }
        }
        int pile = (int) (Math.random() * piles.length) + 1;
        while (piles[pile - 1] == 0) {
            pile = (int) (Math.random() * piles.length) + 1;
        }
        int count = (int) (Math.random() * piles[pile - 1]) + 1;
        piles[pile - 1] -= count;
        return "takes " + count + " from pile " + pile;
    }

    public static void main(String[] args) {
        int[] piles = {3, 4, 5};
        Scanner in = new Scanner(System.in);
        boolean humanTurn = true;
        while (!allEmpty(piles)) {
            System.out.println(toText(piles));
            if (humanTurn) {
                System.out.print("Your move, pile and count: ");
                int pile = in.nextInt();
                int count = in.nextInt();
                while (!isValidMove(piles, pile, count)) {
                    System.out.print("Not allowed. Pile and count: ");
                    pile = in.nextInt();
                    count = in.nextInt();
                }
                piles[pile - 1] -= count;
                if (allEmpty(piles)) {
                    System.out.println("You take the last stone and win!");
                }
            } else {
                System.out.println("Computer " + computerMove(piles));
                if (allEmpty(piles)) {
                    System.out.println("The computer takes the last stone and wins.");
                }
            }
            humanTurn = !humanTurn;
        }
        in.close();
    }
}
```

In a test run, after the human took all 3 from pile 1 the computer took 4 from pile 3; the human emptied pile
2, and the computer, left with one pile of 1, took it and won. The `while` loop that re-picks a pile is safe
because `allEmpty` was false, so at least one pile has stones.

**Frogs and Leaves:**

```java
// Practice — Frogs and Leaves: leaves are numbered 1 to n. A frog with jump j lands on j, 2j, 3j, ...
// Returns how many leaves no frog lands on. Frogs with a jump of 0 or less never move.

public class FrogsAndLeaves {
    public static int unvisited(int leaves, int[] frogs) {
        boolean[] visited = new boolean[leaves + 1];
        for (int jump : frogs) {
            if (jump > 0) {
                for (int leaf = jump; leaf <= leaves; leaf += jump) {
                    visited[leaf] = true;
                }
            }
        }
        int count = 0;
        for (int leaf = 1; leaf <= leaves; leaf++) {
            if (!visited[leaf]) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int[] f1 = {3, 2, 4};
        int[] f2 = {2, 3};
        int[] f3 = {0, 5};
        int[] f4 = {};
        System.out.println(unvisited(4, f1) + " " + unvisited(10, f2) + " " + unvisited(10, f3) + " "
            + unvisited(6, f4));
    }
}
```

It prints `1 3 8 6`. Without the `jump > 0` test, a frog with jump 0 loops forever (`leaf += 0`); a negative
jump would start at a negative index and throw.

**The stretch**, the leaves themselves:

```java
// Practice — Frogs and Leaves, the stretch: return the unvisited leaves themselves, in order.
// Count them first, so the result array can be made the right size, then fill it.

public class FrogsAndLeaves {
    public static int[] unvisitedLeaves(int leaves, int[] frogs) {
        boolean[] visited = new boolean[leaves + 1];
        for (int jump : frogs) {
            if (jump > 0) {
                for (int leaf = jump; leaf <= leaves; leaf += jump) {
                    visited[leaf] = true;
                }
            }
        }
        int count = 0;
        for (int leaf = 1; leaf <= leaves; leaf++) {
            if (!visited[leaf]) {
                count++;
            }
        }
        int[] result = new int[count];
        int next = 0;
        for (int leaf = 1; leaf <= leaves; leaf++) {
            if (!visited[leaf]) {
                result[next] = leaf;
                next++;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[] frogs = {2, 3};
        int[] left = unvisitedLeaves(10, frogs);
        String text = "";
        for (int leaf : left) {
            text += leaf + " ";
        }
        System.out.println(left.length + ": " + text);
    }
}
```

It prints `3: 1 5 7 `. Two counting passes over the same `boolean[]` is the standard way to size a result
array before lesson 31's `ArrayList`.

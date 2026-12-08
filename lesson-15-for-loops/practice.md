# Practice — for Loops

Two projects for when the multiplication table works both ways, and there's time left. Take either one.

## Practice Projects

### 1. The countdown clock

A quiz timer counts down from 2 minutes 5 seconds, showing the time every 5 seconds:
`2:05 2:00 1:55 … 0:05 0:00`.

Write `CountdownClock.java`. A method turns a number of seconds into the clock text and **returns** it:

```java
/** Returns seconds as m:ss, for example 125 gives "2:05". Precondition: seconds >= 0. */
public static String clock(int seconds)
```

`main` uses a `for` loop that counts down from 125 to 0 in steps of 5, and prints `clock` of each on one line.
You'll need `/` and `%` from lesson 3.

**The stretch:** `clock(65)` must give `1:05`, not `1:5`. Make sure a single-digit seconds value gets a `0`
in front. Where does the `if` go: in `main`, or in `clock`?

**Done when:** the loop prints 26 times, from `2:05` to `0:00`, every seconds value has two digits, and
`clock` has no `println`.

### 2. The growing line

Print a triangle of stars with **one** loop and no nested loops:

```
*
**
***
****
```

The trick: keep a String called `line`, and add one `*` to it on each pass before printing it.

**The stretch:** print the triangle the other way round, against the right-hand edge:

```
   *
  **
 ***
****
```

Still one loop. Keep a String of spaces, such as `"          "`, and use `substring` (lesson 9) to print the
right number of them before the stars.

**Done when:** both triangles print correctly for a height of 4 and a height of 7, changed in one place in
the code.

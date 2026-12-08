# Solutions — Lesson 8 (teacher only)

## 1. Five aliasing snippets

All five checked on JDK 21 with the provided `Rectangle.java`.

| snippet | prints | the point |
|---|---|---|
| 1 | `20` | `b` is `a`'s rectangle; height 10 × width 2 |
| 2 | `6` | two separate objects; `a` is untouched |
| 3 | `6 25` | `b = new ...` moves `b`'s arrow; `a`'s object never changed |
| 4 | `4 x 3` | three names, one object; both changes land on it |
| 5 | `4 9` | `int`s copy (x stays 4); references alias (p sees width 9) |

Snippet 3 and snippet 1 together are the lesson: calling a method through a reference changes the object;
assigning a new object to a reference only moves the arrow. Snippet 5 puts lesson 2 and lesson 8 side by
side.

## 2. Stretch — where does it crash?

| line | result |
|---|---|
| 1 | prints `null` — printing a null reference is fine |
| 2 | **`NullPointerException`** |
| 3 | prints `false` |
| 4 | prints `9` — `r` now refers to `s`'s rectangle |
| 5 | **`NullPointerException`** — `s` now refers to nothing |

Line 1 is the surprise for most students: `println(r)` doesn't call a method on `r`, so it doesn't crash.

## 3. Classwork — `RectangleDemo.java` (reference)

```java
// Rectangle Comparer: three rectangles, their areas, and which is largest.
// The lines to look at: the three `new` calls — three objects.

public class RectangleDemo {
    public static void main(String[] args) {
        Rectangle desk = new Rectangle(120, 60);
        Rectangle door = new Rectangle(90, 200);
        Rectangle rug = new Rectangle(150, 100);

        System.out.println("desk " + desk + ": area " + desk.getArea());
        System.out.println("door " + door + ": area " + door.getArea());
        System.out.println("rug " + rug + ": area " + rug.getArea());

        System.out.println("door larger than desk? " + door.isLargerThan(desk));
        System.out.println("door larger than rug? " + door.isLargerThan(rug));
        System.out.println("rug larger than desk? " + rug.isLargerThan(desk));
    }
}
```

Prints areas `7200`, `18000`, `15000` and `true`, `true`, `true` — so the door is largest. Checked on
JDK 21. Any sizes are fine; check that there are three `new` calls (three objects) and that the student
can name the largest from the comparisons. The `null` demo at the end throws
`java.lang.NullPointerException: Cannot invoke "Rectangle.getArea()" because "<local…>" is null`.

## 4. Practice projects

Both programs use the provided `code/Rectangle.java`; compile them in the same folder.

**Change it or copy it:**

```java
// Change it or copy it — one method changes the rectangle it's given; the other
// returns a new one and leaves the original alone.

public class ResizeTest {
    /** Doubles r's width and height. */
    public static void doubleSize(Rectangle r) {
        r.setWidth(r.getWidth() * 2);
        r.setHeight(r.getHeight() * 2);
    }

    /** Returns a new rectangle twice the size of r; r is unchanged. */
    public static Rectangle doubled(Rectangle r) {
        return new Rectangle(r.getWidth() * 2, r.getHeight() * 2);
    }

    public static void main(String[] args) {
        Rectangle box = new Rectangle(3, 4);
        System.out.println("start: " + box);

        doubleSize(box);
        System.out.println("after doubleSize: " + box);

        Rectangle big = doubled(box);
        System.out.println("doubled returned: " + big);
        System.out.println("original now: " + box);
    }
}
```
Prints `start: 3 x 4`, `after doubleSize: 6 x 8`, `doubled returned: 12 x 16`, `original now: 6 x 8`;
checked on JDK 21. The stretch sentence: the method still gets a copy — a copy of the *reference* — and that
copy points at the caller's object, so changes made through it are visible. `addTen` got a copy of an `int`,
which points at nothing.

**Room planner**, with the stretch:

```java
// Room planner — total floor area of two rooms in square metres, and the flooring cost.
// The stretch counts whole 30 cm tiles in the bedroom and the gaps left, with / and %.

public class RoomPlanner {
    public static void main(String[] args) {
        final double COST_PER_M2 = 12.50;
        final int TILE = 30;

        Rectangle bedroom = new Rectangle(400, 350);
        Rectangle kitchen = new Rectangle(300, 250);

        int totalCm2 = bedroom.getArea() + kitchen.getArea();
        double totalM2 = totalCm2 / 10000.0;
        System.out.println("Total floor area: " + totalM2 + " m2");
        System.out.println("Flooring cost: " + totalM2 * COST_PER_M2);

        int across = bedroom.getWidth() / TILE;
        int down = bedroom.getHeight() / TILE;
        System.out.println("Bedroom tiles: " + across + " x " + down + " = " + across * down);
        System.out.println("Uncovered: " + bedroom.getWidth() % TILE + " cm along the width, "
                + bedroom.getHeight() % TILE + " cm along the height");
    }
}
```
Prints `Total floor area: 21.5 m2`, `Flooring cost: 268.75`, `Bedroom tiles: 13 x 11 = 143`, and
`Uncovered: 10 cm along the width, 20 cm along the height`; checked on JDK 21.

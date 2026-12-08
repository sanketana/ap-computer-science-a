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

**Change it or copy it:**

```java
public static void doubleSize(Rectangle r) {
    r.setWidth(r.getWidth() * 2);
    r.setHeight(r.getHeight() * 2);
}

public static Rectangle doubled(Rectangle r) {
    return new Rectangle(r.getWidth() * 2, r.getHeight() * 2);
}
```

Starting from `3 x 4`: after `doubleSize`, `6 x 8`; then `doubled` returns `12 x 16` and the original is
still `6 x 8`. The comparison with `addTen`: the method still gets a copy — a copy of the *reference* —
which points at the caller's object, so changes through it are visible.

**Room planner:** areas `140000 + 75000 = 215000` cm², `/ 10000.0` → `21.5` m²; flooring `268.75`.
Bedroom tiles: `400 / 30 = 13` across, `350 / 30 = 11` down, `143` tiles; gaps `400 % 30 = 10` cm and
`350 % 30 = 20` cm. Checked on JDK 21.

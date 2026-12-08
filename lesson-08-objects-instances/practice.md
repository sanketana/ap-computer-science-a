# Practice — Objects

Two projects for when `RectangleDemo.java` works and there's time left. Take either one. Both use
`Rectangle.java`, so write them in the same folder.

## Practice Projects

### 1. Change it or copy it

Write `ResizeTest.java` with two static methods:

- `public static void doubleSize(Rectangle r)` — doubles the width and height of the rectangle it's given.
- `public static Rectangle doubled(Rectangle r)` — returns a **new** rectangle twice the size, and leaves
  the one it's given alone.

In `main`, make a 3 by 4 rectangle, call each method, and print the rectangle after each call.

**The stretch:** before running, write down what you expect after each call, and one sentence comparing
`doubleSize` with lesson 6's `addTen`, which couldn't change the caller's `int`. Why can this one change the
caller's rectangle?

**Done when:** the output shows `doubleSize` changed the original and `doubled` didn't, and your sentence
explains it with references.

### 2. Room planner

Write `RoomPlanner.java`. Two rooms — a bedroom 400 by 350 cm and a kitchen 300 by 250 cm — are
`Rectangle`s. Print the total floor area in square metres, and the cost of flooring at 12.50 per square
metre.

**The stretch:** square tiles are 30 by 30 cm and can't be cut. Using only `/` and `%` on the rectangle's
`getWidth()` and `getHeight()`, print how many whole tiles fit in the bedroom, and how many centimetres
are left uncovered along each side.

**Done when:** the total is `21.5` square metres, the flooring cost is right, and the tile count and gaps
for the bedroom match your working on paper.

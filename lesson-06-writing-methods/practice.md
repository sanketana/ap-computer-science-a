# Practice — Writing Methods

Two projects for when `Calculator.java` has its methods and input, and there's time left. Take either one.

## Practice Projects

### 1. The unit converter

Write `UnitConverter.java` with three methods that each take one `double` and **return** a `double`:
`celsiusToFahrenheit`, `kmToMiles` (1 mile is 1.609344 km) and `kgToPounds` (1 kg is 2.20462 pounds).
`main` reads a number and prints all three conversions.

**The stretch:** write `fahrenheitToCelsius` too, and prove both temperature methods are right with a
single line in `main` that converts `37.0` there and back again — one expression, two calls, no variables.

**Done when:** `100` °C gives `212.0` °F, `37` °C gives `98.6`, `5` km gives about `3.1` miles, and no
method contains a `println`.

### 2. Two classes talking

Write `Geometry.java` with static methods `rectangleArea(int w, int h)`, `rectanglePerimeter(int w, int h)`
and `squareArea(int side)`. Then write a **second** file, `GeometryDemo.java`, whose `main` calls them as
`Geometry.rectangleArea(...)` and so on.

**The stretch:** `squareArea` must not do any multiplying of its own — it calls `rectangleArea`.

**Done when:** both files compile together, `GeometryDemo` prints all three results for numbers of your
choice, and `Geometry` has a `/** */` comment with a precondition on each method.

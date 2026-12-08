# Solutions — Lesson 6 (teacher only)

## 1. Two of everything

```java
public static double add(double a, double b) {
    return a + b;
}

public static double divide(double a, double b) {
    return a / b;
}
// ...and the same for subtract, multiply and remainder
```

| call | version | returns |
|---|---|---|
| `add(7, 2)` | `int` | `9` |
| `add(7.0, 2.0)` | `double` | `9.0` |
| `divide(7, 2)` | `int` | `3` |
| `divide(7.0, 2)` | `double` | `3.5` |
| `add(1, 2.5)` | `double` | `3.5` |

Checked on JDK 21. The last row is the one to talk about: there's no `add(int, double)`, so the `1` widens
to `1.0` and the `double` version runs. `%` works on `double`s too (`7.5 % 2` is `1.5`), so a `double`
`remainder` is legal; it's just rarely useful.

## 2. Stretch — max3

```java
public static int max3(int a, int b, int c) {
    return max(max(a, b), c);
}
```

`(4, 9, 2)` → `9`, `(9, 9, 2)` → `9`, `(-5, -1, -3)` → `-1`. `max(a, max(b, c))` is equally right. The point
is calling a method with the result of another call.

## 3. Classwork — `Calculator.java` version 2 (reference)

```java
// Pocket Calculator — version 2: one method per operation, numbers from the keyboard.
// Grown from version 1 (lesson 3): each println's arithmetic moved into a method.
// The lines to look at: the return statements, and the calls in main.

import java.util.Scanner;

public class Calculator {
    public static int add(int a, int b) {
        return a + b;
    }

    public static int subtract(int a, int b) {
        return a - b;
    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    /** Precondition: b != 0 */
    public static int divide(int a, int b) {
        return a / b;
    }

    /** Precondition: b != 0 */
    public static int remainder(int a, int b) {
        return a % b;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("First number: ");
        int num1 = input.nextInt();
        System.out.print("Second number: ");
        int num2 = input.nextInt();

        System.out.println(num1 + " / " + num2 + " = " + divide(num1, num2));
        System.out.println(num1 + " % " + num2 + " = " + remainder(num1, num2));
        System.out.println(num1 + " * " + num2 + " = " + multiply(num1, num2));
        System.out.println(num1 + " + " + num2 + " = " + add(num1, num2));
        System.out.println(num1 + " - " + num2 + " = " + subtract(num1, num2));

        input.close();
    }
}
```

Typing `17` and `5` prints the same five lines as version 1: `17 / 5 = 3`, `17 % 5 = 2`, `17 * 5 = 85`,
`17 + 5 = 22`, `17 - 5 = 12`. Compiled and run on JDK 21.

Check the student's version against two things: every operation method **returns** (no `println` inside),
and the lesson 3 lines survived — moved into methods, not deleted and retyped. The three-argument `add`
from the last five minutes is `return a + b + c;`; `add(1, 2, 3)` is `6`.

## 4. Practice projects

**The unit converter**, with the stretch:

```java
// The unit converter — three conversions, each a method that returns a double.
// The stretch converts 37.0 there and back in one line, with no variables.

import java.util.Scanner;

public class UnitConverter {
    /** Returns c degrees Celsius in Fahrenheit. */
    public static double celsiusToFahrenheit(double c) {
        return c * 9 / 5 + 32;
    }

    /** Returns f degrees Fahrenheit in Celsius. */
    public static double fahrenheitToCelsius(double f) {
        return (f - 32) * 5 / 9;
    }

    /** Returns km kilometres in miles. */
    public static double kmToMiles(double km) {
        return km / 1.609344;
    }

    /** Returns kg kilograms in pounds. */
    public static double kgToPounds(double kg) {
        return kg * 2.20462;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("A number: ");
        double n = input.nextDouble();

        System.out.println(n + " C is " + celsiusToFahrenheit(n) + " F");
        System.out.println(n + " km is " + kmToMiles(n) + " miles");
        System.out.println(n + " kg is " + kgToPounds(n) + " pounds");

        System.out.println(fahrenheitToCelsius(celsiusToFahrenheit(37.0)));
        input.close();
    }
}
```
Run on JDK 21: `100` → `212.0 F`, `62.13711922373339` miles, `220.462` pounds; `37` → `98.6 F`; `5` →
`3.1068559611866697` miles. The last line always prints `37.0`. `c * 9 / 5` works only because `c` is a
`double`. Other orderings of the arithmetic can print something like `36.99999999999999` — that's lesson 4's
note on `double`s, not a bug.

**Two classes talking:**

```java
// Two classes talking — static methods for rectangles and squares.
// squareArea does no multiplying of its own: it calls rectangleArea.

public class Geometry {
    /** Returns the area of a w by h rectangle. Precondition: w > 0 and h > 0. */
    public static int rectangleArea(int w, int h) {
        return w * h;
    }

    /** Returns the perimeter of a w by h rectangle. Precondition: w > 0 and h > 0. */
    public static int rectanglePerimeter(int w, int h) {
        return 2 * (w + h);
    }

    /** Returns the area of a square. Precondition: side > 0. */
    public static int squareArea(int side) {
        return rectangleArea(side, side);
    }

    public static void main(String[] args) {
        System.out.println("Run GeometryDemo to see these methods used from another class.");
    }
}
```
```java
// Calls Geometry's static methods from a second class, with the class name in front.

public class GeometryDemo {
    public static void main(String[] args) {
        System.out.println("Area of 4 by 7: " + Geometry.rectangleArea(4, 7));
        System.out.println("Perimeter of 4 by 7: " + Geometry.rectanglePerimeter(4, 7));
        System.out.println("Area of a 5 by 5 square: " + Geometry.squareArea(5));
    }
}
```
Compile with `javac Geometry.java GeometryDemo.java` and run `java GeometryDemo`: `Area of 4 by 7: 28`,
`Perimeter of 4 by 7: 22`, `Area of a 5 by 5 square: 25`. Checked on JDK 21. `Geometry` has its own `main`
because every runnable file in this course does.

# Homework — Lesson 21

## 1. Can it make the trip?

Add a method to your `Car` that answers a question without changing anything:

```java
/** Returns true if the car has enough fuel to drive km kilometres. Changes nothing. */
public boolean canMakeTrip(int km)
```

Then make `run` use it, so the "enough fuel?" rule is written in one place only.

Before you run anything, work these out on paper for a car made with `new Car("Toyota", 40.0, 15.0)`, and
write them down:

| call | your answer |
|---|---|
| `canMakeTrip(600)` | |
| `canMakeTrip(601)` | |
| `run(300)`, then `canMakeTrip(300)` | |

Then test all three in `CarDemo` (or in a `main` in `Car`). The third is a boundary: think about whether it
should be `<` or `<=`.

## 2. Read it from outside

Without opening `Car.java`, write down every method `CarDemo` can call on a car, with its parameters and its
return type. That list is the class's **public interface** — all anyone using `Car` needs. Then answer in one
or two sentences: if you changed `fuel` to be measured in millilitres instead of litres, which lines of
`CarDemo` would have to change?

## 3. Stretch — refuel, with a limit

A tank only holds so much. Add a constant to `Car`:

```java
private final double TANK_SIZE = 50.0;
```

and a method:

```java
/** Adds up to litres of fuel without overfilling the tank.
 *  Returns the number of litres actually added. Precondition: litres >= 0 */
public double refuel(double litres)
```

A car with 20 litres given `refuel(20.0)` gets 20 litres and returns `20.0`. Given `refuel(100.0)` after that,
it gets only 10 and returns `10.0`. Test both, and a car that is already full.

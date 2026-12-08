# Practice — Anatomy of a Class

Two projects for when `Car` and `CarDemo` work and there's time left. Take either one.

## Practice Projects

### 1. Parking meter

Write `ParkingMeter.java` from this description:

> A parking meter has a maximum number of minutes it can hold. Each coin buys 15 minutes, but never past the
> maximum. Time passing takes minutes off, never below 0. You can ask how many minutes are left and whether
> the meter has expired.

It needs a constructor `ParkingMeter(int maximum)` and these public methods:

```java
public int insertCoins(int coins)    // returns the minutes actually added
public void tick(int minutes)        // time passes
public int getMinutesLeft()
public boolean isExpired()           // true when 0 minutes are left
```

Watch the maximum: on a 40-minute meter, three coins buy 15, 15 and then only 10.

**The stretch:** count the **wasted coins** — coins put into a meter that is already full — and add
`getWastedCoins()`. Put 7 coins into an empty 60-minute meter: 4 coins fill it and 3 are wasted.

**Done when:** on a new 60-minute meter, `insertCoins(2)` returns `30`; then `insertCoins(5)` returns `30`
and leaves 60 minutes; `tick(50)` leaves 10 and the meter isn't expired; `tick(20)` leaves 0 and it is; and
`minutesLeft` can't be changed from outside the class.

### 2. Electric car

The reflection question asked who `Car` leaves out. Here's one answer: an electric car has no litres. Write
`ElectricCar.java` with **the same public methods as your `Car`** — `getMake()`, `getFuel()`,
`getDistance()`, `canMakeTrip(int km)`, `run(int km)` and `stop()` — but with a battery inside: `charge` in
kWh and `kmPerKWh` instead of litres and km per litre.

Then copy `CarDemo.java` to `ElectricCarDemo.java` and change **only** the class name and the two lines that
make the cars: `ElectricCar red = new ElectricCar("Tata", 40.0, 6.0);` and
`ElectricCar blue = new ElectricCar("MG", 30.0, 5.0);`. Every other line should run as it is.

**The stretch:** add `plugIn(int minutes)`, which charges at 0.5 kWh a minute up to a 60 kWh battery and
returns the kWh actually added.

**Done when:** `ElectricCarDemo` compiles with only those three lines changed and prints
`Tata: 120 km, 20.0 litres left` and `MG: 150 km, 0.0 litres left`; you can say in one sentence why the rest
of the demo didn't need to change; and you've spotted the one word in the output that is now wrong, and
said why the compiler couldn't catch it.

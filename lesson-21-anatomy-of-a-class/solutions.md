# Solutions — Lesson 21 (teacher only)

## 1. Can it make the trip?

The student's `Car` with `canMakeTrip`, and `run` rewritten to use it. This file also has the stretch's
`TANK_SIZE` and `refuel` (section 3):

```java
// Lesson 21 homework — Car with canMakeTrip and (stretch) refuel.
// The lines to look at: canMakeTrip returns a boolean and changes nothing;
// refuel never lets the tank go past TANK_SIZE, and returns what it actually added.

public class Car {
    private final double TANK_SIZE = 50.0;   // litres the tank can hold

    private String make;
    private double fuel;
    private double kmPerLitre;
    private int distance;

    public Car(String carMake, double startFuel, double economy) {
        make = carMake;
        fuel = startFuel;
        kmPerLitre = economy;
        distance = 0;
    }

    public String getMake() {
        return make;
    }

    public double getFuel() {
        return fuel;
    }

    public int getDistance() {
        return distance;
    }

    /** Returns true if the car has enough fuel to drive km kilometres. Changes nothing. */
    public boolean canMakeTrip(int km) {
        return km / kmPerLitre <= fuel;
    }

    public void run(int km) {
        if (canMakeTrip(km)) {
            fuel = fuel - km / kmPerLitre;
            distance = distance + km;
        }
    }

    /** Stretch. Adds up to litres of fuel without overfilling the tank.
     *  Returns the number of litres actually added. Precondition: litres >= 0 */
    public double refuel(double litres) {
        double space = TANK_SIZE - fuel;
        if (litres > space) {
            litres = space;
        }
        fuel = fuel + litres;
        return litres;
    }

    public void stop() {
        System.out.println(make + " has stopped after " + distance + " km.");
    }

    public static void main(String[] args) {
        Car red = new Car("Toyota", 40.0, 15.0);
        System.out.println(red.canMakeTrip(600));
        System.out.println(red.canMakeTrip(601));
        red.run(300);
        System.out.println(red.canMakeTrip(300));
        System.out.println(red.getFuel());
        System.out.println(red.refuel(20.0));
        System.out.println(red.refuel(100.0));
        System.out.println(red.getFuel());
        System.out.println(red.canMakeTrip(750));
    }
}
```
Prints `true`, `false`, `true`, `20.0`, `20.0`, `10.0`, `50.0`, `true`; run on JDK 21.

The paper answers: 600 km at 15 km a litre needs exactly 40 litres, so `true`; 601 needs 40.07, so `false`.
After `run(300)` the tank has 20 litres, and 300 km needs exactly 20, so `true` — **if** the comparison is
`<=`. With `<` the student gets `false`, and a car with exactly enough fuel refuses to go. That's the boundary
the question points at.

`canMakeTrip` must not change `fuel` or `distance`; it only answers. A student who copies `run`'s body into
it (and so drives the car while asking) has the most common wrong version.

## 2. Read it from outside

The public interface of the reference `Car`:

| method | parameters | returns |
|---|---|---|
| constructor `Car` | `String carMake, double startFuel, double economy` | — (a new `Car`) |
| `getMake` | none | `String` |
| `getFuel` | none | `double` |
| `getDistance` | none | `int` |
| `canMakeTrip` | `int km` | `boolean` |
| `run` | `int km` | nothing (`void`) |
| `stop` | none | nothing (`void`) |

Model answer to the millilitres question: none of `CarDemo`'s method calls would have to change, because
`CarDemo` never touches `fuel` directly. Only lines that pass or print a number of litres would need new
numbers: the `new Car(...)` arguments and anything printing `getFuel()`. That's abstraction: the inside
changed, the interface didn't. Accept "only the constructor calls and the print of the fuel" or anything
that says the method calls stay the same.

## 3. Stretch — refuel, with a limit

In the file in section 1. The lines that matter:

```java
double space = TANK_SIZE - fuel;
if (litres > space) {
    litres = space;
}
fuel = fuel + litres;
return litres;
```

`refuel(100.0)` on a car with 40 litres returns `10.0` and leaves 50. A full tank returns `0.0`. A student
who returns `litres` before capping it reports 100 litres added to a tank that took 10.

## 4. Classwork — `Car.java` and `CarDemo.java` (reference)

```java
// Lesson 21 — Car (reference). A class written from a description in words:
// "A car has a make, some fuel in its tank and a fuel economy. It can be driven a number of
//  kilometres if it has enough fuel, and it remembers how far it has gone."
// The line to look at: private — nothing outside Car can change fuel or distance directly.

public class Car {
    private String make;
    private double fuel;          // litres in the tank
    private double kmPerLitre;    // how far one litre goes
    private int distance;         // kilometres driven so far

    public Car(String carMake, double startFuel, double economy) {
        make = carMake;
        fuel = startFuel;
        kmPerLitre = economy;
        distance = 0;
    }

    public String getMake() {
        return make;
    }

    public double getFuel() {
        return fuel;
    }

    public int getDistance() {
        return distance;
    }

    /** Drives km kilometres if there is enough fuel; otherwise the car doesn't move.
     *  Precondition: km > 0 */
    public void run(int km) {
        double needed = km / kmPerLitre;
        if (needed <= fuel) {
            fuel = fuel - needed;
            distance = distance + km;
        }
    }

    public void stop() {
        System.out.println(make + " has stopped after " + distance + " km.");
    }

    public static void main(String[] args) {
        Car c = new Car("Test", 10.0, 10.0);
        c.run(50);
        System.out.println(c.getFuel() + " " + c.getDistance());
        c.run(60);
        System.out.println(c.getFuel() + " " + c.getDistance());
    }
}
```
`Car`'s own `main` prints `5.0 50` twice: the second `run(60)` needs 6 litres with 5 left, so nothing
changes.

```java
// Lesson 21 — CarDemo (reference). Two Car objects, each with its own fuel and distance.

public class CarDemo {
    public static void main(String[] args) {
        Car red = new Car("Toyota", 40.0, 15.0);
        Car blue = new Car("Honda", 30.0, 10.0);

        red.run(120);
        blue.run(150);
        red.run(300);
        red.run(200);

        System.out.println(red.getMake() + ": " + red.getDistance() + " km, " + red.getFuel() + " litres left");
        System.out.println(blue.getMake() + ": " + blue.getDistance() + " km, " + blue.getFuel() + " litres left");
        red.stop();
        blue.stop();
    }
}
```
Prints:

```
Toyota: 420 km, 12.0 litres left
Honda: 150 km, 15.0 litres left
Toyota has stopped after 420 km.
Honda has stopped after 150 km.
```

The red car's `run(200)` needs 13.33 litres with 12 in the tank, so it doesn't move. That's the line to ask
the student to predict.

## 5. Practice projects

**Parking meter**, with the stretch (wasted coins):

```java
// Lesson 21 practice — ParkingMeter. Each coin buys 15 minutes, up to the meter's maximum.
// The lines to look at: minutesLeft never goes above maxMinutes or below 0, because nothing
// outside the class can touch it.

public class ParkingMeter {
    private final int MINUTES_PER_COIN = 15;

    private int maxMinutes;
    private int minutesLeft;
    private int wastedCoins;     // stretch: coins that bought nothing

    public ParkingMeter(int maximum) {
        maxMinutes = maximum;
        minutesLeft = 0;
        wastedCoins = 0;
    }

    public int getMinutesLeft() {
        return minutesLeft;
    }

    public boolean isExpired() {
        return minutesLeft == 0;
    }

    /** Inserts coins one at a time. Returns the minutes actually added. Precondition: coins >= 0 */
    public int insertCoins(int coins) {
        int added = 0;
        for (int i = 0; i < coins; i++) {
            if (minutesLeft == maxMinutes) {
                wastedCoins++;
            } else {
                int step = MINUTES_PER_COIN;
                if (minutesLeft + step > maxMinutes) {
                    step = maxMinutes - minutesLeft;
                }
                minutesLeft = minutesLeft + step;
                added = added + step;
            }
        }
        return added;
    }

    /** Time passes. Precondition: minutes >= 0 */
    public void tick(int minutes) {
        minutesLeft = minutesLeft - minutes;
        if (minutesLeft < 0) {
            minutesLeft = 0;
        }
    }

    public int getWastedCoins() {
        return wastedCoins;
    }

    public static void main(String[] args) {
        ParkingMeter m = new ParkingMeter(60);
        System.out.println(m.isExpired());
        System.out.println(m.insertCoins(2));
        System.out.println(m.getMinutesLeft());
        System.out.println(m.insertCoins(5));
        System.out.println(m.getMinutesLeft() + " " + m.getWastedCoins());
        m.tick(50);
        System.out.println(m.getMinutesLeft() + " " + m.isExpired());
        m.tick(20);
        System.out.println(m.getMinutesLeft() + " " + m.isExpired());

        ParkingMeter odd = new ParkingMeter(40);
        System.out.println(odd.insertCoins(3) + " " + odd.getMinutesLeft() + " " + odd.getWastedCoins());
    }
}
```
Prints `true`, `30`, `30`, `30`, `60 3`, `10 false`, `0 true`, `40 40 0`. The last line is the 40-minute
meter: three coins add 15, 15 and 10.

**Electric car**, with the stretch (`plugIn`):

```java
// Lesson 21 practice — ElectricCar. The same public methods as Car, with a battery inside.
// The point: CarDemo only uses the public methods, so it can't tell what is inside.

public class ElectricCar {
    private final double BATTERY_SIZE = 60.0;   // kWh

    private String make;
    private double charge;       // kWh in the battery
    private double kmPerKWh;
    private int distance;

    public ElectricCar(String carMake, double startCharge, double economy) {
        make = carMake;
        charge = startCharge;
        kmPerKWh = economy;
        distance = 0;
    }

    public String getMake() {
        return make;
    }

    public double getFuel() {
        return charge;
    }

    public int getDistance() {
        return distance;
    }

    public boolean canMakeTrip(int km) {
        return km / kmPerKWh <= charge;
    }

    public void run(int km) {
        if (canMakeTrip(km)) {
            charge = charge - km / kmPerKWh;
            distance = distance + km;
        }
    }

    /** Stretch. Charges at 0.5 kWh a minute, never past BATTERY_SIZE. Returns the kWh added. */
    public double plugIn(int minutes) {
        double added = minutes * 0.5;
        if (charge + added > BATTERY_SIZE) {
            added = BATTERY_SIZE - charge;
        }
        charge = charge + added;
        return added;
    }

    public void stop() {
        System.out.println(make + " has stopped after " + distance + " km.");
    }

    public static void main(String[] args) {
        ElectricCar e = new ElectricCar("Tata", 40.0, 6.0);
        e.run(120);
        System.out.println(e.getFuel() + " " + e.getDistance());
        System.out.println(e.plugIn(30));
        System.out.println(e.plugIn(60));
        System.out.println(e.getFuel());
    }
}
```
`ElectricCar`'s own `main` prints `20.0 120`, `15.0`, `25.0`, `60.0`: 120 km at 6 km per kWh uses 20 kWh;
30 minutes add 15 kWh; 60 minutes would add 30 but only 25 fit.

```java
// Lesson 21 practice — CarDemo with only the class names changed.

public class ElectricCarDemo {
    public static void main(String[] args) {
        ElectricCar red = new ElectricCar("Tata", 40.0, 6.0);
        ElectricCar blue = new ElectricCar("MG", 30.0, 5.0);

        red.run(120);
        blue.run(150);
        red.run(300);
        red.run(200);

        System.out.println(red.getMake() + ": " + red.getDistance() + " km, " + red.getFuel() + " litres left");
        System.out.println(blue.getMake() + ": " + blue.getDistance() + " km, " + blue.getFuel() + " litres left");
        red.stop();
        blue.stop();
    }
}
```
Prints:

```
Tata: 120 km, 20.0 litres left
MG: 150 km, 0.0 litres left
Tata has stopped after 120 km.
MG has stopped after 150 km.
```

The rest of the demo didn't change because it only uses the public methods, and `ElectricCar` has the same
ones. The wrong word is **litres**: it's text inside a String in the demo, so the compiler can't know it no
longer means anything. A method called `getFuel` returning kWh is the same leak one level down — a good
question to finish on: "would `getEnergy` be a better name, and what would it cost to rename it?"

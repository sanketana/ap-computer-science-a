# Anatomy of a Class

## The Idea

You've been using classes since your first program: `String`, `Scanner`, `Math`, and in lesson 8 a
`Rectangle` you used without reading its insides. Now you write your own.

A **class** is a blueprint. It says what every object of that kind **knows** (its **instance variables**,
also called **fields**) and what it can **do** (its **methods**). Each object made from the class with `new`
has its own copy of the instance variables. Two `Car` objects can have different amounts of fuel, but both
have a `run` method that works the same way.

FRQ 2 on the exam gives you a class described in words and asks you to write it. So that's where a class
starts: with a description.

## How It Works

**From a description to a class.** Read the description and look for two things:

> A car has a **make**, some **fuel** in its tank and a **fuel economy**. It can be **driven** a number of
> kilometres if it has enough fuel, and it **remembers how far it has gone**.

- The things one car *has* or *remembers* become instance variables: `make`, `fuel`, `kmPerLitre`,
  `distance`.
- The things a car *does* become methods: `run(int km)`, and methods that report its state, such as
  `getDistance()`.

**`private` and `public`.** Every instance variable is **`private`**: only code inside the class can use it
by name. The methods other code needs are **`public`**. That's **encapsulation**: the object's state is
hidden, and the only way to read it or change it is through the methods, which keep the class's rules. Nobody
outside `Car` can set `fuel` to `-10`, because nobody outside `Car` can reach `fuel` at all.

```java
Car red = new Car("Toyota", 40.0, 15.0);
red.run(120);                       // fine: run is public
System.out.println(red.getFuel());  // fine: getFuel is public, and returns the fuel
System.out.println(red.fuel);       // compile error: fuel has private access in Car
```

**Abstraction.** Code that uses a class only needs the method headers: what each method is called, what it
takes and what it returns. It doesn't need to know how `run` works out the fuel. You used `String` for twenty
lessons without seeing a line of it. Hiding the details means they can change without breaking anyone's code.

**The parts of a class, in order.**

```java
public class Car {
    private String make;              // 1. instance variables: private
    private double fuel;
    private double kmPerLitre;
    private int distance;

    public Car(String carMake, double startFuel, double economy) {   // 2. constructor
        make = carMake;
        fuel = startFuel;
        kmPerLitre = economy;
        distance = 0;
    }

    public int getDistance() {        // 3. methods: public if other code needs them
        return distance;
    }

    public void run(int km) {
        double needed = km / kmPerLitre;
        if (needed <= fuel) {
            fuel = fuel - needed;
            distance = distance + km;
        }
    }
}
```

The **constructor** has the class's name and no return type. It runs once, when `new` makes the object, and
gives every instance variable its first value. Lesson 22 is all about constructors.

Inside a method, a name like `fuel` means **this object's** `fuel`: `red.run(120)` changes the red car's fuel
and no other car's.

## Worked Example

Two cars, one class. What does this print?

```java
Car red = new Car("Toyota", 40.0, 15.0);
Car blue = new Car("Honda", 30.0, 10.0);
red.run(120);       // needs 8 litres: red has 32 left, 120 km
blue.run(150);      // needs 15 litres: blue has 15 left, 150 km
red.run(300);       // needs 20 litres: red has 12 left, 420 km
red.run(200);       // needs 13.3 litres, but red has 12: nothing happens
System.out.println(red.getDistance() + " " + blue.getDistance());
```

It prints `420 150`. Each object kept its own `fuel` and `distance`. The last `run` changed nothing, because
the `if` in `run` is the class keeping its own rule. A program can't drive a car on fuel it doesn't have.

## Vocabulary

| term | meaning |
|---|---|
| **class** | a blueprint for objects: their instance variables and methods |
| **instance variable** (field) | a variable declared in the class, outside any method; every object has its own |
| **state** | the values an object's instance variables hold right now |
| **`private`** | usable by name only inside the class that declares it |
| **`public`** | usable from any class |
| **encapsulation** | keeping instance variables private so the class's methods control every change |
| **abstraction** | using something through what it does, without needing to know how it does it |
| **constructor** | the block with the class's name and no return type that sets up a new object |

## Common Mistakes

**Making instance variables public.** It compiles, and then any code anywhere can break the object:
`red.fuel = -10;`. Instance variables are always `private` in this course and on the exam.

**Reading a private field from another class.**

```java
System.out.println(red.fuel);       // error: fuel has private access in Car
System.out.println(red.getFuel());  // right: through a public method
```

**Giving the constructor a return type.** `public void Car(...)` is an ordinary method called `Car`, not a
constructor, and `new Car("Toyota", 40.0, 15.0)` then fails to compile.

**Declaring a field again inside a method.** `double fuel = startFuel;` in the constructor makes a new local
variable that disappears when the constructor ends; the field `fuel` stays 0.0. Assign to the field: `fuel =
startFuel;`.

**Putting two public classes in one file.** `Car` goes in `Car.java` and `CarDemo` in `CarDemo.java`.

## Where This Shows Up

FRQ 2 is a class written from a description, and its points are for exactly what this page covers: a
correct class header, `private` instance variables, a constructor that sets them, and methods with the right
headers that use the instance variables. Multiple-choice questions ask which line won't compile, and the
answer is often a private variable used from outside its class. Every class from here to the end of the
course — the bank account, the student roster — is built this way.

## Key Takeaways

- A class lists what its objects know (instance variables) and what they can do (methods).
- From a description: what one object has becomes an instance variable; what it does becomes a method.
- Instance variables are `private`; methods other code uses are `public`.
- Another class can't use a private variable by name — it goes through a public method.
- Code using a class needs only its method headers. That's abstraction.

# Lesson 21 — Anatomy of a Class

Unit 3 — Class Creation · Lesson 21 of 43 · 60 minutes

## 1. Lesson Theme

Until now the student has **used** classes someone else wrote: `String`, `Scanner`, `Math`, lesson 8's
`Rectangle`. This hour they write one, and they start where FRQ 2 starts: **a description in words**. "A
car has a make, some fuel and a fuel economy; it can be driven a number of kilometres if it has enough fuel,
and it remembers how far it has gone." The nouns that belong to one car become **instance variables**; the
things a car can do become **methods**.

The lesson turns on one word, **`private`**. Every instance variable is `private`, and every method other
code needs is `public`. Then nothing outside `Car` can set the fuel to minus ten or the distance back to 0.
The only way in is through the methods, and the methods keep the rules. That's **encapsulation**. The
other side of it is **abstraction**: code that drives a car needs to know that `run(120)` exists, not how
fuel is worked out.

The project is the **Car**, the old course's class project. The student writes `Car.java` from the
description and `CarDemo.java`, which makes two cars and drives them.

- **Comes from:** l06 (methods, parameters, returning), l08 (objects, `new`, references, the `Rectangle`
  they used without seeing its fields), l12 (the `if` inside `run`).
- **Sets up:** l22 (constructors, properly: today's is written from a pattern), l23 (accessors and mutators
  with validation), l24 (passing objects), l25 (`static` and `this`), l26 (FRQ 2: a class from a
  description).
- **Running threads:** **Predict → Observe → Explain** on a compile error. **Returns, doesn't print**: the
  `get` methods return. **Ethics in reflection** (cross-cutting practice 6): who does a design leave out?

## 2. Key Activity

**Can another class read a private field?** `PredictPrivate.java` makes two `Thermostat` objects, raises one,
and prints both targets through `getTarget()`. Its last line, `System.out.println(hall.target);`, is
commented out. The student writes the two printed lines, then answers: if the `//` goes, does it still
compile? Most say yes, and that it prints 20 — the field is right there. Delete the `//` and `javac` refuses:
`target has private access in Thermostat`. The field is real, but only `Thermostat`'s own code can use it by
name. Everyone else goes through `getTarget()`.

Then they build `Car.java` and `CarDemo.java`.

The protected takeaway: **a class is its private instance variables plus the public methods that use them;
code outside the class can only reach the variables through those methods.**

## 3. Tools & Materials

- **Tools:** VS Code and the terminal. Paper for the description.
- **Code files:** `code/Thermostat.java` (provided; read it before the prediction) and
  `code/PredictPrivate.java` (write the output *before* running). `code/PredictTwoRooms.java` belongs to the
  self-check. No starter: `Car.java` and `CarDemo.java` start from empty files. Reference versions in
  `solutions.md`.
- **Concept page:** `concepts.md` — from a description to a class, `private` and `public`, encapsulation and
  abstraction, the parts of a class in order.
- **Board sketch:**

  ```
   "A car has a make, some fuel and a fuel economy. It can be driven a number of kilometres
    if it has enough fuel, and it remembers how far it has gone."

    nouns of ONE car  ->  private instance variables     make  fuel  kmPerLitre  distance
    what it can do    ->  public methods                 run(km)   stop()   getMake() ...

   public class Car {
       private ... fields ...          <- the object's state; hidden
       public Car(...) { ... }         <- gives every field its first value (lesson 22)
       public ... methods ...          <- the only way in
   }
  ```

## 4. Learning Outcomes

By the end of the session the student can:

1. Turn a written description into a class: choose its instance variables and its methods.
2. Write instance variables `private` and the methods other classes need `public`, and say why.
3. Explain the compile error when another class uses a `private` field by name.
4. Write a class with a constructor, accessors and a method that changes the object, and a separate program
   that makes two objects and uses them.
5. Say what code using a class needs to know about it (abstraction), and name one person a design leaves out.

## 5. Class Activities

A high-level map of the hour. Protect **the prediction** and **a working `Car`**. The design discussion is
the one that runs long (curriculum S21 teacher risk): if it does, cut the second car in `CarDemo` — one car
shows everything.

| Phase | Min | What happens | Purpose |
|---|---|---|---|
| Recap | 5 | Homework back: the Unit 2 practice set's error log. Then open lesson 8's `Rectangle.java`: "you used this without reading past the headers. What's at the top that you never touched?" | From using a class to reading one. |
| New concept | 12 | Board sketch. Read the Car description aloud; the student underlines the nouns and circles the verbs. Sort the nouns: which belong to one car (fields) and which don't. Then the shape of a class, top to bottom, and the two words: `private` for every field, `public` for the methods other code calls. Read `Thermostat.java` together as the example. | From a description to a class. |
| Predict → Observe → Explain | 10 | ✏️ The two printed lines of `PredictPrivate.java`, then the four-option question (§7) on the commented line. Run it; delete the `//`; compile. Read the error aloud. The student explains why `getTarget()` is allowed and `hall.target` isn't. | What `private` actually stops. |
| Build | 22 | `Car.java` from the description: four `private` fields; a constructor that copies its three parameters into the fields and starts `distance` at 0 (written from the pattern in `Thermostat`, explained next lesson); `getMake`, `getFuel`, `getDistance`; `run(int km)`, which drives only if `km / kmPerLitre` litres are in the tank; `stop()`. Then `CarDemo.java`: two cars, three or four `run` calls, including one with too little fuel. Predict each car's distance and fuel before running. | Writing a whole class, then using it from outside. |
| Reflection | 6 | Two questions. "Which of `Car`'s parts does `CarDemo` need to know about?" (the method headers: abstraction). Then the ethics question: "Our `Car` measures fuel in litres. Who does this design leave out, and what would it take to include them?" (an electric car has no litres; a driver who thinks in miles). | Abstraction, and design choices affect people. |
| Homework brief | 5 | Walk `homework.md`. Work out together whether the red car can manage 600 km on 40 litres at 15 km a litre. | They leave knowing exactly what to do. |

## 6. Differentiation Notes

**If the student is flying:**

- Ask them to add `getRange()`, which returns how many whole kilometres the car can still go — and to say
  whether it should be `int` or `double`.
- Ask: "Could `run` be written without the `if`, so the fuel just goes negative? What would `getFuel()`
  report then, and who would notice?"
- Hand them `practice.md` project 2, *Electric car* (first choice): it is the reflection question made real.
  Project 1 is a parking meter.

**If the student is struggling:**

- Cut: the second car; `stop()`.
- Slow down on: **who can see what.** Draw a box for the `Car` object with its four fields inside, and a
  door for each public method. `CarDemo` is outside the box and can only use the doors.
- Write the constructor with them, line by line, from `Thermostat`'s: each parameter goes into its field.
- **Never cut:** the prediction, and `private` on every field.

## 7. Student Templates / Starter Materials

- **Pre-filled:** `Thermostat.java` and `PredictPrivate.java`, read-only until the prediction is written.
  Show this question before the student deletes the `//`:

  > If the `//` at the start of `System.out.println(hall.target);` is deleted, what happens?
  >
  > A. It compiles and prints `20` as a third line.
  > B. It doesn't compile: `target` is private to `Thermostat`.
  > C. It compiles, then crashes when it reaches that line.
  > D. It compiles and prints `0`, because `PredictPrivate` gets its own copy of `target`.

  Key: **B**, checked on JDK 21: `error: target has private access in Thermostat`. A treats `private` as a
  comment; C confuses a compile error with a run-time one; D invents a copy that doesn't exist. The two lines
  printed before the change are `20` and `21`.
- **Student writes:** ✏️ the two lines and an answer letter before running; `Car.java` and `CarDemo.java`
  from empty files.
- **Convention reminder:** ✏️ marks something written down before running anything.

## 8. Teacher Prep Notes

- **Before class:** run `PredictPrivate.java` (`20`, `21`), then delete the `//` and compile to see the error
  yourself. Run `PredictTwoRooms.java` (`kitchen 22`, `bedroom 18`). The reference `CarDemo` prints
  `Toyota: 420 km, 12.0 litres left` and `Honda: 150 km, 15.0 litres left`; the red car's last `run(200)`
  needs 13.3 litres with 12 in the tank, so it doesn't move.
- **Known gotchas:**
  1. **A return type on the constructor.** `public void Car(...)` compiles — as an ordinary method that is
     never called. Then `new Car("Toyota", 40.0, 15.0)` fails: `constructor Car in class Car cannot be applied
     to given types`. A constructor has no return type, not even `void`.
  2. **Re-declaring a field in the constructor.** `double fuel = startFuel;` makes a *local* variable called
     `fuel`; the field stays 0.0. Lesson 22 is built around this family of bug; today, catch it when
     `getFuel()` returns `0.0`.
  3. **`main` reading the fields.** A `main` inside `Car.java` can use `c.fuel`, because it is inside the
     class. The same line in `CarDemo` can't. That's the prediction, from the other side.
  4. **Two public classes in one file.** `Car` and `CarDemo` each need their own file, named exactly after
     the class.
  5. **Integer division in `run`.** `km / kmPerLitre` is `int / double`, so it's fine. If the student makes
     `kmPerLitre` an `int`, `100 / 15` is `6` and the car uses less fuel than it should (lesson 4).
- **Likely misconceptions:**
  1. *"`private` means other objects of the same class can't see it."* It's about the **class**, not the
     object: code inside `Car` can use any `Car`'s fields. That matters in lesson 24 (`other.balance`).
  2. *"A field and a local variable are the same thing."* A field lives as long as the object and every
     method can use it. A local variable lives only until its method ends.
  3. *"Getters are pointless; just make it public."* Then any code can set `fuel = -10`. The point of
     `private` is that the class keeps its own rules.
- **Language note:** say **"instance variable"** (the CED's word) and also **"field"**; both are fine. Say
  **"state"** for the values an object's instance variables hold right now.
- **From the 2024 course:** Car Class (old L3 S2 class project and homework, `L3S2C+H`), **refined**.
  Changes: the fields were package-private and set straight from `main` (`myCar.color = "Red"`), so the
  class protected nothing — now every field is `private` and a constructor sets them. `color`, `year` and
  `engine` were never used and are gone; `fuel`, `kmPerLitre` and `distance` give `run` something real to
  do. `run(speed)` printed a sentence; `run(km)` now changes the car's state. `stop()` is kept as it was.
  The `main` moved out into `CarDemo`, so the student sees the class from outside.

# Writing a Class for FRQ 2

## The Idea

**FRQ 2, Class Design,** is worth 7 of the exam's 25 free-response points. The question describes a class in
words and shows a table of example calls: an object is made, methods are called on it, and the table gives
what each call returns. Nothing else is given. You write the whole class: the header, the instance
variables, the constructor, and every method the table uses.

Most of those 7 points are for **structure**, not for solving a problem. One point each for a correct class
header, for private instance variables, for the constructor header, for a constructor that sets the instance
variables, and for the method header. That's five points for things lessons 21 to 25 taught. Only one point
is the algorithm, and one is returning the result.

So a student who knows how a class is built can earn most of FRQ 2 quickly — and a student who writes
`public` fields, or puts `void` on the constructor, can throw those points away without noticing. The fix is a
checklist, run every time.

## How It Works

**Read the description and the table together.** The description says what the class *does*; the table
shows exactly how it's called. From the table, write down:

- the **class name** — the word after `new`;
- the **constructor's parameters** — what goes in the brackets after `new Name(...)`, and their types;
- **every method**: its name, the type of each argument, and the type of what it returns (a number with a
  decimal point is a `double`; a blank in the return column means `void`).

**Decide the instance variables.** Ask: *what does an object have to remember between one call and the
next?* Anything a later call needs goes in an instance variable. A value that's only needed during one call
is a local variable inside that method.

**Write in the order the points are listed.** Header, instance variables, constructor, method header, then
the body of the method. If the algorithm is hard, the first five points are still there to earn.

### The class-writing checklist

Run it before you start and again before you stop.

1. `public class Name` — no brackets after the name, nothing outside the class.
2. Every instance variable is **`private`**, **not `static`**, and declared **outside every method**.
3. The constructor is `public Name(...)` — **no return type**, not even `void`.
4. The constructor **sets every instance variable** that needs a starting value — from its parameters where
   the question says so. No `double x = ...;` inside it: that's a new local variable, not the field.
5. Every method header matches the table: `public`, the right return type, the exact name, the right
   parameter types.
6. Each method updates the **instance variables** it's meant to change, in every case the description
   mentions.
7. Every non-`void` method **returns** its result in every case — and doesn't print it.

Then trace every row of the table through your class, in order, with the values each instance variable holds
after each call.

## Worked Example

A question (written for this course, in the exam's style) describes a `LapTimer`. A timer is made for one
runner. Each call to `addLap` records the time of one lap, in seconds, and returns the runner's average lap
time so far.

| Statement | Returns |
|---|---|
| `LapTimer t = new LapTimer("Meera");` | |
| `t.addLap(80.0);` | `80.0` |
| `t.addLap(90.0);` | `85.0` |
| `t.addLap(76.0);` | `82.0` |

**From the table:** the class is `LapTimer`; the constructor takes a `String`; `addLap` takes a `double` and
returns a `double`.

**What must be remembered between calls?** An average can't be updated from the last average alone. The
object needs the number of laps and the total time so far. The runner's name is given to the constructor, so
it's kept too.

```java
public class LapTimer {
    private String runner;
    private int laps;
    private double totalSeconds;

    public LapTimer(String runner) {
        this.runner = runner;
        laps = 0;
        totalSeconds = 0.0;
    }

    public double addLap(double seconds) {
        laps++;
        totalSeconds += seconds;
        return totalSeconds / laps;
    }
}
```

**Trace the table.** After `addLap(80.0)`: laps 1, total 80.0, returns 80.0. After `addLap(90.0)`: laps 2,
total 170.0, returns 85.0. After `addLap(76.0)`: laps 3, total 246.0, returns 82.0. Every row matches.

**The wrong turns**, each one a lost point:

- `public void LapTimer(String runner)` — with `void`, it's a method called `LapTimer`, not a constructor.
  The constructor header point is lost.
- `double totalSeconds = 0.0;` written inside the constructor makes a new local variable. The field is never
  set by the constructor.
- `private static int laps;` — one count shared by *every* timer. Two runners would add to each other's laps.
- `System.out.println(totalSeconds / laps);` instead of `return` — the method header says `double`, so the
  value has to come back to the caller.
- `return totalSeconds / laps;` before `laps++` — the first call divides by zero laps. A trace of row one
  catches it.

## Vocabulary

| Term | Meaning |
|---|---|
| **class design question** | FRQ 2: write a whole class from a description and a table of calls |
| **specification** | the description of what the class must do, including any conditions on the values |
| **example table** | the calls the class must handle, with what each one returns |
| **structure points** | the five FRQ 2 points for header, instance variables, constructor header, constructor body and method header |
| **algorithm point** | the point for the method's logic: all the steps, in the right order |
| **class-writing checklist** | the seven checks run before starting and before stopping |

## Common Mistakes

**Brackets in the class header.** `public class LapTimer()` — only constructors and methods have brackets.
`javac` reports `'{' expected`.

**A return type on the constructor.** `public void LapTimer(String runner)` compiles, as a method. Then
`new LapTimer("Meera")` fails: `constructor LapTimer in class LapTimer cannot be applied to given types`,
because the only constructor is the empty default one.

**A field declared inside the constructor.** `int laps = 0;` in the constructor: the code compiles, the field
stays at its default, and the reader withholds the constructor point.

**Public or static fields.** Both compile. Both lose the instance-variable point. A `static` field also
breaks the class as soon as there are two objects (lesson 25).

**`this.` missing on a shadowed name.** With a parameter called `runner`, `runner = runner;` sets the
parameter to itself (lesson 22).

**Printing the result.** The method must `return` it. Printing *as well as* returning loses the point too.

**Testing only the easy rows.** The table's last rows usually hold the special case — a reset, a refill, a
limit. An answer that only handles the first rows loses the algorithm point.

## Where This Shows Up

FRQ 2 is one of the four free-response questions every year, and lesson 42's full practice exam has one. The
other three FRQs depend on the same skills from the other side: FRQ 3 (lesson 33) and FRQ 4 (lesson 36)
give you a class like this one and ask you to call its methods on objects in a list or a grid. Lesson 27's
`SurveyRecord` and lesson 32's student class are written with the same checklist.

## Key Takeaways

- FRQ 2: write the whole class — header, private instance variables, constructor, methods — from a description
  and a table.
- Five of the seven points are structure. The class-writing checklist protects all five.
- Instance variables hold what the object must remember **between** calls; everything else is local.
- A constructor has no return type; a method's header matches the table exactly.
- Return, don't print. Then trace every row of the table through your own code.

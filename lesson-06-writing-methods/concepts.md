# Writing and Calling Methods

## The Idea

A **method** is a named piece of code that does one job. You've used them since lesson 1 —
`System.out.println` is one — and now you write your own.

Methods let you write a calculation once and use it many times, give it a name that says what it does, and
test it on its own. They also let one piece of code hand a value to another:

```java
public static int add(int a, int b) {
    return a + b;
}
```

`add(17, 5)` is an expression, like `17 + 5`. It works out to `22`, and you can store it, print it, or use
it in a bigger expression.

## How It Works

**The header.**

```java
public static int add(int a, int b)
```

| part | here | meaning |
|---|---|---|
| return type | `int` | the type of value the method hands back |
| name | `add` | what you call it by; starts with a lower-case letter |
| parameters | `int a, int b` | variables that receive the values passed in |

The method's **signature** is its name and parameter types: `add(int, int)`. `public static` will mean more
later; for now, every method you write starts with it.

**Parameters and arguments.** When you call `add(17, 5)`, the values `17` and `5` are the **arguments**.
They're copied, in order, into the **parameters** `a` and `b`.

**`return` hands a value back and ends the method.** Nothing after a `return` runs.

```java
int total = add(17, 5);                     // total is 22
System.out.println(add(2, 3) * 10);         // 50
int bigger = add(add(1, 2), add(3, 4));     // add(3, 7), which is 10
```

**`void` methods return nothing.** They do something — usually print — and give no value back.

```java
public static void show(int n) {
    System.out.println("n is " + n);
}
```

You call a `void` method as a statement on its own line: `show(4);`. You can't store it or use it in an
expression, because there's nothing to store.

**Calling a static method from another class.** Inside its own class, call `add(2, 3)`. From a different
class, put the class name in front: `Calculator.add(2, 3)` — exactly as you call `Math.sqrt(16)` in the next
lesson.

**Overloading.** Two methods can have the same name if their parameter lists differ. Java picks the one
whose parameters match the arguments:

```java
public static int add(int a, int b)          { return a + b; }
public static double add(double a, double b) { return a + b; }

add(2, 3)        // the int version: 5
add(2.0, 3.0)    // the double version: 5.0
add(2, 3.5)      // the double version: 5.5 (the 2 widens to 2.0)
```

**Primitives are passed by value.** A method gets a copy of each `int`, `double` or `boolean` argument.
Changing the parameter changes the copy, never the caller's variable:

```java
public static void addTen(int n) {
    n = n + 10;              // changes n, the copy
}

int score = 5;
addTen(score);
System.out.println(score);   // 5
```

## Worked Example

What does this print?

```java
public static int half(int n) {
    return n / 2;
}

public static void main(String[] args) {
    int a = half(9);
    System.out.println(a + half(a));
}
```

- `half(9)`: `n` is `9`, and `9 / 2` is `4` (integer division). `a` is `4`.
- `half(a)` is `half(4)`: `n` is a copy of `4`; it returns `2`.
- `a + half(a)` is `4 + 2`. It prints `6`.

The wrong turn is `4.5`: `half` returns an `int`, and `n / 2` is integer division. The return type tells you
the type of the answer before you work anything out.

## Vocabulary

| term | meaning |
|---|---|
| **method** | a named block of code that does one job |
| **header** | the first line of a method: return type, name, parameters |
| **signature** | the method's name and parameter types, e.g. `add(int, int)` |
| **parameter** | a variable in the header that receives a value |
| **argument** | a value passed in a call |
| **return type** | the type of value a method hands back; `void` if none |
| **`return`** | hands a value back to the caller and ends the method |
| **call** | running a method by writing its name with arguments: `add(2, 3)` |
| **overloading** | two or more methods with the same name and different parameter lists |
| **pass by value** | a method receives copies of its arguments, not the caller's variables |

## Common Mistakes

**Printing instead of returning.**

```java
public static int add(int a, int b) {
    System.out.println(a + b);     // shows it — and then doesn't compile: missing return statement
}
```

If the question says "returns", the answer is a `return`. On the free-response section, printing where a
value should be returned costs marks.

**Calling a `void` method as if it gave a value.** `int x = show(3);` gives `incompatible types: void cannot
be converted to int`.

**Expecting a method to change the caller's `int`.** It can't. If a method's job is to work out a new
value, return it, and have the caller store it: `score = addTen(score);`.

**Ignoring the returned value.** `add(2, 3);` on its own line compiles, works out `5` — and throws it away.

**Writing a method inside `main`.** Methods sit side by side inside the class. A method inside another
method won't compile.

## Where This Shows Up

Everywhere from here. FRQ 1 on the exam is two methods to write, each with its header and documentation
given; FRQ 2 is a whole class made of methods; FRQ 3 and FRQ 4 are methods that work through a list or a
grid. On the multiple-choice section, "what does this method return?" is one of the most common question
shapes.

Next lesson, `Math.sqrt` and `Math.random` are static methods in a class someone else wrote: the same calls,
from the other side.

## Key Takeaways

- A method's header gives its return type, name and parameters. Its signature is name plus parameter types.
- `return` hands one value back and ends the method; a `void` method hands nothing back.
- Arguments are copied into parameters. Changing a parameter never changes the caller's variable.
- If the job is to produce a value, return it. Don't print it.
- Overloaded methods share a name; Java picks one by the types of the arguments.

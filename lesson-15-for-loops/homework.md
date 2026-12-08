# Homework — Lesson 15

## 1. FizzBuzz

Write `FizzBuzz.java`. It prints the numbers from 1 to 100, one per line, except:

- for a multiple of 3, print `Fizz` instead of the number;
- for a multiple of 5, print `Buzz`;
- for a multiple of both 3 and 5, print `FizzBuzz`.

Use a `for` loop and one `else-if` chain inside it. Before you run it, write down what the first fifteen lines
should be. Then check them, and check line 30 and line 100 too.

## 2. Bug hunt

Here's someone else's FizzBuzz. It compiles and runs, and it's wrong.

```java
for (int i = 1; i <= 100; i++) {
    if (i % 3 == 0) {
        System.out.println("Fizz");
    } else if (i % 5 == 0) {
        System.out.println("Buzz");
    } else {
        System.out.println(i);
    }
}
```

Without running it: which is the first number it gets wrong, and what does it print instead? How many of the
hundred lines are wrong? Then explain the bug in one sentence, using what you know about `else-if` chains.

## 3. Stretch — FizzBuzz as a while loop

Write `FizzBuzzWhile.java`: the same program with a `while` loop instead of a `for`. Move the three parts of
the header to where they belong. The chain inside doesn't change.

To check they match, run both and compare the output line by line — or, in the terminal:

```
java FizzBuzz > a.txt
java FizzBuzzWhile > b.txt
diff a.txt b.txt
```

If `diff` prints nothing, the two files are the same.

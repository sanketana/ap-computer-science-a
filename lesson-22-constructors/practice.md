# Practice — Constructors

Two projects for when `BankAccount` and `BankTest` work, and there's time left. Take either one.

## Practice Projects

### 1. Draw, fixed

This class is from an older version of the course. It compiles. The first time anyone uses it, it crashes:

```java
public class Draw {
    private String shapeType;
    private int size;

    public Draw(String shapeType, int size) {
        // constructor
    }

    public void drawShape() {
        if (shapeType.equals("line")) {
            // ...
        }
    }
}
```

Before you change anything, say what `new Draw("line", 5).drawShape()` does, and why. Then write your own
`Draw.java` whose constructor does its job, and whose method **returns** the picture instead of printing it:

```java
public String getPicture()    // rows separated by "\n"; "" for a shape it doesn't know
```

It should know three shapes: `"line"` (one row of `size` stars), `"square"` (`size` rows of `size` stars) and
`"triangle"` (rows of 1, 2, … `size` stars). Test it with `System.out.println(new Draw("square", 3).getPicture());`.

**The stretch:** add `"circle"`, where `size` is the radius. For every row `y` from `-size` to `size` and every
column `x` from `-size` to `size`, print `*` if `x * x + y * y <= size * size`, and a space if not.

**Done when:** the line, square and triangle come out right for sizes 1 to 5, an unknown shape returns an empty
String, the picture has no extra blank line at the end, and you can explain the crash in one sentence.

### 2. Math problem

Write `MathProblem.java`: an arithmetic question with two numbers and an operator, `+`, `-`, `*` or `/`. It
has **two** constructors:

```java
public MathProblem()                                  // a random problem
public MathProblem(int left, String operator, int right)   // a given problem
```

and three methods:

```java
public String getProblem()          // e.g. "84 / 7"
public int getAnswer()              // e.g. 12
public boolean checkAnswer(int guess)
```

The random constructor picks an operator at random and two numbers from 1 to 12, using `Math.random()`. A
division must always come out exact and never divide by 0: think about choosing the answer first.

Why two constructors? You can't test a random problem — you don't know what it will be. The second
constructor gives you problems whose answers you know.

**The stretch:** write `MathQuiz.java`: five random problems, the answer to each read with one `Scanner`,
"Right." or the correct answer after each, and a score out of 5 at the end.

**Done when:** `7 + 5`, `7 - 12`, `6 * 9` and `84 / 7` give `12`, `-5`, `54` and `12`; `checkAnswer` is right
both ways; and a loop that makes 10,000 random problems finds no division by 0 and none with a remainder.

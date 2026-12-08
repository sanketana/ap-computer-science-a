# Solutions — Lesson 22 (teacher only)

## 1. A third constructor

`BankAccount.java` after the homework, with the stretch's negative-balance check included (marked
`// stretch`):

```java
// Lesson 22 homework — BankAccount with an account type, a third constructor and (stretch)
// no negative opening balance. Version 1's two constructors are kept; each now sets type too.
// The line to look at: every constructor gives every field a value.

public class BankAccount {
    private String owner;
    private double balance;
    private String type;

    public BankAccount() {
        owner = "Unknown";
        balance = 0.0;
        type = "Savings";
    }

    public BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
        type = "Savings";
        if (this.balance < 0) {          // stretch
            this.balance = 0.0;
        }
    }

    public BankAccount(String owner, double balance, String type) {
        this.owner = owner;
        this.balance = balance;
        this.type = type;
        if (this.balance < 0) {          // stretch
            this.balance = 0.0;
        }
    }

    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    public String getType() {
        return type;
    }

    public static void main(String[] args) {
        BankAccount a = new BankAccount();
        BankAccount b = new BankAccount("Asha", 500.0);
        BankAccount c = new BankAccount("Ravi", 1200.0, "Current");
        BankAccount d = new BankAccount("Meera", -50.0, "Current");
        System.out.println(a.getOwner() + " " + a.getBalance() + " " + a.getType());
        System.out.println(b.getOwner() + " " + b.getBalance() + " " + b.getType());
        System.out.println(c.getOwner() + " " + c.getBalance() + " " + c.getType());
        System.out.println(d.getOwner() + " " + d.getBalance() + " " + d.getType());
    }
}
```
Prints:

```
Unknown 0.0 Savings
Asha 500.0 Savings
Ravi 1200.0 Current
Meera 0.0 Current
```

Run on JDK 21. The answer to "if one forgets `type`": `getType()` returns `null`, the default for a `String`
— and printing it shows the word `null`. A student whose third line reads `Ravi 1200.0 null` set `type` in
the wrong constructor, or shadowed it (`type = type;`).

## 2. The 2026 FRQ 1, under time

The question and its scoring guidelines are College Board material: mark from the official PDF
(<https://apcentral.collegeboard.org/media/pdf/ap26-sg-computer-science-a.pdf>, Question 1), which has a model
solution, an alternate solution and every decision rule. Don't reproduce them in the student's notes. Marking
notes for this course:

- **Part A is a constructor.** A student who writes `return` in it, or prints the username, loses the
  algorithm point. A student who never assigns the instance variable in the case where the requested name is
  available straight away loses it too — check that case first; it's the one most often missed. After
  today's lesson, also check for `username = username;` style shadowing if the student named a local
  variable after the field.
- **The count must start at 1 and go up inside the loop.** Students who start at 0 try a name ending in 0
  first, which the question doesn't ask for; read the decision rules on initialisation before deciding.
- **Part B must not change the instance variable.** A student who shortens `username` itself and returns it
  breaks the postcondition: work on a copy.
- **Check the boundaries around the hyphen.** The character *before* each hyphen goes too. An answer that
  removes only the hyphen, or the character after it, loses the algorithm point.
- **`substring` and `indexOf` throughout** keep every Part B criterion within what this course taught; an
  answer using `split` is also allowed by the guidelines and is lesson 28 material.

Check the student's own marking against the guidelines, criterion by criterion, at the next recap. Where the
student was too generous or too strict, the decision rule they misread goes in the error log too. Record the
timed score, and the untimed one if they finished afterwards. Compare with the lesson 20 WeatherStation
score: this is the second point on the FRQ 1 trend.

## 3. Stretch — no negative opening balance

In the file in section 1: both balance-taking constructors end with

```java
if (this.balance < 0) {
    this.balance = 0.0;
}
```

`new BankAccount("Meera", -50.0, "Current")` reports `0.0`. A student who writes `if (balance < 0) balance =
0.0;` without `this.` changes only the parameter **after** it has been copied, so the field keeps `-50.0` —
worth checking, because it's today's bug again.

Model answer to the question: replacing it with 0 hides a mistake — the person asked for −50 and silently got
0. Better would be to refuse to open the account and tell them why. With the tools so far, a constructor can't
refuse (that needs an exception, which isn't in this course), so a common design is a method that checks the
amount *before* `new` is called. Accept any answer that says the account holder should be told.

## 4. Classwork — `BankAccount.java` version 1 and `BankTest.java` (reference)

```java
// Lesson 22 — BankAccount, version 1 (reference). The anchor project starts here and grows
// through lesson 25: later lessons add to this file, they don't replace it.
// The line to look at: this.owner = owner; — "this.owner" is the field, "owner" the parameter.

public class BankAccount {
    private String owner;
    private double balance;

    /** A new account for nobody yet, with nothing in it. */
    public BankAccount() {
        owner = "Unknown";
        balance = 0.0;
    }

    /** A new account for owner, opened with balance. */
    public BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }

    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    public static void main(String[] args) {
        BankAccount a = new BankAccount("Asha", 500.0);
        System.out.println(a.getOwner() + " " + a.getBalance());
    }
}
```
```java
// Lesson 22 — BankTest (reference). One account from each constructor.

public class BankTest {
    public static void main(String[] args) {
        BankAccount empty = new BankAccount();
        BankAccount asha = new BankAccount("Asha", 500.0);

        System.out.println(empty.getOwner() + ": " + empty.getBalance());
        System.out.println(asha.getOwner() + ": " + asha.getBalance());
    }
}
```
`BankTest` prints `Unknown: 0.0` and `Asha: 500.0`.

The prediction, fixed: `Player`'s constructor becomes

```java
public Player(String name, int score) {
    this.name = name;
    this.score = score;
}
```

and `PredictShadow` prints `Asha` and `12`.

The reflection: delete both constructors and `new BankAccount()` compiles (Java supplies the default
constructor), and `getOwner()` returns `null`. Delete only the no-argument one and `new BankAccount()` no
longer compiles: `constructor BankAccount in class BankAccount cannot be applied to given types`.

## 5. Practice projects

**Draw, fixed**, with the stretch (circle):

```java
// Lesson 22 practice — Draw. The 2024 version's constructor was empty, so every field kept its
// default (null and 0) and the first drawShape crashed. This one's constructor does its job.
// The lines to look at: the constructor, and getPicture returning the picture instead of printing it.

public class Draw {
    private String shapeType;
    private int size;

    public Draw(String shapeType, int size) {
        this.shapeType = shapeType;
        this.size = size;
    }

    /** A line of size stars. */
    private String line() {
        String row = "";
        for (int i = 0; i < size; i++) {
            row += "*";
        }
        return row;
    }

    /** Returns the shape as text, rows separated by "\n"; "" for a shape it doesn't know. */
    public String getPicture() {
        String picture = "";
        if (shapeType.equals("line")) {
            picture = line();
        } else if (shapeType.equals("square")) {
            for (int r = 0; r < size; r++) {
                picture += line();
                if (r < size - 1) {
                    picture += "\n";
                }
            }
        } else if (shapeType.equals("triangle")) {
            for (int r = 1; r <= size; r++) {
                for (int c = 0; c < r; c++) {
                    picture += "*";
                }
                if (r < size) {
                    picture += "\n";
                }
            }
        } else if (shapeType.equals("circle")) {          // stretch
            for (int y = -size; y <= size; y++) {
                String row = "";
                for (int x = -size; x <= size; x++) {
                    if (x * x + y * y <= size * size) {
                        row += "*";
                    } else {
                        row += " ";
                    }
                }
                picture += row;
                if (y < size) {
                    picture += "\n";
                }
            }
        }
        return picture;
    }

    public static void main(String[] args) {
        System.out.println(new Draw("line", 5).getPicture());
        System.out.println(new Draw("square", 3).getPicture());
        System.out.println(new Draw("triangle", 4).getPicture());
        System.out.println("[" + new Draw("hexagon", 4).getPicture() + "]");
        System.out.println(new Draw("circle", 3).getPicture());
    }
}
```
Prints a line of 5, a 3 × 3 square, a 4-row triangle, `[]` for the hexagon, and a radius-3 circle:

```
*****
***
***
***
*
**
***
****
[]
   *   
 ***** 
 ***** 
*******
 ***** 
 ***** 
   *   
```

The crash, in one sentence: the empty constructor never assigns `shapeType`, so it is `null`, and calling
`equals` (or the old `equalsIgnoreCase`) on `null` throws a `NullPointerException`.

**Math problem**, with the stretch (`MathQuiz`):

```java
// Lesson 22 practice — MathProblem. Two constructors: one picks a random problem, one is given
// the problem, which is what makes the class testable.
// The lines to look at: the random constructor never makes a division by 0, and every division
// comes out exact.

public class MathProblem {
    private int left;
    private String operator;
    private int right;

    /** A random problem: +, -, * or /, with numbers from 1 to 12 (division always exact). */
    public MathProblem() {
        int op = (int) (Math.random() * 4);
        left = (int) (Math.random() * 12) + 1;
        right = (int) (Math.random() * 12) + 1;
        if (op == 0) {
            operator = "+";
        } else if (op == 1) {
            operator = "-";
        } else if (op == 2) {
            operator = "*";
        } else {
            operator = "/";
            left = left * right;        // so left / right is a whole number
        }
    }

    /** A given problem. Precondition: operator is "+", "-", "*" or "/"; if "/", right != 0. */
    public MathProblem(int left, String operator, int right) {
        this.left = left;
        this.operator = operator;
        this.right = right;
    }

    public String getProblem() {
        return left + " " + operator + " " + right;
    }

    public int getAnswer() {
        if (operator.equals("+")) {
            return left + right;
        } else if (operator.equals("-")) {
            return left - right;
        } else if (operator.equals("*")) {
            return left * right;
        }
        return left / right;
    }

    public boolean checkAnswer(int guess) {
        return guess == getAnswer();
    }

    public static void main(String[] args) {
        MathProblem a = new MathProblem(7, "+", 5);
        MathProblem b = new MathProblem(7, "-", 12);
        MathProblem c = new MathProblem(6, "*", 9);
        MathProblem d = new MathProblem(84, "/", 7);
        System.out.println(a.getProblem() + " = " + a.getAnswer());
        System.out.println(b.getProblem() + " = " + b.getAnswer());
        System.out.println(c.getProblem() + " = " + c.getAnswer());
        System.out.println(d.getProblem() + " = " + d.getAnswer());
        System.out.println(d.checkAnswer(12) + " " + d.checkAnswer(11));

        int bad = 0;
        for (int i = 0; i < 10000; i++) {
            MathProblem p = new MathProblem();
            if (p.operator.equals("/") && (p.right == 0 || p.left % p.right != 0)) {
                bad++;
            }
        }
        System.out.println("bad divisions in 10000: " + bad);
    }
}
```
Prints `7 + 5 = 12`, `7 - 12 = -5`, `6 * 9 = 54`, `84 / 7 = 12`, `true false`, `bad divisions in 10000: 0`.
The trick for exact division is in the random constructor: pick the divisor and the answer, then make
`left = answer * right`.

```java
// Lesson 22 practice stretch — MathQuiz. Five random problems, one Scanner, a score at the end.

import java.util.Scanner;

public class MathQuiz {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int score = 0;
        for (int q = 1; q <= 5; q++) {
            MathProblem p = new MathProblem();
            System.out.print(q + ") " + p.getProblem() + " = ");
            int guess = in.nextInt();
            if (p.checkAnswer(guess)) {
                score++;
                System.out.println("Right.");
            } else {
                System.out.println("No, it's " + p.getAnswer() + ".");
            }
        }
        System.out.println("Score: " + score + " / 5");
        in.close();
    }
}
```
With the answers `1 2 3 4 5` piped in, every answer is wrong and it ends `Score: 0 / 5`; the problems
differ on each run.

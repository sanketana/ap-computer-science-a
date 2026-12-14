# Solutions — Lesson 39 (teacher only)

## 1. Tower of Hanoi

```java
// Lesson 39 homework — Tower of Hanoi: move n discs from one rod to another, one disc at a time, never
// putting a bigger disc on a smaller one. To move n discs: move the top n - 1 out of the way onto the
// spare rod, move the biggest disc, then move the n - 1 back on top of it. The stretch counts the moves.

public class Hanoi {

    public static void hanoi(int n, String from, String spare, String to) {
        if (n > 0) {
            hanoi(n - 1, from, to, spare);
            System.out.println("Move disc " + n + " from " + from + " to " + to);
            hanoi(n - 1, spare, from, to);
        }
    }

    /** Stretch: how many moves n discs take, without printing them. */
    public static int countMoves(int n) {
        if (n == 0) {
            return 0;
        }
        return 2 * countMoves(n - 1) + 1;
    }

    public static void main(String[] args) {
        hanoi(3, "A", "B", "C");
        System.out.println();
        hanoi(0, "A", "B", "C");
        for (int n = 0; n <= 10; n++) {
            System.out.print(countMoves(n) + " ");
        }
        System.out.println();
    }
}
```

Output, checked on JDK 21:

```
Move disc 1 from A to C
Move disc 2 from A to B
Move disc 1 from C to B
Move disc 3 from A to C
Move disc 1 from B to A
Move disc 2 from B to C
Move disc 1 from A to C

0 1 3 7 15 31 63 127 255 511 1023 
```

The blank line is `main`'s `println()`; the call `hanoi(0, …)` after it prints nothing at all.

**The call tree** (parameters in the order `n, from, spare, to`; calls with `n = 0` do nothing):

```
hanoi(3, A, B, C)
├── hanoi(2, A, C, B)
│   ├── hanoi(1, A, B, C)       prints  Move disc 1 from A to C
│   ├── prints  Move disc 2 from A to B
│   └── hanoi(1, C, A, B)       prints  Move disc 1 from C to B
├── prints  Move disc 3 from A to C
└── hanoi(2, B, A, C)
    ├── hanoi(1, B, C, A)       prints  Move disc 1 from B to A
    ├── prints  Move disc 2 from B to C
    └── hanoi(1, A, B, C)       prints  Move disc 1 from A to C
```

Fifteen calls in all: 7 that print and 8 with `n = 0`. The print comes **between** the two recursive calls, so
each line is printed after everything in the left branch below it. The usual slip is not swapping `spare` and
`to` in the first call: the student's tree then moves disc 1 from A to C and disc 2 from A to C on top of it.

## 2. GCD and LCM

| call | `a` | `b` | `a % b` | returns |
|---|---|---|---|---|
| `gcd(48, 18)` | 48 | 18 | 12 | what `gcd(18, 12)` returns: 6 |
| `gcd(18, 12)` | 18 | 12 | 6 | what `gcd(12, 6)` returns: 6 |
| `gcd(12, 6)` | 12 | 6 | 0 | what `gcd(6, 0)` returns: 6 |
| `gcd(6, 0)` | 6 | 0 | — | base case: 6 |

`gcd(18, 48)` takes one extra call: `18 % 48` is 18, so the first call is `gcd(48, 18)` — the numbers swap
themselves round. (Both traces checked on JDK 21 with a print in each call.) Nothing happens on the way back
up: each frame just passes the answer along.

```java
// Lesson 39 homework — GCD and LCM: Euclid's greatest common divisor, recursively, and the least common
// multiple worked out from it.

public class GcdLcm {

    /** Precondition: a >= 0 and b >= 0. gcd(a, 0) is a. */
    public static int gcd(int a, int b) {
        if (b == 0) {
            return a;
        }
        return gcd(b, a % b);
    }

    /** Precondition: a >= 0 and b >= 0. The LCM of 0 and anything is 0. */
    public static int lcm(int a, int b) {
        if (a == 0 || b == 0) {
            return 0;
        }
        return a / gcd(a, b) * b;
    }

    public static void main(String[] args) {
        System.out.println(gcd(48, 18) + " " + lcm(48, 18));
        System.out.println(gcd(20, 30) + " " + lcm(20, 30));
        System.out.println(gcd(17, 11) + " " + lcm(17, 11));
        System.out.println(gcd(18, 48) + " " + gcd(7, 0) + " " + lcm(0, 0) + " " + lcm(0, 5));
        System.out.println(lcm(50000, 60000));
    }
}
```

Output, checked on JDK 21:

```
6 144
10 60
1 187
6 7 0 0
300000
```

**What goes wrong with the obvious version, `(a * b) / gcd(a, b)`:** `50000 * 60000` is 3,000,000,000, more than
an `int` holds (lesson 4), so it overflows before the division: it returns −129496. Dividing first,
`a / gcd(a, b) * b`, keeps the numbers small; it's exact because the GCD divides `a`. And `lcm(0, 0)` divides by
`gcd(0, 0)`, which is 0: `ArithmeticException: / by zero`. Both were checked on JDK 21, and both are the 2024
version's bugs.

## 3. Stretch — how many moves?

`countMoves` is in `Hanoi.java` above: `2 * countMoves(n - 1) + 1`, with 0 for 0 discs. The counts are 0, 1,
3, 7, 15, … — one less than a power of 2: **2ⁿ − 1**. For 64 discs that's 2⁶⁴ − 1 seconds, about 18.4 billion
billion seconds, or roughly 585 billion years. (It doesn't fit in an `int`; `countMoves(31)` is the last one
that does.)

## 4. Classwork — `TileCounter.java` (reference)

```java
// Lesson 39 — Tile Counter: how many ways can a wall 2 units high and n units long be covered with
// 2 x 1 tiles? The first tile at the left end is either upright (n - 1 left to cover) or one of two
// lying flat, one above the other (n - 2 left). So ways(n) = ways(n - 1) + ways(n - 2).
// countWaysTraced prints every call, indented by how deep it is, and what it returns.

public class TileCounter {
    private static int calls;

    public static int countWays(int n) {
        calls++;
        if (n < 0) {
            return 0;
        }
        if (n <= 1) {
            return 1;
        }
        return countWays(n - 1) + countWays(n - 2);
    }

    public static int countWaysTraced(int n, String indent) {
        System.out.println(indent + "countWays(" + n + ")");
        int result;
        if (n <= 1) {
            result = 1;
        } else {
            result = countWaysTraced(n - 1, indent + "    ") + countWaysTraced(n - 2, indent + "    ");
        }
        System.out.println(indent + "countWays(" + n + ") returns " + result);
        return result;
    }

    public static void main(String[] args) {
        countWaysTraced(4, "");
        System.out.println();
        for (int n = 0; n <= 10; n++) {
            calls = 0;
            int ways = countWays(n);
            System.out.println("n = " + n + ": ways " + ways + ", calls " + calls);
        }
        System.out.println("n = -3: ways " + countWays(-3));
    }
}
```

Output, checked on JDK 21:

```
countWays(4)
    countWays(3)
        countWays(2)
            countWays(1)
            countWays(1) returns 1
            countWays(0)
            countWays(0) returns 1
        countWays(2) returns 2
        countWays(1)
        countWays(1) returns 1
    countWays(3) returns 3
    countWays(2)
        countWays(1)
        countWays(1) returns 1
        countWays(0)
        countWays(0) returns 1
    countWays(2) returns 2
countWays(4) returns 5

n = 0: ways 1, calls 1
n = 1: ways 1, calls 1
n = 2: ways 2, calls 3
n = 3: ways 3, calls 5
n = 4: ways 5, calls 9
n = 5: ways 8, calls 15
n = 6: ways 13, calls 25
n = 7: ways 21, calls 41
n = 8: ways 34, calls 67
n = 9: ways 55, calls 109
n = 10: ways 89, calls 177
n = -3: ways 0
```

On the reflection question: `countWays(10)` asks only 11 different questions (`n` from 0 to 10) but asks most
of them many times — `countWays(2)` alone is called 34 times. Each call doesn't know the others have already
worked it out. The ways follow the pattern 1, 1, 2, 3, 5, 8, … in which each is the sum of the two before; a
loop with two variables computes `countWays(30)` at once, where the recursion makes over two and a half million
calls (2,692,537, checked on JDK 21).

Without the `n <= 1` line, `countWays(1)` calls `countWays(0)` and `countWays(-1)`, which (with the `n < 0`
line) returns 0 — so the method still stops, but every answer is 0: nothing ever returns 1. Without both
lines, it never stops: `StackOverflowError`, as in `PredictNoBase.java`.

## 5. Practice projects

**Permutations (with the stretch):**

```java
// Lesson 39 practice — Permutations: every ordering of the letters of a word. Each letter in turn goes
// first, followed by every ordering of the other letters. The stretch leaves out repeats, for words with
// a letter that appears twice.

import java.util.ArrayList;

public class Permutations {

    public static ArrayList<String> permutations(String word) {
        ArrayList<String> result = new ArrayList<String>();
        if (word.length() <= 1) {
            result.add(word);
            return result;
        }
        for (int i = 0; i < word.length(); i++) {
            String first = word.substring(i, i + 1);
            String rest = word.substring(0, i) + word.substring(i + 1);
            ArrayList<String> restOrders = permutations(rest);
            for (String order : restOrders) {
                result.add(first + order);
            }
        }
        return result;
    }

    /** Stretch: the same orderings, each one only once. */
    public static ArrayList<String> distinctPermutations(String word) {
        ArrayList<String> all = permutations(word);
        ArrayList<String> result = new ArrayList<String>();
        for (String p : all) {
            boolean seen = false;
            for (String q : result) {
                if (q.equals(p)) {
                    seen = true;
                }
            }
            if (!seen) {
                result.add(p);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(permutations("abc"));
        System.out.println(permutations("abcd").size() + " " + permutations("abcde").size());
        System.out.println(permutations("x") + " " + permutations(""));
        System.out.println(permutations("aab") + " -> " + distinctPermutations("aab"));
        System.out.println(distinctPermutations("noon").size() + " " + distinctPermutations("noon"));
    }
}
```

Output, checked on JDK 21:

```
[abc, acb, bac, bca, cab, cba]
24 120
[x] []
[aab, aba, aab, aba, baa, baa] -> [aab, aba, baa]
6 [noon, nono, nnoo, onon, onno, oonn]
```

`permutations("")` returns a list holding one empty String, which prints as `[]`. A word of `n` letters has
n × (n − 1) × … × 1 permutations — `n!`, the factorial from the concepts page — because there are `n` choices for
the first letter, then `n − 1` for the next. `ttt` gives 6 copies of `ttt`, and one distinct permutation.

**Recursion Toolkit (with the stretch):**

```java
// Lesson 39 practice — Recursion Toolkit: small methods with no loops, each a base case and a call on
// something smaller. The stretch writes a number in binary.

public class Toolkit {

    /** The word backwards: the last letter, then the rest reversed. */
    public static String reverse(String s) {
        if (s.length() <= 1) {
            return s;
        }
        return s.substring(s.length() - 1) + reverse(s.substring(0, s.length() - 1));
    }

    /** True if s reads the same both ways: the ends match and the middle is a palindrome. */
    public static boolean isPalindrome(String s) {
        if (s.length() <= 1) {
            return true;
        }
        if (!s.substring(0, 1).equals(s.substring(s.length() - 1))) {
            return false;
        }
        return isPalindrome(s.substring(1, s.length() - 1));
    }

    /** How many times the one-letter String letter appears in s. */
    public static int count(String s, String letter) {
        if (s.length() == 0) {
            return 0;
        }
        int rest = count(s.substring(1), letter);
        if (s.substring(0, 1).equals(letter)) {
            return 1 + rest;
        }
        return rest;
    }

    /** base to the power exp, for exp >= 0. */
    public static int power(int base, int exp) {
        if (exp == 0) {
            return 1;
        }
        return base * power(base, exp - 1);
    }

    /** The sum of data[start] to the end of the array. */
    public static int sum(int[] data, int start) {
        if (start >= data.length) {
            return 0;
        }
        return data[start] + sum(data, start + 1);
    }

    /** Stretch: n >= 0 written in binary. The last digit is n % 2; the digits before it are n / 2 in binary. */
    public static String toBinary(int n) {
        if (n < 2) {
            return "" + n;
        }
        return toBinary(n / 2) + n % 2;
    }

    public static void main(String[] args) {
        System.out.println(reverse("stressed") + " " + reverse("a") + " [" + reverse("") + "]");
        System.out.println(isPalindrome("racecar") + " " + isPalindrome("noon") + " " + isPalindrome("rocket")
                + " " + isPalindrome(""));
        System.out.println(count("banana", "a") + " " + count("banana", "z") + " " + count("", "a"));
        System.out.println(power(2, 10) + " " + power(5, 0) + " " + power(-3, 3));
        int[] marks = {87, 62, 94, 45};
        System.out.println(sum(marks, 0) + " " + sum(marks, 2) + " " + sum(new int[0], 0));
        System.out.println(toBinary(13) + " " + toBinary(0) + " " + toBinary(1) + " " + toBinary(255));
    }
}
```

Output, checked on JDK 21:

```
desserts a []
true true false true
3 0 0
1024 1 -27
288 139 0
1101 0 1 11111111
```

`toBinary` puts the recursive call **before** the last digit: the digits of `n / 2` come first, which is why the
binary digits come out in the right order. Ask the student what 13 gives if the last line is changed to
`return n % 2 + toBinary(n / 2);` — `1011`, the digits backwards (checked on JDK 21). It still compiles, because
an `int` plus a String is a String.

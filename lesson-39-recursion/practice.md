# Practice — Recursion

Two projects for when Tile Counter works and there's time left. Take either one.

## Practice Projects

### 1. Permutations

A **permutation** of a word is its letters in some order: `abc` has six — `abc`, `acb`, `bac`, `bca`, `cab`,
`cba`. Write `Permutations.java` with

```java
public static ArrayList<String> permutations(String word)
```

which returns them all, in a new list. The recursive idea: each letter in turn goes **first**, followed by
every permutation of the **other** letters. For `abc`: `a` followed by each permutation of `bc`, then `b`
followed by each permutation of `ac`, then `c` followed by each permutation of `ab`.

Inside a loop over `i`, the letter is `word.substring(i, i + 1)` and the other letters are
`word.substring(0, i) + word.substring(i + 1)`. The base case is a word of one letter or none: its only
permutation is itself.

Before you run it, work out how many permutations a word of 4 letters has, and one of 5.

**The stretch:** `ttt` has only one permutation, but `permutations("ttt")` gives six copies of it. Write
`distinctPermutations(String word)`, which leaves out repeats: add each permutation to the result only if it
isn't already there, checking with a loop and `equals`.

**Done when:** `permutations("abc")` prints `[abc, acb, bac, bca, cab, cba]`; a 4-letter word gives 24 and a
5-letter word 120; `permutations("x")` is `[x]`; and for the stretch, `aab` gives `[aab, aba, baa]` and `noon`
gives 6.

### 2. Recursion Toolkit

Write `Toolkit.java`: five short methods, each with **no loop** — a base case, and a call on something smaller.

```java
public static String reverse(String s)               // "stressed" -> "desserts"
public static boolean isPalindrome(String s)         // the same both ways: "racecar", "noon"
public static int count(String s, String letter)     // count("banana", "a") is 3
public static int power(int base, int exp)           // power(2, 10) is 1024; exp >= 0
public static int sum(int[] data, int start)         // data[start] + ... + the last element
```

For each one, write the base case first and decide what makes the input smaller: a shorter String, a smaller
exponent, a start index nearer the end. `isPalindrome` has two ways to finish: the ends don't match (false at
once), or the String is too short to have ends (true).

Test each on an ordinary input and on the smallest input there is: the empty String, `exp` of 0, an empty array.

**The stretch:** `public static String toBinary(int n)`, the number written in binary, for `n >= 0`. The last
binary digit of `n` is `n % 2`; the digits before it are `n / 2` written in binary. 13 is `1101`.

**Done when:** `main` shows `desserts`, `true` for `racecar`, `noon` and `""` but `false` for `rocket`, counts of
3 and 0 for `a` and `z` in `banana`, `1024`, `1` for `power(5, 0)`, `-27` for `power(-3, 3)`, `288` for the sum
of `{87, 62, 94, 45}` and `139` from index 2; none of the methods has a loop; and for the stretch, 13, 0, 1 and
255 give `1101`, `0`, `1` and `11111111`.

# Practice — Nested Loops

Two projects for when `NumberPattern.java` draws both triangles, and there's time left. Take either one.

## Practice Projects

### 1. Palindromes inside a word

`"abacdc"` isn't a palindrome, but it has two inside it: `aba` and `cdc`. Write `PalindromeParts.java` with a
method that prints every palindrome of length 2 or more inside a word, and **returns** how many it found:

```java
public static int listPalindromes(String word)
```

The outer loop chooses where a piece starts; the inner loop chooses where it ends. Each piece is
`word.substring(start, end)`, checked with lesson 17's `isPalindrome`. Be careful with `end`: `substring`'s
end is one past the last letter, so it can go up to `word.length()`.

**The stretch:** write `countPieces(String word)`, which returns how many pieces your method checks. Work it
out by hand for `racecar` before you run it.

**Done when:** `"abacdc"` finds `aba` and `cdc`; `"racecar"` finds `racecar`, `aceca` and `cec`; and your
hand count of pieces for `racecar` matches the program.

### 2. The times grid

Print a 10 by 10 multiplication grid with a header row and a header column, every column lined up:

```
       1   2   3 ...
   1   1   2   3 ...
   2   2   4   6 ...
```

Write `pad(int n)`, which **returns** `n` as text padded with spaces on the left to a width of 4. It needs to
know how many digits `n` has; an `else-if` chain will do.

**The stretch:** make the size a constant, and the grid still lines up at 12 by 12 (the products go past 100).

**Done when:** every column lines up, including the 100 in the corner, and changing the size in one place
changes the whole grid.

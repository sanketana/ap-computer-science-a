# Solutions — Lesson 18 (teacher only)

## 1. Pyramid Printer

```java
// Pyramid Printer — a centred pyramid of "* " for a height the user chooses.
// Each row: (height - row) spaces, then row copies of "* ".
// The line to look at: the spaces loop, which counts down as the stars count up.

import java.util.Scanner;

public class Pyramid {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Height: ");
        int height = input.nextInt();

        for (int row = 1; row <= height; row++) {
            for (int s = 1; s <= height - row; s++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= row; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        input.close();
    }
}
```
The table for height 4: spaces 3, 2, 1, 0; stars 1, 2, 3, 4. As expressions: `height - row` spaces and `row`
stars. Run on JDK 21: height 4 prints the pyramid in the homework; 1 prints `* `; 0 prints nothing. (Each row
ends with a trailing space after the last star; that's the 2024 version's shape and fine.)

## 2. Count it

For height 10: 1 + 2 + … + 10 = **55** stars, and 9 + 8 + … + 0 = **45** spaces. The program with counters:

```java
// Pyramid Printer, part 2 — the same pyramid, counting the stars and the spaces in front.
// Each row: (height - row) spaces, then row copies of "* ".
// The line to look at: the spaces loop, which counts down as the stars count up.

import java.util.Scanner;

public class PyramidCount {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Height: ");
        int height = input.nextInt();

        int spaces = 0;
        int stars = 0;
        for (int row = 1; row <= height; row++) {
            for (int s = 1; s <= height - row; s++) {
                System.out.print(" ");
                spaces++;
            }
            for (int j = 1; j <= row; j++) {
                System.out.print("* ");
                stars++;
            }
            System.out.println();
        }
        System.out.println(stars + " stars, " + spaces + " spaces in front");
        input.close();
    }
}
```
With `10`, the last line is `55 stars, 45 spaces in front`; checked on JDK 21.

## 3. Stretch — a hollow square

```java
// Hollow square — stars on the border, spaces inside.
// The line to look at: the condition that says "on the border".

public class HollowSquare {
    public static void main(String[] args) {
        int size = 5;
        for (int row = 1; row <= size; row++) {
            for (int col = 1; col <= size; col++) {
                if (row == 1 || row == size || col == 1 || col == size) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
```
Prints the 5 by 5 border in the homework; checked on JDK 21. With `size` 2 it prints two rows of `**` (every
position is on an edge); with 7, a 7 by 7 border. Writing the condition as one `||` of four comparisons is
lesson 12; a nested `if` is equally right.

## 4. Classwork — `NumberPattern.java` (reference)

```java
// Number Pattern — a triangle of numbers whose height the user chooses.
// Row r prints 1 to r. Then the 2024 starting point: 1 to 9 counted across a 3 by 3 grid.
// The line to look at: j <= row — the inner bound is the outer variable.

import java.util.Scanner;

public class NumberPattern {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Height: ");
        int height = input.nextInt();

        for (int row = 1; row <= height; row++) {
            for (int j = 1; j <= row; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }

        // Part 2: one counter that keeps going across rows.
        int number = 1;
        for (int row = 1; row <= height; row++) {
            for (int j = 1; j <= row; j++) {
                System.out.print(number + " ");
                number++;
            }
            System.out.println();
        }
        input.close();
    }
}
```
Run on JDK 21 with height 4:

```
1
1 2
1 2 3
1 2 3 4
1
2 3
4 5 6
7 8 9 10
```

(each line ends with a space). Height 1 prints `1` twice; height 0 prints nothing. If part 2 looks the same
as part 1, `number` was declared inside the outer loop.

## 5. Practice projects

**Palindromes inside a word** (from the 2024 course's palindromic substrings), with the stretch:

```java
// Palindromes inside a word — every substring of length 2 or more that reads the same backwards.
// Two loops choose a start and an end; lesson 17's isPalindrome checks each piece.
// The line to look at: end <= word.length() — substring's end is one past the last letter.

public class PalindromeParts {
    /** Returns word with its letters in reverse order. */
    public static String reverse(String word) {
        String result = "";
        for (int i = 0; i < word.length(); i++) {
            result = word.substring(i, i + 1) + result;
        }
        return result;
    }

    /** Returns true if word reads the same forwards and backwards. */
    public static boolean isPalindrome(String word) {
        return word.equals(reverse(word));
    }

    /** Prints every palindrome of length 2 or more inside word, and returns how many there are. */
    public static int listPalindromes(String word) {
        int found = 0;
        for (int start = 0; start < word.length(); start++) {
            for (int end = start + 2; end <= word.length(); end++) {
                String piece = word.substring(start, end);
                if (isPalindrome(piece)) {
                    System.out.println(piece);
                    found++;
                }
            }
        }
        return found;
    }

    /** Stretch: returns how many substrings of length 2 or more word has. */
    public static int countPieces(String word) {
        int count = 0;
        for (int start = 0; start < word.length(); start++) {
            for (int end = start + 2; end <= word.length(); end++) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println("found " + listPalindromes("abacdc"));
        System.out.println("found " + listPalindromes("racecar"));
        System.out.println("pieces checked: " + countPieces("racecar"));
    }
}
```
Prints `aba`, `cdc`, `found 2`, then `racecar`, `aceca`, `cec`, `found 3`, then `pieces checked: 21`. Run on
JDK 21. By hand for `racecar` (7 letters): a piece of length 2 or more can start at 0 with 6 possible ends,
at 1 with 5, … at 5 with 1, and at 6 with none: 6 + 5 + 4 + 3 + 2 + 1 = 21. The inner loop starting at
`start + 2` is what leaves out the one-letter pieces (every single letter is trivially a palindrome).

**The times grid**, with the stretch (the size is a constant):

```java
// Times grid — a 10 by 10 multiplication grid with every column lined up.
// The line to look at: the padding, which depends on how many digits the product has.

public class TimesGrid {
    /** Returns n as text, padded with spaces on the left to width 4. Precondition: 0 <= n < 1000. */
    public static String pad(int n) {
        if (n < 10) {
            return "   " + n;
        } else if (n < 100) {
            return "  " + n;
        }
        return " " + n;
    }

    public static final int SIZE = 10;

    public static void main(String[] args) {
        System.out.print("    ");
        for (int col = 1; col <= SIZE; col++) {
            System.out.print(pad(col));
        }
        System.out.println();
        for (int row = 1; row <= SIZE; row++) {
            System.out.print(pad(row));
            for (int col = 1; col <= SIZE; col++) {
                System.out.print(pad(row * col));
            }
            System.out.println();
        }
    }
}
```
Prints the header row `1` to `10` and ten rows, the last ending `100`; every column four characters wide.
Run on JDK 21, and again with `SIZE = 12`: the last row ends `132 144`, still lined up, because `pad` already
handles three digits.

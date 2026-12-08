# Solutions — Lesson 17 (teacher only)

## 1. Count the vowels, 2. Find and replace, 3. Stretch

All three methods in one file:

```java
// Vowel Counter — counts the vowels in a sentence, then replaces one word with another.
// The line to look at: "aeiou".indexOf(letter) — is this letter one of the five?

public class VowelCounter {
    /** Returns how many of a, e, i, o, u (lower case) are in s. */
    public static int countVowels(String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            String letter = s.substring(i, i + 1);
            if ("aeiou".indexOf(letter) != -1) {
                count++;
            }
        }
        return count;
    }

    /** Returns s with every appearance of target replaced by replacement.
     *  Precondition: target is not empty. */
    public static String replaceAll(String s, String target, String replacement) {
        String result = "";
        int i = 0;
        while (i < s.length()) {
            if (i + target.length() <= s.length()
                    && s.substring(i, i + target.length()).equals(target)) {
                result += replacement;
                i += target.length();
            } else {
                result += s.substring(i, i + 1);
                i++;
            }
        }
        return result;
    }

    /** Stretch: returns how many times target appears in s, overlaps included. */
    public static int countOverlapping(String s, String target) {
        int count = 0;
        for (int i = 0; i + target.length() <= s.length(); i++) {
            if (s.substring(i, i + target.length()).equals(target)) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(countVowels("the quick brown fox jumps over the lazy dog"));
        System.out.println(countVowels("rhythm"));
        System.out.println(countVowels(""));
        System.out.println(replaceAll("the cat sat on the cat mat", "cat", "dog"));
        System.out.println(replaceAll("no match here", "cat", "dog"));
        System.out.println(replaceAll("aaaa", "aa", "b"));
        System.out.println(countOverlapping("aaaa", "aa"));
        System.out.println(countOverlapping("banana", "ana"));
    }
}
```
Prints, on JDK 21:

```
11
0
0
the dog sat on the dog mat
no match here
bb
3
2
```

The pangram has 11 lower-case vowels; `"rhythm"` has none (`y` isn't on the list); `""` runs the loop zero
times. The `i + target.length() <= s.length() &&` guard in `replaceAll` is what stops the crash near the end:
it short-circuits before `substring` is called. `replaceAll("aaaa", "aa", "b")` gives `bb` because after a
match the loop jumps past the whole target, so the overlapping match at position 1 is never looked at; the
stretch's count moves on by one each time, so it sees all three.

## 4. Classwork — `Palindrome.java` (reference)

```java
// Palindrome Checker — reverse a word by building a new String, then compare with equals.
// The line to look at: equals. The 2024 version used ==, and never found a palindrome.

import java.util.Scanner;

public class Palindrome {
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

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("A word: ");
        String word = input.nextLine();
        System.out.println("Reversed: " + reverse(word));
        if (isPalindrome(word)) {
            System.out.println(word + " is a palindrome.");
        } else {
            System.out.println(word + " is not a palindrome.");
        }
        input.close();
    }
}
```
Run on JDK 21: `racecar` and `level` are palindromes; `code` reverses to `edoc` and isn't; `a` is; the empty
line reverses to the empty String and is reported as a palindrome — reasonable (it reads the same both ways),
and the reflection question. With `==` in place of `equals`, `racecar` is reported as not a palindrome: the
2024 bug.

## 5. Practice projects

**Word count** (from the 2024 course's word counter), with the stretch:

```java
// Word count — counts the words in a line, however many spaces sit between them.
// A word starts wherever a letter that isn't a space follows a space (or the start).
// The line to look at: the check on the previous character.

public class WordCount {
    /** Returns the number of words in s; words are separated by one or more spaces. */
    public static int countWords(String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            boolean isSpace = s.substring(i, i + 1).equals(" ");
            boolean afterSpace = i == 0 || s.substring(i - 1, i).equals(" ");
            if (!isSpace && afterSpace) {
                count++;
            }
        }
        return count;
    }

    /** Stretch: returns the longest word in s (the first, if there's a tie). Precondition: s has a word. */
    public static String longestWord(String s) {
        String longest = "";
        String current = "";
        for (int i = 0; i < s.length(); i++) {
            String letter = s.substring(i, i + 1);
            if (letter.equals(" ")) {
                current = "";
            } else {
                current += letter;
                if (current.length() > longest.length()) {
                    longest = current;
                }
            }
        }
        return longest;
    }

    public static void main(String[] args) {
        System.out.println(countWords("the exam is in May"));
        System.out.println(countWords("  lots   of    spaces  "));
        System.out.println(countWords(""));
        System.out.println(countWords("one"));
        System.out.println(longestWord("the exam is in May"));
        System.out.println(longestWord("  lots   of    spaces  "));
    }
}
```
Prints `5`, `3`, `0`, `1`, `exam`, `spaces`. Run on JDK 21. The `i == 0 ||` short-circuits before
`substring(i - 1, i)` could be asked for index -1.

**Hangman** (from the 2024 course's Hangman), with the stretch:

```java
// Hangman — guess the letters of a secret word; six wrong guesses and you lose.
// A letter already found counts as neither right nor wrong (the 2024 version counted it as a miss).
// The line to look at: the loop condition — still letters to find, and misses left.

import java.util.Scanner;

public class Hangman {
    public static final int MAX_MISSES = 6;

    /** Returns word with every letter not in guessed shown as "*". */
    public static String mask(String word, String guessed) {
        String shown = "";
        for (int i = 0; i < word.length(); i++) {
            String letter = word.substring(i, i + 1);
            if (guessed.indexOf(letter) != -1) {
                shown += letter;
            } else {
                shown += "*";
            }
        }
        return shown;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String secret = "planet";
        String guessed = "";
        int misses = 0;

        while (mask(secret, guessed).indexOf("*") != -1 && misses < MAX_MISSES) {
            System.out.println(mask(secret, guessed) + "   misses: " + misses);
            System.out.print("Letter: ");
            String letter = input.nextLine().substring(0, 1);

            if (guessed.indexOf(letter) != -1) {
                System.out.println("You already tried " + letter + ".");
            } else {
                guessed += letter;
                if (secret.indexOf(letter) == -1) {
                    misses++;
                }
            }
        }

        if (misses < MAX_MISSES) {
            System.out.println("You got it: " + secret);
        } else {
            System.out.println("Out of guesses. The word was " + secret);
        }
        input.close();
    }
}
```
Run on JDK 21 with the letters `a e a z p l n t`: the second `a` prints `You already tried a.` and costs
nothing, `z` is the one miss, and the game ends `You got it: planet`. Six wrong letters (`q w x y z k`) end
`Out of guesses. The word was planet`. Precondition worth stating: the player types at least one character
per line, or `substring(0, 1)` crashes.

**Title case** (from the 2024 course's capitaliser), with the stretch:

```java
// Title Case — capitalises the first letter of every word, using only String methods on the
// exam: find the letter's position in the lower-case alphabet, take the same position in the upper.
// The line to look at: LOWER.indexOf(letter).

public class TitleCase {
    public static final String LOWER = "abcdefghijklmnopqrstuvwxyz";
    public static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

    /** Returns letter in upper case if it is a lower-case letter; otherwise returns it unchanged.
     *  Precondition: letter.length() == 1 */
    public static String toUpper(String letter) {
        int pos = LOWER.indexOf(letter);
        if (pos == -1) {
            return letter;
        }
        return UPPER.substring(pos, pos + 1);
    }

    /** Returns s with the first letter of every word in upper case. */
    public static String titleCase(String s) {
        String result = "";
        for (int i = 0; i < s.length(); i++) {
            String letter = s.substring(i, i + 1);
            if (i == 0 || s.substring(i - 1, i).equals(" ")) {
                result += toUpper(letter);
            } else {
                result += letter;
            }
        }
        return result;
    }

    /** Stretch: returns how many times a word is immediately repeated, as in "the the". */
    public static int repeatedPairs(String s) {
        int count = 0;
        String previous = "";
        String current = "";
        for (int i = 0; i <= s.length(); i++) {
            if (i == s.length() || s.substring(i, i + 1).equals(" ")) {
                if (current.length() > 0) {
                    if (current.equals(previous)) {
                        count++;
                    }
                    previous = current;
                }
                current = "";
            } else {
                current += s.substring(i, i + 1);
            }
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(titleCase("the exam is in may"));
        System.out.println(titleCase("a b c"));
        System.out.println(titleCase("3 blind mice"));
        System.out.println(repeatedPairs("it was the the best of of times"));
        System.out.println(repeatedPairs("no repeats here"));
        System.out.println(repeatedPairs("go go go"));
    }
}
```
Prints `The Exam Is In May`, `A B C`, `3 Blind Mice`, then `2`, `0`, `2`. Run on JDK 21. In
`repeatedPairs`, the loop runs to `i <= s.length()` on purpose: the extra pass, guarded by
`i == s.length() ||`, finishes the last word without calling `substring` out of range. It's the one place a
`<=` is right, and worth pointing out because of the lesson's prediction.

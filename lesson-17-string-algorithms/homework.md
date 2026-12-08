# Homework — Lesson 17

## 1. Count the vowels

Write `VowelCounter.java` with a method that **returns** how many vowels (`a`, `e`, `i`, `o`, `u`, lower case
only) a String has:

```java
public static int countVowels(String s)
```

Use `"aeiou".indexOf(letter)` to decide whether a letter is a vowel. Before you run it, count by hand for
`"the quick brown fox jumps over the lazy dog"`, and say what it should return for `"rhythm"` and for `""`.

## 2. Find and replace

Add a second method to the same file:

```java
/** Returns s with every appearance of target replaced by replacement. Precondition: target is not empty. */
public static String replaceAll(String s, String target, String replacement)
```

It builds a new String: wherever `target` starts, add `replacement` and jump past `target`; otherwise add one
letter and move on. Test it:

| call | should return |
|---|---|
| `replaceAll("the cat sat on the cat mat", "cat", "dog")` | `the dog sat on the dog mat` |
| `replaceAll("no match here", "cat", "dog")` | `no match here` |
| `replaceAll("aaaa", "aa", "b")` | ? — work it out first |

Watch the end of the String: checking for `"cat"` at the last two positions mustn't crash.

## 3. Stretch — overlapping matches

How many times does `"aa"` appear in `"aaaa"`? If matches may overlap, the answer is 3: positions 0, 1 and 2.
Write `countOverlapping(String s, String target)` that counts them that way, and check it also finds `"ana"`
twice in `"banana"`.

Then explain in one sentence why `replaceAll("aaaa", "aa", "b")` gives `bb` and not three replacements.

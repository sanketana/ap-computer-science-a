# String Methods

## The Idea

A `String` is an object, and like any object it has methods. You've used one already — Strings can be
joined with `+` — but the methods let you measure a String, cut pieces out of it, and search it.

Every String method works with **indexes**: the position of each character, counted from **0**.

```
  C   O   M   P   U   T   E   R
  0   1   2   3   4   5   6   7
```

`"COMPUTER"` has 8 characters, numbered 0 to 7. Almost every String mistake is an off-by-one at one end
of that range. Write the numbers under the letters first and most of them disappear.

## How It Works

**The methods on the Java Quick Reference.**

| method | returns | `"COMPUTER"` example | value |
|---|---|---|---|
| `length()` | the number of characters | `word.length()` | `8` |
| `substring(a, b)` | the characters from index `a` up to but not including `b` | `word.substring(2, 5)` | `"MPU"` |
| `substring(a)` | the characters from index `a` to the end | `word.substring(5)` | `"TER"` |
| `indexOf(str)` | the index where `str` first appears, or `-1` | `word.indexOf("P")` | `3` |
| `equals(other)` | `true` if the two Strings have the same characters | `word.equals("COMPUTER")` | `true` |
| `compareTo(other)` | negative, zero or positive, by alphabetical order | `"car".compareTo("cat")` | negative |

**`substring` stops before its end index.** `substring(2, 5)` takes indexes 2, 3 and 4 — `5 - 2`, three
characters. The end index may be as large as `length()`, but no larger:

```java
"COMPUTER".substring(8)       // "" — an empty String, no error
"COMPUTER".substring(2, 9)    // StringIndexOutOfBoundsException: begin 2, end 9, length 8
```

Two useful shapes: `s.substring(0, 1)` is the first character; `s.substring(s.length() - 1)` is the last.

**`indexOf` returns `-1` when there's nothing to find.** `-1` can't be an index, so it means "not there".

```java
"COMPUTER".indexOf("Z")       // -1
"COMPUTER".indexOf("PUT")     // 3 — where the match starts
```

**Strings are immutable.** No String method changes the String it's called on. Methods like `substring`
return a **new** String:

```java
String word = "hello";
word.substring(1);               // works out "ello" — and throws it away
System.out.println(word);        // hello
word = word.substring(1);        // keep the result by storing it
```

**Compare Strings with `equals`, not `==`.** From lesson 8: `==` on objects asks whether two references
point at the same object. Two Strings with the same letters can be different objects:

```java
String a = "cat";
String b = new String("cat");
a.equals(b)     // true  — same characters
a == b          // false — different objects
```

**`compareTo` puts Strings in order.** `a.compareTo(b)` is negative if `a` comes first, zero if they're
equal, and positive if `a` comes after. It compares character by character: `"car"` before `"cat"`
because `r` comes before `t`. Capitals come before all lower-case letters, so `"Zoo"` comes before
`"apple"`.

**`+` with Strings.** `+` joins Strings, and turns numbers into text when one side is a String. It works
left to right:

```java
"1" + 2 + 3       // "123"  — "1" + 2 is "12", then "12" + 3
1 + 2 + "3"       // "33"   — 1 + 2 is 3, then 3 + "3"
"1" + (2 + 3)     // "15"   — brackets first
```

## Worked Example

Build a username from `"Asha Rao"`: first initial, then surname, then the length of the full name.

```java
String fullName = "Asha Rao";
int space = fullName.indexOf(" ");                 // 4
String initial = fullName.substring(0, 1);         // "A"
String surname = fullName.substring(space + 1);    // substring(5): "Rao"
String username = initial + surname + fullName.length();
System.out.println(username);                      // ARao8
```

```
  A   s   h   a   _   R   a   o
  0   1   2   3   4   5   6   7
```

- The surname starts one after the space, at `space + 1`. Using `substring(space)` would give `" Rao"`,
  with the space.
- `fullName.length()` is `8`: the space counts as a character.
- The wrong turn: a name with no space. `indexOf(" ")` is `-1`, `space + 1` is `0`, and the "surname" is the
  whole name — `Asha` becomes `AAsha4`. No crash, just a wrong answer, which is worse.

## Vocabulary

| term | meaning |
|---|---|
| **index** | the position of a character, counted from 0 |
| **immutable** | can't be changed after it's made; Strings are immutable |
| **substring** | a part of a String, cut out with `substring(a, b)` or `substring(a)` |
| **concatenation** | joining Strings with `+` |
| **empty String** | `""` — a String with length 0 |
| **`StringIndexOutOfBoundsException`** | the crash when an index is below 0 or past the end |

## Common Mistakes

**Including the end index.** `"COMPUTER".substring(2, 5)` is `"MPU"`, not `"MPUT"`. It stops before 5.

**Counting from 1.** The first character is index 0; the last is `length() - 1`.

**Going past the end.** `substring(2, 9)` on an 8-character String throws
`StringIndexOutOfBoundsException: begin 2, end 9, length 8`. The message tells you exactly which index was
wrong and how long the String was.

**Forgetting to store the result.** `name.substring(1);` changes nothing. Strings are immutable; write
`name = name.substring(1);`.

**Comparing with `==`.** Use `a.equals(b)`. `==` can say `false` for two Strings with the same letters.

**Not checking for `-1`.** If `indexOf` finds nothing, everything you compute from its answer is wrong.

## Where This Shows Up

FRQ 1 Part B always calls String methods: finding a word with `indexOf`, cutting with `substring`,
comparing with `equals`. On the multiple-choice section, String questions test exactly the edges on this
page — the end of `substring`, `-1`, and `equals` against `==`.

Lesson 17 puts these methods inside loops: reversing a String, counting a letter, checking for a
palindrome — all built from `substring(i, i + 1)`, one character at a time.

## Key Takeaways

- Indexes run from 0 to `length() - 1`.
- `substring(a, b)` gives the `b - a` characters from `a` up to but not including `b`; `substring(a)` runs
  to the end.
- `indexOf` gives the first position of a match, or `-1` if there isn't one.
- Strings are immutable: methods return new Strings, so store the result.
- Compare Strings with `equals`. `compareTo` gives negative, zero or positive.

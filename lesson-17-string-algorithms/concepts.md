# String Algorithms

## The Idea

A String is a row of characters, numbered from 0. Last lesson's algorithms — count, sum, find, build — work
just as well along that row as they do on numbers: a `for` loop visits each position, and
`substring(i, i + 1)` picks out the letter there.

```java
String word = "code";
for (int i = 0; i < word.length(); i++) {
    System.out.println(word.substring(i, i + 1));    // c, o, d, e
}
```

That loop is the skeleton of most String answers on the exam. The exam's Java has no other way to get at one
character: everything is `substring`, `indexOf`, `length` and `equals`.

## How It Works

**The boundary.** A String of length 4 has indexes 0, 1, 2 and 3. The loop must stop **before**
`length()`, so its condition is `i < word.length()`. With `<=`, the last pass asks for `substring(4, 5)` and
the program crashes with `StringIndexOutOfBoundsException`.

If the loop looks at **two** characters at a time, `substring(i, i + 2)`, it has to stop one earlier:
`i < word.length() - 1`, or, the same thing, `i + 2 <= word.length()`.

**Counting.** Look at each letter (or each piece) and count the ones that match. Compare with `equals`:

```java
int count = 0;
for (int i = 0; i < s.length(); i++) {
    if (s.substring(i, i + 1).equals("o")) {
        count++;
    }
}
```

To ask "is this letter one of several?", search for it in a String of the ones you want:
`"aeiou".indexOf(letter) != -1` is true for a vowel.

**Building a new String.** Start from the empty String `""` and add to it. Where you add decides what you
get:

```java
String copy = "";
String backwards = "";
for (int i = 0; i < word.length(); i++) {
    String letter = word.substring(i, i + 1);
    copy = copy + letter;              // letter on the right: c, co, cod, code
    backwards = letter + backwards;    // letter on the left:  c, oc, doc, edoc
}
```

Strings can't be changed (lesson 9). `copy = copy + letter` builds a new String and points `copy` at it.

**Find and replace.** Walk along the String. Wherever the target starts, add the replacement and jump past
the target; otherwise add one letter and move on by one:

```java
String result = "";
int i = 0;
while (i < s.length()) {
    if (i + target.length() <= s.length() && s.substring(i, i + target.length()).equals(target)) {
        result += replacement;
        i += target.length();
    } else {
        result += s.substring(i, i + 1);
        i++;
    }
}
```

The `&&` guard stops `substring` running off the end, short-circuiting just as in lesson 12.

**Comparing what you built.** A String built with `+` is a new object. Compare it with `equals`, never with
`==` (lesson 13).

## Worked Example

Is `"level"` a palindrome — does it read the same backwards?

```java
public static String reverse(String word) {
    String result = "";
    for (int i = 0; i < word.length(); i++) {
        result = word.substring(i, i + 1) + result;
    }
    return result;
}
```

| `i` | letter | `result` after the pass |
|---|---|---|
| 0 | `l` | `l` |
| 1 | `e` | `el` |
| 2 | `v` | `vel` |
| 3 | `e` | `evel` |
| 4 | `l` | `level` |

The loop stops when `i` is 5, which is `length()`. `"level".equals(reverse("level"))` is `true`, so it's a
palindrome.

`"level" == reverse("level")` is `false`: same letters, different objects. A palindrome checker written with
`==` never finds a palindrome at all.

## Vocabulary

| term | meaning |
|---|---|
| **traverse** | visit every character of a String, in order |
| **index** | a character's position; the first is 0, the last is `length() - 1` |
| **`substring(i, i + 1)`** | the one-letter String at index `i` |
| **empty String** | `""`, a String with no characters; `length()` is 0 |
| **build** | make a new String by adding pieces to one that starts as `""` |
| **palindrome** | a word that reads the same forwards and backwards, like `level` |
| **`StringIndexOutOfBoundsException`** | the crash when `substring` asks for a position the String doesn't have |

## Common Mistakes

**Going one past the end.**

```java
for (int i = 0; i <= s.length(); i++)     // crashes on the last pass
for (int i = 0; i < s.length(); i++)      // right
```

The crash message tells you which: `begin 4, end 5, length 4` means you asked for index 4 of a four-letter
String.

**A wider window with the same bound.** `substring(i, i + 2)` with `i < s.length()` crashes on the last pass.
Stop at `i < s.length() - 1`.

**Starting the new String inside the loop.** `String result = "";` inside the body resets it every pass, and
the method returns one letter (or can't see `result` at all).

**Comparing with `==`.** It compiles and returns `false` for every String you built. Use `equals`.

**Forgetting the empty String.** A loop over `""` runs zero times. Decide whether that's the right answer —
`reverse("")` is `""`, which is fine; dividing by `length()` is not.

## Where This Shows Up

FRQ 1 Part B is almost always a method that walks through a String, and its scoring guidelines check the
loop's bounds, that `substring` is called correctly, and that the result is built and returned rather than
printed. On the multiple-choice section, expect loops over Strings with a question about what they print —
including the ones that crash on the last pass.

Next lesson puts one loop inside another; lesson 18's practice finds every palindrome hiding inside a word.

## Key Takeaways

- Indexes run from 0 to `length() - 1`; a one-letter loop stops at `i < s.length()`.
- `s.substring(i, i + 1)` is the letter at `i`. A wider window needs an earlier stop.
- Count with `equals`; test for "one of these" with `indexOf`.
- Build a new String from `""`: letter on the right copies, letter on the left reverses.
- Compare Strings you built with `equals`, never `==`.

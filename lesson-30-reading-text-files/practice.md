# Practice — Reading Text Files

Two projects for when the Marks File Analyser works and there's time left. Take either one.

## Practice Projects

### 1. IP Address Verifier

An IPv4 address is four numbers separated by dots, like `192.168.1.10`. It's **valid** when it has exactly four
parts, and every part is 1 to 3 digits, between 0 and 255, with no leading zero (`0` is fine, `01` isn't).

Copy `assets/addresses.txt` next to your program. Write `IPVerifier.java` that reads every address in the file
and prints it with `true` or `false`, using:

```java
public static boolean allDigits(String s)      // every character is 0 to 9; use "0123456789".indexOf
public static boolean isValidPart(String part)
public static boolean isValid(String ip)
```

Split on dots with `ip.split("\\.")`, not `split(".")`: try the second one first and print the array's length
to see why.

**The stretch:** add `isPrivate(String ip)`: true for a valid address in one of the private ranges —
`10.x.x.x`, `172.16.x.x` to `172.31.x.x`, or `192.168.x.x`. Print each address as `private`, `public` or
`invalid`. Then find the address in the file that `split` lets through when it shouldn't, and fix it.

**Done when:** of the 13 addresses in the file, exactly `192.168.1.10`, `10.0.0.255`, `172.16.40.2`, `8.8.8.8`,
`0.0.0.0` and `172.32.0.1` are valid; and for the stretch, the first three of those are private and
`172.32.0.1` is public.

### 2. Reverse Words

Write `reverseWords(String text, String sep, String joiner)`, which returns the words of `text` in reverse
order: split on `sep`, and put `joiner` between the words.

```java
reverseWords("i.like.this.program.very.much", "\\.", ".")   // "much.very.program.this.like.i"
reverseWords("", "\\.", ".")                                 // ""
```

Then copy `assets/sentences.txt` next to your program, and print every line of it with its words reversed.

**The stretch:** write `reverseSentence(String sentence)`. If the sentence ends with `.`, `!` or `?`, that mark
stays at the end: `"I like this program."` becomes `"program this like I."` and `"Is it raining?"` becomes
`"raining it Is?"`. A sentence without an end mark is just reversed; an empty one stays empty.

**Done when:** both example calls return the values in the comments; every line of `sentences.txt` prints
reversed, starting `much very program this like I`; and for the stretch, the four sentences above give the
results described, with no exception on the empty one.

# Practice — String Algorithms

Three projects for when `Palindrome.java` works on every test word, and there's time left. Take any one.

## Practice Projects

### 1. Word count

Write `WordCount.java` with a method that returns how many words a line has:

```java
public static int countWords(String s)
```

Words are separated by spaces — but there may be more than one space between words, and spaces at the start
or end. The trick: a word starts wherever there's a letter that isn't a space, and the character before it
is a space (or there's no character before it).

**The stretch:** write `longestWord(String s)`, which returns the longest word (the first one, if two tie).
Build the current word letter by letter, and start it again at every space.

**Done when:** `"the exam is in May"` has `5` words, `"  lots   of    spaces  "` has `3`, `""` has `0`,
and the longest words are `exam` and `spaces`.

### 2. Hangman

Write `Hangman.java`. The secret word is fixed in the code. The player sees it as stars, `******`, and types
one letter at a time:

- A right letter shows up in every place it appears.
- A wrong letter is a miss. Six misses and the game is lost.
- A letter you've already tried is neither: the program says so and lets you go again.

Write a method `mask(String word, String guessed)` that **returns** the word with every letter not in
`guessed` shown as `*`. Keep the letters tried so far in one String, and use `indexOf` on it.

**The stretch:** the loop condition does all the deciding — the game goes on while the mask still has a `*`
**and** there are misses left. No `break`.

**Done when:** a game where you guess every letter of `planet` is won, a game of six wrong letters is lost,
and guessing `a` twice costs nothing.

### 3. Title case

Write `TitleCase.java` with `titleCase(String s)`, which returns `s` with the first letter of every word in
capitals: `"the exam is in may"` becomes `"The Exam Is In May"`.

There's no `toUpperCase` on the exam, so make your own. Keep two constants, `"abcdefghijklmnopqrstuvwxyz"`
and `"ABCDEFGHIJKLMNOPQRSTUVWXYZ"`. To capitalise a letter, find its position in the first and take the
letter at the same position in the second. A letter that isn't in the first (a digit, say) stays as it is.

**The stretch:** write `repeatedPairs(String s)`, which counts how many times a word is immediately repeated,
as in `"it was the the best of of times"` — that's 2.

**Done when:** `"a b c"` gives `"A B C"`, `"3 blind mice"` gives `"3 Blind Mice"`, and `repeatedPairs` gives
`2` for the sentence above and `0` for `"no repeats here"`.

# Practice — String Methods

Two projects for when `UsernameGenerator.java` works and there's time left. Take either one.

## Practice Projects

### 1. Three initials

Write `Initials.java`. It reads a three-part name — `Asha Devi Rao` — and prints the three initials:
`ADR`.

**The stretch:** `indexOf` only finds the *first* space. Find the second one anyway: cut the name after the
first space, then search what's left. No loops, no other methods than the ones in this lesson.

**Done when:** `Asha Devi Rao` gives `ADR`, `Li Mei Chen` gives `LMC`, and you've traced the indexes for
one of them on paper.

### 2. The word censor

Write `Censor.java`. It has a sentence and a word, and prints the sentence with the first time the word
appears replaced by stars of the same length:

```
the exam is hard   ->   the exam is ****
```

**The stretch:** you can't build a row of stars with a loop yet. Start from a long String of stars and cut
exactly the right number from it with `substring` and `length()`.

**Done when:** it works when the word is at the start, the middle and the end of the sentence, and you can
say what happens if the word isn't in the sentence at all.

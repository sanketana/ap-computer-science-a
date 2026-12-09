# Homework — Lesson 30

## 1. Word Counter

Copy `assets/poem.txt` into the folder where you'll write `WordCounter.java`. Write a program that reads the
whole file and prints how many lines and how many words it has:

```
11 lines, 72 words
```

- Read the file line by line with a `hasNext()` loop and `nextLine()`.
- Count the words in each line with a method that **returns** the count:
  `public static int wordsIn(String line)`. Split the line on spaces with `split(" ")`.
- Blank lines count as lines but have no words. Check what `"".split(" ")` gives you before you trust it —
  print its `length`.

Before you run it, count the lines of `poem.txt` by eye. Then run it and check.

## 2. Who should see it?

`marks.txt` from class has every student's name next to their mark. Write three or four sentences: who should
be able to open this file, and why? If a teacher wanted to share the class's results with the whole class,
what would you change about the file first — and is there anything the shared version could still give away
about one student?

## 3. Stretch — the longest word

Add the **longest word** in the poem to your program's report, with its length:

```
Longest word: dictionaries (12 letters)
```

A word with punctuation stuck to its end, like `rivers,` or `bread,`, shouldn't count the punctuation. Write
`public static String trimEnd(String word)`, which removes any of `. , ; : ! ?` from the end of a word (there
might be more than one), and use it before comparing lengths. If two words tie, keep the first one.

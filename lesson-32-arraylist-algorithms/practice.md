# Practice — ArrayList Traversal and Algorithms

Two projects for when the Student Roster works and there's time left. Take either one.

## Practice Projects

### 1. School Gradebook

A list of objects, each holding a list of its own. Write two classes, one per file.

`Pupil.java`: a pupil has a name and an `ArrayList<Integer>` of grades, which starts empty.

```java
public Pupil(String name)
public String getName()
public void addGrade(int grade)
public int getGradeCount()
public double getAverage()     // 0.0 if there are no grades yet
```

`School.java`: a school has an `ArrayList<Pupil>`.

```java
public void addPupil(String name)
public boolean addGrade(String name, int grade)   // false if there's no pupil with that name
public double averageOf(String name)              // -1.0 if there's no pupil with that name
```

Write a private helper that finds a pupil by name, or returns `null`, and use it in both methods. In `main`,
add Asha, Ravi, Meera and Kabir; give Asha 80 and 91, Meera 88, and try to give Sam 70.

**The stretch:** add `public Pupil topPupil()`, the pupil with the highest average among those who have at
least one grade (`null` if nobody has), and `public int removeUngraded()`, which removes every pupil with no
grades and returns how many went.

**Done when:** the four `addGrade` calls return `true true true false`; `averageOf` gives `85.5` for Asha,
`0.0` for Ravi and `-1.0` for Sam; and for the stretch, the top pupil is Meera, `removeUngraded` returns `2`,
and `topPupil` on an empty school returns `null`.

### 2. Word Filter

Write `WordFilter.java` for a list of lower-case words:

```java
public static ArrayList<String> startingWith(ArrayList<String> words, String letter)   // a new list
public static ArrayList<String> longerThan(ArrayList<String> words, int n)              // a new list
public static int removeShorterThan(ArrayList<String> words, int n)                     // changes words
```

The first two filter into new lists and leave `words` alone; the third removes from `words` itself and
returns how many it removed. Use a forward loop for the third, and make it correct. Test with

```
apple, an, banana, avocado, kiwi, a, fig, apricot, cherry, bean
```

**The stretch:** `public static int[] countByFirstLetter(ArrayList<String> words)` returns 26 counts, one for
each letter of the alphabet. Find each word's letter with `"abcdefghijklmnopqrstuvwxyz".indexOf(...)`. Print
only the letters that have a count.

**Done when:** `startingWith(words, "a")` is `[apple, an, avocado, a, apricot]`; `longerThan(words, 5)` is
`[banana, avocado, apricot, cherry]`; `removeShorterThan(words, 4)` returns `3` and leaves seven words, with
`an`, `a` and `fig` gone; and for the stretch, the counts print `a=5 b=2 c=1 f=1 k=1`.

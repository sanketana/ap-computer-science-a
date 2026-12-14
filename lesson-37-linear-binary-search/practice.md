# Practice — Linear and Binary Search

Two projects for when the Search Comparer works and there's time left. Take either one.

## Practice Projects

### 1. Guess the Number

Turn the tables: **you** think of a whole number from 1 to 100, and the program finds it by binary search.
Write `GuessNumber.java`. Each turn, it guesses the middle of the numbers that are still possible and asks:

```
Guess 1: is it 50? (higher / lower / yes) lower
Guess 2: is it 25? (higher / lower / yes) higher
Guess 3: is it 37? (higher / lower / yes) yes
Got it in 3.
```

Keep `low` and `high` for the smallest and largest numbers still possible. "higher" means the number is
bigger than the guess, so `low = guess + 1`; "lower" means `high = guess - 1`. Read each answer with
`nextLine()`, compare it with `equals`, and if it's none of the three words, ask again without counting the
guess.

Before you run it, work out how many guesses it could ever need. Then test the worst case you predicted.

**The stretch:** catch a cheat. If the player changes their number halfway through, or just answers
carelessly, `low` ends up bigger than `high`: no number fits every answer. When that happens, stop and say so
instead of guessing.

**Done when:** the number 37 is found in 3 guesses, as above; 100 takes 7 guesses (50, 75, 88, 94, 97, 99,
100) and 1 takes 6; a typo like `maybe` is asked again and not counted; and for the stretch, the answers
lower, higher, lower, lower, lower, lower — after guesses 50, 25, 37, 31, 28 and 26 — end with a message that
no number is left.

### 2. Phone Book

Write `PhoneBook.java`, holding two parallel arrays: `names`, sorted alphabetically, and `numbers`, where
`numbers[i]` is the phone number of `names[i]`.

```java
public PhoneBook(String[] names, String[] numbers)   // precondition: names is sorted
public int find(String name)                         // binary search with compareTo; the index, or -1
public String lookUp(String name)                    // "Meera: 555-0105 (1 looks)" or "Omar: not listed (3 looks)"
```

`a.compareTo(b)` is negative if `a` comes before `b` in alphabetical order, zero if they're equal, and positive
if it comes after. Use it where `binarySearch` used `<` and `==`. Count the names `find` looks at, in an
instance variable, so `lookUp` can report it.

Use these nine names, in this order, with any numbers you like:
`Aarav, Asha, Divya, Kabir, Meera, Neha, Ravi, Sam, Zoya`.

**The stretch:** `public int insertPoint(String name)`: the index where `name` would go to keep the array
sorted — the index of the name if it's already there. Look at where `low` ends up when the search fails.

**Done when:** Meera is found in 1 look, Aarav in 3 and Zoya in 4; Omar isn't listed (3 looks); `meera` in
lower case isn't found either, and you can explain why from what `compareTo` does with capital letters; and
for the stretch, Omar would go at 6, Aaron at 1 and Zubin at 9.

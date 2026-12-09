# Practice — Array Algorithms

Three projects for when the Duplicate Eliminator works and there's time left. Take any one.

## Practice Projects

### 1. Letter Counts

Two words or phrases are **anagrams** if they use exactly the same letters the same number of times:
"Listen" and "Silent", "dormitory" and "dirty room". Write `LetterCounts.java`:

```java
public static int letterIndex(String letter)   // "a" or "A" -> 0, ..., "z" or "Z" -> 25; not a letter -> -1
public static int[] counts(String s)           // an int[26]: how many times each letter appears
public static boolean areAnagrams(String a, String b)
```

Use `"abcdefghijklmnopqrstuvwxyz".indexOf(letter)` (and the same for capitals) to find a letter's slot.
Spaces and punctuation are ignored, and capitals count as the same letter.

**The stretch:** write `canMakePalindrome(String[] words)`, which returns `true` if **all** the letters of all
the words, together, could be rearranged into one palindrome. Work out the rule first: in a palindrome, how
many letters can appear an odd number of times?

**Done when:** `areAnagrams` returns `true` for "apple"/"pleap", "Listen"/"Silent", "dormitory"/"dirty room"
and ""/"", and `false` for "apple"/"aple"; and for the stretch, `{"djfh", "gadt", "hfjd", "tdag"}` and
`{"race", "car"}` give `true` while `{"ab", "cd"}` gives `false`.

### 2. Water Reservation

A row of walls, each one unit wide: `heights[i]` is the height of wall `i`. After rain, water sits above each
wall up to the **lower** of the tallest wall anywhere to its left and the tallest anywhere to its right (both
including the wall itself). Return the total units of water held.

```java
public static int water(int[] heights)
```

For `{3, 0, 0, 2, 0, 4}`: the water level over walls 1 to 4 is 3, so they hold 3 + 3 + 1 + 3 = 10.

Build two arrays first: `leftMax[i]`, the tallest wall from 0 to `i`, filled forwards; and `rightMax[i]`, the
tallest from `i` to the end, filled backwards. Then add up `min(leftMax[i], rightMax[i]) - heights[i]`.

**The stretch:** do it with **no extra arrays**. Keep two indexes, one at each end, moving inwards, and the
tallest wall seen so far from each side. Whichever side has the lower wall can be settled now — why?

**Done when:** `{3, 0, 0, 2, 0, 4}` gives 10, `{0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1}` gives 6, and `{1, 2, 3, 4}`,
`{5}` and `{}` each give 0 without an exception — for both versions.

### 3. Card Shuffle

Write `Card.java` — a rank and a suit, both Strings, with getters and `toString()` giving `"Queen of Hearts"`
— and `CardGame.java` with:

```java
public static Card[] newDeck()             // all 52 cards: 13 ranks in each of 4 suits
public static void shuffle(Card[] deck)    // in place
public static boolean allDifferent(Card[] deck)
```

Keep the suits and ranks in two `String` arrays and build the deck with nested loops. To shuffle: for each
position `i` from the last down to 1, pick a random position `j` from 0 to `i`, and swap the cards at `i` and
`j`. Then deal five: print the first five cards.

**The stretch:** write `deal(Card[] deck, int count)`, returning the first `count` cards as a new array;
`countPairs(Card[] hand)`, where every two cards of the same rank count as one pair (three Kings are three
pairs); and `isFlush(Card[] hand)`, true when every card has the same suit.

**Done when:** a new deck has 52 cards from Ace of Hearts to King of Spades; after shuffling, `allDifferent` is
still `true` and five different cards are dealt each run; and for the stretch, a hand of three Kings and two 4s
has 4 pairs.

# Solutions — Lesson 29 (teacher only)

## 1. Rotate left by k, 2. The balance point

Both tasks, in one file:

```java
// Lesson 29 homework — rotate an array left by k places, in place, and find its balance point.

public class Rotate {
    /** Moves every element one place left; the first element goes to the end. */
    public static void rotateLeftOnce(int[] arr) {
        if (arr.length == 0) {
            return;
        }
        int first = arr[0];
        for (int i = 0; i < arr.length - 1; i++) {
            arr[i] = arr[i + 1];
        }
        arr[arr.length - 1] = first;
    }

    /** Rotates arr left by k places. Precondition: k >= 0. */
    public static void rotateLeft(int[] arr, int k) {
        if (arr.length == 0) {
            return;
        }
        int times = k % arr.length;
        for (int t = 0; t < times; t++) {
            rotateLeftOnce(arr);
        }
    }

    /** Returns the first index where the sum to its left equals the sum to its right; -1 if none. */
    public static int balanceIndex(int[] arr) {
        int total = 0;
        for (int n : arr) {
            total += n;
        }
        int left = 0;
        for (int i = 0; i < arr.length; i++) {
            int right = total - left - arr[i];
            if (left == right) {
                return i;
            }
            left += arr[i];
        }
        return -1;
    }

    public static String toText(int[] arr) {
        String result = "";
        for (int n : arr) {
            result += n + " ";
        }
        return result;
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5};
        rotateLeft(a, 2);
        System.out.println(toText(a));
        int[] b = {1, 2, 3, 4, 5};
        rotateLeft(b, 7);
        System.out.println(toText(b));
        int[] c = {1, 2, 3, 4, 5};
        rotateLeft(c, 0);
        System.out.println(toText(c));
        int[] e = {};
        rotateLeft(e, 3);
        System.out.println("empty ok");

        int[] p = {1, 3, 5, 2, 2};
        int[] q = {1, 2, 3};
        int[] r = {0};
        int[] s = {};
        int[] t = {2, -2, 7};
        System.out.println(balanceIndex(p) + " " + balanceIndex(q) + " " + balanceIndex(r) + " "
            + balanceIndex(s) + " " + balanceIndex(t));
    }
}
```

It prints `3 4 5 1 2` twice, `1 2 3 4 5`, `empty ok`, then `2 -1 0 -1 2`.

- **Rotate:** `k % arr.length` saves work and is the point of the `k = 7` row; an answer that rotates 7 times
  gets the same result, more slowly — accept it, then ask why. The empty-array check must come **before**
  `k % arr.length`, which would otherwise divide by zero (`ArithmeticException: / by zero`). An answer that
  builds a new array and assigns it to the parameter (`arr = result;`) changes nothing for the caller —
  lesson 24's rule, again.
- **Balance point:** `left == right` is checked **before** adding `arr[i]` to `left`. Adding first shifts every
  answer by one. The two-pass version is `O(n)`; one pass per index with two inner sums is `O(n²)` and also
  correct — accept it, and ask how many additions it does for 1,000 elements.

## 3. Stretch — reverse in place

```java
// Lesson 29 homework stretch — reverse an array in place, with no second array.
// Swap the outermost pair, then the next pair in, and stop at the middle.

public class Reverse {
    public static void reverse(int[] arr) {
        for (int i = 0; i < arr.length / 2; i++) {
            int temp = arr[i];
            arr[i] = arr[arr.length - 1 - i];
            arr[arr.length - 1 - i] = temp;
        }
    }

    public static String toText(int[] arr) {
        String result = "";
        for (int n : arr) {
            result += n + " ";
        }
        return result;
    }

    public static void main(String[] args) {
        int[] even = {1, 2, 3, 4};
        int[] odd = {1, 2, 3, 4, 5};
        int[] one = {9};
        int[] none = {};
        reverse(even);
        reverse(odd);
        reverse(one);
        reverse(none);
        System.out.println(toText(even) + "| " + toText(odd) + "| " + toText(one) + "| " + none.length);
    }
}
```

It prints `4 3 2 1 | 5 4 3 2 1 | 9 | 0`. With an odd length the middle element is never swapped — it's already
in place, and `5 / 2` is 2, so the loop does indexes 0 and 1. The sentence wanted: going past the middle swaps
each pair a second time, putting it back.

## 4. Classwork — `DuplicateEliminator.java` (reference)

```java
// Lesson 29 — Duplicate Eliminator: report the duplicates in an array, count the distinct values,
// and build a new array with each value once, in the order it first appears. The original is unchanged.

public class DuplicateEliminator {
    /** Returns true if any value appears more than once. */
    public static boolean hasDuplicates(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    return true;
                }
            }
        }
        return false;
    }

    /** Returns true if arr[i] appears at any index before i. */
    public static boolean seenBefore(int[] arr, int i) {
        for (int j = 0; j < i; j++) {
            if (arr[j] == arr[i]) {
                return true;
            }
        }
        return false;
    }

    /** Returns how many times value appears in arr. */
    public static int countOf(int[] arr, int value) {
        int count = 0;
        for (int n : arr) {
            if (n == value) {
                count++;
            }
        }
        return count;
    }

    /** Returns how many different values arr holds. */
    public static int countDistinct(int[] arr) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (!seenBefore(arr, i)) {
                count++;
            }
        }
        return count;
    }

    /** Returns one line per repeated value, in order of first appearance, e.g. "2 appears 3 times". */
    public static String report(int[] arr) {
        String result = "";
        for (int i = 0; i < arr.length; i++) {
            int times = countOf(arr, arr[i]);
            if (times > 1 && !seenBefore(arr, i)) {
                result += arr[i] + " appears " + times + " times\n";
            }
        }
        if (result.equals("")) {
            return "no duplicates\n";
        }
        return result;
    }

    /** Returns a new array holding each value of arr once, in the order of first appearance. */
    public static int[] removeDuplicates(int[] arr) {
        int[] result = new int[countDistinct(arr)];
        int next = 0;
        for (int i = 0; i < arr.length; i++) {
            if (!seenBefore(arr, i)) {
                result[next] = arr[i];
                next++;
            }
        }
        return result;
    }

    public static String toText(int[] arr) {
        String result = "";
        for (int n : arr) {
            result += n + " ";
        }
        return result;
    }

    public static void main(String[] args) {
        int[] data = {1, 2, 3, 2, 4, 5, 3, 1, 2};
        System.out.println(hasDuplicates(data) + " " + countDistinct(data));
        System.out.print(report(data));
        System.out.println(toText(removeDuplicates(data)));
        System.out.println(toText(data));

        int[] none = {7, 8, 9};
        int[] empty = {};
        System.out.println(hasDuplicates(none) + " " + countDistinct(none) + " " + countDistinct(empty));
        System.out.print(report(none));
        System.out.println(removeDuplicates(empty).length);
    }
}
```

It prints:

```
true 5
1 appears 2 times
2 appears 3 times
3 appears 2 times
1 2 3 4 5 
1 2 3 2 4 5 3 1 2 
false 3 0
no duplicates
0
```

The second-last array line shows the original is unchanged. `report` puts `\n` after each line and the caller
uses `print`, so the method still **returns** its text.

## 5. Practice projects

**Letter Counts:**

```java
// Practice — Letter Counts: two words are anagrams if every letter appears the same number of times
// in each. Counts go in an int[26], one slot per letter. Anything that isn't a letter is ignored.

public class LetterCounts {
    public static final String LOWER = "abcdefghijklmnopqrstuvwxyz";
    public static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

    /** Returns the position of letter in the alphabet (0 to 25), either case; -1 if it isn't a letter. */
    public static int letterIndex(String letter) {
        int i = LOWER.indexOf(letter);
        if (i == -1) {
            i = UPPER.indexOf(letter);
        }
        return i;
    }

    /** Returns how many times each letter a to z appears in s. */
    public static int[] counts(String s) {
        int[] result = new int[26];
        for (int i = 0; i < s.length(); i++) {
            int k = letterIndex(s.substring(i, i + 1));
            if (k != -1) {
                result[k]++;
            }
        }
        return result;
    }

    public static boolean areAnagrams(String a, String b) {
        int[] ca = counts(a);
        int[] cb = counts(b);
        for (int i = 0; i < 26; i++) {
            if (ca[i] != cb[i]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(areAnagrams("apple", "pleap") + " " + areAnagrams("Listen", "Silent") + " "
            + areAnagrams("dormitory", "dirty room") + " " + areAnagrams("apple", "appel!") + " "
            + areAnagrams("apple", "aple") + " " + areAnagrams("", ""));
    }
}
```

It prints `true true true true false true`. The fourth (`"apple"`, `"appel!"`) is `true` because `!` isn't a
letter. `"dormitory"` and `"dirty room"` work only because the space is ignored.

**The stretch**, `canMakePalindrome`:

```java
// Practice — Letter Counts, the stretch: can all the letters of all the words be rearranged into one
// palindrome? Yes if at most one letter appears an odd number of times.

public class LetterCounts {
    public static final String LOWER = "abcdefghijklmnopqrstuvwxyz";
    public static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

    public static int letterIndex(String letter) {
        int i = LOWER.indexOf(letter);
        if (i == -1) {
            i = UPPER.indexOf(letter);
        }
        return i;
    }

    public static boolean canMakePalindrome(String[] words) {
        int[] total = new int[26];
        for (String w : words) {
            for (int i = 0; i < w.length(); i++) {
                int k = letterIndex(w.substring(i, i + 1));
                if (k != -1) {
                    total[k]++;
                }
            }
        }
        int odd = 0;
        for (int c : total) {
            if (c % 2 != 0) {
                odd++;
            }
        }
        return odd <= 1;
    }

    public static void main(String[] args) {
        String[] a = {"djfh", "gadt", "hfjd", "tdag"};
        String[] b = {"race", "car"};
        String[] c = {"ab", "cd"};
        String[] d = {};
        System.out.println(canMakePalindrome(a) + " " + canMakePalindrome(b) + " " + canMakePalindrome(c)
            + " " + canMakePalindrome(d));
    }
}
```

It prints `true true false true`. The rule: at most one letter may appear an odd number of times (it goes in
the middle). `{"race", "car"}` has letters a, a, c, c, e, r, r: only `e` is odd — "racecar". An empty list has
no odd counts, so it's `true`: the empty palindrome.

**Water Reservation:**

```java
// Practice — Water Reservation: heights[i] is the height of wall i, each one unit wide. After rain,
// water sits above wall i up to the lower of the tallest wall on its left and the tallest on its right.
// Returns the total units of water held.

public class WaterReservation {
    public static int water(int[] heights) {
        int n = heights.length;
        if (n == 0) {
            return 0;
        }
        int[] leftMax = new int[n];
        leftMax[0] = heights[0];
        for (int i = 1; i < n; i++) {
            leftMax[i] = Math.max(heights[i], leftMax[i - 1]);
        }
        int[] rightMax = new int[n];
        rightMax[n - 1] = heights[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            rightMax[i] = Math.max(heights[i], rightMax[i + 1]);
        }
        int total = 0;
        for (int i = 0; i < n; i++) {
            total += Math.min(leftMax[i], rightMax[i]) - heights[i];
        }
        return total;
    }

    public static void main(String[] args) {
        int[] a = {3, 0, 0, 2, 0, 4};
        int[] b = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        int[] c = {1, 2, 3, 4};
        int[] d = {5};
        int[] e = {};
        System.out.println(water(a) + " " + water(b) + " " + water(c) + " " + water(d) + " " + water(e));
    }
}
```

It prints `10 6 0 0 0`. `Math.max` and `Math.min` are on the Quick Reference.

**The stretch**, no extra arrays:

```java
// Practice — Water Reservation, the stretch: no extra arrays. Two indexes move inwards from the ends;
// the side with the lower wall so far is the one whose water level is already decided.

public class WaterReservation {
    public static int water(int[] heights) {
        int left = 0;
        int right = heights.length - 1;
        int leftMax = 0;
        int rightMax = 0;
        int total = 0;
        while (left < right) {
            if (heights[left] < heights[right]) {
                if (heights[left] > leftMax) {
                    leftMax = heights[left];
                } else {
                    total += leftMax - heights[left];
                }
                left++;
            } else {
                if (heights[right] > rightMax) {
                    rightMax = heights[right];
                } else {
                    total += rightMax - heights[right];
                }
                right--;
            }
        }
        return total;
    }

    public static void main(String[] args) {
        int[] a = {3, 0, 0, 2, 0, 4};
        int[] b = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        int[] c = {1, 2, 3, 4};
        int[] d = {5};
        int[] e = {};
        System.out.println(water(a) + " " + water(b) + " " + water(c) + " " + water(d) + " " + water(e));
    }
}
```

Same output. Why it works: if `heights[left] < heights[right]`, there is a wall on the right at least as tall
as `heights[left]`, so the water over `left` is limited only by `leftMax` — the left side can be settled.
This is beyond what the exam asks; it's here as a tracing exercise.

**Card Shuffle** — `Card.java`:

```java
// Practice — Card Shuffle: one playing card. A Card never changes once it's made.

public class Card {
    private String rank;
    private String suit;

    public Card(String rank, String suit) {
        this.rank = rank;
        this.suit = suit;
    }

    public String getRank() {
        return rank;
    }

    public String getSuit() {
        return suit;
    }

    public String toString() {
        return rank + " of " + suit;
    }

    public static void main(String[] args) {
        System.out.println(new Card("Queen", "Hearts"));
    }
}
```

and `CardGame.java`:

```java
// Practice — Card Shuffle: build a 52-card deck in an array, shuffle it by swapping, deal five.

public class CardGame {
    public static final String[] SUITS = {"Hearts", "Diamonds", "Clubs", "Spades"};
    public static final String[] RANKS = {"Ace", "2", "3", "4", "5", "6", "7", "8", "9", "10",
                                          "Jack", "Queen", "King"};

    public static Card[] newDeck() {
        Card[] deck = new Card[SUITS.length * RANKS.length];
        int next = 0;
        for (String suit : SUITS) {
            for (String rank : RANKS) {
                deck[next] = new Card(rank, suit);
                next++;
            }
        }
        return deck;
    }

    /** Shuffles in place: each position, from the end, swaps with a random position at or before it. */
    public static void shuffle(Card[] deck) {
        for (int i = deck.length - 1; i > 0; i--) {
            int j = (int) (Math.random() * (i + 1));
            Card temp = deck[i];
            deck[i] = deck[j];
            deck[j] = temp;
        }
    }

    /** Returns true if no two cards in the deck have the same rank and suit. */
    public static boolean allDifferent(Card[] deck) {
        for (int i = 0; i < deck.length; i++) {
            for (int j = i + 1; j < deck.length; j++) {
                if (deck[i].toString().equals(deck[j].toString())) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Card[] deck = newDeck();
        System.out.println(deck.length + " cards, first " + deck[0] + ", last " + deck[51]);
        shuffle(deck);
        System.out.println("all different after shuffle: " + allDifferent(deck));
        for (int i = 0; i < 5; i++) {
            System.out.println(deck[i]);
        }
    }
}
```

A run printed `52 cards, first Ace of Hearts, last King of Spades`, `all different after shuffle: true`, and
five cards. The swap is lesson 29's three-line swap on an array of objects: the cards themselves never move,
only the references.

**The stretch**, a hand, its pairs, and a flush:

```java
// Practice — Card Shuffle, the stretch: deal a hand and count its pairs.
// Each two cards of the same rank is one pair: three Kings make three pairs.

public class CardGame {
    public static final String[] SUITS = {"Hearts", "Diamonds", "Clubs", "Spades"};
    public static final String[] RANKS = {"Ace", "2", "3", "4", "5", "6", "7", "8", "9", "10",
                                          "Jack", "Queen", "King"};

    public static Card[] newDeck() {
        Card[] deck = new Card[SUITS.length * RANKS.length];
        int next = 0;
        for (String suit : SUITS) {
            for (String rank : RANKS) {
                deck[next] = new Card(rank, suit);
                next++;
            }
        }
        return deck;
    }

    public static void shuffle(Card[] deck) {
        for (int i = deck.length - 1; i > 0; i--) {
            int j = (int) (Math.random() * (i + 1));
            Card temp = deck[i];
            deck[i] = deck[j];
            deck[j] = temp;
        }
    }

    /** Returns the first count cards of the deck as a new array. Precondition: count <= deck.length. */
    public static Card[] deal(Card[] deck, int count) {
        Card[] hand = new Card[count];
        for (int i = 0; i < count; i++) {
            hand[i] = deck[i];
        }
        return hand;
    }

    public static int countPairs(Card[] hand) {
        int pairs = 0;
        for (int i = 0; i < hand.length; i++) {
            for (int j = i + 1; j < hand.length; j++) {
                if (hand[i].getRank().equals(hand[j].getRank())) {
                    pairs++;
                }
            }
        }
        return pairs;
    }

    public static boolean isFlush(Card[] hand) {
        for (Card c : hand) {
            if (!c.getSuit().equals(hand[0].getSuit())) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Card[] fixed = {new Card("King", "Hearts"), new Card("King", "Spades"), new Card("4", "Clubs"),
                        new Card("King", "Clubs"), new Card("4", "Hearts")};
        System.out.println(countPairs(fixed) + " " + isFlush(fixed));
        Card[] hearts = {new Card("2", "Hearts"), new Card("9", "Hearts"), new Card("Ace", "Hearts")};
        System.out.println(countPairs(hearts) + " " + isFlush(hearts));

        Card[] deck = newDeck();
        shuffle(deck);
        Card[] hand = deal(deck, 5);
        for (Card c : hand) {
            System.out.print(c + "; ");
        }
        System.out.println("pairs " + countPairs(hand));
    }
}
```

It prints `4 false` (three Kings make 3 pairs, two 4s make 1) and `0 true`, then a random hand with its pair
count. `deal` builds a new array; the deck is untouched.

## 6. Plan §6 extra — the Triplet Finder

```java
// Lesson 29 extra — Triplet Finder: is there a set of three different elements that adds up to the target?
// And is there a Pythagorean triplet, a*a + b*b == c*c? Neither changes the array.

public class TripletFinder {
    public static boolean hasTriplet(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                for (int k = j + 1; k < arr.length; k++) {
                    if (arr[i] + arr[j] + arr[k] == target) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /** Returns the triplet as "a + b + c", or "none". */
    public static String findTriplet(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                for (int k = j + 1; k < arr.length; k++) {
                    if (arr[i] + arr[j] + arr[k] == target) {
                        return arr[i] + " + " + arr[j] + " + " + arr[k];
                    }
                }
            }
        }
        return "none";
    }

    public static boolean hasPythagoreanTriplet(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                for (int k = 0; k < arr.length; k++) {
                    if (i != j && j != k && i != k
                            && arr[i] * arr[i] + arr[j] * arr[j] == arr[k] * arr[k]) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[] a = {1, 4, 45, 6, 10, 8};
        System.out.println(hasTriplet(a, 22) + " " + findTriplet(a, 22) + " " + hasTriplet(a, 100));
        int[] b = {3, 2, 4, 6, 5};
        int[] c = {10, 4, 6, 12, 5};
        System.out.println(hasPythagoreanTriplet(b) + " " + hasPythagoreanTriplet(c) + " " + b[0]);
    }
}
```

It prints `true 4 + 10 + 8 false`, then `true false 3`. `hasTriplet` starts `j` at `i + 1` and `k` at `j + 1`,
so each set of three different positions is tried once. `hasPythagoreanTriplet` has to try every order (which
one is the hypotenuse matters), so all three loops start at 0 and the `!=` test keeps the positions different.
The last value printed, `3`, shows the array wasn't changed — the 2024 version squared it in place.

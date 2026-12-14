# Solutions — Lesson 37 (teacher only)

## 1. Value Checker

The reference includes the stretch's `allIndexesOf`; without the stretch, `main` prints only the first and
last index.

```java
// Lesson 37 homework — Value Checker: is a typed value in the array, and where?
// contains and indexOf find the first match; lastIndexOf the last; allIndexesOf (the stretch) every one.

import java.util.ArrayList;
import java.util.Scanner;

public class ValueChecker {

    public static boolean contains(int[] data, int target) {
        return indexOf(data, target) != -1;
    }

    /** The index of the first element equal to target, or -1. */
    public static int indexOf(int[] data, int target) {
        for (int i = 0; i < data.length; i++) {
            if (data[i] == target) {
                return i;
            }
        }
        return -1;
    }

    /** The index of the last element equal to target, or -1. Walks backwards and stops at the first match. */
    public static int lastIndexOf(int[] data, int target) {
        for (int i = data.length - 1; i >= 0; i--) {
            if (data[i] == target) {
                return i;
            }
        }
        return -1;
    }

    /** Stretch: every index where target appears, in order; an empty list if none. */
    public static ArrayList<Integer> allIndexesOf(int[] data, int target) {
        ArrayList<Integer> found = new ArrayList<Integer>();
        for (int i = 0; i < data.length; i++) {
            if (data[i] == target) {
                found.add(i);
            }
        }
        return found;
    }

    public static void main(String[] args) {
        int[] numbers = {34, 12, 56, 78, 21, 56, 89, 56};
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a value to check: ");
        int target = in.nextInt();
        if (contains(numbers, target)) {
            System.out.println(target + " is there: first at " + indexOf(numbers, target) + ", last at "
                    + lastIndexOf(numbers, target) + ", all at " + allIndexesOf(numbers, target));
        } else {
            System.out.println(target + " is not there");
        }
    }
}
```

Runs, checked on JDK 21:

```
Enter a value to check: 56 is there: first at 2, last at 7, all at [2, 5, 7]
Enter a value to check: 12 is there: first at 1, last at 1, all at [1]
Enter a value to check: 7 is not there
```

(The value typed doesn't show here because it was piped in; typed at the keyboard, it appears after the
prompt.)

**`lastIndexOf`, two ways.** Walking backwards and returning at the first match looks at fewer elements: for
56 it looks at one element (index 7) and stops. Walking forwards and remembering the latest match has to look
at all eight every time, because a later match might still be coming. Both are correct; the comment should
say that the backward one can stop early. A forward version that returns at the first match is `indexOf` — the
commonest wrong answer.

**Where it goes wrong:**

- `for (int i = data.length; i >= 0; i--)` — starting at `length` throws `ArrayIndexOutOfBoundsException` on
  the first look. Start at `length - 1`.
- `else return -1;` inside the backward loop: 56 is still found, because index 7 — the first element looked
  at — holds 56. But 12 is reported missing: index 7 isn't 12, and the method gives up. That's why the test
  list includes 12.
- `contains` written as its own loop is correct, but the task asks for one line: `return indexOf(data, target)
  != -1;`.

## 2. Binary search by hand

| target | pass | `low` | `high` | `mid` | `data[mid]` | then |
|---|---|---|---|---|---|---|
| 56 | 1 | 0 | 9 | 4 | 30 | `low = 5` |
| | 2 | 5 | 9 | 7 | 56 | **return 7** — 2 looks |
| 4 | 1 | 0 | 9 | 4 | 30 | `high = 3` |
| | 2 | 0 | 3 | 1 | 9 | `high = 0` |
| | 3 | 0 | 0 | 0 | 4 | **return 0** — 3 looks |
| 33 | 1 | 0 | 9 | 4 | 30 | `low = 5` |
| | 2 | 5 | 9 | 7 | 56 | `high = 6` |
| | 3 | 5 | 6 | 5 | 37 | `high = 4` |
| | — | 5 | 4 | | | `low > high`: **return −1** — 3 looks |
| 70 | 1 | 0 | 9 | 4 | 30 | `low = 5` |
| | 2 | 5 | 9 | 7 | 56 | `low = 8` |
| | 3 | 8 | 9 | 8 | 63 | `low = 9` |
| | 4 | 9 | 9 | 9 | 70 | **return 9** — 4 looks |

Every row was checked by running the search with a print inside the loop. For 33, `low` ends at 5: 33 would
go at index 5, between 30 and 37, to keep the array sorted. (That's the Phone Book's stretch, if the student
does it.)

The usual slip: `mid = (0 + 9) / 2` written as 4.5 or rounded up to 5. It's integer division: 4.

## 3. Stretch — every match

`allIndexesOf` is in the reference above. It can't return early: every element has to be looked at.

**Could binary search find all three?** Sorted, the array is `{12, 21, 34, 56, 56, 56, 78, 89}`: the three
56s sit **next to each other**. Binary search finds one of them (here, index 3 — the first `mid` is
`(0 + 7) / 2 = 3`), and the others are found by stepping left and right from it while the value is still 56.
But their indexes are the sorted array's, not the original's.

## 4. Classwork — `Search.java` (reference)

```java
// Lesson 37 — Search Comparer: linear search and binary search over the same sorted data,
// each counting how many elements it looks at.

import java.util.ArrayList;

public class Search {
    private static int comparisons;

    /** How many elements the last search looked at. */
    public static int getComparisons() {
        return comparisons;
    }

    /** Returns the index of the first element equal to target, or -1. Works on any array. */
    public static int linearSearch(int[] data, int target) {
        comparisons = 0;
        for (int i = 0; i < data.length; i++) {
            comparisons++;
            if (data[i] == target) {
                return i;
            }
        }
        return -1;
    }

    /** The same search over a list of Strings: get, size and equals. */
    public static int linearSearch(ArrayList<String> names, String target) {
        comparisons = 0;
        for (int i = 0; i < names.size(); i++) {
            comparisons++;
            if (names.get(i).equals(target)) {
                return i;
            }
        }
        return -1;
    }

    /** Returns an index of target, or -1. Precondition: data is sorted from smallest to largest. */
    public static int binarySearch(int[] data, int target) {
        comparisons = 0;
        int low = 0;
        int high = data.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            comparisons++;
            if (data[mid] == target) {
                return mid;
            } else if (data[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    /** One line of the comparison table. */
    public static void compare(int[] data, int target) {
        int lin = linearSearch(data, target);
        int linCount = getComparisons();
        int bin = binarySearch(data, target);
        int binCount = getComparisons();
        System.out.println(target + ":  linear " + lin + " (" + linCount + " looks)   binary " + bin + " ("
                + binCount + " looks)");
    }

    public static void main(String[] args) {
        int[] data = {3, 8, 12, 19, 25, 31, 40, 47, 52, 60, 66, 71, 79, 84, 90, 98};
        compare(data, 3);
        compare(data, 47);
        compare(data, 98);
        compare(data, 50);

        int[] big = new int[1000];
        for (int i = 0; i < big.length; i++) {
            big[i] = 2 * i;
        }
        compare(big, 1998);
        compare(big, 999);

        ArrayList<String> names = new ArrayList<String>();
        names.add("Ravi");
        names.add("Asha");
        names.add("Meera");
        System.out.println("Meera at " + linearSearch(names, "Meera") + ", Sam at " + linearSearch(names, "Sam"));
    }
}
```

Output, checked on JDK 21:

```
3:  linear 0 (1 looks)   binary 0 (4 looks)
47:  linear 7 (8 looks)   binary 7 (1 looks)
98:  linear 15 (16 looks)   binary 15 (5 looks)
50:  linear -1 (16 looks)   binary -1 (4 looks)
1998:  linear 999 (1000 looks)   binary 999 (10 looks)
999:  linear -1 (1000 looks)   binary -1 (9 looks)
Meera at 2, Sam at -1
```

Points to draw out of the table:

- **3**, the first element: linear search wins, 1 look to 4. Worst case isn't every case.
- **47** is exactly the first `mid` — `(0 + 15) / 2 = 7` — so binary search finds it in one look.
- **50** isn't there: linear looks at all 16; binary gives up after 4.
- **999** is odd, so it isn't in the array of even numbers: binary search needs 9 looks to be sure, out of a
  possible 10.

The `static` counter is lesson 25's idea: one value shared by the whole class, reset at the start of each
search. A student who counts in a local variable can't get it out of the method alongside the index; if they
ask, that's why the counter is a field.

## 5. Practice projects

**Guess the Number (with the stretch):**

```java
// Lesson 37 practice — Guess the Number: think of a number from 1 to 100; the program finds it by
// binary search, asking "higher", "lower" or "yes". Seven guesses are always enough: 2^7 = 128 >= 100.
// The stretch: if the answers can't all be true, it says so.

import java.util.Scanner;

public class GuessNumber {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Think of a whole number from 1 to 100.");
        int low = 1;
        int high = 100;
        int guesses = 0;
        boolean done = false;
        while (!done && low <= high) {
            int guess = (low + high) / 2;
            guesses++;
            System.out.print("Guess " + guesses + ": is it " + guess + "? (higher / lower / yes) ");
            String answer = in.nextLine();
            if (answer.equals("yes")) {
                System.out.println("Got it in " + guesses + ".");
                done = true;
            } else if (answer.equals("higher")) {
                low = guess + 1;
            } else if (answer.equals("lower")) {
                high = guess - 1;
            } else {
                System.out.println("Please type higher, lower or yes.");
                guesses--;
            }
        }
        if (!done) {
            System.out.println("Those answers can't all be true: there's no number left. Did you change it?");
        }
    }
}
```

Runs, checked on JDK 21 with the answers piped in:

- `lower, higher, yes` → guesses 50, 25, 37: `Got it in 3.`
- `higher` six times, then `yes` → guesses 50, 75, 88, 94, 97, 99, 100: `Got it in 7.`
- `lower, higher, maybe, lower, lower, lower, lower` → `maybe` gets "Please type higher, lower or yes." and
  guess 3 is asked again; after guesses 50, 25, 37, 31, 28, 26 the range is empty (low 26, high 25) and the
  program says the answers can't all be true.

Seven is enough because 2⁷ = 128 ≥ 100: seven halvings of 100 leave less than one number. Six isn't, because
2⁶ = 64 < 100. The `guesses--` for a bad word keeps the count honest; a student who loops without it reports
one guess too many.

**Phone Book (with the stretch):**

```java
// Lesson 37 practice — Phone Book: binary search on a sorted array of names with compareTo, and a
// parallel array of numbers. The stretch: insertPoint, where a new name would go to keep the order.

public class PhoneBook {
    private String[] names;
    private String[] numbers;
    private int looks;

    /** Precondition: names is sorted in alphabetical order; numbers[i] belongs to names[i]. */
    public PhoneBook(String[] names, String[] numbers) {
        this.names = names;
        this.numbers = numbers;
    }

    /** The index of name, or -1. Counts the names it looks at. */
    public int find(String name) {
        looks = 0;
        int low = 0;
        int high = names.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            looks++;
            int order = name.compareTo(names[mid]);
            if (order == 0) {
                return mid;
            } else if (order > 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    public String lookUp(String name) {
        int i = find(name);
        if (i == -1) {
            return name + ": not listed (" + looks + " looks)";
        }
        return name + ": " + numbers[i] + " (" + looks + " looks)";
    }

    /** Stretch: the index where name would go to keep names sorted. When the search fails, low is that place. */
    public int insertPoint(String name) {
        int low = 0;
        int high = names.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            int order = name.compareTo(names[mid]);
            if (order == 0) {
                return mid;
            } else if (order > 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return low;
    }

    public static void main(String[] args) {
        String[] names = {"Aarav", "Asha", "Divya", "Kabir", "Meera", "Neha", "Ravi", "Sam", "Zoya"};
        String[] numbers = {"555-0101", "555-0102", "555-0103", "555-0104", "555-0105", "555-0106", "555-0107",
                "555-0108", "555-0109"};
        PhoneBook book = new PhoneBook(names, numbers);
        System.out.println(book.lookUp("Meera"));
        System.out.println(book.lookUp("Aarav"));
        System.out.println(book.lookUp("Zoya"));
        System.out.println(book.lookUp("Omar"));
        System.out.println(book.lookUp("meera"));
        System.out.println("Omar would go at " + book.insertPoint("Omar") + ", Aaron at " + book.insertPoint("Aaron")
                + ", Zubin at " + book.insertPoint("Zubin"));
    }
}
```

Output, checked on JDK 21:

```
Meera: 555-0105 (1 looks)
Aarav: 555-0101 (3 looks)
Zoya: 555-0109 (4 looks)
Omar: not listed (3 looks)
meera: not listed (4 looks)
Omar would go at 6, Aaron at 1, Zubin at 9
```

`meera` isn't found because `compareTo` compares character codes: every capital letter comes before every
lower-case one, so `"meera"` comes after `"Zoya"`, and the search runs off the right-hand end. Meera, the
middle name, is the first `mid`: one look. `insertPoint` is binary search returning `low` instead of −1: when
the loop ends, `low` is the first index whose name comes after the one looked for.

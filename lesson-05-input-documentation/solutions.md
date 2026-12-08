# Solutions — Lesson 5 (teacher only)

## 1. Three contracts

Wording will vary; what matters is that the precondition is something the caller can make true, and the
postcondition says what is returned.

```java
/**
 * Returns the average of three whole numbers.
 * Precondition: none (any three ints)
 * Postcondition: returns (a + b + c) / 3.0, as a double
 */
public static double average(int a, int b, int c)

/**
 * Returns a person's initials.
 * Precondition: first and last each have at least one character
 * Postcondition: returns the first character of first followed by the first character of last
 */
public static String initials(String first, String last)

/**
 * Returns each person's share of a bill, in whole cents.
 * Precondition: totalCents >= 0 and people > 0
 * Postcondition: returns totalCents / people (any leftover cents are not included)
 */
public static int splitShare(int totalCents, int people)
```

Points to listen for:

- `average`: a good student notices that the postcondition should say `/ 3.0` or "as a decimal", because
  `/ 3` would truncate. Some will write the precondition "the sum doesn't overflow" — a sharp answer;
  accept it.
- `initials`: empty names break it (lesson 9: `substring(0, 1)` on `""` crashes).
- `splitShare`: `people > 0` is the precondition to insist on — `0` gives `ArithmeticException: / by zero`.

## 2. Stretch — a surprising precondition

Any reasoned answer. Common good ones: `substring(from, to)` — `to` is exclusive and both must be in range;
`Math.sqrt` — a negative argument gives `NaN`, not an error; `ArrayList.get(index)` — `index` must be less
than `size()`.

## 3. Classwork — `ReceptionistBot.java` (reference)

```java
import java.util.Scanner;

/**
 * Hotel Receptionist Bot: takes a guest's booking and prints a summary.
 */
public class ReceptionistBot {
    /**
     * Reads a booking from the keyboard and prints a summary with the cost.
     * Precondition: the guest types a whole number, 0 or more, for nights.
     * Postcondition: the name, nights, room type and total cost have been printed.
     */
    public static void main(String[] args) {
        final double RATE_PER_NIGHT = 85.50;
        Scanner input = new Scanner(System.in);

        System.out.print("Welcome! What name is the booking under? ");
        String name = input.nextLine();

        System.out.print("How many nights? ");
        int nights = input.nextInt();
        input.nextLine(); // throw away the rest of the nights line

        System.out.print("Which room type would you like? ");
        String roomType = input.nextLine();

        double cost = nights * RATE_PER_NIGHT;

        System.out.println();
        System.out.println("Booking for " + name);
        System.out.println(nights + " nights, " + roomType + " room");
        System.out.println("Cost: " + cost);

        input.close();
    }
}
```

Compiled and run on JDK 21. Typing `Ravi Kumar`, `3`, `Double with sea view` prints `Booking for Ravi
Kumar`, `3 nights, Double with sea view room`, `Cost: 256.5`. With `0` nights: `Cost: 0.0`. Typing `three`
for nights crashes with `InputMismatchException` — that's the precondition being broken.

The fixed chatbot is `PredictChatbot.java` with `input.nextLine();` added straight after `nextInt()`; it
then prints `Your favourite food is pasta` and `Your hometown is Pune`.

## 4. Practice projects

**The check-in form:** the order name, age, guests, rate, request needs one throw-away `nextLine()`, after
the `nextDouble()`. To make it strike twice, put a text question between two numbers (for example: age,
name, rate, request) — each `nextLine()` that follows a number needs its own fix.

**Which bot questions are fair?** Look for reasons, not a fixed list. Good examples: date of birth when
only "18 or over" matters; home address when only a contact number is needed for the stay; nationality or
religion when nothing in the booking depends on it; asking for a card number in a chat instead of at
payment. This is a short conversation about collecting only what you need — let the student lead it.

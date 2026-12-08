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

**The check-in form:**

```java
// The check-in form — five questions, then a tidy check-in card.
// One throw-away nextLine() is needed: after the rate, before the request.

import java.util.Scanner;

/**
 * Reads a guest's check-in details and prints a check-in card.
 * Precondition: the guest types whole numbers for age and guests, and a decimal for the rate.
 */
public class CheckIn {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Full name: ");
        String name = input.nextLine();
        System.out.print("Age: ");
        int age = input.nextInt();
        System.out.print("Guests in the room: ");
        int guests = input.nextInt();
        System.out.print("Rate per night: ");
        double rate = input.nextDouble();
        input.nextLine(); // throw away the rest of the rate line, so the request isn't empty
        System.out.print("Any special request? ");
        String request = input.nextLine();

        System.out.println();
        System.out.println("=== Check-in card ===");
        System.out.println("Guest:    " + name + " (" + age + ")");
        System.out.println("Guests:   " + guests);
        System.out.println("Rate:     " + rate + " per night");
        System.out.println("Request:  " + request);

        input.close();
    }
}
```
The stretch, with the leftover newline striking twice and both fixes commented:

```java
// The check-in form, stretch: an order where the leftover newline strikes twice.
// Each nextLine() that follows a number needs its own throw-away nextLine().

import java.util.Scanner;

/**
 * Reads a guest's check-in details and prints a check-in card.
 * Precondition: the guest types whole numbers for age and guests, and a decimal for the rate.
 */
public class CheckInTwice {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Age: ");
        int age = input.nextInt();
        input.nextLine(); // fix 1: rescues the name line from the newline left after age
        System.out.print("Full name: ");
        String name = input.nextLine();
        System.out.print("Guests in the room: ");
        int guests = input.nextInt();
        System.out.print("Rate per night: ");
        double rate = input.nextDouble();
        input.nextLine(); // fix 2: rescues the request line from the newline left after rate
        System.out.print("Any special request? ");
        String request = input.nextLine();

        System.out.println();
        System.out.println("=== Check-in card ===");
        System.out.println("Guest:    " + name + " (" + age + ")");
        System.out.println("Guests:   " + guests);
        System.out.println("Rate:     " + rate + " per night");
        System.out.println("Request:  " + request);

        input.close();
    }
}
```
Both run on JDK 21 with `Asha Rao`, `17`, `2`, `85.50` and `late check-out please` (in each file's order),
and print:

```
=== Check-in card ===
Guest:    Asha Rao (17)
Guests:   2
Rate:     85.5 per night
Request:  late check-out please
```

Without fix 1, the name is empty; without fix 2, the request is empty.

**Which bot questions are fair?**

```java
// Which bot questions are fair? A booking bot that asks only what a booking needs.
//
// Three questions a hotel bot could ask but shouldn't:
// 1. "What is your date of birth?" — only "are you 18 or over?" matters for booking a room,
//    so ask that instead. A full birth date is more than the hotel needs to keep.
// 2. "What is your home address?" — the stay only needs a way to reach the guest, so ask
//    for a phone number or email instead.
// 3. "What is your card number?" — a chat window is the wrong place for it; say payment
//    happens at the desk or on the secure payment page instead.

import java.util.Scanner;

/**
 * Takes a booking with as few questions as possible, saying why it asks each one.
 * Precondition: the guest types a whole number for nights.
 */
public class PrivacyBot {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("I need a name to put the booking under.");
        System.out.print("Name: ");
        String name = input.nextLine();

        System.out.println("Only adults can book a room, so I need to check this.");
        System.out.print("Are you 18 or over (yes/no)? ");
        String adult = input.nextLine();

        System.out.println("The number of nights decides the price.");
        System.out.print("Nights: ");
        int nights = input.nextInt();
        input.nextLine(); // throw away the rest of the nights line

        System.out.println("We'll use this only to contact you about this stay.");
        System.out.print("Phone or email: ");
        String contact = input.nextLine();

        System.out.println();
        System.out.println("Booking for " + name + ", " + nights + " nights.");
        System.out.println("18 or over: " + adult + ". Contact: " + contact + ".");
        System.out.println("You'll pay at the desk when you arrive.");

        input.close();
    }
}
```
Run on JDK 21 with `Asha Rao`, `yes`, `3`, `asha@example.com`: it ends `Booking for Asha Rao, 3 nights.`,
`18 or over: yes. Contact: asha@example.com.`, `You'll pay at the desk when you arrive.` Other good
questions for the comment: nationality or religion when nothing in the booking depends on it, or a photo of an
ID in the chat. Look for reasons, not this exact list; the conversation is about collecting only what you need.

# Homework — Lesson 25

## 1. The age calculator that never compiled

This program is meant to work out someone's age from their birthday. Copy it into `AgeCalculator.java`
and compile it.

```java
import java.util.Scanner;

public class AgeCalculator {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int todayYear = 2026;
        int todayMonth = 12;
        int todayDay = 8;

        System.out.print("Birth year (YYYY): ");
        int year = in.nextInt();
        System.out.print("Birth month (MM): ");
        int month = in.nextInt();
        System.out.print("Birth day (DD): ");
        int day = in.nextInt();

        System.out.println("Your age is: " + calculateAge(year, month, day));
        in.close();
    }

    public static int calculateAge(int birthYear, int birthMonth, int birthDay) {
        int age = todayYear - birthYear;
        if (todayMonth < birthMonth) {
            age--;
        } else if (todayMonth == birthMonth && todayDay < birthDay) {
            age--;
        }
        return age;
    }
}
```

1. Write down the first error message, and explain in a sentence why `calculateAge` can't see `todayYear`.
2. Fix it **two** ways, one at a time:
   - make today's date three `private static final` constants of the class, declared outside any method;
   - put the three variables back in `main` and pass them to `calculateAge` as three more parameters.
3. Which fix do you prefer, and why? Think about what happens tomorrow.

Then test your fixed version without typing, from a second class's `main`: someone born on 8 December 2010
is 16 today; someone born on 9 December 2010 is still 15.

## 2. Pizza Ordering App

Write `Pizza.java`. Every pizza gets an order number automatically, from a `static` counter: the first pizza
ever made is order 1, the next order 2, and so on.

- Instance variables: `orderNumber`, `size` (`"Small"`, `"Medium"` or `"Large"`), `crust`, `toppings`
  (a String such as `"Pepperoni, Mushrooms"`), and `toppingCount`.
- **Three** constructors: `Pizza()` (Medium, Regular crust), `Pizza(String size)` (Regular crust) and
  `Pizza(String size, String crust)`. Every one must give the pizza its order number.
- `public boolean addTopping(String topping)` — adds it, with `", "` between toppings, unless the pizza
  already has four; returns whether it added it.
- `public int getPrice()` — Small 200, Medium 300, Large 400, plus 40 for each topping.
- `public static int getOrdersPlaced()` and `public int getOrderNumber()`.
- `toString()` — e.g. `Order 2: Large, Regular, Mushrooms, Olives — 480`, or `no toppings` if there are none.

Then `PizzaApp.java`: print `getOrdersPlaced()` before any pizza exists; make one pizza with each
constructor; give the second one five toppings (the fifth should be refused); print all three, the number of
orders and the total price. Work out the total on paper first.

## 3. Stretch — one interest rate for every account

Add to your `BankAccount`:

```java
private static double interestRate = 0.04;

public static double getInterestRate()
public static void setInterestRate(double rate)   // ignores a negative rate
public void addInterest()                         // pays balance * interestRate into this account
```

`addInterest` is an instance method that uses a static variable — allowed. `setInterestRate` is a static
method that changes a static variable — allowed. Could `setInterestRate` also pay the interest into every
account? Why not?

Test: accounts with 500.0 and 1000.0 each get interest at 4%, then the rate is set to 10% **once**, and both
get interest again. The balances should be 572.0 and 1144.0.

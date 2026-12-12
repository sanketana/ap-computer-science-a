# Homework — Lesson 33

## 1. A second FRQ 3, under time

Set a timer for **22 minutes**. Write the method in a plain text editor, with no autocomplete and no
compiling, and run the FRQ 3 checklist from the concepts page before you stop.

> **Club**
>
> The `Member` class represents one member of a school club. A partial definition is shown.
>
> ```java
> public class Member
> {
>     /** Returns the member's name */
>     public String getName()
>     { /* implementation not shown */ }
>
>     /** Returns the member's age in years, a positive integer */
>     public int getAge()
>     { /* implementation not shown */ }
>
>     /* There may be instance variables, constructors, and methods that are not shown. */
> }
> ```
>
> The `Club` class keeps its members in an `ArrayList`. A partial definition is shown.
>
> ```java
> public class Club
> {
>     /** The club's members, in the order they joined; contains no null elements */
>     private ArrayList<Member> members;
>
>     /**
>      * Removes every member whose age is less than minAge, and returns a list of
>      * their names, in the same order as they appeared in members.
>      * Postcondition: members contains only members whose age is at least minAge,
>      * in their original order.
>      */
>     public ArrayList<String> removeUnderAge(int minAge)
>     { /* to be implemented */ }
>
>     /* There may be instance variables, constructors, and methods that are not shown. */
> }
> ```
>
> For example, suppose `members` holds these five members, in this order:
>
> | name | Ira | Tom | Max | Zoe | Ana |
> |---|---|---|---|---|---|
> | age | 15 | 12 | 11 | 17 | 13 |
>
> The call `removeUnderAge(13)` returns the list `["Tom", "Max"]`, and afterwards `members` holds Ira, Zoe and
> Ana, in that order. Ana, who is exactly 13, stays.
>
> Write the `Club` method `removeUnderAge`.

When the timer stops, write down how long you took. Then make it run: write a small `Member` class (a
constructor, the two accessors and a `toString`) and a `Club` class with a constructor, a `join` method, and
your `removeUnderAge`. In `main`, build the example club and print what `removeUnderAge(13)` returns and what's
left. Then test the cases the example doesn't: everyone under age, nobody under age, and an empty club.

## 2. Mark it and log it

Bring your timed answer — the one from the text editor, not the fixed one — to the next lesson to mark against
the 5-point guide. Before then, check it yourself against the checklist and write down which points you think
you earned. Every point you think you lost gets a row in the error log: the question, the criterion, and the
rule that would have kept it.

## 3. Stretch — the other way round

There are two correct ways to write `removeUnderAge`: a forward loop that steps back after each removal, and a
backward loop. Write whichever one you didn't write in part 1. Then answer, in a sentence each:

- With the backward loop, if you `add` each name to the end of the list you return, what comes back for the
  example — and why? How do you fix it with one of the `ArrayList` methods from lesson 31?
- A forward loop with no step back passes the example only if Tom and Max aren't next to each other. What does
  it return for the example as given?

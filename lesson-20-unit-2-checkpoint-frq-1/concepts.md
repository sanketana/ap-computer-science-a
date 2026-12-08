# Writing a Free-Response Answer

## The Idea

The free-response section is 4 questions in 90 minutes, worth 45% of the exam: 25 points. **FRQ 1, Methods
and Control Structures,** is worth 7 of them, in two parts. Part A (4 points) asks you to write a method — or
a constructor — with loops and conditions, usually calling a helper method the question gives you. Part B
(3 points) asks for a method that works through a String and returns something built from it.

You type the answer in Bluebook, with no autocomplete and no compiler, and nobody runs it. A reader marks it
against a list of **scoring criteria**, one point each. That changes what "right" means. An answer that
wouldn't compile can still earn most of the points; an answer that would run perfectly can lose one for
printing instead of returning. Knowing what the points are for is half of the question.

## How It Works

**Read the whole question before you type.** Underline three kinds of thing:

- **"Returns"** — the method must end with `return`, and must not print.
- **Preconditions and postconditions** — what you may assume, and what must still be true afterwards
  ("the instance variable is unchanged").
- **Helper methods** — any method the question shows you, especially one with "implementation not shown".
  If the question gives you a method that does a job, you're expected to call it rather than do the job
  yourself, and some points depend on it.

**Keep the header exactly as given.** Same name, same parameters, same return type. Rewriting the header with
different parameters costs points.

**Write the algorithm in the order the points are listed.** Most Part A questions want: call the helper, loop
over the right range, update something inside the loop, and finish with the right result. The point marked
**(algorithm)** needs all the steps together, in the right order, with nothing extra that breaks it.

**Use only what you were taught.** The scoring guidelines are written for the Java on the Quick Reference:
`substring`, `indexOf`, `length`, `equals`, `Math`, loops and conditions. That's enough for every question.

**Check before time runs out.** With two minutes left, check: Does every path end in a `return` of the right
type? Are the loop's first and last values right? Did I change anything the question said to leave alone?
Did I call the helper method?

**What readers forgive.** Small slips where the meaning is still clear — a missing semicolon, a missing
brace when the indentation shows the structure, a spelling slip in a name that can't be confused with
another — don't cost the point. The scoring guidelines list these on their first pages. They don't forgive a
wrong algorithm.

## Worked Example

A question gives you a helper, `tempOn(int day)`, which returns the temperature on a day, and asks for this
method:

```java
/** Returns the first day from 1 to last whose temperature is above limit,
 *  or -1 if there is none. Precondition: last >= 1 */
public static int firstDayAbove(int limit, int last)
```

A response:

```java
public static int firstDayAbove(int limit, int last) {
    for (int day = 1; day <= last; day++) {
        if (tempOn(day) > limit) {
            return day;
        }
    }
    return -1;
}
```

Marked against four likely criteria:

| criterion | earned? |
|---|---|
| calls `tempOn` with an `int` day | yes |
| looks at every day from 1 to `last` | yes: `<=`, starting at 1 |
| compares each temperature with `limit` correctly | yes: `>`, as the question says "above" |
| returns the first such day, or -1 (algorithm) | yes: returns inside the loop at the first match, -1 only after |

Change `day <= last` to `day < last` and the second criterion is lost; the algorithm point goes too, because
the last day is never checked. Put `return -1;` in an `else` inside the loop and only the first day is ever
looked at: the algorithm point is lost, though the other three can still be earned. Print the day instead of
returning it and the algorithm point is lost however right the loop is.

## Vocabulary

| term | meaning |
|---|---|
| **FRQ** | free-response question: code you write, marked against criteria |
| **scoring criterion** | one point's requirement, such as "calls the helper method correctly" |
| **decision rules** | the lists beside a criterion of what can and can't still earn it |
| **algorithm point** | a criterion that needs all the steps, connected in the right order |
| **helper method** | a method the question gives you to call; often "implementation not shown" |
| **instance variable** | a variable that belongs to an object, usable by every method of its class (lesson 21) |
| **constructor** | the method-like block with no return type that gives a new object its first values (lesson 22) |

## Common Mistakes

**Printing instead of returning.** If the header has a return type, the answer ends in `return`. Printing as
well, or instead, costs the algorithm point.

**Not using the helper method.** Writing your own version of a job the question gave you a method for can
cost the points that check the call, even when your version works.

**Changing what you were told to leave alone.** If the postcondition says an instance variable or a parameter
is unchanged, work on a copy.

**Returning from a constructor, or from a `void` method.** Neither returns a value.

**A loop one short or one past the end.** The decision rules often mention bounds by name. Check the first and
last values the loop takes.

**Running out of time on Part A.** Part B is a separate 3 points. If Part A is stuck, move on and come back.

## Where This Shows Up

All four free-response questions are marked this way: FRQ 2 (a class, lesson 26), FRQ 3 (an `ArrayList`,
lesson 33) and FRQ 4 (a 2D array, lesson 36). Each FRQ session has the same shape as today, and every lost
point goes in the error log that lesson 43 is built from. On exam day, 22 minutes a question is the pace that
leaves a little time to check.

## Key Takeaways

- FRQ 1 is 7 points: Part A 4, Part B 3. Each point is a separate criterion.
- Read for "returns", preconditions, postconditions and helper methods before typing.
- Keep the header as given; use the helper; return, don't print; leave alone what you're told to.
- Small syntax slips are forgiven; a wrong algorithm isn't.
- Every lost point goes in the error log with the rule that would have kept it.

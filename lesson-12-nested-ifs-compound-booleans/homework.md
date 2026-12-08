# Homework — Lesson 12

## 1. Voting Bot Advanced

Open your `VotingBot.java` from lesson 11 and grow it. Keep everything that works. Voters of 60 and over are
sent to a separate senior line:

| age | prints |
|---|---|
| 60 and over | You can vote. Please use the senior line. |
| 18 to 59 | You can vote. Please use the main line. |
| 1 to 17 | Not yet. You can vote in N years. |
| 0 and below | That isn't a real age. |

Do it with a **nested `if`**: inside the branch that already says "you can vote", add an `if-else` that
chooses the line. Make 60 a `final` constant next to your voting age.

Before you run it, write down what it prints for `60`, `59`, `18`, `17` and `0`. Then check.

## 2. Truth tables

Copy each table and fill in the last column. Then check one row of each by printing the expression in a
small program, with `a` and `b` set to that row's values.

| `a` | `b` | `!a \|\| b` |
|---|---|---|
| true | true | |
| true | false | |
| false | true | |
| false | false | |

| `a` | `b` | `!(a \|\| b)` |
|---|---|---|
| true | true | |
| true | false | |
| false | true | |
| false | false | |

| `a` | `b` | `a && !b \|\| !a && b` |
|---|---|---|
| true | true | |
| true | false | |
| false | true | |
| false | false | |

For the third, remember: `!` first, then `&&`, then `||`. In one sentence, what does it say about `a` and
`b`?

## 3. Stretch — no nesting

Rewrite the whole voting decision as one `else-if` chain with **no** `if` inside another `if`. Each branch's
condition may use `&&`. Run both versions on the same five ages and check they agree.

Then decide: which version would you rather read? Write one sentence saying why.

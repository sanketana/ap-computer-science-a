# Homework — Lesson 4

## 1. Ten casts

Copy this table onto paper and fill in the value of each expression — on paper first. Write `4.0`, not
`4`, when the answer is a `double`.

| # | expression | your value |
|---|---|---|
| 1 | `(int) 9.99` | |
| 2 | `(int) -9.99` | |
| 3 | `(double) 5` | |
| 4 | `5 / 2 * 2.0` | |
| 5 | `5 / 2.0 * 2` | |
| 6 | `(int) (3.7 + 0.5)` | |
| 7 | `(int) 3.7 + 0.5` | |
| 8 | `(double) (1 / 3)` | |
| 9 | `10 / 4 + 10 % 4` | |
| 10 | `(int) 2.5 * 2` | |

Then write `CastCheck.java`, which prints all ten, and mark your table. For every one you got wrong, write
one sentence: which rule did you miss?

## 2. Stretch — the doubling edge

Find the smallest positive `int` that overflows when you double it — that is, the smallest `n` for which
`n * 2` comes out negative.

Work it out from `Integer.MAX_VALUE` first, on paper. Then prove it with two `println`s: one for your `n`,
and one for `n - 1`.

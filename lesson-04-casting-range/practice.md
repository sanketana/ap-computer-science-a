# Practice — Casting and Range

Two projects for when `BillSplitter.java` works and there's time left. Take either one.

## Practice Projects

### 1. Round to the cent

Write `RoundCents.java`. Store a price that has more than two decimal places in a `double` — start with
`2.345` — and print it rounded to two decimal places, using only a cast, `*`, `+` and `/`:

```
2.345 rounds to 2.35
```

**The stretch:** make it work for `-2.345` too, giving `-2.35`. You don't know `if` yet, so write a second
expression for negative numbers and explain, in a comment, why the first one gets it wrong.

**Done when:** `2.345`, `2.344`, `19.999` and `0.005` all round correctly, and you've written down why
`(int) (4.35 * 100)` gives `434`.

### 2. The overflow clock

Write `SecondsAlive.java`. Store a number of years in an `int` and print how many seconds that is, all in
`int` arithmetic (`60 * 60 * 24 * 365` seconds a year — ignore leap years).

Find the first whole number of years that gives a negative answer. Predict it from `Integer.MAX_VALUE`
before you search.

**The stretch:** print `Integer.MAX_VALUE / secondsPerYear` and explain what that number tells you.

**Done when:** you have the exact year count where it first overflows, the wrong (negative) answer it
prints, and one sentence on why there's no error message.

**Beyond the exam:** Java has a 64-bit whole-number type, `long`, which isn't on the AP exam. Rewrite the
calculation as `(long) secondsPerYear * years` and see the right answer for the year that overflowed.

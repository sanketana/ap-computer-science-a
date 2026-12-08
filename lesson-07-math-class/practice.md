# Practice — The Math Class

Two projects for when `DiceSimulator.java` works and there's time left. Take either one.

## Practice Projects

### 1. The PIN maker

Write `PinMaker.java`, which prints a random four-digit PIN — a number from 1000 to 9999 — from a method
`newPin()` that returns it.

**The stretch:** print the PIN's four digits separately and their sum, using only `/` and `%` on the
`int` (lesson 3). No Strings.

**Done when:** you've shown on paper, with `0.0` and `0.9999999`, that 1000 and 9999 can both come up and
nothing outside them can — and the digit sum is right for three runs you checked by hand.

### 2. Savings with interest

Write `Savings.java`. Money in a savings account grows by a fixed rate each year:

```
amount = start × (1 + rate)^years
```

Write `public static double amountAfter(double start, double rate, int years)` using `Math.pow`, and print
what 1000 becomes after 10 years at 5% (a rate of `0.05`).

**The stretch:** print the amount rounded to the cent, using lesson 4's cast trick — no other method.

**Done when:** 1000 at 5% for 10 years prints `1628.89` once rounded, 0 years gives back exactly the start,
and you can say why the unrounded amount has so many decimal places.

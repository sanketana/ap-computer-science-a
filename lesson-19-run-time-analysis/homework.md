# Homework — Lesson 19

## 1. Eight counts

For each piece of code, write down how many times `x++` runs. Work on paper, with no compiler. For 6, 7 and 8,
also give the count as an expression in `n` if their `4`, `5` and `6` were `n`.

```java
// 1
for (int i = 0; i < 20; i++) { x++; }

// 2
for (int i = 1; i <= 20; i++) { x++; }

// 3
for (int i = 0; i < 20; i += 3) { x++; }

// 4
for (int i = 20; i > 0; i /= 2) { x++; }

// 5
int k = 1;
while (k < 100) {
    k *= 3;
    x++;
}

// 6
for (int i = 0; i < 4; i++) {
    for (int j = 0; j < 5; j++) { x++; }
}

// 7
for (int i = 0; i < 5; i++) {
    for (int j = 0; j <= i; j++) { x++; }
}

// 8
for (int i = 1; i <= 6; i++) {
    for (int j = i; j <= 6; j++) { x++; }
}
```

For number 5, also write down the value of `k` when the loop ends.

## 2. Check them

Put all eight into one program, each with `x` reset to 0 before it and printed after it. Mark your answers.
For every one you got wrong, write a line in your error log: what you did, and the rule.

## 3. Stretch — exactly n² / 2

Write nested loops whose inner body runs exactly `n * n / 2` times, for any even `n`. Check it with a counter
for `n` = 2, 6 and 10. There's more than one way; find one where neither loop has an `if` in it.

# Practice — Unit 1

Two projects for a student who finished the timed set with time to spare. Take either one.

## Practice Projects

### 1. Write the question

Write one original multiple-choice question on any Unit 1 topic, in the exam's format: a short piece of
code, "What is printed?", and four options A–D with exactly one correct.

**The stretch:** every wrong option must come from a **different, named** mistake — for example "integer
division", "cast in the wrong place", "`substring` end included". Write the mistake next to each option.

**Done when:** you've run the code and the correct option is exactly what it prints, each wrong option has
its mistake written beside it, and someone else (your teacher counts) has tried it.

### 2. The receipt

Write `Receipt.java`. It reads an item's name (a whole line), a price as a `double` and a quantity as an
`int`, and prints a receipt: the item name, the total, the total rounded to the nearest whole unit, and a
receipt code made of the item's first three letters followed by a random number from 100 to 999.

**The stretch:** every calculation lives in its own method that **returns** its answer — `total`,
`roundToWhole`, `receiptCode` — and `main` only reads input and prints. Use at least one thing from each
of lessons 3 to 9.

**Done when:** an item name with a space in it prints in full, the rounding is right for a total ending in
`.5`, the code's number is always three digits, and no method except `main` contains a `println`.

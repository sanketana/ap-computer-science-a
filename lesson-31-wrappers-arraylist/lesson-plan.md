# Lesson 31 — Wrapper Classes and ArrayList Methods

Unit 4 — Data Collections · Lesson 31 of 43 · 60 minutes

## 1. Lesson Theme

Lesson 30's Marks File Analyser had to read the count before it could make its arrays, because an array's
size is fixed the moment it's made. An **`ArrayList`** has no fixed size: it grows with every `add` and
shrinks with every `remove`. The old course had no ArrayList session at all, and FRQ 3 is written entirely
in ArrayLists, so this lesson and the next two carry a whole free-response question.

Two ideas, both on the Java Quick Reference:

- **Wrapper classes.** An `ArrayList` holds objects, never primitives. `Integer` wraps an `int`, `Double`
  wraps a `double`, and Java converts between them on its own: **autoboxing** when an `int` goes into an
  `Integer`, **unboxing** when it comes back out. So it's `ArrayList<Integer>`, never `ArrayList<int>`.
  `Integer.MAX_VALUE`, `Integer.MIN_VALUE`, `Integer.parseInt` (lesson 30) and `Double.parseDouble` belong to
  these classes.
- **The six `ArrayList` methods.** `add(obj)`, `add(index, obj)`, `get(index)`, `set(index, obj)`,
  `remove(index)` and `size()`. Two of them hand something back that students don't expect: **`set` returns
  the element it replaced, and `remove` returns the element it removed.** And a remove never leaves a gap:
  **every element after it shifts one place left**, so its index drops by one. An insert shifts them right.

The project is the **Shopping List**: items in an `ArrayList<String>` and their prices in a parallel
`ArrayList<Double>`, added, inserted at the front, replaced and removed, with the list printed after every
step so the shifting can be seen. It is short on purpose: the ideas are the methods' behaviour, not an
algorithm.

- **Comes from:** l24 (objects and references), l28 (arrays, indexes, parallel arrays), l30
  (`Integer.parseInt`).
- **Sets up:** l32 (traversing and removing from a list; StudentRoster), l33 (FRQ 3), l37 and l38 (searching
  and sorting lists), l42 (the mock).
- **Running threads:** **Predict → Observe → Explain** in exam shape: `remove(1)` then `get(1)`. **Returns,
  doesn't print**: `total` returns its sum. **The Quick Reference** as the list of what the exam may use.

## 2. Key Activity

**What's at index 1 now?** `PredictRemove.java` builds `[5, 7, 9]`, then runs
`int gone = nums.remove(1);` and prints `gone`, `nums.get(1)` and `nums.size()`. The student chooses from four
options (§7) before running. It prints `7 9 2`. Each wrong option is a different wrong picture: counting from
1 removes the 5; a list with a hole in it leaves `null` at index 1; and `remove` handing back `true` is how
another Java method behaves, not the one on the Quick Reference. The one picture that predicts all three
numbers: the 7 comes out and is handed back, the 9 slides left into index 1, and the list is one shorter.

The protected takeaway: **an `ArrayList` holds objects (`Integer`, `Double`, `String`), and Java boxes and
unboxes for you; `set` and `remove` hand back the old element; and every insert or remove shifts every later
element, so its index changes.**

## 3. Tools & Materials

- **Tools:** VS Code and the terminal.
- **Code files:** `code/PredictRemove.java` (the key prediction) and `code/PredictSet.java` (the
  self-check). No starter for `ShoppingList.java`; the reference version is in `solutions.md`.
- **Concept page:** `concepts.md` — why an `ArrayList`, wrapper classes and autoboxing, the six methods and
  what each returns, shifting, and printing a list.
- **The Java Quick Reference**, open at `Integer`, `Double` and `ArrayList`.
- **Board sketch:**

  ```
   import java.util.ArrayList;

   ArrayList<Integer> nums = new ArrayList<Integer>();      <- Integer, not int
   nums.add(5);  nums.add(7);  nums.add(9);                  [5, 7, 9]      size 3
   nums.add(0, 1);                                           [1, 5, 7, 9]   everything moves RIGHT
   int old = nums.set(2, 8);       old = 7                   [1, 5, 8, 9]   set hands back the old one
   int gone = nums.remove(1);      gone = 5                  [1, 8, 9]      everything after moves LEFT
   nums.get(1)  -> 8               nums.size() -> 3

   array:      int[] a = new int[3];   a[1]      a.length     fixed size
   ArrayList:  ArrayList<Integer> b;   b.get(1)  b.size()     grows and shrinks
  ```

## 4. Learning Outcomes

By the end of the session the student can:

1. Declare and create an `ArrayList` of `Integer`, `Double` or `String`, and explain why `ArrayList<int>`
   doesn't compile.
2. Use `add`, `add(index, obj)`, `get`, `set`, `remove` and `size`, and say what `set` and `remove` return.
3. Predict a list's contents, and the index of every element, after an insert or a remove.
4. Say when autoboxing and unboxing happen, and use `Integer.MAX_VALUE`, `Integer.MIN_VALUE` and
   `Integer.parseInt` from the Quick Reference.

## 5. Class Activities

A high-level map of the hour. Protect **the `PredictRemove` prediction** and **the Shopping List's insert
and remove steps**. Generic syntax confuses (curriculum S31 teacher risk): read `ArrayList<Integer>` aloud as
"an ArrayList of Integer" and move on — no theory of generics, and never `==` between two wrapper objects.

| Phase | Min | What happens | Purpose |
|---|---|---|---|
| Recap | 5 | Homework back: the word counter's `11 lines, 72 words` and the longest word. Then: "Lesson 30's file had to start with a count. Why? What if it didn't?" | The problem a fixed size causes. |
| New concept | 12 | Board sketch, top half. `import java.util.ArrayList;`. Then the compile error for `ArrayList<int>`, read aloud, and `Integer` and `Double` on the Quick Reference: autoboxing in, unboxing out. Then the six methods on the board, one line each, with the list drawn after every line. Bottom half: the array column beside the ArrayList column. | The toolkit, and its two surprises. |
| Predict → Observe → Explain | 10 | ✏️ `PredictRemove.java`, as a four-option question (§7). Run it; the student explains `7 9 2` with the board's picture. Then ✏️ `PredictSet.java`'s one line. Run it; the student explains why `eggs` came back. | Shifting, and what `remove` and `set` return. |
| Build | 20 | `ShoppingList.java` from an empty file: two lists, items and prices. Add three items, insert bread at the front, replace one with `set` and print what was replaced, remove one and print what was removed — printing both lists after every step. Then `total`, which returns the sum of the prices with an indexed loop. | The Shopping List. |
| Reflection | 8 | Explain to me: "After you inserted bread at the front, what happened to the index of every other item? Why did the two lists have to change together?" Then: "When would you still choose an array over an ArrayList?" (Fixed size known in advance; primitives; `[ ]` syntax; FRQ 4 is a 2D array.) | Indexes shift; choosing a structure. |
| Homework brief | 5 | Walk `homework.md`: the Playlist Manager and the box-and-unbox drills; stretch, moving a song to a given position. | They leave knowing exactly what to do. |

## 6. Differentiation Notes

**If the student is flying:**

- Ask them to write `removeItem(items, prices, name)`: find the item by name, remove it from both lists, and
  return its price, or `-1.0` if it isn't there. (It's lesson 32's traversal; let them find the loop.)
- Ask: "`Integer big = Integer.MAX_VALUE; big = big + 1;` — what's in `big`?" (`-2147483648`: unboxing,
  `int` arithmetic, boxing again. An `Integer` overflows exactly like an `int`.)
- Hand them `practice.md` project 1, *Canteen Queue* (first choice): an `ArrayList` used as a queue, where
  `remove(0)` serves the front. Project 2 keeps a list sorted as values arrive.

**If the student is struggling:**

- Cut: the parallel prices list. Build the Shopping List with items only; prices and `total` go to the next
  lesson's recap.
- Slow down on: **the picture of the list.** Draw boxes with indexes underneath, and redraw the whole row
  after every call — rubbing out and renumbering is the point.
- Say "an ArrayList of Integer" for `ArrayList<Integer>`, every time. Don't explain the angle brackets.
- **Never cut:** the `PredictRemove` prediction, and one insert and one remove in the Build with the list
  printed after each.

## 7. Student Templates / Starter Materials

- **Pre-filled:** `PredictRemove.java` and `PredictSet.java`, read-only until each prediction is written.
  Show this question before running `PredictRemove.java`:

  > `nums` holds `[5, 7, 9]`. What does this print?
  >
  > ```java
  > int gone = nums.remove(1);
  > System.out.println(gone + " " + nums.get(1) + " " + nums.size());
  > ```
  >
  > A. `5 9 2`
  > B. `7 null 3`
  > C. `7 9 2`
  > D. `true 9 2`

  Key: **C**, checked on JDK 21. A counts indexes from 1. B thinks a remove leaves a hole. D thinks `remove`
  returns whether it worked — the Quick Reference's `remove(int index)` returns the element.
  `PredictSet.java` prints `eggs [bread, milk, rice]`.
- **Student writes:** ✏️ an answer letter, and `PredictSet`'s line, before running; `ShoppingList.java`
  from an empty file.
- **Convention reminder:** ✏️ marks something written down before running anything.

## 8. Teacher Prep Notes

- **Before class:** run both predict files from `code/`, and the reference `ShoppingList` from
  `solutions.md`: it ends `3 items, total 224.0`. Have the Quick Reference open at the `ArrayList` entry.
- **Known gotchas:**
  1. **`ArrayList<int>`.** `error: unexpected type … required: reference, found: int`. Use `Integer`.
  2. **Array syntax on a list.** `items[0]` gives `array required, but ArrayList<String> found`;
     `items.length` gives `cannot find symbol`. It's `get(0)` and `size()`. FRQ 3's rubric takes a point for
     `[ ]` on an ArrayList, so name it now.
  3. **`prices.add(5)` on an `ArrayList<Double>`.** `incompatible types: int cannot be converted to Double`.
     Autoboxing turns an `int` into an `Integer` only, never into a `Double`. Write `5.0`.
  4. **Forgetting the import.** `cannot find symbol … class ArrayList`: add `import java.util.ArrayList;`.
  5. **`get(size())`.** The last index is `size() - 1`; `get(size())` throws `IndexOutOfBoundsException`
     (the list's version of lesson 28's exception). `add(size(), x)` is fine: it adds at the end.
  6. **Unboxing `null`.** `Integer x = null; int y = x;` throws `NullPointerException`. Rare in class; worth
     knowing when a list of objects meets an `int` variable.
- **Likely misconceptions:**
  1. *"`remove(1)` removes the value 1."* On the exam, `remove` always takes an index.
  2. *"Removing leaves an empty space."* Everything after it moves left; nothing is ever `null` unless you put
     `null` in.
  3. *"`set` adds."* It replaces; the size doesn't change.
  4. *"An `Integer` is just an `int`."* It's an object holding one. It can be `null`, and it can go in a list;
     an `int` can do neither.
- **Language note:** say **"an ArrayList of Integer"** for `ArrayList<Integer>`, **"boxing"** and
  **"unboxing"** for the conversions, and **"shift left"** / **"shift right"** for what happens to the indexes.
- **From the 2024 course:** no legacy project maps to this lesson's code. The 2024 Shopping List never existed
  (the old course had no `ArrayList` session); the Shopping List, the Playlist Manager and both practice
  projects are written for this course. The old "Collection class" session (L5 S5) sat roughly here; its
  projects went elsewhere: Permutations (`L5S5C`) to lesson 39's practice, and the `Stack` reverser (`L5S5H`)
  to the Java DSA course.

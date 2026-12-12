# Homework — Lesson 31

## 1. Playlist Manager

Write `Playlist.java`. In `main`, make an `ArrayList<String>` and add these five songs, in order:

```
Sunrise, Blue Train, Monsoon, Paper Kites, Night Bus
```

Then write two methods that change the list they're given, and test each one from `main`, printing the
list after every call:

```java
public static void moveUp(ArrayList<String> songs, int index)
public static void moveToEnd(ArrayList<String> songs, int index)
```

- `moveUp` swaps the song at `index` with the one before it. At index 0 it does nothing. Use `set` — and
  remember what `set` hands back.
- `moveToEnd` takes the song at `index` out and puts it at the end. It can be one line.

Then remove the song at index 1 from `main`, and print which song was removed **using the value `remove`
returns**.

Before you run it, write down what the list should be after each call. Starting from the five songs above,
`moveUp(songs, 2)` should give `[Sunrise, Monsoon, Blue Train, Paper Kites, Night Bus]`.

## 2. Box and unbox

Write down what each piece of code prints — or, if it doesn't compile, say why. Then type each into a
`main` and check.

```java
// 1
ArrayList<Integer> nums = new ArrayList<Integer>();
nums.add(1);
nums.add(2);
nums.add(3);
nums.remove(1);
System.out.println(nums);
```

```java
// 2
ArrayList<Integer> marks = new ArrayList<Integer>();
marks.add(7);
marks.add(0, 4);
marks.add(1, 9);
int total = 0;
for (int i = 0; i < marks.size(); i++) {
    total += marks.get(i);
}
System.out.println(marks + " " + total + " " + total / marks.size());
```

```java
// 3
Integer big = Integer.MAX_VALUE;
big = big + 1;
System.out.println(big);
```

```java
// 4
ArrayList<Double> prices = new ArrayList<Double>();
prices.add(2.5);
double first = prices.set(0, 4.0);
System.out.println(first + prices.get(0));
```

```java
// 5
ArrayList<Double> prices = new ArrayList<Double>();
prices.add(5);
```

## 3. Stretch — move a song to any position

Add:

```java
public static void moveTo(ArrayList<String> songs, int from, int to)
```

After the call, the song that was at index `from` is at index `to`, and every other song is still in the same
order. Test it moving a song forwards, backwards, and to the very front. Starting from
`[Monsoon, Paper Kites, Night Bus, Sunrise]`, `moveTo(songs, 3, 0)` gives
`[Sunrise, Monsoon, Paper Kites, Night Bus]`. Before you test `moveTo(songs, 1, 2)`, work out on paper whether
removing first changes which index `to` means.

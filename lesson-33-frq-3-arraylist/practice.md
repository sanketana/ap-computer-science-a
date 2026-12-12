# Practice — FRQ 3: ArrayList

Two projects for when the FRQ is marked and logged and there's time left. Take either one.

## Practice Projects

### 1. Rainfall Log

`assets/rainfall.txt` holds two weeks of rainfall, one day per line: a date and the millimetres of rain that
fell, separated by a comma (`2026-06-07,30.5`). There's no count line. Copy it next to your program.

Write `DayRecord.java` — a date (`String`), the rain (`double`), two accessors and a `toString` — and
`RainLog.java`, which holds an `ArrayList<DayRecord>` and has:

```java
public void loadFrom(String fileName) throws IOException
public int wetDays(double threshold)     // days with MORE than threshold mm
public double totalMm()
public DayRecord wettest()               // the first, if two tie; null if the log is empty
public int removeDry()                   // removes every day with 0.0 mm; returns how many went
```

Each one is an FRQ 3 shape: a count, a total, a best, a remove. Write each as if it were on the exam — `get`
and `size`, the count set up once, the return after the loop — and only then run it.

**The stretch:** `public int longestDryRun()`, the longest run of days **in a row** with 0.0 mm. Keep two
counts: the current run and the longest so far. Then call it again after `removeDry()` and explain the answer.

**Done when:** `main` prints `14 days, 82.0 mm`, `Over 5 mm: 5 days`, `Wettest: 2026-06-07 30.5`, and
`Removed 7 dry days, 7 left`; `wettest()` on an empty log returns `null`; and for the stretch,
`longestDryRun()` is `3` before the removal and `0` after it.

### 2. Set an FRQ 3

Write your own FRQ 3 in the exam's format, for someone else to answer:

- a record class shown as a partial definition: at least two accessors with comments, no code;
- a class holding an `ArrayList` of those records, and the header and comment of **one** method to write,
  with any preconditions and postconditions;
- a worked example: the list's contents in a table, the call, and what it returns (and what the list holds
  afterwards, if it changes);
- a 5-point scoring guide in the official shape — every element reached, the accessors, the comparison, the
  count or collection, the algorithm — with at least one "will not earn the point if" line for each;
- a model answer.

**The stretch:** make the method need **two** of the shapes from the concepts page at once — a filter that
also counts, or a remove that also collects — and write two wrong answers: one that earns every point except
the algorithm, and one that loses only the access point.

**Done when:** your model answer compiles, and a `main` with the example's data prints exactly the example's
answer; each scoring criterion is something a reader could decide yes or no; and your teacher has answered the
question under time and been marked with your guide.

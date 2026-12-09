# Practice — Data Ethics and Data Sets

Two projects for when `SurveyRecord` is done and there's time left. Take either one.

## Practice Projects

### 1. Anonymise it

Exact values identify people; bands don't, as easily. Write `Generaliser.java` with three `static` methods
that turn an exact value into a band:

```java
public static String ageBand(int age)        // 13 to 15 -> "13-15", 16 to 18 -> "16-18", anything else -> "other"
public static String pinPrefix(String pin)   // "560034" -> "560XXX"; not 6 characters long -> "unknown"
public static String heightBand(int cm)      // 167 -> "160s", 160 -> "160s", 159 -> "150s"
```

Test each one at its edges in a `main`: 12, 13, 15, 16, 18 and 19 for ages; a four-digit PIN.

**The stretch:** write `SafeRecord.java`, whose constructor is given the **raw** values — an age, a PIN and a
height — and stores **only the bands**, using your `Generaliser` methods. There must be no way to get an exact
value back out of a `SafeRecord`: no field holds one. Make two records for different people and show that
their `toString()` is the same.

**Done when:** every edge value gives the band in the comments above; `new SafeRecord(15, "560034", 167)`
prints `13-15, 560XXX, 160s`; and you can point to the line where the exact age stops existing.

### 2. Who answered?

A school has 10,000 students. 40% live in the hostel, and 70% of them use the library after 8 pm; 60% are
day scholars, and 10% of them do. The school runs an **online poll at 10 pm**: each hostel student is online
with probability 0.6, each day scholar with probability 0.15.

Write `PollSimulator.java`. Loop over 10,000 students; for each one use `Math.random()` to decide hostel or
day, whether they use the library, and whether they answer the poll. Print the true percentage for the whole
school and the percentage the poll reports.

Before you run it, write down: will the poll's answer be too high or too low, and by roughly how much?

**The stretch:** the school knows its own hostel share (40%). Count the poll's answers **separately** for
hostel and day students, work out each group's rate, and combine them in the school's proportions:
`0.4 × hostel rate + 0.6 × day rate`. Print that **reweighted** estimate.

**Done when:** the poll reports roughly 53% while the school's true figure is roughly 34%; the reweighted
estimate is within 2 percentage points of the true figure on every run; and you can explain, in one
sentence, why reweighting can't fix a group that nobody from answered.

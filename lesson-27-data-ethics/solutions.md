# Solutions — Lesson 27 (teacher only)

## 1. One app's data

There's no single answer. A full-marks write-up names five specific things (in the app's words where
possible), links each to a feature or says honestly that it can't find one, and labels each identifying,
sensitive, both or neither **with a reason**. Look for:

- **Contacts, location, device identifiers** labelled identifying. Location history is both: it identifies
  (home and school addresses fall out of it) and it's sensitive (where someone goes).
- **A feature named for each item.** "Location — needed for nearby friends" is a good answer; "location —
  needed to improve the service" is the app's phrase, not a feature: push for which one.
- **Consent described accurately.** Most students will find they agreed once, at sign-up. A good answer
  notices the difference between that and a choice per item (an app asking for location when a feature first
  needs it).
- **Who's missing** names a group the app's users under-represent: people without smartphones, people who
  opted out, younger users who aren't allowed an account.

Answers that paste real personal data (their own phone number, location) instead of describing the kind of
data: talk it through, and have them redact it. That is the lesson.

## 2. Finish SurveyRecord

The reference is in §4. Check three things: no field beyond grade, sleep and screens unless the student gave a
reason the question needs it; `isShortOfSleep()` uses `<` 8.0 and **returns**; the paragraph at the top names
each dropped field with a reason, not just "not needed".

## 3. Stretch — one field to stop collecting

There's no single answer. An example of the shape, for a generic fitness app:

> **Field:** precise GPS location on every walk. **Used for:** drawing the route on a map. **Lost without
> it:** the route map; the step count and distance still work from the phone's motion sensor. **Why the risk
> outweighs it:** a year of routes shows where I live, where I go to school and when the house is empty, and
> the app keeps it on its servers. **If not dropped:** store the route on the phone only, or cut the first and
> last 500 metres of every route before it's uploaded.

Good answers admit what is lost, and offer a smaller change if the big one is refused.

## 4. Classwork — `SurveyRecord.java` (reference)

```java
// Lesson 27 — SurveyRecord: one row of the sleep-and-screens survey, holding only what the question needs.
// The question: does screen time go with less sleep, in grades 9 to 12?
// Kept: grade, sleep hours, screen hours. Dropped: the name, date of birth, phone and address identify the
// student and the question never needs to contact anyone; travel and height play no part in the question and
// help identify; "sees counsellor" is sensitive and not part of the question.

public class SurveyRecord {
    private int grade;
    private double sleepHours;
    private double screenHours;

    public SurveyRecord(int grade, double sleepHours, double screenHours) {
        this.grade = grade;
        this.sleepHours = sleepHours;
        this.screenHours = screenHours;
    }

    public int getGrade() {
        return grade;
    }

    public double getSleepHours() {
        return sleepHours;
    }

    public double getScreenHours() {
        return screenHours;
    }

    /** Returns true if this student sleeps less than the 8 hours recommended for teenagers. */
    public boolean isShortOfSleep() {
        return sleepHours < 8.0;
    }

    public String toString() {
        return "Grade " + grade + ": " + sleepHours + " h sleep, " + screenHours + " h screens";
    }

    public static void main(String[] args) {
        SurveyRecord a = new SurveyRecord(11, 6.0, 5.5);
        SurveyRecord b = new SurveyRecord(9, 8.5, 3.0);
        SurveyRecord c = new SurveyRecord(12, 7.0, 3.5);
        System.out.println(a + " | short of sleep: " + a.isShortOfSleep());
        System.out.println(b + " | short of sleep: " + b.isShortOfSleep());
        System.out.println(c + " | short of sleep: " + c.isShortOfSleep());
    }
}
```

It prints:

```
Grade 11: 6.0 h sleep, 5.5 h screens | short of sleep: true
Grade 9: 8.5 h sleep, 3.0 h screens | short of sleep: false
Grade 12: 7.0 h sleep, 3.5 h screens | short of sleep: true
```

Students who keep `travel` "because it might matter" — ask which part of the question it answers. Students
who drop `grade` have a defensible answer (the question is about sleep and screens), as long as they say the
class can no longer compare grades.

## 5. Practice projects

**Anonymise it**, the three methods:

```java
// Practice — Anonymise it: turn exact values into bands, so a value no longer points at one person.

public class Generaliser {
    /** Returns "13-15" or "16-18" for ages in those ranges, and "other" for any other age. */
    public static String ageBand(int age) {
        if (age >= 13 && age <= 15) {
            return "13-15";
        } else if (age >= 16 && age <= 18) {
            return "16-18";
        }
        return "other";
    }

    /** Keeps the first three digits of a six-digit PIN code: "560034" becomes "560XXX". */
    public static String pinPrefix(String pin) {
        if (pin.length() != 6) {
            return "unknown";
        }
        return pin.substring(0, 3) + "XXX";
    }

    /** Rounds a height down to its ten: 167 becomes "160s". */
    public static String heightBand(int cm) {
        return (cm / 10) * 10 + "s";
    }

    public static void main(String[] args) {
        System.out.println(ageBand(15) + " " + ageBand(16) + " " + ageBand(12) + " " + ageBand(18));
        System.out.println(pinPrefix("560034") + " " + pinPrefix("5600"));
        System.out.println(heightBand(167) + " " + heightBand(160) + " " + heightBand(159));
    }
}
```

It prints `13-15 16-18 other 16-18`, then `560XXX unknown`, then `160s 160s 150s`. `(cm / 10) * 10` is
integer division doing the rounding down: 167 / 10 is 16.

**The stretch**, `SafeRecord`:

```java
// Practice — Anonymise it, the stretch: the raw values come in, and only the bands are ever stored.
// There is no getter for an exact age, PIN or height because no field holds one.

public class SafeRecord {
    private String ageBand;
    private String area;
    private String heightBand;

    public SafeRecord(int age, String pin, int heightCm) {
        ageBand = Generaliser.ageBand(age);
        area = Generaliser.pinPrefix(pin);
        heightBand = Generaliser.heightBand(heightCm);
    }

    public String getAgeBand() {
        return ageBand;
    }

    public String getArea() {
        return area;
    }

    public String getHeightBand() {
        return heightBand;
    }

    public String toString() {
        return ageBand + ", " + area + ", " + heightBand;
    }

    public static void main(String[] args) {
        SafeRecord r = new SafeRecord(15, "560034", 167);
        SafeRecord s = new SafeRecord(14, "560078", 163);
        System.out.println(r);
        System.out.println(s);
        System.out.println(r.toString().equals(s.toString()));
    }
}
```

It prints `13-15, 560XXX, 160s` twice, then `true`: two different students, one band each. The exact age stops
existing when the constructor returns — it was only ever a parameter.

**Who answered?**:

```java
// Practice — Who answered? A late-night online poll of a school, and how its answer is biased.
// 40% of students live in the hostel; 70% of them use the library after 8 pm. 60% are day
// scholars; 10% of them do. The poll only reaches students online after 10 pm.

public class PollSimulator {
    public static final int STUDENTS = 10000;

    public static void main(String[] args) {
        int trueYes = 0;
        int answered = 0;
        int answeredYes = 0;

        for (int i = 0; i < STUDENTS; i++) {
            boolean hostel = Math.random() < 0.4;
            boolean usesLibrary;
            boolean online;
            if (hostel) {
                usesLibrary = Math.random() < 0.7;
                online = Math.random() < 0.6;
            } else {
                usesLibrary = Math.random() < 0.1;
                online = Math.random() < 0.15;
            }
            if (usesLibrary) {
                trueYes++;
            }
            if (online) {
                answered++;
                if (usesLibrary) {
                    answeredYes++;
                }
            }
        }

        double truePercent = 100.0 * trueYes / STUDENTS;
        double pollPercent = 100.0 * answeredYes / answered;
        System.out.println("Whole school: " + truePercent + "% use the library after 8 pm");
        System.out.println("The poll:     " + pollPercent + "% (" + answered + " answered)");
    }
}
```

Three runs gave a whole-school figure of 33–34% and a poll of about 53%, with about 3,300 students answering.
The expected values are 0.4 × 0.7 + 0.6 × 0.1 = 34% for the school; the poll hears from 2,400 hostel
students (1,680 yes) and 900 day scholars (90 yes), so 1,770 / 3,300 ≈ 53.6%.

**The stretch**, reweighted:

```java
// Practice — Who answered?, the stretch: reweight the poll so each group counts as much as it
// does in the school, not as much as it turned up online.

public class PollSimulator {
    public static final int STUDENTS = 10000;
    public static final double HOSTEL_SHARE = 0.4;

    public static void main(String[] args) {
        int trueYes = 0;
        int hostelAnswered = 0;
        int hostelYes = 0;
        int dayAnswered = 0;
        int dayYes = 0;

        for (int i = 0; i < STUDENTS; i++) {
            boolean hostel = Math.random() < HOSTEL_SHARE;
            boolean usesLibrary;
            boolean online;
            if (hostel) {
                usesLibrary = Math.random() < 0.7;
                online = Math.random() < 0.6;
            } else {
                usesLibrary = Math.random() < 0.1;
                online = Math.random() < 0.15;
            }
            if (usesLibrary) {
                trueYes++;
            }
            if (online && hostel) {
                hostelAnswered++;
                if (usesLibrary) {
                    hostelYes++;
                }
            } else if (online) {
                dayAnswered++;
                if (usesLibrary) {
                    dayYes++;
                }
            }
        }

        double truePercent = 100.0 * trueYes / STUDENTS;
        double pollPercent = 100.0 * (hostelYes + dayYes) / (hostelAnswered + dayAnswered);
        double hostelRate = (double) hostelYes / hostelAnswered;
        double dayRate = (double) dayYes / dayAnswered;
        double weighted = 100.0 * (HOSTEL_SHARE * hostelRate + (1 - HOSTEL_SHARE) * dayRate);

        System.out.println("Whole school: " + truePercent + "%");
        System.out.println("The poll:     " + pollPercent + "%");
        System.out.println("Reweighted:   " + weighted + "%");
    }
}
```

Three runs printed reweighted estimates of 34.1%, 34.1% and 34.0% against true figures of 33.0%, 33.7% and
34.2% — all within 2 points. Reweighting works because both groups answered, just in the wrong proportions. If
no day scholar had been online, there would be no day rate to weight: a group with no answers can't be
corrected for — it has to be asked some other way.

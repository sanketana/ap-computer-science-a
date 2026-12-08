# Solutions — Lesson 20 (teacher only)

## 1. The Unit 2 practice set

Every question is original. Each snippet was run on JDK 21, and the keyed answer is the actual output
(question 3 was checked for every `a` and `b` from 0 to 10; question 11 for `n` = 1, 4 and 7; question 5's
option D was run and stopped after it printed `2 2 2 …`).

**Key:** 1 C · 2 B · 3 D · 4 A · 5 B · 6 C · 7 A · 8 D · 9 C · 10 A · 11 D · 12 B.

| Q | topic | correct | where the wrong options come from |
|---|---|---|---|
| 1 | 2.3 | `CB` | A: the first `if` taken as part of the chain; B: every true condition run; D: the second `if` read as false |
| 2 | 2.5 | `two` | A: `&&` read as `\|\|`; C: the `\|\|` evaluated as false; D: no short-circuit, so `y / x` divides by 0 |
| 3 | 2.6 | `a <= 5 && b > 3` | A: parts flipped, `\|\|` kept; B: `>` flipped to `<`, not `<=`; C: the `!` dropped |
| 4 | 2.7 | `3 1` | 50, 16, 5, 1. B: one pass too many; C: `n` taken as 0 at the end; D: stopped a pass early |
| 5 | 2.8 | B | A: the update moved before the body (`5 8 11 14`); C: the boundary off (`2 5 8`); D: no braces, so only the print is in the loop — `2` forever |
| 6 | 2.9 | `0` | values are -3, -1, -4, -2, -5. A: the intended maximum; B: the minimum; D: the first value |
| 7 | 2.9 | `2704` | B: digits not reversed; C: the 0 dropped; D: the digit sum |
| 8 | 2.10 | `2` | A: counted `"a"`s instead of `"an"`; B: stopped after the first; C: the `- 1` in the bound overlooked |
| 9 | 2.10 | `pae` | A: positions counted from 1; B: the step `+= 2` ignored; D: built on the left, as in reversing |
| 10 | 2.11 | A | B: the inner loop taken to start at 1; C: the inner bound read as `j <= i`; D: the `println` missed |
| 11 | 2.12 | `n * (n + 1) / 2` | A: multiplied as if the bounds were fixed; B: `j < i`'s count, not `j = i` to `n - 1`; C: the outer loop only |
| 12 | 2.4 | `QS` | A: the inner chain read as running nothing; C: the outer `else` taken; D: both inner branches run |

Question 6 is worth a sentence in the debrief: the code "works" — it prints a number — and the number is wrong,
because the maximum started at 0. Question 11 is the triangle from lesson 19 the other way up: rows of `n`,
`n − 1`, … 1.

## 2. Mark it and log it

There's no single answer. Look for "why" entries that name a rule ("the inner loop restarts every pass")
rather than an attitude ("rushed"). Compare with today's FRQ rows and lesson 10's log: a reason that appears in
all three is the next recap's re-teach.

## 3. Stretch — a second FRQ 1

**Model answer**, with the test version of `stepsOn` that returns the question's example data:

```java
// Sanketana FRQ 1 practice — StepTracker, model solution with a test version of stepsOn.
// In the question, stepsOn's implementation is not shown; this one returns fixed test data.

public class StepTracker {
    /** Returns the number of steps walked on the given day. Precondition: day >= 1.
     *  (Test data: days 1 to 10 are 8000, 12000, 10500, 3000, 11000, 10000, 15000, 9999, 10000, 20000.) */
    public static int stepsOn(int day) {
        if (day == 1) {
            return 8000;
        } else if (day == 2) {
            return 12000;
        } else if (day == 3) {
            return 10500;
        } else if (day == 4) {
            return 3000;
        } else if (day == 5) {
            return 11000;
        } else if (day == 6) {
            return 10000;
        } else if (day == 7) {
            return 15000;
        } else if (day == 8) {
            return 9999;
        } else if (day == 9) {
            return 10000;
        } else if (day == 10) {
            return 20000;
        }
        return 0;
    }

    /** Part A. Returns the length of the longest run of consecutive days, from day 1 to day lastDay
     *  inclusive, on which the steps walked were at least goal. Returns 0 if no day reached goal.
     *  Precondition: lastDay >= 1, goal > 0 */
    public static int longestStreak(int goal, int lastDay) {
        int current = 0;
        int longest = 0;
        for (int day = 1; day <= lastDay; day++) {
            if (stepsOn(day) >= goal) {
                current++;
                if (current > longest) {
                    longest = current;
                }
            } else {
                current = 0;
            }
        }
        return longest;
    }

    /** Part B. Returns digits with a comma between every group of three digits, counting from the right.
     *  Precondition: digits.length() >= 1; digits contains only the characters 0 to 9. */
    public static String withCommas(String digits) {
        String result = "";
        String rest = digits;
        while (rest.length() > 3) {
            result = "," + rest.substring(rest.length() - 3) + result;
            rest = rest.substring(0, rest.length() - 3);
        }
        return rest + result;
    }

    public static void main(String[] args) {
        System.out.println(longestStreak(10000, 10));
        System.out.println(longestStreak(10000, 7));
        System.out.println(longestStreak(12000, 10));
        System.out.println(longestStreak(25000, 10));
        System.out.println(longestStreak(10000, 1));
        System.out.println(longestStreak(8000, 3));
        System.out.println(withCommas("1234567"));
        System.out.println(withCommas("999"));
        System.out.println(withCommas("1000"));
        System.out.println(withCommas("123456"));
        System.out.println(withCommas("7"));
    }
}
```
Prints `3`, `3`, `1`, `0`, `0`, `3`, `1,234,567`, `999`, `1,000`, `123,456`, `7`; run on JDK 21.

**Scoring guide (7 points).**

| Part A — `longestStreak` (4) | earned when… | not earned when… |
|---|---|---|
| A1 Calls `stepsOn` with an `int` day | any call with an `int` argument, even if the result isn't stored | the call is on an object, has the wrong number of arguments, or `stepsOn` is never called |
| A2 Considers every day from 1 to `lastDay` inclusive in a loop | the loop's first and last values are 1 and `lastDay` | the loop starts at 0 (there is no day 0) or stops before `lastDay` |
| A3 Compares each day's steps with `goal`, adding to the current run or resetting it | `>=` against `goal`; the run goes up on a yes and back to 0 on a no | `>` instead of `>=`, or the run never resets |
| A4 Returns the longest run (algorithm) | the longest is updated whenever the current run beats it, including a run that lasts to `lastDay`; it is returned | the longest is only updated when a run ends, so a run reaching `lastDay` is lost (`longestStreak(8000, 3)` gives 0); the current run is returned; anything is printed |

| Part B — `withCommas` (3) | earned when… | not earned when… |
|---|---|---|
| B1 Works through `digits` in a loop, more than one group or position | the loop's bounds reach every digit and stop | the loop runs past the end, or never runs for a 4-digit string |
| B2 Takes groups of three from the right with `substring` called correctly | `substring(len - 3)` and `substring(0, len - 3)`, or the same by position | groups counted from the left (`"1000"` gives `"100,0"`), or `substring` with out-of-range arguments |
| B3 Returns the correct String (algorithm) | commas only between groups; none at the start for lengths 3, 6, 9…; the result is returned | a leading comma (`",999"`), a missing last group, or the String printed |

Common alternatives that earn full marks: Part A keeping a count of the current run and comparing at the
end of every pass rather than only on a yes; Part B walking left to right with a position counter and adding
a comma before position `i` when `(digits.length() - i) % 3 == 0` and `i > 0`.

## 4. Classwork — WeatherStation, timed

The question is `assets/frq-1-weather-station.txt`, written for this course.

**Model answer**, with the test version of `rainfallAt` that returns the question's example data:

```java
// Sanketana FRQ 1 practice — WeatherStation, model solution with a test version of rainfallAt.
// In the question, rainfallAt's implementation is not shown; this one returns fixed test data.

public class WeatherStation {
    /** Returns the rainfall, in mm, recorded in the given hour. Precondition: 0 <= hour <= 23.
     *  (Test data: 0 except hours 3, 7, 8 and 15.) */
    public static int rainfallAt(int hour) {
        if (hour == 3) {
            return 4;
        } else if (hour == 7) {
            return 9;
        } else if (hour == 8) {
            return 9;
        } else if (hour == 15) {
            return 2;
        }
        return 0;
    }

    /** Part A. Returns the hour from start to end, inclusive, with the most rainfall;
     *  if several hours tie for the most, returns the earliest of them.
     *  Precondition: 0 <= start <= end <= 23 */
    public static int wettestHour(int start, int end) {
        int bestHour = start;
        int most = rainfallAt(start);
        for (int hour = start + 1; hour <= end; hour++) {
            int rain = rainfallAt(hour);
            if (rain > most) {
                most = rain;
                bestHour = hour;
            }
        }
        return bestHour;
    }

    /** Part B. Returns the first letter of each word of name, followed by the number of words.
     *  Precondition: name has at least one word; words are separated by single spaces;
     *  name does not start or end with a space. */
    public static String stationCode(String name) {
        String code = name.substring(0, 1);
        int words = 1;
        for (int i = 1; i < name.length(); i++) {
            if (name.substring(i - 1, i).equals(" ")) {
                code += name.substring(i, i + 1);
                words++;
            }
        }
        return code + words;
    }

    public static void main(String[] args) {
        System.out.println(wettestHour(0, 23));
        System.out.println(wettestHour(8, 23));
        System.out.println(wettestHour(10, 14));
        System.out.println(wettestHour(15, 15));
        System.out.println(wettestHour(0, 5));
        System.out.println(stationCode("North Hill Farm"));
        System.out.println(stationCode("Kew"));
        System.out.println(stationCode("Lower Glen Road Weir"));
    }
}
```
Prints `7`, `8`, `10`, `15`, `3`, `NHF3`, `K1`, `LGRW4`; run on JDK 21.

**Scoring guide (7 points).**

| Part A — `wettestHour` (4) | earned when… | not earned when… |
|---|---|---|
| A1 Calls `rainfallAt` with an `int` hour | any call with an `int` argument, even if the result isn't stored | the call is on an object, has the wrong number of arguments, or `rainfallAt` is never called |
| A2 Considers every hour from `start` to `end` inclusive in a loop | the loop's first and last values are `start` and `end` | the loop starts at 0 or stops before `end` |
| A3 Compares rainfall amounts and updates both the largest amount and its hour | inside the loop, with `>` (or `>=` — the tie is A4's job) | only one of the two is updated, or the comparison is with something other than the running best |
| A4 Returns the correct hour (algorithm) | the running best starts at `start`'s rainfall (or below any possible amount) and its hour at `start`; ties go to the earliest; the hour is returned | the best starts at hour 0; `>=` makes ties go to the latest; the amount is returned; anything is printed |

| Part B — `stationCode` (3) | earned when… | not earned when… |
|---|---|---|
| B1 Looks at more than one position of `name` in a loop | the loop's bounds let it reach every character | the loop runs past the end or never runs |
| B2 Finds where each word starts, with String methods called correctly | a space (via `substring` or `indexOf`) is used to find the letter after it, and the first letter is included | the first word's letter is missed, or a String method is called with the wrong arguments |
| B3 Returns the correct code (algorithm) | the letters are built in order and the word count is appended; the result is returned | the count is off by one, letters are skipped, or the code is printed |

Common alternatives that earn full marks: Part A storing only the best hour and calling
`rainfallAt(bestHour)` each time it compares; Part B counting spaces and adding 1, or repeatedly using
`indexOf(" ")` on a shrinking copy of `name`.

Record the timed score out of 7 at the top of the student's file. If they finished untimed as well, record both.

## 5. Practice projects

**Break the rubric**, all four broken answers and a test harness:

```java
// Break the rubric — four answers to wettestHour, each with one mistake, run on the example data.

public class BreakTheRubric {
    /** Test data: 0 mm every hour except 4 at hour 3, 9 at hours 7 and 8, 2 at hour 15. */
    public static int rainfallAt(int hour) {
        if (hour == 3) {
            return 4;
        } else if (hour == 7 || hour == 8) {
            return 9;
        } else if (hour == 15) {
            return 2;
        }
        return 0;
    }

    /** 1. Starts the best hour at 0, not at start: wrong when every hour is dry and start > 0. */
    public static int startsAtZero(int start, int end) {
        int bestHour = 0;
        int most = 0;
        for (int hour = start; hour <= end; hour++) {
            if (rainfallAt(hour) > most) {
                most = rainfallAt(hour);
                bestHour = hour;
            }
        }
        return bestHour;
    }

    /** 2. Uses >= instead of >: a tie goes to the latest hour, not the earliest. */
    public static int latestTie(int start, int end) {
        int bestHour = start;
        int most = rainfallAt(start);
        for (int hour = start + 1; hour <= end; hour++) {
            if (rainfallAt(hour) >= most) {
                most = rainfallAt(hour);
                bestHour = hour;
            }
        }
        return bestHour;
    }

    /** 3. Loops while hour < end: the hour end is never looked at. */
    public static int missesEnd(int start, int end) {
        int bestHour = start;
        int most = rainfallAt(start);
        for (int hour = start + 1; hour < end; hour++) {
            if (rainfallAt(hour) > most) {
                most = rainfallAt(hour);
                bestHour = hour;
            }
        }
        return bestHour;
    }

    /** 4. Finds the right hour, then returns the rainfall instead of the hour. */
    public static int returnsAmount(int start, int end) {
        int bestHour = start;
        int most = rainfallAt(start);
        for (int hour = start + 1; hour <= end; hour++) {
            if (rainfallAt(hour) > most) {
                most = rainfallAt(hour);
                bestHour = hour;
            }
        }
        return most;
    }

    /** The correct answer, for comparison. */
    public static int wettestHour(int start, int end) {
        int bestHour = start;
        int most = rainfallAt(start);
        for (int hour = start + 1; hour <= end; hour++) {
            if (rainfallAt(hour) > most) {
                most = rainfallAt(hour);
                bestHour = hour;
            }
        }
        return bestHour;
    }

    /** Prints every version's answer for one call. */
    public static void test(int start, int end) {
        System.out.println("(" + start + ", " + end + "): right " + wettestHour(start, end)
                + " | 1: " + startsAtZero(start, end) + " | 2: " + latestTie(start, end)
                + " | 3: " + missesEnd(start, end) + " | 4: " + returnsAmount(start, end));
    }

    public static void main(String[] args) {
        test(0, 23);
        test(10, 14);
        test(14, 15);
        test(0, 2);
    }
}
```
Prints, on JDK 21:

```
(0, 23): right 7 | 1: 7 | 2: 8 | 3: 7 | 4: 9
(10, 14): right 10 | 1: 0 | 2: 14 | 3: 10 | 4: 0
(14, 15): right 15 | 1: 15 | 2: 15 | 3: 14 | 4: 2
(0, 2): right 0 | 1: 0 | 2: 2 | 3: 0 | 4: 0
```

Each is wrong on at least one call: 1 on `(10, 14)` (says 0, an hour outside the range); 2 on `(0, 23)` and
`(10, 14)` (the latest of a tie); 3 on `(14, 15)` (never reaches 15); 4 everywhere except `(0, 2)`. The
stretch — right by luck: 1 on `(0, 23)` or `(14, 15)`; 2 on `(14, 15)`; 3 on `(0, 23)` or `(10, 14)`; 4 on
`(0, 2)`, where the wettest hour and its rainfall are both 0. Against the scoring guide in §3, answers 1, 2 and 4 lose
only A4, the algorithm point; answer 3 loses A2 as well, because its loop stops before `end`. One small slip
costs the algorithm point however good the rest is — the point of the exercise.

**Set an FRQ 1** — a complete model of what a student might produce:

> **QuizTracker.** A student takes a quiz up to 10 times. The helper method `scoreOn(int attempt)` returns the
> score on attempt 1 to 10 (implementation not shown).
>
> **Part A.** `public static int firstPass(int target)` returns the first attempt, from 1 to 10, whose score
> is at least `target`, or -1 if none is. With scores 40, 55, 52, 71, 68, 80, 90, 85, 88, 95:
> `firstPass(70)` returns 4; `firstPass(96)` returns -1.
>
> **Part B.** `public static String hideDigits(String code)` returns `code` with every digit replaced by
> `"#"`. `hideDigits("AB12-x9")` returns `"AB##-x#"`; `hideDigits("none")` returns `"none"`.
>
> **Scoring guide.** A1 calls `scoreOn` with an `int`. A2 considers attempts 1 to 10 in a loop. A3 compares
> each score with `target` using `>=`. A4 (algorithm) returns the first passing attempt, and -1 only after
> every attempt has failed. B1 looks at every character in a loop. B2 decides correctly whether a character
> is a digit. B3 (algorithm) builds and returns the new String with every non-digit kept in place.

The model answer, with a testable `scoreOn`:

```java
// A model "set your own FRQ 1": QuizTracker, with a test version of scoreOn.
// In the question as set, scoreOn's implementation would not be shown.

public class QuizTracker {
    /** Returns the score on the given attempt. Precondition: 1 <= attempt <= 10.
     *  (Test data: 40, 55, 52, 71, 68, 80, 90, 85, 88, 95.) */
    public static int scoreOn(int attempt) {
        String data = "40 55 52 71 68 80 90 85 88 95 ";
        int start = (attempt - 1) * 3;
        return Integer.parseInt(data.substring(start, start + 2));
    }

    /** Part A. Returns the first attempt, from 1 to 10, whose score is at least target;
     *  returns -1 if no attempt reaches target. */
    public static int firstPass(int target) {
        for (int attempt = 1; attempt <= 10; attempt++) {
            if (scoreOn(attempt) >= target) {
                return attempt;
            }
        }
        return -1;
    }

    /** Part B. Returns code with every digit replaced by "#".
     *  Example: hideDigits("AB12-x9") returns "AB##-x#". */
    public static String hideDigits(String code) {
        String result = "";
        for (int i = 0; i < code.length(); i++) {
            String ch = code.substring(i, i + 1);
            if ("0123456789".indexOf(ch) != -1) {
                result += "#";
            } else {
                result += ch;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(firstPass(70) + " " + firstPass(40) + " " + firstPass(95) + " " + firstPass(96));
        System.out.println(hideDigits("AB12-x9") + " " + hideDigits("none") + " " + hideDigits("2026"));
    }
}
```
Prints `4 1 10 -1`, then `AB##-x# none ####`; run on JDK 21. Check a student's own question against the
same three tests: the model answer runs and matches every example; each point can be judged yes or no; and
Part B can't be done with one `indexOf` call.

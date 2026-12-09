# AP Computer Science A (Java) — Curriculum

<!-- This is the spine, and the single source for everything written about this course.
     Baseline it with `git tag spine-v1` before writing lessons.

     Decisions, not delivery. No clock times, no minute-by-minute breakdowns, no scripted wording —
     those are the lesson plan's job. A session's duration in the heading is as fine-grained as
     timing gets in this file. -->

**Everything else is derived from this file.** The course's front page in the view, and any brochure
copy handed to a designer, are *rendered* from the sections below. They are outputs, not documents —
there is no second file to keep in sync, and nothing in them is a fact this file doesn't already
hold. When the spine changes, they change with it.

**The file itself is internal.** Sections down to and including `## Questions parents ask` are
parent-safe and are what the derived views draw on. Everything from `## The 43 sessions` onward —
teacher risks, named cuts, open questions — is for whoever is building and teaching the course, and
is never shown to a parent as-is.

**Course id:** `ap-computer-science-a`  ·  **Track:** text-code  ·  **Sessions:** 43 × 60 min  ·  **Ages:** 14–18  ·  **Format:** 1:1, live online

## Promise

By the end of this course a student can read, trace and write Java at the level the AP Computer
Science A exam asks for under the 2025–26 syllabus. They will have written around 35 programs of their
own, from a first printed line to searching and sorting lists and grids of objects, and practised each
of the four free-response question types against the clock, marked the way College Board marks them.
We don't promise a score. We make sure nothing on the syllabus is met for the first time in the exam
room, and that the student and their parent can see, question by question, where the marks are being
won and lost.

## Who this is for

**Comes from.** Students in Grades 9–12, taught one-to-one. Many have written some Python or block code; the course
assumes no Java and starts from an empty file. It does move quickly: a student who has never
programmed at all will need more time per unit than the session count allows, and we say so at the
start rather than in March.

**Suits a student who…**
- is taking the AP Computer Science A exam in May, through their school or as an independent candidate;
- has an AP class at school that moves too fast, or no AP class at all;
- wants to study computer science or engineering and wants the first college course behind them.

**Not the right course if…**
- the student wants to build apps or games for their own sake: this course is shaped by the exam, and
  our project courses suit that better;
- the exam is less than four months away and the student has never programmed — the honest answer
  then is a later exam date or a slower start.

**What you need.**
- A laptop (Windows, Mac or Linux) that can install the Java Development Kit and VS Code, both free.
  We help set this up before the first session.
- An exam registration. Students register through their school's AP coordinator or, for independent
  candidates, an authorised test centre. Parents arrange this; we can't register on a student's behalf,
  and the deadline falls in the autumn before the exam.
- Two to three hours a week of practice between sessions, rising in the last six weeks.

## Tiers

| id | title | lessons | what changes for the student |
|---|---|---|---|
| objects-methods | Unit 1 — Using Objects and Methods | l01–l10 | can write, run and trace short programs, call methods and use Strings |
| selection-iteration | Unit 2 — Selection and Iteration | l11–l20 | can make decisions and loops, and predict exactly what they will do |
| class-creation | Unit 3 — Class Creation | l21–l26 | can design and write a complete class from a written specification |
| data-collections | Unit 4 — Data Collections | l27–l40 | can store, search, sort and process data in arrays, ArrayLists, 2D arrays and files |
| exam-prep | Exam preparation | l41–l43 | can sit both sections of the exam under timed conditions |

## Capstone

There is no build capstone; the course ends with a full-length practice exam and a review built from
the student's own error log (S41–S43). The largest single build is the grid game in S35, which draws on
all four units: a class for the board, a 2D array of state, loops and conditions to find a winner.

## What a parent sees

- A short note at the end of each of the four units: what was covered, what is solid, what needs more.
- Two short checks partway through (after Unit 1 and after Unit 3) and a longer one at the end. They
  are there to tell the teacher what to go back over, not to produce a grade.
- Four practice free-response questions, each marked out of the official points, so the trend across
  the year is visible in the same terms as the exam.
- A full practice exam near the end, with the marks broken down by unit and question type.
- The student keeps every program they wrote.

**What we ask of you.** Two to three hours of practice a week between sessions, more in the final six
weeks, including two 90-minute sittings at home for the practice exam. Arranging the exam registration
with the school or a test centre.

## Questions parents ask

**Will my child get a 5?** We don't promise a score. You will see free-response marks and a practice
exam in the exam's own terms, so you can judge where things stand well before May.

**My child takes AP CSA at school. Isn't this duplication?** It runs alongside: the same four units in
the same order, so the teacher can match the school's pace and go deeper where the class went fast.

**Is this the current syllabus?** Yes. College Board revised the course for 2025–26, cutting it from
ten units to four and dropping inheritance. This course was rebuilt for the new version.

**When should we start?** The course is 43 sessions. At two a week that is about 22 weeks, so for a May
exam the start should be no later than early December. At one a week, start the previous summer.

**What if we miss sessions?** Sessions are rescheduled. The two unit checkpoints (S10, S20) can absorb
a lost session if the student is on track, but missing more than a few in the spring is hard to recover.

**Does my child need to know programming already?** No, but it helps. A complete beginner can do it,
with the extra time noted above.

<!-- Everything below this line is internal. -->

## The 43 sessions

> The table is the summary view. Where it and the per-session blocks under `## Sessions in detail`
> disagree, the blocks are correct.

### Block 1 · Unit 1 — Using Objects and Methods (S1–S10)

| # | Session | Focus | Ships |
|---|---|---|---|
| 1 | Your first Java program | compile, run, exact output | FavouriteSports.java |
| 2 | Variables and primitive types | int, double, boolean | ExamMarks.java |
| 3 | Expressions and operators | integer division and % | Calculator.java (start) |
| 4 | Casting and range of variables | casts and overflow | BillSplitter.java |
| 5 | Input, comments and documentation | Scanner; pre- and postconditions | ReceptionistBot.java |
| 6 | Writing and calling methods | parameters and return | **Calculator.java, one method per operation** |
| 7 | The Math class | random numbers in a range | DiceSimulator.java |
| 8 | Objects: instances of classes | references and null | RectangleDemo.java |
| 9 | String methods | substring and indexOf | UsernameGenerator.java |
| 10 | Unit 1 checkpoint | first check; error log | Error log started |

### Block 2 · Unit 2 — Selection and Iteration (S11–S20)

| # | Session | Focus | Ships |
|---|---|---|---|
| 11 | Boolean expressions and if | branching | VotingBot.java |
| 12 | Nested ifs and compound booleans | && \|\| ! and short-circuit | ReportCard.java |
| 13 | Equivalent boolean expressions | De Morgan; == vs equals | LeapYear.java, two ways |
| 14 | while loops | loop until a condition | ReverseOrder.java |
| 15 | for loops | counted loops | MultiplicationTable.java |
| 16 | Loop algorithms | sum, max, count, primes | PrimeChecker.java |
| 17 | String algorithms | traversing a String | **Palindrome.java** |
| 18 | Nested loops | loops inside loops | NumberPattern.java |
| 19 | Informal run-time analysis | counting executions | LoopCounter.java |
| 20 | Unit 2 checkpoint and FRQ 1 | timed FRQ, official rubric | **First FRQ 1, scored** |

### Block 3 · Unit 3 — Class Creation (S21–S26)

| # | Session | Focus | Ships |
|---|---|---|---|
| 21 | Anatomy of a class | designing a class | Car.java |
| 22 | Constructors | starting state | BankAccount.java (start) |
| 23 | Accessors, mutators and encapsulation | protecting state | BankAccount.java + ATM.java |
| 24 | Passing and returning objects | references as parameters | Bank transfers |
| 25 | static, scope and this | class-wide state | **BankAccount.java, complete** |
| 26 | FRQ 2: class design practice | timed FRQ, official rubric | **First FRQ 2, scored** |

### Block 4 · Unit 4 — Data Collections (S27–S40)

| # | Session | Focus | Ships |
|---|---|---|---|
| 27 | Data ethics and data sets | what to collect, what to drop | SurveyRecord.java |
| 28 | Arrays | create and traverse | TempManager.java |
| 29 | Array algorithms | shift, rotate, duplicates | DuplicateEliminator.java |
| 30 | Reading text files | File and Scanner | MarksFileAnalyser.java |
| 31 | Wrapper classes and ArrayList methods | a list that grows | ShoppingList.java |
| 32 | ArrayList traversal and algorithms | removing safely | **StudentRoster.java** |
| 33 | FRQ 3: ArrayList practice | timed FRQ, official rubric | **First FRQ 3, scored** |
| 34 | 2D arrays | rows and columns | IdentityMatrix.java |
| 35 | 2D array algorithms | grids of objects | **TicTacToe.java** |
| 36 | FRQ 4: 2D array practice | timed FRQ, official rubric | **First FRQ 4, scored** |
| 37 | Linear and binary search | halving the search | Search.java |
| 38 | Selection and insertion sort | sorting by hand and in code | SortRecords.java |
| 39 | Recursion | the call stack | TileCounter.java |
| 40 | Recursive binary search and merge sort | divide and conquer | MergeSort.java |

### Block 5 · Exam preparation (S41–S43)

| # | Session | Focus | Ships |
|---|---|---|---|
| 41 | Summative check | the course's final check | Results by unit |
| 42 | Full mock review | both sections, marked | **Full mock, marked** |
| 43 | Targeted review | the student's own errors | Exam-day plan |

**35 working Java programs, 4 free-response questions marked against the official rubric, and one full
practice exam.**

## Sessions in detail

Blocks and their ranges match the table above and `course.yaml: tiers`. Cross-cutting practices and
the FRQ session marker are defined once in the appendices and referred to inline.

### Block 1 · Unit 1 — Using Objects and Methods (S1–S10)

The exam's Unit 1 (15–25% of the multiple-choice section). Its job is to make the student exact: the
MCQ section asks for printed output and expression values character by character, so every session
here trains prediction before it trains building. Students *use* objects (String, Scanner, a provided
Rectangle) before they *write* classes in Unit 3 — that is the College Board order, and it is
deliberate. Not in this block: `switch`, `char` arithmetic, or any Java outside the AP subset
(cross-cutting practice 1). Two anchor projects start here: the calculator (S3 → S6) grows rather than
being rewritten.

#### S1 · Your first Java program  (l01, objects-methods, 60 min)
**New concepts:** class · main method · print vs println · escape sequences · compile vs run
**Project:** Favourite Sports Printer

**What this session is for.** The student goes from nothing to a program they have compiled and run
themselves, and learns on day one that the exact characters printed matter. The multiple-choice section
rewards exact output prediction from the first unit, so the habit starts here.

**Concepts introduced.**
- what the compiler does, and what the JVM runs
- `class` and `main` as required scaffolding — named now, explained properly in S8 and S21
- `System.out.println` vs `System.out.print`
- string literals and the escapes `\n`, `\"`, `\\`
- a compile error vs wrong output — met by doing

**Predict-then-run.** A six-line program mixing `print`, `println` and one `\n`. The student writes the
exact output, line breaks included, before compiling.

**Build.** `FavouriteSports.java` from an empty file, written in a plain editor and compiled with `javac`
in the terminal, then opened in VS Code (cross-cutting practice 3). No starter.

**Deliverable.** `FavouriteSports.java`: two sports and five players with ratings, neatly formatted.

**Depends on / Feeds.** none → S2, S3.

**Homework.** A scorecard printer for the student's favourite team; stretch: line the columns up with `\t`.

**Teacher risk.** JDK and VS Code setup eats the hour. Cut: the VS Code half — run everything from the
plain editor and terminal, and make VS Code setup part of the homework. Send the setup checklist before S1.

#### S2 · Variables and primitive types  (l02, objects-methods, 60 min)
**New concepts:** int · double · boolean · declaration · assignment · final

**What this session is for.** Storing and updating values in the three primitive types the exam uses,
and starting the trace-table habit — a column per variable, a row per line — that every later trace
depends on.

**Concepts introduced.**
- declaring a variable vs assigning to it
- `int`, `double`, `boolean`, and what each cannot hold
- `final` constants and naming rules
- `String` met in passing as a non-primitive type

**Predict-then-run.** Five assignments where one variable is reassigned from another. The student fills
a trace table, then prints the values.

**Build.** `ExamMarks.java`: marks for several subjects stored in variables and printed with totals.

**Deliverable.** `ExamMarks.java`.

**Depends on / Feeds.** S1 → S3, S4.

**Homework.** Add three subjects and a `final int MAX_MARKS`; stretch: print each mark as a percentage.

**Teacher risk.** Students coming from Python push back on declaring types and lose time arguing it.
Cut: naming rules (they live on the concepts page); keep the trace table.

#### S3 · Expressions and operators  (l03, objects-methods, 60 min)
**New concepts:** arithmetic operators · precedence · integer division · % · compound assignment · ++ and --
**Project:** Pocket Calculator — *anchor*

**What this session is for.** Arithmetic is the most-traced thing on the multiple-choice section, and
integer division and `%` are its two most reliable traps. After this the student evaluates any
arithmetic expression by hand.

**Concepts introduced.**
- `+ - * / %` and precedence, left to right
- `7 / 2` vs `7.0 / 2`
- `%` for remainders, even and odd, and the last digit of a number
- `+= -= *= /= %= ++ --`
- `+` between a String and numbers: `"1" + 2 + 3` vs `1 + 2 + "3"`

**Predict-then-run.** Eight expressions on one card; the student writes each value before running any of
them, laid out as four-option questions (cross-cutting practice 2).

**Build.** `Calculator.java` performing all five operations on two numbers set in the code. Input arrives
in S6, so nothing written today is thrown away.

**Deliverable.** `Calculator.java` (first version).

**Depends on / Feeds.** S2 → S4, S6, S16.

**Homework.** `DigitSplitter.java`: split a 3-digit number into its digits with `/` and `%`; stretch:
reverse the number using only `/` and `%`.

**Teacher risk.** String concatenation rules derail the session. Cut: concatenation moves to S9.
Old S8 taught "`==` vs `===`"; `===` is not Java and is not taught.

#### S4 · Casting and range of variables  (l04, objects-methods, 60 min)
**New concepts:** casting · truncation · rounding by cast · Integer.MAX_VALUE · overflow
**Project:** Bill Splitter

**What this session is for.** Predicting results when `int` and `double` meet. Casting questions are
short, frequent and easy to lose marks on.

**Concepts introduced.**
- automatic widening from `int` to `double`
- `(int)` truncates toward zero; `(int)(x + 0.5)` rounds a positive number
- casting one operand of a division to get a decimal result
- `Integer.MAX_VALUE`, `Integer.MIN_VALUE`, and overflow

**Predict-then-run.** `(int)(7 / 2.0)`, `(double)(7 / 2)` and `(double) 7 / 2`: three values, written first.

**Build.** `BillSplitter.java`: split a total among friends, round each share, and show what is left over.

**Deliverable.** `BillSplitter.java`.

**Depends on / Feeds.** S3 → S7, S16.

**Homework.** Trace ten casting expressions on paper, then check them in code; stretch: find the smallest
`int` that overflows when doubled.

**Teacher risk.** Overflow feels abstract and invites a long detour. Cut: the overflow demo goes to the
concepts page; casting itself is never cut.

#### S5 · Input, comments and documentation  (l05, objects-methods, 60 min)
**New concepts:** Scanner · comments · Javadoc · preconditions · postconditions · APIs
**Project:** Hotel Receptionist Bot

**What this session is for.** Programs that read input, and a student who can read and write
documentation. Documenting code is 10–15% of the multiple-choice section, mostly as preconditions and
postconditions.

**Concepts introduced.**
- `Scanner`: `nextInt`, `nextDouble`, `nextLine`, and the leftover-newline bug
- `//`, `/* */` and `/** */` comments
- preconditions and postconditions
- what an API and a library are; reading a class's documentation

**Predict-then-run.** `nextInt()` followed by `nextLine()`: the student predicts what name gets read, then
runs it and sees the empty string.

**Build.** `ReceptionistBot.java`: asks a guest's name, nights and room type, and prints a summary.

**Deliverable.** `ReceptionistBot.java`.

**Depends on / Feeds.** S2–S4 → S6, S30.

**Homework.** Write preconditions and postconditions for three given method headers; stretch: find one
in the Java Quick Reference whose precondition surprised you.

**Teacher risk.** The `nextLine` bug consumes the build time. Cut: multi-line comments; keep
pre- and postconditions.

#### S6 · Writing and calling methods  (l06, objects-methods, 60 min)
**New concepts:** method signature · parameters · return · void · static method calls · overloading
**Project:** Pocket Calculator — *anchor*

**What this session is for.** Breaking a program into methods. FRQ 1 is "write two methods", so every
later session assumes this one landed.

**Concepts introduced.**
- the parts of a signature; parameters vs arguments
- return types vs `void`; `return` ends the method
- calling static methods in the same class and in another class
- overloading by parameter list
- primitives are passed by value — met by doing

**Predict-then-run.** A method changes its `int` parameter. Does the caller's variable change?

**Build.** `Calculator.java` from S3 refactored: one method per operation, plus Scanner input from S5.
Existing lines are moved into methods, not rewritten.

**Deliverable.** **`Calculator.java` with a method per operation and user input.**

**Depends on / Feeds.** S3, S5 → S7, S8, S20 and every FRQ.

**Homework.** Overloaded `int` and `double` versions of each operation; stretch: `max3` written by calling a
two-argument `max`.

**Teacher risk.** Students print inside a method instead of returning — the FRQ rubric penalises exactly
that. Cut: overloading moves to homework; returning is never cut.

#### S7 · The Math class  (l07, objects-methods, 60 min)
**New concepts:** Math.abs · Math.pow · Math.sqrt · Math.random · random ints in a range
**Project:** Dice Simulator

**What this session is for.** Calling a library class's static methods, and the random-range formula,
which appears in some form on almost every exam.

**Concepts introduced.**
- `Math.abs`, `Math.pow` (returns a `double`), `Math.sqrt`
- `Math.random()` returns a value from 0 up to, but not including, 1
- `(int)(Math.random() * range) + min`, and where the range ends

**Predict-then-run.** The smallest and largest values `(int)(Math.random() * 6) + 1` can produce.

**Build.** `DiceSimulator.java`: roll two dice, print each roll and the sum; run it ten times and record
what comes up.

**Deliverable.** `DiceSimulator.java`.

**Depends on / Feeds.** S4, S6 → S8, S14 (homework uses it).

**Homework.** `DistanceCalculator.java` using `sqrt` and `pow`; stretch: a random integer between two
numbers the user types.

**Teacher risk.** Off-by-one in the range formula. Protect the boundary prediction; cut the
distance-formula derivation if time runs short.

#### S8 · Objects: instances of classes  (l08, objects-methods, 60 min)
**New concepts:** class vs object · new · constructor call · reference · null · instance method
**Project:** Rectangle Comparer

**What this session is for.** Naming what the student has already used: `String` and `Scanner` are
objects. Students use objects before they write classes, and aliasing — two references to one object —
is introduced here because it recurs in Units 2–4.

**Concepts introduced.**
- a class as the blueprint, an object as one instance
- `new` and calling a constructor with arguments
- a reference variable holds where the object is, not the object
- two references to one object
- `null` and `NullPointerException`
- instance methods vs static methods

**Predict-then-run.** `Rectangle r2 = r1; r2.setWidth(10);` — what does `r1.getWidth()` print?

**Build.** Using a provided `Rectangle` class (provided, read but not written — plumbing, and that is
fine), create three rectangles and report which has the largest area.

**Deliverable.** `RectangleDemo.java`.

**Depends on / Feeds.** S6, S7 → S9, S13, S21, S24.

**Homework.** Predict the output of five aliasing snippets; stretch: mark the lines that throw a
`NullPointerException`.

**Teacher risk.** The session turns into a lecture on memory. Cut: memory diagrams beyond the first; keep
the aliasing prediction.

#### S9 · String methods  (l09, objects-methods, 60 min)
**New concepts:** immutability · length · substring · indexOf · equals · compareTo · StringIndexOutOfBoundsException
**Project:** Username Generator

**What this session is for.** The String methods on the Java Quick Reference. FRQ 1 Part B always calls
them, and the multiple-choice section tests their boundaries.

**Concepts introduced.**
- Strings are objects and immutable
- indexes run from 0 to `length() - 1`
- `substring(a, b)` stops before `b`; `substring(a)` runs to the end
- `indexOf` returns -1 when nothing is found
- `equals` vs `==`, and `compareTo`'s sign
- `+` between Strings and numbers (moved here from S3)

**Predict-then-run.** `"COMPUTER".substring(2, 5)` and `indexOf` of a letter that isn't there.

**Build.** `UsernameGenerator.java`: from a full name, build a username from the first initial, the
surname and the name's length. No loops yet, so no reversal here.

**Deliverable.** `UsernameGenerator.java`.

**Depends on / Feeds.** S5, S8 → S13, S17, S20.

**Homework.** An email checker using `indexOf` (an `@`, then a dot after it); stretch: swap first and last
names.

**Teacher risk.** The off-by-one at the end of `substring`. Protect the prediction; cut `compareTo` to
the concepts page if needed.

#### S10 · Unit 1 checkpoint  (l10, objects-methods, 60 min)
**What this session is for.** Consolidate Unit 1 in exam form before conditions and loops arrive, and
start the error log the rest of the course builds on (cross-cutting practice 4).

**Session shape.** The first formative check (`formative-1`, 10 questions, 15 minutes, weighted to
`predict`). Re-teach whatever it shows — usually integer division, casting or `substring`. Then a timed
set of Unit 1 multiple-choice questions, marked together, each miss entered in the error log with its
reason.

**Deliverable.** The error log, started.

**Depends on / Feeds.** S1–S9 → S43.

**Homework.** The Unit 1 practice set: Sanketana-written multiple-choice questions in exam format
(cross-cutting practice 7).

**Teacher risk.** The formative shows a gap too large to re-teach in the time. Cut: the timed set
becomes homework; the re-teach is never cut.

### Block 2 · Unit 2 — Selection and Iteration (S11–S20)

The exam's Unit 2 (25–35% of the multiple-choice section) and the material of FRQ 1. Every session
ends with the student able to say exactly how many times something runs and which branch is taken.
Not in this block: `switch` and `do-while`, which are outside the AP subset; old courses taught both.
De Morgan's laws sit here, in S13, not at the end of the course where the old sheet had them.

#### S11 · Boolean expressions and if  (l11, selection-iteration, 60 min)
**New concepts:** relational operators · boolean expressions · if · if-else · else-if chains
**Project:** Voting Bot

**What this session is for.** Programs that choose. The order of an `else-if` chain decides the answer
when conditions overlap, and that is what the exam tests.

**Concepts introduced.**
- `== != < > <= >=` and boolean variables
- `if`, `if-else`, `else-if` chains
- only the first true branch in a chain runs

**Predict-then-run.** An `else-if` chain with overlapping conditions, run with three inputs; the student
names the branch for each before running.

**Build.** `VotingBot.java`: reads an age and reports whether the person can vote, and in how many years.

**Deliverable.** `VotingBot.java`.

**Depends on / Feeds.** S2, S5 → S12.

**Homework.** `GradeChecker.java` mapping a mark to a grade; stretch: grade boundaries held in `final`
constants.

**Teacher risk.** Fast students find this easy and drift. Cut nothing; move straight into S12's
compound conditions if there is time.

#### S12 · Nested ifs and compound booleans  (l12, selection-iteration, 60 min)
**New concepts:** nested if · && · || · ! · short-circuit evaluation · truth tables
**Project:** Report Card

**What this session is for.** Combining conditions, and short-circuit evaluation — a favourite
multiple-choice trap because it decides whether code crashes.

**Concepts introduced.**
- nested `if` and when it can become one compound condition
- `&&`, `||`, `!` and their precedence
- short-circuit evaluation
- truth tables

**Predict-then-run.** `x != 0 && 10 / x > 2` with `x = 0`: crash or not? Then the same with the operands
swapped.

**Build.** `ReportCard.java`: pass, merit or distinction across three subjects, with a rule that any one
fail means a fail.

**Deliverable.** `ReportCard.java`.

**Depends on / Feeds.** S11 → S13, S16.

**Homework.** Voting Bot Advanced: add nested conditions; stretch: rewrite each nested `if` as one
compound condition.

**Teacher risk.** Short-circuit evaluation stays abstract. Protect the prediction. Cut: the truth-table
drill moves to homework.

#### S13 · Equivalent boolean expressions  (l13, selection-iteration, 60 min)
**New concepts:** De Morgan's laws · equivalent expressions · == vs equals for objects
**Project:** Leap Year Finder

**What this session is for.** Deciding whether two conditions mean the same thing, and comparing
objects correctly. Both appear as multiple-choice questions whose wrong answers look right.

**Concepts introduced.**
- De Morgan's laws
- proving equivalence with a truth table
- `==` compares references; `equals` compares contents (returning to S8's aliasing)

**Predict-then-run.** `!(a && b)` against `!a && !b` for all four input pairs, filled in before running.

**Build.** `LeapYear.java` with two methods — nested `if`s and a single boolean expression — tested on the
same list of years to show they agree.

**Deliverable.** `LeapYear.java`, two ways.

**Depends on / Feeds.** S8, S9, S12 → S17.

**Homework.** Ten De Morgan rewrites; stretch: find an input where a wrong rewrite gives a different answer.

**Teacher risk.** `equals` gets squeezed out at the end. Cut: if time runs short, `equals` becomes a
predict set in homework — but it is set, not dropped.

#### S14 · while loops  (l14, selection-iteration, 60 min)
**New concepts:** while · loop condition · loop update · sentinel value · infinite loop · off-by-one
**Project:** Reverse Order Generator

**What this session is for.** Repeating until a condition fails, and counting exactly how many times a
loop body runs.

**Concepts introduced.**
- `while`, its condition and its update
- sentinel-controlled loops
- infinite loops, and how to stop a running program
- off-by-one errors at the boundary

**Predict-then-run.** `while (i < 10) i += 3;` from `i = 0`: how many times does it run, and what is `i`
at the end?

**Build.** `ReverseOrder.java`: counts down from a number the user types.

**Deliverable.** `ReverseOrder.java`.

**Depends on / Feeds.** S11 → S15, S16.

**Homework.** A number-guessing game that ends on a sentinel value, using S7's random range; stretch:
count the guesses.

**Teacher risk.** An infinite loop in the first ten minutes. Show how to stop it before it happens. Cut:
sentinels move to homework.

#### S15 · for loops  (l15, selection-iteration, 60 min)
**New concepts:** for · converting for ↔ while · loop-variable scope
**Project:** Multiplication Table

**What this session is for.** Counted loops, and treating `for` and `while` as the same loop written two
ways — the exam asks students to convert between them.

**Concepts introduced.**
- the three parts of a `for` header
- the same loop as `for` and as `while`
- a loop variable doesn't exist after the loop

**Predict-then-run.** `for (int i = 1; i <= 10; i += 2)`: how many times, and the last value printed.

**Build.** `MultiplicationTable.java` for any number the user types.

**Deliverable.** `MultiplicationTable.java`.

**Depends on / Feeds.** S14 → S16, S18.

**Homework.** FizzBuzz; stretch: FizzBuzz again as a `while` loop.

**Teacher risk.** Easy for students who know Python, which leaves the hour short of work. Cut nothing;
start S16's algorithms early.

#### S16 · Loop algorithms  (l16, selection-iteration, 60 min)
**New concepts:** sum and average · min and max · counting · divisibility · digit extraction
**Project:** Prime Checker

**What this session is for.** The standard loop algorithms FRQ 1 expects students to write without
thinking, and the initialisation mistakes that break them.

**Concepts introduced.**
- running sum and average
- running minimum and maximum, and what to start them at
- counting matches
- divisibility and digit extraction with `%` and `/`

**Predict-then-run.** A running maximum that starts at 0, fed only negative numbers.

**Build.** `PrimeChecker.java`: an `isPrime` method, then a loop that lists every prime below N.

**Deliverable.** `PrimeChecker.java`.

**Depends on / Feeds.** S3, S4, S6, S12, S14, S15 → S19, S20, S28.

**Homework.** FizzBuzz 2 plus Oddish vs Evenish (is a number's digit sum odd or even?); stretch: list the
perfect numbers below 10,000.

**Teacher risk.** Too many algorithms for one hour. Cut: digit extraction (it is in the homework); protect
the max-initialisation prediction.

#### S17 · String algorithms  (l17, selection-iteration, 60 min)
**New concepts:** traversing a String · counting occurrences · reversing · building a new String
**Project:** Palindrome Checker

**What this session is for.** Loops over Strings with `substring` — the shape of most FRQ 1 Part B
answers.

**Concepts introduced.**
- `substring(i, i + 1)` to look at one character
- counting occurrences of a letter or a word
- reversing by building a new String
- finding and replacing part of a String

**Predict-then-run.** A loop using `i <= str.length()` with `substring(i, i + 1)`: what happens on the
last pass?

**Build.** `Palindrome.java`: reverse a word, compare with `equals`, and report whether it is a palindrome.

**Deliverable.** **`Palindrome.java`.**

**Depends on / Feeds.** S9, S13, S15 → S19, S20, S39.

**Homework.** Count vowels in a sentence and replace one word with another; stretch: count overlapping
matches of `"aa"` in `"aaaa"`.

**Teacher risk.** Index boundaries take the whole build. Cut: find-and-replace moves to homework.

#### S18 · Nested loops  (l18, selection-iteration, 60 min)
**New concepts:** nested iteration · inner-loop counts · patterns
**Project:** Number Pattern

**What this session is for.** Loops inside loops, and counting how many times the inner body runs when
its bound depends on the outer variable — the setup for 2D arrays and sorting.

**Concepts introduced.**
- the inner loop runs completely for each pass of the outer one
- inner bounds that depend on the outer variable
- printing patterns row by row

**Predict-then-run.** How many stars a nested loop prints when the inner bound is the outer variable.

**Build.** `NumberPattern.java`: a triangle of numbers whose height the user chooses.

**Deliverable.** `NumberPattern.java`.

**Depends on / Feeds.** S15 → S19, S34, S38.

**Homework.** Pyramid Printer; stretch: a hollow square.

**Teacher risk.** Pattern-making absorbs the hour. Cut: the second pattern.

#### S19 · Informal run-time analysis  (l19, selection-iteration, 60 min)
**New concepts:** statement execution counts · comparing algorithms informally
**Project:** Loop Counter

**What this session is for.** Counting how many times a statement runs, which the exam asks directly.
This replaces the old course's Big-O session: the exam asks for counts, not notation.

**Concepts introduced.**
- counting executions of a single loop
- nested loops: n × m, and the triangular count when the inner bound depends on the outer
- comparing two algorithms by their counts

**Predict-then-run.** Counts for three loop shapes, written down before a counter variable checks them.

**Build.** `LoopCounter.java`: the same three loops with a counter added to each.

**Deliverable.** `LoopCounter.java`.

**Depends on / Feeds.** S14–S18 → S37, S38.

**Homework.** Eight statement-count problems; stretch: write a loop that runs exactly n² / 2 times.

**Teacher risk.** The algebra for the triangular count. Cut: the formula; trace small values of n instead.

#### S20 · Unit 2 checkpoint and FRQ 1 practice  (l20, selection-iteration, 60 min)
**FRQ session** — see appendix.

**What this session is for.** The first timed free-response question. FRQ 1 (Methods and Control
Structures, 7 points: Part A 4, Part B 3) is built from everything in Units 1 and 2.

**Session shape.** The FRQ session shape, using a Sanketana-written FRQ 1 in the 2025–26 format
(WeatherStation). The 2026 released FRQ 1 is set inside a class and its Part A is a constructor, so it waits
for S22's homework. Misses go into the error log.

**Deliverable.** **The first FRQ 1, scored out of 7.**

**Depends on / Feeds.** S6, S9, S11–S19 → S26, S42.

**Homework.** The Unit 2 practice set (cross-cutting practice 7); stretch: a second FRQ 1 under time,
Sanketana-written in the 2025–26 format.

**Teacher risk.** The student can't finish in 22 minutes. Record the timed score, then let them finish
untimed. Cut: the second scoring pass.

### Block 3 · Unit 3 — Class Creation (S21–S26)

The exam's Unit 3 (10–18% of the multiple-choice section) and all of FRQ 2. A small unit on the
multiple-choice section but a whole free-response question, so the block leans towards writing complete
classes. Not in this block: inheritance, polymorphism and interfaces, removed from the exam in 2025–26
and moved to the Java DSA follow-on course. The bank account is the anchor: started in S22 and extended
in each session to S25.

#### S21 · Anatomy of a class  (l21, class-creation, 60 min)
**New concepts:** class design · private instance variables · public methods · abstraction
**Project:** Car

**What this session is for.** Moving from using classes to writing them, starting from a description in
words — exactly how FRQ 2 is set.

**Concepts introduced.**
- what a class should hold, from a written description
- `private` instance variables and `public` methods
- abstraction: what the user of a class doesn't need to see
- design choices affect the people who use a program — the reflection question (cross-cutting practice 6)

**Predict-then-run.** Another class reads a `private` field directly: compile error or not?

**Build.** `Car.java` (make, fuel level, distance travelled) and `CarDemo.java`, which creates two cars and
drives them.

**Deliverable.** `Car.java` and `CarDemo.java`.

**Depends on / Feeds.** S6, S8 → S22–S26.

**Homework.** Add a method that reports whether the car can make a given trip; stretch: refuel with a
limit.

**Teacher risk.** Design discussion runs long. Cut: the second car in `CarDemo`.

#### S22 · Constructors  (l22, class-creation, 60 min)
**New concepts:** constructor · default values · parameterised constructor · shadowing
**Project:** Bank Account — *anchor*

**What this session is for.** Giving every object a valid starting state, and the shadowing bug that
loses FRQ 2 points.

**Concepts introduced.**
- default constructor vs parameterised constructor
- default values: 0, 0.0, `false`, `null`
- a parameter with the same name as a field hides it; `this.balance = balance` fixes it (`this` is
  covered properly in S25)

**Predict-then-run.** A constructor whose parameter shares the field's name, without `this`. What does
the getter return?

**Build.** `BankAccount.java` with owner and balance, two constructors, and a small test program.

**Deliverable.** `BankAccount.java` (first version).

**Depends on / Feeds.** S21 → S23, S24, S25.

**Homework.** Add an account type and a third constructor. Then the 2026 released FRQ 1 (linked from AP
Central, not copied), 22 minutes timed, marked against the official scoring guidelines and logged; its
Part A is a constructor. Stretch: reject a negative opening balance.

**Teacher risk.** None in particular; it is a short session. If ahead, start S23's mutators.

#### S23 · Accessors, mutators and encapsulation  (l23, class-creation, 60 min)
**New concepts:** accessor · mutator · validation · toString · void vs returning methods
**Project:** Bank Account — *anchor*

**What this session is for.** Methods that read and change an object while protecting its state — the
core of FRQ 2's method points.

**Concepts introduced.**
- getters and setters, and when not to write a setter
- validating inside a mutator
- `toString`
- `void` methods vs methods that return a value

**Predict-then-run.** `withdraw` more than the balance: what does the account do?

**Build.** `BankAccount.java` gains `deposit`, `withdraw` and `toString`. `ATM.java` drives it with a menu loop.

**Deliverable.** `BankAccount.java` and `ATM.java`.

**Depends on / Feeds.** S22 → S24, S25, S26.

**Homework.** Finish the ATM menu with a transaction count; stretch: refuse a withdrawal that would leave
less than a minimum balance.

**Teacher risk.** The ATM menu loop eats the hour. Cut: the menu moves to homework; the account methods
stay.

#### S24 · Passing and returning objects  (l24, class-creation, 60 min)
**New concepts:** object parameters · changing an object through a reference · returning objects · null checks
**Project:** Bank Account — *anchor*

**What this session is for.** What really happens when an object is passed to a method — a classic
multiple-choice trap, and essential for every collection question in Unit 4.

**Concepts introduced.**
- a method can change the object a parameter refers to
- reassigning the parameter changes nothing for the caller
- methods that return a new object
- checking for `null`

**Predict-then-run.** `transfer(from, to, amount)` changes both accounts; a method that reassigns its
parameter changes neither. The student predicts both.

**Build.** `BankAccount.transfer`, and `Bank.java` holding three accounts and moving money between them.

**Deliverable.** `BankAccount.java` with transfers, and `Bank.java`.

**Depends on / Feeds.** S8, S23 → S25, S31, S32.

**Homework.** Aliasing trace drills; stretch: a method that returns a new account combining two.

**Teacher risk.** Reassigning and changing an object blur together. Protect the prediction; cut the third
account.

#### S25 · static, scope and this  (l25, class-creation, 60 min)
**New concepts:** static variable · static method · local vs instance scope · access modifiers · this
**Project:** Bank Account — *anchor*

**What this session is for.** State that belongs to the class rather than one object, and the scope rules
that decide which variable a name means.

**Concepts introduced.**
- static variables and methods
- local, parameter and instance scope
- `public` and `private`
- `this`: the current object

**Predict-then-run.** A static counter after three accounts are created; then a local variable that
shadows an instance variable.

**Build.** `BankAccount` gains a static account count and automatically assigned account numbers. This
replaces the old course's "global variables" session — Java has none.

**Deliverable.** **`BankAccount.java`, complete.**

**Depends on / Feeds.** S22–S24 → S26.

**Homework.** A scope bug hunt (the 2024 age calculator, which never compiled), then the Pizza Ordering App
with a static order counter; stretch: a static interest rate applied to every account.

**Teacher risk.** Static vs instance needs more than one example. Cut: access modifiers beyond
`public`/`private` (none are on the exam).

#### S26 · FRQ 2: class design practice  (l26, class-creation, 60 min)
**FRQ session** — see appendix.

**What this session is for.** Writing a complete class from a specification against the clock. FRQ 2
(Class Design, 7 points) is marked on the header, the fields, the constructor and each method.

**Session shape.** The FRQ session shape, using the 2026 released FRQ 2, linked not copied. A class-writing
checklist (header, private fields, constructor, return types) is shown before the timer starts.

**Deliverable.** **The first FRQ 2, scored out of 7.**

**Depends on / Feeds.** S20, S21–S25 → S42. The second formative check (`formative-2`) runs after this
session, in S27's recap.

**Homework.** The Unit 3 practice set (cross-cutting practice 7); stretch: a second FRQ 2 under time,
Sanketana-written in the 2025–26 format.

**Teacher risk.** Public fields and a missing constructor cost easy points. The checklist is there for
that; if it still happens, it goes in the error log before anything else.

### Block 4 · Unit 4 — Data Collections (S27–S40)

The exam's largest unit (30–40% of the multiple-choice section) and two of the four FRQs: FRQ 3 is
ArrayList-only and FRQ 4 is a 2D array. The block runs data ethics, arrays, files, ArrayLists, 2D
arrays, then searching, sorting and recursion. Searching, sorting and recursion are traced on the exam,
not written; students still write small versions here, because writing one is the fastest way to learn
to trace one. Not in this block: linked lists, stacks, queues, HashMap, 3D arrays, bubble sort,
quicksort and writing files. All of those move to the Java DSA follow-on course.

#### S27 · Data ethics and data sets  (l27, data-collections, 60 min)
**New concepts:** privacy and consent · bias in data · re-identification · records and fields
**Project:** Survey Record

**What this session is for.** The exam now asks about the responsible use of data (2–10% of the
multiple-choice section). This session opens Unit 4 by deciding what a data set should and shouldn't
hold, before any code stores one. The second formative check runs in the recap slot.

**Concepts introduced.**
- consent, privacy and who a data set affects
- bias in what gets collected
- a data set as records (rows) and fields (columns)
- fields that identify a person even without a name

**Predict-then-run.** Given a class survey with names removed, the student predicts whether anyone can
still be identified, then tries it from three fields.

**Build.** `SurveyRecord.java`: a Unit 3-style class for one survey row, holding only the fields the
student decided to keep.

**Deliverable.** `SurveyRecord.java` and a one-paragraph note on what was dropped and why.

**Depends on / Feeds.** S21–S25 → S30, S32, S38.

**Homework.** A short write-up on one app's data practices; stretch: propose one field it should stop collecting.

**Teacher risk.** The formative check and the discussion between them crowd out the build. Cut: the
build moves to homework; the discussion is never cut.

#### S28 · Arrays  (l28, data-collections, 60 min)
**New concepts:** array creation · index · length · traversal · enhanced for · ArrayIndexOutOfBoundsException
**Project:** Temp Manager

**What this session is for.** Fixed-size collections and the two ways to walk one, including the
enhanced-for limitation the exam keeps testing.

**Concepts introduced.**
- `new int[7]`, initialiser lists, default values
- indexes and `length`
- traversing with `for` and enhanced `for`
- `ArrayIndexOutOfBoundsException`

**Predict-then-run.** An enhanced `for` loop that assigns to its loop variable. Does the array change?

**Build.** `TempManager.java`: a week of temperatures, the average and the hottest day.

**Deliverable.** `TempManager.java`.

**Depends on / Feeds.** S15, S16 → S29, S30, S31, S34.

**Homework.** Max Min Finder; stretch: the second-highest value in one pass.

**Teacher risk.** None in particular; if ahead, start S29.

#### S29 · Array algorithms  (l29, data-collections, 60 min)
**New concepts:** duplicates · shifting · rotating · reversing · adjacent pairs · all/any checks
**Project:** Duplicate Eliminator

**What this session is for.** The standard array algorithms, which turn up as multiple-choice
completions and as parts of FRQs.

**Concepts introduced.**
- checking for duplicates
- shifting and rotating, and why the order of copying matters
- reversing in place
- comparing adjacent pairs
- "are all…" and "is any…" checks

**Predict-then-run.** A shift-left loop that copies in the wrong order. What does the array hold afterwards?

**Build.** `DuplicateEliminator.java`: report duplicates, then count distinct values.

**Deliverable.** `DuplicateEliminator.java`.

**Depends on / Feeds.** S28 → S32, S35.

**Homework.** Rotate an array left by k places; stretch: reverse in place without a second array.

**Teacher risk.** Too many algorithms for one hour. Cut: adjacent pairs go to `practice.md`; protect the
shift prediction.

#### S30 · Reading text files  (l30, data-collections, 60 min)
**New concepts:** File · Scanner on a file · hasNext · split · throws IOException
**Project:** Marks File Analyser

**What this session is for.** Loading real data from a text file into an array. File reading was added to
the exam in 2025–26; only reading is tested.

**Concepts introduced.**
- `new Scanner(new File("marks.txt"))`
- `hasNext`, `next`, `nextLine`, `nextInt`, `nextDouble` — the Scanner methods on the Java Quick Reference
  (`hasNextInt` and `hasNextLine` aren't on it)
- `String.split`
- `throws IOException` in a method header
- loading file data into an array

**Predict-then-run.** A `hasNext` loop that reads with `nextInt`, over a file with one stray word in it.
Where does it stop, and how?

**Build.** `MarksFileAnalyser.java`: read marks from a file into an array and report the average and the
top score.

**Deliverable.** `MarksFileAnalyser.java`.

**Depends on / Feeds.** S5, S27, S28 → S32.

**Homework.** A word counter for a text file; stretch: the longest word.

**Teacher risk.** VS Code can't find the file (working-directory confusion). Teacher prep covers the
path; cut `split` to homework if the path problem costs time.

#### S31 · Wrapper classes and ArrayList methods  (l31, data-collections, 60 min)
**New concepts:** Integer and Double · autoboxing · ArrayList · add · get · set · remove · size
**Project:** Shopping List

**What this session is for.** A collection that grows and shrinks. The old course had no ArrayList
session at all, and FRQ 3 is entirely ArrayList.

**Concepts introduced.**
- `Integer` and `Double` wrapper classes; autoboxing and unboxing
- `ArrayList<E>` and the Quick Reference methods: `add(obj)`, `add(index, obj)`, `get`, `set`, `remove`, `size`
- `set` and `remove` return the old element
- removing shifts every later element left

**Predict-then-run.** `remove(1)` on `[5, 7, 9]`, then `get(1)`.

**Build.** `ShoppingList.java`: add items, insert one at the front, replace one, remove one, print after each.

**Deliverable.** `ShoppingList.java`.

**Depends on / Feeds.** S24, S28 → S32, S33.

**Homework.** A playlist manager: add, remove and move songs; stretch: move a song to a given position.

**Teacher risk.** Generic syntax (`ArrayList<Integer>`) confuses. Teach it as "a list of Integer" and move
on. Never teach `Integer` caching or `==` between wrappers.

#### S32 · ArrayList traversal and algorithms  (l32, data-collections, 60 min)
**New concepts:** traversing a list · removing while traversing · filtering · lists of objects
**Project:** Student Roster — *anchor*

**What this session is for.** Removing from a list while walking it — the most common FRQ 3 bug — and
working with lists of objects, which is how FRQ 3 is always set.

**Concepts introduced.**
- traversing with `for` and enhanced `for`
- removing during a forward loop skips elements; fix it by stepping back or looping backwards
- removing inside an enhanced `for` loop throws an exception
- filtering into a new list
- calling methods on objects in a list: `list.get(i).getMark()`

**Predict-then-run.** Remove every even number from `[2, 4, 5, 6]` with a forward loop that doesn't
adjust `i`. What is left?

**Build.** `StudentRoster.java`: an `ArrayList` of student objects loaded from the S30 file, listing
everyone below a threshold.

**Deliverable.** **`StudentRoster.java`.**

**Depends on / Feeds.** S24, S27, S29, S30, S31 → S33, S37, S38.

**Homework.** Remove all duplicates from an ArrayList; stretch: merge two sorted lists into one.

**Teacher risk.** Loading from the file eats the build. Cut: start from a hard-coded list; the file
loading becomes homework.

#### S33 · FRQ 3: ArrayList practice  (l33, data-collections, 60 min)
**FRQ session** — see appendix.

**What this session is for.** FRQ 3 (Data Analysis with ArrayList, 5 points) under time.

**Session shape.** The FRQ session shape, using the 2026 released FRQ 3, linked not copied. Older FRQ 3s
that use arrays no longer match the format and aren't used.

**Deliverable.** **The first FRQ 3, scored out of 5.**

**Depends on / Feeds.** S31, S32 → S42.

**Homework.** A second FRQ 3 under time, Sanketana-written in the 2025–26 format.

**Teacher risk.** The student uses array syntax (`list[i]`) on an ArrayList, which the rubric penalises.
Name it before the timer starts.

#### S34 · 2D arrays  (l34, data-collections, 60 min)
**New concepts:** 2D array creation · rows and columns · row-major · column-major · enhanced for on 2D
**Project:** Identity Matrix

**What this session is for.** Grids, and walking them in either order — the setup for FRQ 4.

**Concepts introduced.**
- `new int[rows][cols]`; `arr.length` is rows, `arr[0].length` is columns
- row-major and column-major traversal
- enhanced `for` over a 2D array: each element is a row

**Predict-then-run.** The print order of a column-major traversal of a 3 × 3 grid.

**Build.** `IdentityMatrix.java`: check whether a grid is an identity matrix, then build an n × n one and
its transpose.

**Deliverable.** `IdentityMatrix.java`.

**Depends on / Feeds.** S18, S28 → S35, S36.

**Homework.** Transpose any matrix; stretch: check whether a matrix is symmetric.

**Teacher risk.** Swapping rows and columns in the loop bounds. Protect the column-major prediction; cut
the transpose to homework.

#### S35 · 2D array algorithms  (l35, data-collections, 60 min)
**New concepts:** row and column sums · searching a grid · neighbours and bounds · 2D arrays of objects
**Project:** Tic Tac Toe — *anchor*

**What this session is for.** The grid algorithms FRQ 4 asks for, on a grid of objects rather than
numbers, which is how FRQ 4 is usually set. It is also the course's largest build, drawing on all four
units.

**Concepts introduced.**
- summing a row and a column
- searching a grid
- checking neighbours without going out of bounds
- a 2D array of objects

**Predict-then-run.** A neighbour count at a corner cell with no bounds check: crash or not?

**Build.** `TicTacToe.java`: a board class holding a 2D array, moves, and a method that finds the winner.

**Deliverable.** **`TicTacToe.java`.**

**Depends on / Feeds.** S21–S25, S29, S34 → S36.

**Homework.** Spiral Matrix; stretch: diagonal win checks if not finished in class.

**Teacher risk.** The win checker grows long. Cut: diagonal checks move to homework; rows and columns
are never cut.

#### S36 · FRQ 4: 2D array practice  (l36, data-collections, 60 min)
**FRQ session** — see appendix.

**What this session is for.** FRQ 4 (2D Array, 6 points) under time.

**Session shape.** The FRQ session shape, using the 2026 released FRQ 4, linked not copied.

**Deliverable.** **The first FRQ 4, scored out of 6.**

**Depends on / Feeds.** S34, S35 → S42.

**Homework.** The Unit 4 practice set (cross-cutting practice 7); stretch: a second FRQ 4 under time,
Sanketana-written in the 2025–26 format.

**Teacher risk.** Running out of time on the traversal. Record the timed score, then finish untimed.

#### S37 · Linear and binary search  (l37, data-collections, 60 min)
**New concepts:** linear search · binary search · sorted precondition · comparison counts
**Project:** Search Comparer

**What this session is for.** The two searches, and why binary search needs sorted data and is faster.

**Concepts introduced.**
- linear search on arrays and ArrayLists, returning an index or -1
- iterative binary search
- the sorted-data precondition
- counting comparisons

**Predict-then-run.** How many passes binary search makes to find a value in a 16-element array.

**Build.** `Search.java`: linear and binary search over the same sorted data, each counting its comparisons.

**Deliverable.** `Search.java`.

**Depends on / Feeds.** S19, S28, S32 → S38, S40.

**Homework.** Linear search that returns the index of the last match instead of the first; stretch:
linear search that returns every matching index.

**Teacher risk.** The binary search midpoint and bounds. Protect the pass-count prediction. The old
course used Tower of Hanoi here; it needs recursion and moves to S39. The old Track the Bot project moved a
robot and never searched; it goes to S28's practice projects, and Oddish vs Evenish to S16's homework.

#### S38 · Selection and insertion sort  (l38, data-collections, 60 min)
**New concepts:** selection sort · insertion sort · tracing passes · counting comparisons
**Project:** Sort Records

**What this session is for.** The two iterative sorts on the exam, traced pass by pass. Selection sort was
missing from the old course; bubble sort and quicksort are not on the exam.

**Concepts introduced.**
- selection sort: find the minimum, swap it into place
- insertion sort: shift larger elements right, insert
- the array's state after each pass
- counting comparisons and swaps

**Predict-then-run.** The array's state after pass 2 of each sort.

**Build.** `SortRecords.java`: selection sort on student records by mark, insertion sort on an `int[]`.

**Deliverable.** `SortRecords.java`.

**Depends on / Feeds.** S18, S19, S27, S32, S37 → S40.

**Homework.** Trace both sorts on a given array, pass by pass; stretch: count swaps on already-sorted data.

**Teacher risk.** Insertion sort's shifting loop. Cut: sorting objects drops to an `int[]` if time runs short.

#### S39 · Recursion  (l39, data-collections, 60 min)
**New concepts:** base case · recursive case · call stack · tracing recursion · StackOverflowError
**Project:** Tile Counter

**What this session is for.** Tracing recursive methods. The exam asks students to trace recursion, not
write it.

**Concepts introduced.**
- base case and recursive case
- the call stack, one frame per call
- work done before vs after the recursive call
- recursion on Strings and arrays
- missing base case → `StackOverflowError`

**Predict-then-run.** A recursive method that prints before and after its call: the full output.

**Build.** `TileCounter.java`: count the ways to tile a 2 × N wall with 2 × 1 tiles recursively, printing
each call.

**Deliverable.** `TileCounter.java`.

**Depends on / Feeds.** S6, S17 → S40.

**Homework.** Trace Tower of Hanoi for three discs; stretch: count the moves for n discs.

**Teacher risk.** Students try to "see" the whole recursion at once. Use the call stack drawn as frames.
Tile Counter makes two calls per call, so trace it only up to n = 5. Cut: recursion on arrays; Strings
are enough.

#### S40 · Recursive binary search and merge sort  (l40, data-collections, 60 min)
**New concepts:** recursive binary search · merge sort · split and merge
**Project:** Merge Sort

**What this session is for.** The two recursive algorithms on the exam. The old course taught merge sort
before recursion; it now comes after.

**Concepts introduced.**
- binary search written recursively
- merge sort: split, sort each half, merge
- tracing the order of calls

**Predict-then-run.** The order of merge calls on an 8-element array.

**Build.** `MergeSort.java` with print statements showing each split and merge.

**Deliverable.** `MergeSort.java`.

**Depends on / Feeds.** S37, S38, S39 → S41.

**Homework.** Count the recursive calls for given inputs; stretch: the same for recursive binary search.

**Teacher risk.** The merge step. Protect the call-order prediction; cut recursive binary search to the
concepts page.

### Block 5 · Exam preparation (S41–S43)

Three sessions to sit the exam's two sections in full and act on the result. A full section is 90
minutes, longer than a session, so the mock is sat at home under timed conditions and the session is
spent on marking and review.

#### S41 · Summative check  (l41, exam-prep, 60 min)
**What this session is for.** The course's summative check, covering all four units, and the input to
the last two sessions.

**Session shape.** The summative (20 questions, 45 minutes, original AP-style questions including
`predict` items), then a debrief by unit. Misses go into the error log.

**Deliverable.** Results by unit and question type.

**Depends on / Feeds.** S1–S40 → S42, S43.

**Teacher risk.** A weak unit shows up late. Its drills move to the front of S43.

#### S42 · Full mock review  (l42, exam-prep, 60 min)
**What this session is for.** Marking a full practice exam the student sat at home in the week before:
42 multiple-choice questions in 90 minutes, then four FRQs in 90 minutes, typed with no autocomplete.
Every question is Sanketana-written in the 2025–26 format; the released 2026 FRQs were used up in S22–S36.
The paper is this lesson's `homework.md`; the answer key and FRQ scoring guidelines are its `solutions.md`.

**Session shape.** Mark the FRQs together against the scoring guidelines, then review the multiple-choice
misses by skill category. Every miss goes into the error log.

**Deliverable.** **A full practice exam, marked**, with an estimated score band.

**Depends on / Feeds.** S20, S26, S33, S36, S41 → S43.

**Teacher risk.** The student didn't sit the mock under real conditions. Mark what was done and reschedule
the rest; don't review an untimed mock as if it were timed.

#### S43 · Targeted review  (l43, exam-prep, 60 min)
**What this session is for.** Fixing the student's most frequent errors before the exam, and settling the
exam-day plan.

**Session shape.** Drills built from the error log, weakest area first; a walk-through of the Bluebook
test preview; pacing plan for both sections.

**Deliverable.** An exam-day plan: pacing, what to do with a stuck question, what to check before
submitting an FRQ.

**Depends on / Feeds.** S10, S41, S42 → the exam.

**Homework.** A final timed section from the error log's weakest area, a week before the exam.

**Teacher risk.** Too many weak areas for one hour. Pick the two that cost the most marks; the rest goes
into a written plan for the student's own practice.

## Appendices

### Cross-cutting practices

1. **AP Java subset only.** Teach what is in the Course and Exam Description and on the Java Quick
   Reference: `int`, `double`, `boolean`, `String`, the listed classes and methods. Not taught as content:
   `switch`, `do-while`, inheritance, interfaces, lambdas, 3D arrays, writing files. If something beyond
   the exam is worth showing, it goes in `practice.md`, labelled "Beyond the exam".
2. **Predictions in exam shape.** Where a prediction can be set as code plus four options (A–D), set it
   that way. The student gets used to the multiple-choice format from S3 onwards.
3. **No-autocomplete practice.** The exam is typed in Bluebook with no autocomplete and no compiler. At
   least one task per unit is written in a plain text editor and checked by hand before compiling.
4. **The error log.** Started in S10. Every checkpoint, FRQ session, summative and mock adds to it: the
   question, the topic, and why it went wrong. S43 is built from it.
5. **College Board material is linked, never copied.** Released FRQs, scoring guidelines, the CED and the
   Java Quick Reference are linked from AP Central. Original FRQ-style tasks are written for classwork
   and homework.
6. **Ethics in reflection.** S21 (who a design leaves out), S27 (what to collect), S30 and S32 (data about
   people) each carry one reflection question. Not a separate unit.
7. **All multiple-choice questions are Sanketana-written.** Unit practice sets, the three checks and the
   mock are original questions in the 2025–26 format: four options, A–D, code-tracing heavy, each tagged
   with its CED topic. No AP Classroom, no third-party question banks. Free-response practice uses the
   released 2026 FRQs (linked): FRQ 1 in S22's homework, FRQs 2–4 in the S26, S33 and S36 sessions. Every
   other free-response question is original, including S20's.

### CED topic map

Which Course and Exam Description topics each session covers. Each topic becomes a `ced-<n.n>` tag in
that lesson's `lesson.yaml`, so coverage can be checked by script. Every topic from 1.1 to 4.17 appears
at least once.

| Session | Lesson | CED topics |
|---|---|---|
| S1 | l01 | 1.1, 1.3 |
| S2 | l02 | 1.2, 1.4 |
| S3 | l03 | 1.3, 1.6 |
| S4 | l04 | 1.5 |
| S5 | l05 | 1.4, 1.7, 1.8 |
| S6 | l06 | 1.9, 1.10 |
| S7 | l07 | 1.11 |
| S8 | l08 | 1.12, 1.13, 1.14 |
| S9 | l09 | 1.15 |
| S10 | l10 | Unit 1 review |
| S11 | l11 | 2.1, 2.2, 2.3 |
| S12 | l12 | 2.4, 2.5 |
| S13 | l13 | 2.6 |
| S14 | l14 | 2.7 |
| S15 | l15 | 2.8 |
| S16 | l16 | 2.9 |
| S17 | l17 | 2.10 |
| S18 | l18 | 2.11 |
| S19 | l19 | 2.12 |
| S20 | l20 | FRQ 1 |
| S21 | l21 | 3.1, 3.2, 3.3 |
| S22 | l22 | 3.4 |
| S23 | l23 | 3.5 |
| S24 | l24 | 3.6 |
| S25 | l25 | 3.7, 3.8, 3.9 |
| S26 | l26 | FRQ 2 |
| S27 | l27 | 4.1, 4.2 |
| S28 | l28 | 4.3, 4.4 |
| S29 | l29 | 4.5 |
| S30 | l30 | 4.6 |
| S31 | l31 | 4.7, 4.8 |
| S32 | l32 | 4.9, 4.10 |
| S33 | l33 | FRQ 3 |
| S34 | l34 | 4.11, 4.12 |
| S35 | l35 | 4.13 |
| S36 | l36 | FRQ 4 |
| S37 | l37 | 4.14 |
| S38 | l38 | 4.15 |
| S39 | l39 | 4.16 |
| S40 | l40 | 4.17 |
| S41 | l41 | All units |
| S42 | l42 | All units |
| S43 | l43 | All units |

### Recurring markers

**FRQ session** (S20, S26, S33, S36). One shape for all four:
- what loses points on this question type, from the scoring guidelines;
- the FRQ, timed at 22 minutes, typed with no autocomplete;
- marking together against the official scoring guidelines, point by point;
- each lost point into the error log.

The student keeps the scored answer. The four first scores are what a parent sees as the FRQ trend.

### Assessments

Three, per the kit (`assessments/`):
- `formative-1` — after l09, held in S10. Unit 1. 10 questions, 15 minutes.
- `formative-2` — after l26, held in S27's recap slot. Units 1–3. 10 questions, 15 minutes.
- `summative` — S41. All units. 20 questions, 45 minutes.

The full practice exam in S42 is practice material, not one of the three.

## Known risks

- **43 sessions is tight for a complete beginner.** Unit 4 is the first to be squeezed, and it is the
  largest on the exam. The S10 and S20 checkpoints can absorb one lost session each if the student is
  on track; past that, start earlier or add sessions.
- **Only one year of released FRQs (2026) uses the new 25-point format.** Older released questions don't
  match it (arrays in FRQ 3, inheritance in FRQ 2, old point values), so every other practice FRQ is written
  new, S20's included. Older ones may be linked for reading; they are never adapted.
- **Writing the questions is the largest content job in the course.** About 150 original
  multiple-choice questions (four unit sets, three checks, the 42-question mock) plus nine original FRQs (S20's timed FRQ 1, a second one of each type for homework, and the mock's four).
  Each needs checking against the CED and running, not just reading.
- **Legacy code doesn't match its old labels.** Files from the 2024 `Java_AP_CS` repo must be classified
  by reading them, and some (for example `Hero1TicTacToe`) use `switch` or inheritance and need rework.


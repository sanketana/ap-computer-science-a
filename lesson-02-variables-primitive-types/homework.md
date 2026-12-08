# Homework — Lesson 2

## 1. More subjects, and a maximum

Open your `ExamMarks.java` from class and extend it:

- add three more subjects, each in its own `int` variable;
- add `final int MAX_MARKS = 80;` — every subject is now marked out of 80;
- print every mark with its subject, then the total, then the total possible (six subjects × `MAX_MARKS`).

Before you run it, fill in a trace table for your variables and write down the total you expect. Then try
to change `MAX_MARKS` on a later line, compile, and copy the error message into a comment at the top of the
file.

## 2. Stretch — percentages

Print each mark as a percentage of `MAX_MARKS`, using only `int` variables.

Try it two ways — `mark * 100 / MAX_MARKS` and `mark / MAX_MARKS * 100` — and write down what each prints
for one of your subjects. One of them is badly wrong. Write a sentence guessing why. (Lesson 3 explains it.)

# Homework — Lesson 9

## 1. The email checker

Write `EmailChecker.java`. It reads an email address with `nextLine()` and prints:

- the index of the `@`,
- everything after the `@`,
- the index of the first `.` in the part after the `@`.

```
Email: asha.rao@school.org
@ is at 8
after @: school.org
. after @ is at 6
```

A sensible address has an `@`, and a `.` somewhere after it. You can't make the program decide yet — `if`
arrives in lesson 11 — so **you** decide: run it on these four and write, for each, whether it's sensible
and which number told you.

```
asha.rao@school.org
asha.rao.school.org
asha@school
@.
```

Before you run the second one, predict what "after @" will print. It's not what most people expect.

## 2. Stretch — swap the names

Read a full name like `Asha Rao` and print it surname first: `Rao, Asha`. Use `indexOf` and two
`substring`s. Then try a name with no space, predict first, and write one sentence on what happens.

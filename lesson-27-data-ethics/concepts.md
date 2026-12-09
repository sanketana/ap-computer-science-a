# Data Ethics and Data Sets

## The Idea

From here on, programs in this course store many values at once: a week of temperatures, a class's marks,
a school's attendance. Most interesting data is about people. Before writing code that stores it, decide what
it should hold — because once a value is stored, copied and shared, it can't be taken back.

A **data set** is a collection of **records**, one per person or thing, where every record has the same
**fields**. A spreadsheet is the picture: each row is a record, each column is a field. A data set is
collected to answer a **question**, and that question decides which fields it needs. Anything else it holds
is risk with no purpose.

## How It Works

### Records and fields

In this survey file, each line after the first is one record and each comma-separated value is a field:

```
grade,birth_month,travel,height_cm,sleep_hours,screen_hours,sees_counsellor
11,Mar,cycle,168,6.0,5.5,yes
```

A data set can only answer questions about the fields it has, for the people it reached. This one can say
whether students who use screens more sleep less. It can't say why, and it says nothing about students who
weren't asked.

### Purpose and consent

People share data **for a purpose**: a sleep survey, a library card, a fitness app counting steps. Consent
is agreement to *that* use. Using the same data for something else — sending survey answers to parents,
selling step counts to an insurer — needs new consent. A good data set records what it was collected for.

### Collect only what the question needs

For each field, ask which part of the question needs it. If nothing does, don't store it. A field that is
never stored can't be leaked, sold, subpoenaed or misread. This is called **data minimisation**, and it's the
cheapest protection there is.

### Identifying and sensitive fields

Two different properties:

- **Identifying:** helps point at one person — a name, a phone number, but also a birth date, a postcode, a
  grade.
- **Sensitive:** harmful if known — health, money, religion, whether someone sees a counsellor.

A data set is most dangerous when it holds both: the identifying fields lead to the person, and the
sensitive field is what you then learn about them.

### Re-identification

Removing names doesn't make a data set **anonymous**. Each ordinary field narrows the possibilities, and a
few together often leave exactly one person. Finding who a nameless record belongs to, from what you already
know about them, is **re-identification**. The protection is to store less, or to store **bands** instead of
exact values: an age range instead of a birth date, the first three digits of a postcode instead of all six.

### Bias in what gets collected

A data set is **biased** when the people in it don't represent the people the question is about. Often no one
lies: the bias comes from *how the data was collected*. A poll that opens at 10 pm, online, hears mostly from
students who are awake and online at 10 pm. Ask who *couldn't* answer, not only what the answers were.

## Worked Example

The fictional `class-survey.txt` holds 14 students. Names have been removed. Can anyone be identified?

Suppose you know one fact about a friend, Kavya: she's in grade 11. Filter the file:

| fact used | rows left |
|---|---|
| grade 11 | 4 |
| born in March | 2 |
| cycles to school | 1 |

Three ordinary facts, each shared with other students, and one row remains. Now you also know her height, her
sleep, her screen time — and that she sees the school counsellor, which she never chose to tell you.

It isn't bad luck. **Every one** of the 14 rows is unique on grade, birth month and travel together. Eight are
unique on grade and birth month alone.

Now the design question. The survey's purpose is: *does screen time go with less sleep, in grades 9–12?* Go
through the fields:

| field | needed? | why |
|---|---|---|
| grade | keep | the question is about grades 9–12, and the answer may differ by grade |
| sleep hours | keep | half of the question |
| screen hours | keep | the other half |
| birth month, height, travel | drop | no part of the question uses them; each helps identify |
| sees counsellor | drop | sensitive, and not part of the question |

A class for one record of this survey holds three fields and nothing else. Even then, grade plus exact sleep
hours can single someone out in a small class — which is why results are reported as averages over groups,
never row by row.

## Vocabulary

| Term | Meaning |
|---|---|
| **data set** | a collection of records, all with the same fields, collected to answer a question |
| **record** | one entry in a data set — usually one person or thing; a row |
| **field** | one kind of value every record has; a column |
| **consent** | a person's agreement to their data being used for a stated purpose |
| **data minimisation** | collecting only the fields the purpose needs |
| **identifying field** | a field that helps point at one person |
| **sensitive field** | a field that could harm someone if known |
| **re-identification** | working out whose record it is, from fields that don't include a name |
| **bias** | when the records don't represent the people the question is about |

## Common Mistakes

**"There are no names, so it's anonymous."** A few ordinary fields together can point at one person. Check
how many records share each combination.

**"Collect everything now; decide later."** Every field you store is a field that can leak. If no question
needs it today, don't store it.

**"The data can't be biased — it's just what people said."** Who got to say it is part of the data. A late,
online, voluntary poll hears from a particular group.

**"They agreed, so any use is fine."** Consent is for a purpose. A new use needs a new question to the people
in the data.

**Treating "sensitive" and "identifying" as the same thing.** Birth month isn't sensitive, but it identifies;
a counselling flag doesn't identify, but it's sensitive. A data set needs a reason for each.

## Where This Shows Up

The exam asks about the responsible use of data in the multiple-choice section: what a data set can show,
where bias comes from, and the privacy risks of collecting it (CED topics 4.1 and 4.2). In this course, every
later lesson stores records: lesson 28 keeps one field of many records in an array, lesson 30 reads records
from a file of names and marks, and lesson 32's StudentRoster is a list of student records. Each of those
lessons comes back to the same question — who sees this, and does it need to hold that? Outside the course,
it's what data protection laws require: a stated purpose, consent, and nothing collected beyond what the
purpose needs.

## Key Takeaways

- A data set is records and fields, collected to answer a question; the question decides which fields belong.
- Collect only what the question needs. A field never stored can't be leaked.
- Removing names isn't anonymity: a few ordinary fields together can identify one person.
- Identifying and sensitive are different; a data set holding both is the riskiest kind.
- Bias comes from how data is collected — always ask who couldn't answer.

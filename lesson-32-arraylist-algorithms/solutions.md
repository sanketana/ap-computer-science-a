# Solutions — Lesson 32 (teacher only)

## 1. Remove duplicates

```java
// Lesson 32 homework — Remove Duplicates: removeDuplicates keeps the first copy of every value
// in an ArrayList<Integer>, removes the rest in place, and returns how many it removed.

import java.util.ArrayList;

public class Dedupe {
    public static int removeDuplicates(ArrayList<Integer> list) {
        int removed = 0;
        for (int i = 0; i < list.size(); i++) {
            int value = list.get(i);
            for (int j = list.size() - 1; j > i; j--) {
                if (list.get(j) == value) {
                    list.remove(j);
                    removed++;
                }
            }
        }
        return removed;
    }

    public static ArrayList<Integer> listOf(int[] values) {
        ArrayList<Integer> list = new ArrayList<Integer>();
        for (int v : values) {
            list.add(v);
        }
        return list;
    }

    public static void main(String[] args) {
        ArrayList<Integer> a = listOf(new int[] {3, 1, 3, 2, 1, 3});
        System.out.println(removeDuplicates(a) + " " + a);
        ArrayList<Integer> b = listOf(new int[] {5, 5, 5, 5});
        System.out.println(removeDuplicates(b) + " " + b);
        ArrayList<Integer> c = listOf(new int[] {1000, 7, 1000, -2, 7});
        System.out.println(removeDuplicates(c) + " " + c);
        ArrayList<Integer> d = listOf(new int[] {});
        System.out.println(removeDuplicates(d) + " " + d);
    }
}
```

Output, checked on JDK 21:

```
3 [3, 1, 2]
3 [5]
2 [1000, 7, -2]
0 []
```

What to look for:

- **The inner loop walks backwards** from the end down to `i + 1`, so removing at `j` never shifts an element
  the loop still has to check. A forward inner loop with no `j--` leaves one of two adjacent copies behind:
  `[5, 5, 5, 5]` comes out as `[5, 5]`.
- **The outer loop can go forwards** with no adjustment: nothing at or before `i` is ever removed.
- **`int value = list.get(i);`** The third test is there for a reason. Comparing `list.get(j) == list.get(i)`
  compares two `Integer` *objects*, which isn't the same as comparing their values, and on some values it gives
  the wrong answer. Comparing with an `int` unboxes and compares numbers. Don't go further into why: the rule
  is "unbox one side into an `int`, or use `equals`".
- Lesson 29's `DuplicateEliminator` returned a new array; this one changes the list in place. The difference
  is exactly what an `ArrayList` makes possible.

## 2. If loading was cut in class

`loadFrom` is in §4's `StudentRoster`. The usual bug is reading the count line as a record (see the plan's §8,
gotcha 2).

## 3. Stretch — merge two sorted lists

```java
// Lesson 32 homework stretch — Merge: merge returns one new ascending list holding every element
// of two ascending lists, by walking both with two indexes. Neither list is changed.

import java.util.ArrayList;

public class Merge {
    public static ArrayList<Integer> merge(ArrayList<Integer> a, ArrayList<Integer> b) {
        ArrayList<Integer> result = new ArrayList<Integer>();
        int i = 0;
        int j = 0;
        while (i < a.size() && j < b.size()) {
            if (a.get(i) <= b.get(j)) {
                result.add(a.get(i));
                i++;
            } else {
                result.add(b.get(j));
                j++;
            }
        }
        while (i < a.size()) {
            result.add(a.get(i));
            i++;
        }
        while (j < b.size()) {
            result.add(b.get(j));
            j++;
        }
        return result;
    }

    public static ArrayList<Integer> listOf(int[] values) {
        ArrayList<Integer> list = new ArrayList<Integer>();
        for (int v : values) {
            list.add(v);
        }
        return list;
    }

    public static void main(String[] args) {
        ArrayList<Integer> a = listOf(new int[] {1, 4, 9});
        ArrayList<Integer> b = listOf(new int[] {2, 4, 10, 12});
        System.out.println(merge(a, b) + " " + a + " " + b);
        System.out.println(merge(new ArrayList<Integer>(), b));
        System.out.println(merge(listOf(new int[] {5, 6}), listOf(new int[] {1, 2})));
    }
}
```

Output:

```
[1, 2, 4, 4, 9, 10, 12] [1, 4, 9] [2, 4, 10, 12]
[2, 4, 10, 12]
[1, 2, 5, 6]
```

The two tail loops are where answers go wrong: without them, `merge([5, 6], [1, 2])` stops after `[1, 2]`.
`a.get(i) <= b.get(j)` compares two `Integer`s with `<=`, which unboxes both — `<` and `<=` are safe; only
`==` and `!=` between two wrapper objects aren't. This is the merge step of merge sort, which lesson 40 traces.

## 4. Classwork — `Student.java` and `StudentRoster.java` (reference)

```java
// Lesson 32 — Student: one record from marks.txt, a name and a mark.
// Used by StudentRoster; lessons 37 and 38 search and sort lists of these.

public class Student {
    private String name;
    private int mark;

    public Student(String name, int mark) {
        this.name = name;
        this.mark = mark;
    }

    public String getName() {
        return name;
    }

    public int getMark() {
        return mark;
    }

    public String toString() {
        return name + " (" + mark + ")";
    }

    public static void main(String[] args) {
        Student s = new Student("Asha", 87);
        System.out.println(s + " " + s.getName() + " " + s.getMark());
    }
}
```

```java
// Lesson 32 — Student Roster (anchor): an ArrayList of Student objects loaded from marks.txt.
// below filters into a new list; removeBelow removes in place, walking backwards so nothing is
// skipped; average returns the mean mark. Run it from the folder that holds marks.txt.

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class StudentRoster {
    private ArrayList<Student> students;

    public StudentRoster() {
        students = new ArrayList<Student>();
    }

    public void add(Student s) {
        students.add(s);
    }

    /** Adds every name,mark line of the file. The first line is a count, which a list doesn't need. */
    public void loadFrom(String fileName) throws IOException {
        Scanner in = new Scanner(new File(fileName));
        in.nextLine();
        while (in.hasNext()) {
            String[] parts = in.nextLine().split(",");
            students.add(new Student(parts[0], Integer.parseInt(parts[1])));
        }
        in.close();
    }

    public int size() {
        return students.size();
    }

    /** Returns the mean mark, or 0.0 if the roster is empty. */
    public double average() {
        if (students.size() == 0) {
            return 0.0;
        }
        int sum = 0;
        for (Student s : students) {
            sum += s.getMark();
        }
        return (double) sum / students.size();
    }

    /** Returns a new list of every student whose mark is below threshold, in roster order. */
    public ArrayList<Student> below(int threshold) {
        ArrayList<Student> result = new ArrayList<Student>();
        for (Student s : students) {
            if (s.getMark() < threshold) {
                result.add(s);
            }
        }
        return result;
    }

    /** Removes every student whose mark is below threshold; returns how many were removed. */
    public int removeBelow(int threshold) {
        int removed = 0;
        for (int i = students.size() - 1; i >= 0; i--) {
            if (students.get(i).getMark() < threshold) {
                students.remove(i);
                removed++;
            }
        }
        return removed;
    }

    public String toString() {
        return students.toString();
    }

    public static void main(String[] args) throws IOException {
        StudentRoster roster = new StudentRoster();
        roster.loadFrom("marks.txt");
        System.out.println(roster.size() + " students: " + roster);
        System.out.println("Below 60: " + roster.below(60));
        System.out.println("Average: " + roster.average());
        System.out.println("Removed " + roster.removeBelow(60) + ", " + roster.size() + " left: " + roster);
        System.out.println("Average now: " + roster.average());
    }
}
```

Run from the folder holding `marks.txt`:

```
8 students: [Asha (87), Ravi (62), Meera (94), Kabir (45), Divya (78), Arjun (94), Neha (55), Sam (70)]
Below 60: [Kabir (45), Neha (55)]
Average: 73.125
Removed 2, 6 left: [Asha (87), Ravi (62), Meera (94), Divya (78), Arjun (94), Sam (70)]
Average now: 80.83333333333333
```

The reflection's question: a forward `removeBelow(80)` leaves `[Asha (87), Meera (94), Divya (78), Arjun (94),
Sam (70)]` (checked on JDK 21) — Divya and Sam were skipped. The backward version returns 5 and leaves
`[Asha (87), Meera (94), Arjun (94)]`.

`toString` on the roster returns `students.toString()`, which calls each `Student`'s `toString` — that's what
makes the printed list readable. Lessons 37 and 38 add searching and sorting to this class; keep the student's
own version.

## 5. Practice projects

**School Gradebook (with the stretch):**

```java
// Lesson 32 practice — School Gradebook: a Pupil has a name and an ArrayList<Integer> of grades.
// getAverage returns 0.0 when there are no grades yet, instead of dividing by zero.

import java.util.ArrayList;

public class Pupil {
    private String name;
    private ArrayList<Integer> grades;

    public Pupil(String name) {
        this.name = name;
        grades = new ArrayList<Integer>();
    }

    public String getName() {
        return name;
    }

    public void addGrade(int grade) {
        grades.add(grade);
    }

    public int getGradeCount() {
        return grades.size();
    }

    public double getAverage() {
        if (grades.size() == 0) {
            return 0.0;
        }
        int sum = 0;
        for (int g : grades) {
            sum += g;
        }
        return (double) sum / grades.size();
    }

    public String toString() {
        return name + " " + grades;
    }

    public static void main(String[] args) {
        Pupil p = new Pupil("Asha");
        System.out.println(p.getAverage());
        p.addGrade(80);
        p.addGrade(91);
        System.out.println(p + " " + p.getAverage());
    }
}
```

```java
// Lesson 32 practice — School Gradebook: a School holds an ArrayList<Pupil>.
// addGrade finds a pupil by name; the stretch adds topPupil and removeUngraded.

import java.util.ArrayList;

public class School {
    private ArrayList<Pupil> pupils;

    public School() {
        pupils = new ArrayList<Pupil>();
    }

    public void addPupil(String name) {
        pupils.add(new Pupil(name));
    }

    /** Returns the first pupil called name, or null if there isn't one. */
    private Pupil find(String name) {
        for (Pupil p : pupils) {
            if (p.getName().equals(name)) {
                return p;
            }
        }
        return null;
    }

    /** Adds the grade to the pupil called name; returns false if there's no such pupil. */
    public boolean addGrade(String name, int grade) {
        Pupil p = find(name);
        if (p == null) {
            return false;
        }
        p.addGrade(grade);
        return true;
    }

    /** Returns the pupil's average, or -1.0 if there's no such pupil. */
    public double averageOf(String name) {
        Pupil p = find(name);
        if (p == null) {
            return -1.0;
        }
        return p.getAverage();
    }

    /** Stretch: the graded pupil with the highest average (the first if two tie), or null if nobody has a grade. */
    public Pupil topPupil() {
        Pupil best = null;
        for (Pupil p : pupils) {
            if (p.getGradeCount() > 0 && (best == null || p.getAverage() > best.getAverage())) {
                best = p;
            }
        }
        return best;
    }

    /** Stretch: removes every pupil with no grades; returns how many were removed. */
    public int removeUngraded() {
        int removed = 0;
        for (int i = pupils.size() - 1; i >= 0; i--) {
            if (pupils.get(i).getGradeCount() == 0) {
                pupils.remove(i);
                removed++;
            }
        }
        return removed;
    }

    public String toString() {
        return pupils.toString();
    }

    public static void main(String[] args) {
        School school = new School();
        school.addPupil("Asha");
        school.addPupil("Ravi");
        school.addPupil("Meera");
        school.addPupil("Kabir");
        System.out.println(school.addGrade("Asha", 80) + " " + school.addGrade("Asha", 91)
                + " " + school.addGrade("Meera", 88) + " " + school.addGrade("Sam", 70));
        System.out.println(school);
        System.out.println(school.averageOf("Asha") + " " + school.averageOf("Ravi") + " " + school.averageOf("Sam"));
        System.out.println("Top: " + school.topPupil());
        System.out.println("Removed " + school.removeUngraded() + ": " + school);
        System.out.println(new School().topPupil());
    }
}
```

Output of `School`:

```
true true true false
[Asha [80, 91], Ravi [], Meera [88], Kabir []]
85.5 0.0 -1.0
Top: Meera [88]
Removed 2: [Asha [80, 91], Meera [88]]
null
```

`find` returning `null` is the first time many students return "nothing" deliberately; the callers check for
it before calling a method on the result. In `topPupil`, the condition `best == null || p.getAverage() >
best.getAverage()` relies on short-circuiting: when `best` is `null`, the right-hand side is never run.

**Word Filter (with the stretch):**

```java
// Lesson 32 practice — Word Filter: filtering a list of lower-case words into a new list,
// and removing from the list itself. The stretch counts words by first letter.

import java.util.ArrayList;

public class WordFilter {
    /** Returns a new list of the words that start with letter, in order. */
    public static ArrayList<String> startingWith(ArrayList<String> words, String letter) {
        ArrayList<String> result = new ArrayList<String>();
        for (String w : words) {
            if (w.length() > 0 && w.substring(0, 1).equals(letter)) {
                result.add(w);
            }
        }
        return result;
    }

    /** Returns a new list of the words longer than n letters. */
    public static ArrayList<String> longerThan(ArrayList<String> words, int n) {
        ArrayList<String> result = new ArrayList<String>();
        for (String w : words) {
            if (w.length() > n) {
                result.add(w);
            }
        }
        return result;
    }

    /** Removes every word shorter than n letters from words itself; returns how many went. */
    public static int removeShorterThan(ArrayList<String> words, int n) {
        int removed = 0;
        for (int i = 0; i < words.size(); i++) {
            if (words.get(i).length() < n) {
                words.remove(i);
                i--;
                removed++;
            }
        }
        return removed;
    }

    /** Stretch: counts[k] is the number of words starting with the k-th letter of the alphabet. */
    public static int[] countByFirstLetter(ArrayList<String> words) {
        String alphabet = "abcdefghijklmnopqrstuvwxyz";
        int[] counts = new int[26];
        for (String w : words) {
            if (w.length() > 0) {
                int k = alphabet.indexOf(w.substring(0, 1));
                if (k >= 0) {
                    counts[k]++;
                }
            }
        }
        return counts;
    }

    public static void main(String[] args) {
        String[] given = {"apple", "an", "banana", "avocado", "kiwi", "a", "fig", "apricot", "cherry", "bean"};
        ArrayList<String> words = new ArrayList<String>();
        for (String w : given) {
            words.add(w);
        }
        System.out.println(startingWith(words, "a"));
        System.out.println(longerThan(words, 5));
        System.out.println(startingWith(words, "z"));

        int[] counts = countByFirstLetter(words);
        String alphabet = "abcdefghijklmnopqrstuvwxyz";
        for (int k = 0; k < 26; k++) {
            if (counts[k] > 0) {
                System.out.print(alphabet.substring(k, k + 1) + "=" + counts[k] + " ");
            }
        }
        System.out.println();

        System.out.println(removeShorterThan(words, 4) + " " + words);
    }
}
```

Output:

```
[apple, an, avocado, a, apricot]
[banana, avocado, apricot, cherry]
[]
a=5 b=2 c=1 f=1 k=1 
3 [apple, banana, avocado, kiwi, apricot, cherry, bean]
```

`removeShorterThan` is the forward loop with `i--`, as the project asks: `an` and `a` are not adjacent here,
but `kiwi, a, fig` puts two short words with only one between — without the `i--`, `fig` survives. The
`w.length() > 0` checks guard `substring(0, 1)` against an empty word.

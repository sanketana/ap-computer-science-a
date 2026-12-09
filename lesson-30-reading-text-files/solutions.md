# Solutions — Lesson 30 (teacher only)

## 1. Word Counter

With `poem.txt` in the folder it's run from:

```java
// Lesson 30 homework — Word Counter: count the lines and words in poem.txt.
// A word is anything between spaces; blank lines have no words.

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class WordCounter {
    /** Returns how many words line has, splitting on spaces and ignoring empty pieces. */
    public static int wordsIn(String line) {
        int count = 0;
        String[] pieces = line.split(" ");
        for (String p : pieces) {
            if (!p.equals("")) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) throws IOException {
        Scanner in = new Scanner(new File("poem.txt"));
        int lines = 0;
        int words = 0;
        while (in.hasNext()) {
            String line = in.nextLine();
            lines++;
            words += wordsIn(line);
        }
        in.close();
        System.out.println(lines + " lines, " + words + " words");
    }
}
```

It prints `11 lines, 72 words`. The poem has a title, a blank line, a stanza of four, a blank line and another
four: 11. The trap the task points at: `"".split(" ")` has length **1** (one empty String), so a version that
adds `line.split(" ").length` counts each blank line as a word and prints 74. Skipping empty pieces also handles
two spaces in a row (`"a  b"` splits into three pieces, one empty).

A `hasNext()` loop with `nextLine()` stops when only blank lines are left, so blank lines at the **end** of a file
aren't counted. `poem.txt` has none; say so if the student asks why a file with trailing blank lines gives a
smaller count.

## 2. Who should see it?

There's no single answer. Look for: the teacher and each student for their own mark (purpose); emailing the
whole file to the class shares every student's mark with everyone (consent was for marking, not publishing);
a shared version should drop the names — or report only the average, the range and how many scored in each
band. The best answers notice lesson 27's point: even without names, the top mark in a class of eight may
identify someone ("everyone knows Meera got the highest"), so small groups are reported as bands or not at all.

## 3. Stretch — the longest word

```java
// Lesson 30 homework stretch — Word Counter with the longest word.
// Punctuation at the end of a word (. , ; : ! ?) doesn't count towards its length.

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class WordCounter {
    public static final String PUNCTUATION = ".,;:!?";

    public static int wordsIn(String line) {
        int count = 0;
        String[] pieces = line.split(" ");
        for (String p : pieces) {
            if (!p.equals("")) {
                count++;
            }
        }
        return count;
    }

    /** Returns word without any punctuation marks at its end: "rivers," gives "rivers". */
    public static String trimEnd(String word) {
        String w = word;
        while (w.length() > 0 && PUNCTUATION.indexOf(w.substring(w.length() - 1)) != -1) {
            w = w.substring(0, w.length() - 1);
        }
        return w;
    }

    public static void main(String[] args) throws IOException {
        Scanner in = new Scanner(new File("poem.txt"));
        int lines = 0;
        int words = 0;
        String longest = "";
        while (in.hasNext()) {
            String line = in.nextLine();
            lines++;
            words += wordsIn(line);
            String[] pieces = line.split(" ");
            for (String p : pieces) {
                String w = trimEnd(p);
                if (w.length() > longest.length()) {
                    longest = w;
                }
            }
        }
        in.close();
        System.out.println(lines + " lines, " + words + " words");
        System.out.println("Longest word: " + longest + " (" + longest.length() + " letters)");
    }
}
```

It prints `11 lines, 72 words` and `Longest word: dictionaries (12 letters)`. `trimEnd` loops so `"fled."` and
a word like `"what?!"` both lose every mark; the `w.length() > 0` test stops it on a word made only of
punctuation. `>` (not `>=`) keeps the first of two equal-length words.

## 4. Classwork — `FilePrinter.java` and `MarksFileAnalyser.java` (reference)

The reading pattern, from the 2024 file reader:

```java
// Lesson 30 — File Printer: the reading pattern. Asks for a file name, then prints the file
// line by line with line numbers. A file name with no folder is looked for in the folder where
// "java" was run.

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class FilePrinter {
    public static void main(String[] args) throws IOException {
        Scanner keyboard = new Scanner(System.in);
        System.out.print("File name: ");
        String fileName = keyboard.nextLine();
        keyboard.close();

        Scanner file = new Scanner(new File(fileName));
        int lineNumber = 0;
        while (file.hasNext()) {
            lineNumber++;
            System.out.println(lineNumber + ": " + file.nextLine());
        }
        file.close();
    }
}
```

Given `marks.txt`, it prints `1: 8`, `2: Asha,87`, and so on to `9: Sam,70`. Given a file that doesn't exist, it
stops with `java.io.FileNotFoundException: nofile.txt (No such file or directory)` — the line to read aloud in
class.

The analyser, with `marks.txt` in the folder it's run from:

```java
// Lesson 30 — Marks File Analyser: read names and marks from marks.txt into two parallel arrays,
// then report the average, the top score and who scored it.
// The file's first line is the number of students; each line after it is name,mark.

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class MarksFileAnalyser {
    /** Returns the mean of the values. Precondition: values.length > 0. */
    public static double average(int[] values) {
        int sum = 0;
        for (int v : values) {
            sum += v;
        }
        return (double) sum / values.length;
    }

    /** Returns the index of the largest value; the earliest if two tie. Precondition: values.length > 0. */
    public static int topIndex(int[] values) {
        int best = 0;
        for (int i = 1; i < values.length; i++) {
            if (values[i] > values[best]) {
                best = i;
            }
        }
        return best;
    }

    public static void main(String[] args) throws IOException {
        Scanner in = new Scanner(new File("marks.txt"));
        int count = Integer.parseInt(in.nextLine());
        String[] names = new String[count];
        int[] marks = new int[count];

        for (int i = 0; i < count; i++) {
            String[] parts = in.nextLine().split(",");
            names[i] = parts[0];
            marks[i] = Integer.parseInt(parts[1]);
        }
        in.close();

        System.out.println(count + " students");
        System.out.println("Average: " + average(marks));
        int top = topIndex(marks);
        System.out.println("Top score: " + marks[top] + " (" + names[top] + ")");
    }
}
```

It prints `8 students`, `Average: 73.125`, `Top score: 94 (Meera)`. Arjun also scored 94; `>` keeps the first.
The `(double)` cast in `average` matters: without it, `585 / 8` is 73.

## 5. Practice projects

**IP Address Verifier:**

```java
// Practice — IP Address Verifier: read addresses from addresses.txt and say which are valid.
// Valid: four parts separated by dots; each part 1 to 3 digits, no leading zero (except "0" itself),
// and at most 255.

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class IPVerifier {
    public static final String DIGITS = "0123456789";

    /** Returns true if every character of s is a digit 0 to 9. */
    public static boolean allDigits(String s) {
        for (int i = 0; i < s.length(); i++) {
            if (DIGITS.indexOf(s.substring(i, i + 1)) == -1) {
                return false;
            }
        }
        return true;
    }

    /** Returns true if part is one valid number of an address: "0" to "255", no leading zero. */
    public static boolean isValidPart(String part) {
        if (part.length() < 1 || part.length() > 3 || !allDigits(part)) {
            return false;
        }
        if (part.length() > 1 && part.substring(0, 1).equals("0")) {
            return false;
        }
        return Integer.parseInt(part) <= 255;
    }

    public static boolean isValid(String ip) {
        if (ip.length() == 0 || ip.substring(ip.length() - 1).equals(".")) {
            return false;    // split drops a trailing empty part, so "1.2.3.4." would pass
        }
        String[] parts = ip.split("\\.");
        if (parts.length != 4) {
            return false;
        }
        for (String p : parts) {
            if (!isValidPart(p)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) throws IOException {
        Scanner in = new Scanner(new File("addresses.txt"));
        while (in.hasNext()) {
            String ip = in.next();
            System.out.println(ip + " " + isValid(ip));
        }
        in.close();
    }
}
```

It prints each address with `true` for `192.168.1.10`, `10.0.0.255`, `172.16.40.2`, `8.8.8.8`, `0.0.0.0` and
`172.32.0.1`, and `false` for the other seven. Why each invalid one fails: `256.100.1.1` (over 255), `01.2.3.4`
(leading zero), `1.2.3` and `1.2.3.4.5` (part count), `12.a.3.4` (not a digit), `1..2.3` (an empty part), and
`1.2.3.4.` — the one `split` lets through. `split` drops trailing empty pieces, so `"1.2.3.4.".split("\\.")` has
**four** parts; the check at the top of `isValid` catches it. `split(".")` returns an empty array because `.`
matches every character.

The digit check runs **before** `parseInt`, so `parseInt` is never given something it can't convert; the 2024
version needed `try`/`catch` for that, which is outside the AP subset.

**The stretch**, private ranges:

```java
// Practice — IP Address Verifier, the stretch: also say whether a valid address is private:
// 10.x.x.x, 172.16.x.x to 172.31.x.x, or 192.168.x.x.

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class IPVerifier {
    public static final String DIGITS = "0123456789";

    public static boolean allDigits(String s) {
        for (int i = 0; i < s.length(); i++) {
            if (DIGITS.indexOf(s.substring(i, i + 1)) == -1) {
                return false;
            }
        }
        return true;
    }

    public static boolean isValidPart(String part) {
        if (part.length() < 1 || part.length() > 3 || !allDigits(part)) {
            return false;
        }
        if (part.length() > 1 && part.substring(0, 1).equals("0")) {
            return false;
        }
        return Integer.parseInt(part) <= 255;
    }

    public static boolean isValid(String ip) {
        if (ip.length() == 0 || ip.substring(ip.length() - 1).equals(".")) {
            return false;    // split drops a trailing empty part, so "1.2.3.4." would pass
        }
        String[] parts = ip.split("\\.");
        if (parts.length != 4) {
            return false;
        }
        for (String p : parts) {
            if (!isValidPart(p)) {
                return false;
            }
        }
        return true;
    }

    /** Returns true if ip is valid and in one of the three private ranges. */
    public static boolean isPrivate(String ip) {
        if (!isValid(ip)) {
            return false;
        }
        String[] parts = ip.split("\\.");
        int first = Integer.parseInt(parts[0]);
        int second = Integer.parseInt(parts[1]);
        if (first == 10) {
            return true;
        }
        if (first == 172 && second >= 16 && second <= 31) {
            return true;
        }
        return first == 192 && second == 168;
    }

    public static void main(String[] args) throws IOException {
        Scanner in = new Scanner(new File("addresses.txt"));
        while (in.hasNext()) {
            String ip = in.next();
            String label = "invalid";
            if (isPrivate(ip)) {
                label = "private";
            } else if (isValid(ip)) {
                label = "public";
            }
            System.out.println(ip + " " + label);
        }
        in.close();
    }
}
```

It labels `192.168.1.10`, `10.0.0.255` and `172.16.40.2` private, `8.8.8.8`, `0.0.0.0` and `172.32.0.1` public
(172.32 is just outside 172.16–172.31), and the other seven invalid.

**Reverse Words**, with `sentences.txt` in the folder:

```java
// Practice — Reverse Words: reverse the order of the words in a String, given the separator.
// "i.like.this" with "." gives "this.like.i". Then every line of sentences.txt, separated by spaces.

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class ReverseWords {
    /** Returns the words of text in reverse order. sep is the separator, written as split needs it. */
    public static String reverseWords(String text, String sep, String joiner) {
        String[] words = text.split(sep);
        String result = "";
        for (int i = words.length - 1; i >= 0; i--) {
            result += words[i];
            if (i > 0) {
                result += joiner;
            }
        }
        return result;
    }

    public static void main(String[] args) throws IOException {
        System.out.println(reverseWords("i.like.this.program.very.much", "\\.", "."));
        System.out.println("[" + reverseWords("", "\\.", ".") + "]");
        Scanner in = new Scanner(new File("sentences.txt"));
        while (in.hasNext()) {
            System.out.println(reverseWords(in.nextLine(), " ", " "));
        }
        in.close();
    }
}
```

It prints `much.very.program.this.like.i`, `[]`, then each line of `sentences.txt` reversed, starting
`much very program this like I`. The empty String works because `"".split("\\.")` is one empty piece, and
the loop adds no joiner after the last word.

**The stretch**, keeping the end mark:

```java
// Practice — Reverse Words, the stretch: a sentence's final . ! or ? stays at the end of the
// reversed sentence. "I like this program." gives "program this like I."

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class ReverseWords {
    public static final String END_MARKS = ".!?";

    public static String reverseWords(String text, String sep, String joiner) {
        String[] words = text.split(sep);
        String result = "";
        for (int i = words.length - 1; i >= 0; i--) {
            result += words[i];
            if (i > 0) {
                result += joiner;
            }
        }
        return result;
    }

    /** Reverses the words of a sentence, keeping a final . ! or ? at the end. */
    public static String reverseSentence(String sentence) {
        if (sentence.length() == 0) {
            return sentence;
        }
        String last = sentence.substring(sentence.length() - 1);
        if (END_MARKS.indexOf(last) == -1) {
            return reverseWords(sentence, " ", " ");
        }
        String body = sentence.substring(0, sentence.length() - 1);
        return reverseWords(body, " ", " ") + last;
    }

    public static void main(String[] args) throws IOException {
        System.out.println(reverseSentence("I like this program."));
        System.out.println(reverseSentence("Is it raining?"));
        System.out.println(reverseSentence("no mark here"));
        System.out.println("[" + reverseSentence("") + "]");
        Scanner in = new Scanner(new File("sentences.txt"));
        while (in.hasNext()) {
            System.out.println(reverseSentence(in.nextLine()));
        }
        in.close();
    }
}
```

It prints `program this like I.`, `raining it Is?`, `here mark no`, `[]`, then the file's three lines
reversed. The end mark is cut off with `substring` before reversing and added back afterwards; the empty-String
check comes first, because `substring(-1)` would throw.

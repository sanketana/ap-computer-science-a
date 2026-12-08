# Solutions — Lesson 9 (teacher only)

## 1. The email checker

```java
import java.util.Scanner;

public class EmailChecker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Email: ");
        String email = input.nextLine();

        int at = email.indexOf("@");
        String afterAt = email.substring(at + 1);

        System.out.println("@ is at " + at);
        System.out.println("after @: " + afterAt);
        System.out.println(". after @ is at " + afterAt.indexOf("."));

        input.close();
    }
}
```

| address | `@` at | after `@` | `.` after `@` | sensible? |
|---|---|---|---|---|
| `asha.rao@school.org` | `8` | `school.org` | `6` | yes |
| `asha.rao.school.org` | `-1` | `asha.rao.school.org` | `4` | no — the `-1` says so |
| `asha@school` | `4` | `school` | `-1` | no |
| `@.` | `0` | `.` | `0` | technically passes both tests — a good discussion |

Checked on JDK 21. The second row is the point of the prediction: with no `@`, `at + 1` is `0`, so "after
@" is the whole address, and it *does* contain a dot. A student who only looked at the last number would
call it valid. Lesson 11 adds the `if`.

## 2. Stretch — swap the names

```java
int space = name.indexOf(" ");
System.out.println(name.substring(space + 1) + ", " + name.substring(0, space));
```

`Asha Rao` → `Rao, Asha`. With no space, `space` is `-1`: `substring(0)` is fine, but
`substring(0, -1)` throws `StringIndexOutOfBoundsException`. Contrast with the username generator, where
the same missing space gave a wrong answer instead of a crash.

## 3. Classwork — `UsernameGenerator.java` (reference)

```java
// Username Generator: first initial + surname + length of the full name.
// The line to look at: substring(space + 1) — one past the space.

import java.util.Scanner;

public class UsernameGenerator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Full name: ");
        String fullName = input.nextLine();

        int space = fullName.indexOf(" ");
        String initial = fullName.substring(0, 1);
        String surname = fullName.substring(space + 1);
        String username = initial + surname + fullName.length();

        System.out.println("Username: " + username);

        input.close();
    }
}
```

`Asha Rao` → `ARao8`; `Ravi Kumar` → `RKumar10`; `Asha` (no space) → `AAsha4`. Checked on JDK 21. A
student who writes it as a returning method, `makeUsername(String fullName)`, has done better than asked.

## 4. Practice projects

**Three initials:**

```java
int s1 = name.indexOf(" ");
String rest = name.substring(s1 + 1);         // "Devi Rao"
int s2 = rest.indexOf(" ");
String initials = name.substring(0, 1) + rest.substring(0, 1) + rest.substring(s2 + 1, s2 + 2);
```

`Asha Devi Rao` → `ADR`.

**The word censor:**

```java
int pos = sentence.indexOf(word);
String stars = "**********".substring(0, word.length());
System.out.println(sentence.substring(0, pos) + stars + sentence.substring(pos + word.length()));
```

`the exam is hard` → `the exam is ****`; `hard work beats hard luck` → `**** work beats hard luck` (first
one only). If the word isn't there, `pos` is `-1` and `substring(0, -1)` crashes. Words longer than the
star String crash too — a precondition worth writing down.

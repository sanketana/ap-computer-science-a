# CLAUDE.md

This repository is a **Sanketana School of Code course**. Content only — never student state.

## Before writing anything
Read, in this order:
The kit files live in `.kit/` — hidden from the root so a teacher isn't wading through them.
1. `.kit/CONVENTION.md` — structural rules. MUST rules are non-negotiable.
2. `.kit/TRACK.md` — rules for this course's track.
3. `.kit/pedagogy.md` — what a Sanketana lesson is, how we teach, the voice.
4. `curriculum.md` — the baselined spine. Lessons follow it. If writing a lesson reveals a
   problem with the spine, **stop and say so**; do not silently diverge.
5. `.kit/_template/` — the model lesson. Copy its structure and depth. Do not copy its content.

## Working rules
- New lesson: copy `.kit/_template/` to `lesson-NN-<slug>/`, set `lesson.yaml: id` to the id from
  `curriculum.md`, add the id to `course.yaml: lessons` if missing.
- Write `lesson-plan.md` first — the eight numbered sections are fixed and all required — then
  `concepts.md`, then `homework.md`, then `practice.md`.
- `practice.md` is required in every lesson: two or three projects, each harder than the classwork,
  each with a **The stretch** line and a **Done when** line. Name the first-choice project in the
  plan's §6.
- Assessments are course-level and the only marked instrument: three files in `assessments/`,
  written once the lessons they cover exist. A lesson **may** carry `check.yaml` — at most three
  unmarked self-check questions, weighted to `predict` and `short`, never scored or reported.
  Never add a `quiz.yaml` to a lesson folder.
- `lesson-plan.md` is the only place the class flow lives; its §5 table is the whole hour.
  `concepts.md` is a textbook page about the idea — written to the student, no timings, no steps.
  If a sentence only makes sense during the lesson it belongs in the plan; if it still makes sense a
  year later it belongs in `concepts.md`.
- Never renumber or rename existing lesson folders, code files, or asset files.
- Keep `lesson-plan.md` and `solutions.md` strictly teacher-facing. Nothing student-facing may even
  name them — the validator errors on it.
- There is no separate parent-facing file. Anything written for a parent — the course's front page,
  brochure copy for a designer — is rendered on request from `curriculum.md`'s parent-safe sections
  (Promise through Questions parents ask). Draw only on facts already in `curriculum.md` or
  `course.yaml`; never invent a claim, a fee or an outcome. If a parent-facing view needs a fact the
  spine doesn't hold, add it to `curriculum.md` first.
- After any change, run `python3 .kit/scripts/validate.py` and fix every error before finishing.
  Warnings: fix if quick, otherwise list them in your final message.
- Don't edit anything inside `.kit/` — it is overwritten by `sync-kit.sh`.
  Kit improvements go in `_drafts/KIT-TODO.md` for the kit repo.

## Course-specific context
<!-- THE LINE ABOVE IS THE BOUNDARY.
     Everything above it belongs to the kit and is replaced by `sync-kit.sh`.
     Everything from that heading down is this course's, and sync-kit.sh preserves it.
     Fill it in when the course is created. Keep it short. -->
- Audience: Grades 9–12 (ages 14–18) preparing for the AP Computer Science A exam in May, on the
  2025–26 Course and Exam Description (four units). 1:1, live online, 43 × 60 min.
- Comes from: often some Python or block code; the course assumes no Java.
- Tools: JDK 21, VS Code with the Extension Pack for Java, `javac`/`java` in a terminal, and a plain
  text editor for no-autocomplete practice. The exam itself is typed in Bluebook, with no
  autocomplete and no compiler.
- Anything opinionated about this course:
  - **AP Java subset only** (`curriculum.md`, cross-cutting practice 1). No `switch`, `do-while`,
    inheritance, interfaces, lambdas, 3D arrays or file writing in classwork, homework or solutions.
    Anything beyond the exam goes only in `practice.md`, headed "Beyond the exam".
  - **Tag every lesson with its CED topics** in `lesson.yaml: tags`, as `ced-1.12`, from the CED topic
    map in `curriculum.md`. FRQ sessions also get `frq-1` … `frq-4`.
  - **College Board material is linked, never copied**: released FRQs, scoring guidelines, CED text, the
    Java Quick Reference. Link them from AP Central in `resources` or plan §8. Write original FRQ-style
    tasks instead; never paraphrase a released question closely enough to stand in for it.
  - **Get the exam facts right.** MCQ: 42 questions, 4 options, 90 min, 55%. FRQ: 4 questions, 90 min,
    45%, 25 points — Q1 Methods and Control Structures 7 (Part A 4, Part B 3, Part B calls String
    methods), Q2 Class Design 7, Q3 Data Analysis with ArrayList 5, Q4 2D Array 6. Searching, sorting
    and recursion are traced, not written, on the exam.
  - **Every multiple-choice question is original.** No AP Classroom, no question banks, nothing adapted
    from a released exam. Four options (A–D), one correct, code-tracing heavy, wrong options built from real
    mistakes (off-by-one, integer division, aliasing). Before a question goes in, run its code and confirm
    the keyed answer is the actual output. Unit practice sets are the `homework.md` of l10, l20, l26 and
    l36; the full mock paper is l42's `homework.md`, with its answer key and FRQ scoring in l42's
    `solutions.md`.
  - **Solutions return, they don't print**, wherever a spec says "returns" — the rubric penalises printing.
  - **Projects grow; they aren't rewritten.** Anchor projects (Calculator S3→S6, BankAccount S22→S25,
    StudentRoster S32) carry forward with working code kept, not replaced. `starter_` files hold only what
    the student can't be expected to write (for example the provided `Rectangle` class in l08); no large
    pre-written starters.
  - **Java files:** default package, one top-level class per `PascalCase.java`, a `main` in every runnable
    file. Every file in a lesson's `code/` must compile: run `javac -d /tmp/apcsa-build code/*.java` in each
    lesson folder you touch, alongside `validate.py` (which doesn't compile Java yet — logged in
    `_drafts/KIT-TODO.md`).
  - **Reuse old projects; don't replace them.** Teachers have taught the 2024 projects for many batches, so
    a lesson keeps an old project's **name, theme and task** wherever its concept fits, and only the code is
    rewritten. Legacy code is in `_drafts/legacy/` (local only — `_drafts/` is gitignored), with the
    old-to-new session map in `_drafts/old-to-new-map.csv`, which lists each old session's class project and
    homework. The files have no extension, often hold several classes in one file (`// Student.java`
    separators), and are named `L<level>S<session><C|H|E>` (classwork, homework, extra). **Names and the old
    sheet don't reliably match content**: group files into projects by reading them.
  - **Every legacy project gets one verdict**, recorded in `_drafts/legacy-map.md` with its evidence:
    - **Keep** — compiles, correct on normal and edge inputs, inside the AP subset, teaches the lesson's concept.
    - **Refine** (the default) — sound idea, weak code: a bug, `switch`/`do-while`, too much given code,
      Eclipse-only setup. Same name and theme; code rewritten to this course's rules.
    - **Move** — the concept is outside AP (linked lists, inheritance, threads…): mark "dsa" for the Java DSA
      follow-on course. Never discarded.
    - **Retire** — only for one of three reasons: (1) no session in `curriculum.md` teaches its concept and it
      isn't DSA material; (2) fixing it would make it a different project; (3) Abhinav marked it "Drop" when
      reviewing `_drafts/legacy-map.md`. Never retire on your own judgement of quality alone: propose Refine
      and say what is wrong. Being old, messy or using out-of-subset syntax is a reason to refine, not retire.
  - **Evidence before a verdict:** compile it, run it with normal and edge inputs (0, negatives, empty input,
    boundaries), and grep for `switch`, `do {`, `extends`, `implements`, `interface`, `->` and `? :`.
  - **Porting:** one class per `PascalCase.java`, header comment, AP subset only, compiles. Never copy a
    legacy file unchanged. In the lesson's `teacher-notes.md`, add "From the 2024 course: <project> —
    changes: …" so teachers see what is different.

# Practice — Unit 2 Checkpoint and FRQ 1

Two projects for when the FRQ is marked and logged, and there's time left. Take either one.

## Practice Projects

### 1. Break the rubric

Use the `WeatherStation` question you answered in class, Part A. Write **four** different answers to `wettestHour`, each
of which would lose exactly one thing:

1. one that gets the wrong answer only when every hour in the range is dry, and `start` isn't 0;
2. one that gets the wrong answer only when two hours tie for the most rain;
3. one that never looks at the hour `end`;
4. one that finds the right hour but returns the wrong thing.

Then make them real: write a test version of `rainfallAt` that returns the example data from the question
(0 mm except 4 at hour 3, 9 at hours 7 and 8, 2 at hour 15), and run each broken answer on `(0, 23)`,
`(10, 14)` and `(14, 15)`.

**The stretch:** for each broken answer, find a call on the example data where it gives the **right** answer
anyway. That's why the scoring guidelines look at the code, not just at one test.

**Done when:** each of the four gives a wrong answer on at least one of the three calls, you've written which
mistake each one makes, and you have one "right by luck" call for each.

### 2. Set an FRQ 1

Write your own FRQ 1 in the exam's format, for someone else to answer:

- a class with one helper method whose implementation is "not shown";
- **Part A**, a method that must call the helper inside a loop and decide something (4 points);
- **Part B**, a method that works through a String with `substring` or `indexOf` and returns a new String
  (3 points);
- a header and a `/** */` comment with preconditions for each method, and two or three examples of calls and
  what they return.

Then write a 7-point scoring guide — one line per point, and say which point is the algorithm point in each
part — and a model answer.

**The stretch:** make the helper method testable: write a version of it with fixed data, run your model answer
on every example in your question, and give the question to your teacher to answer under time.

**Done when:** your model answer compiles and returns every example's answer, each scoring point is something
a reader could decide yes or no, and Part B needs a loop — it can't be done with a single `indexOf`.

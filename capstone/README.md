# Gradebook

Which assignment gave the class the most trouble? This Java 21 command-line project reports each student's average and letter grade, names everyone tied for the top average, and shows the class mean for each assignment. The demo uses fictional records. Nothing is saved or sent.

## Run the demo

In the capstone folder, compile the four files with a JDK 21 installation.

```text
javac Student.java Gradebook.java GradebookApp.java GradebookTest.java
java GradebookApp
```

The demo prints the following report.

```text
Student | Average | Grade
Nova | 92.00% | A
Rowan | 79.67% | C
Sage | 92.00% | A
Kai | 58.67% | F

Class average | 80.58%
Top average | Nova, Sage
Assignment 1 | 76.25%
Assignment 2 | 81.75%
Assignment 3 | 83.75%
```

## Try your own inputs

Pass one quoted argument per student. Each row needs a unique name and the same number of whole-number scores from 0 through 100. The lower bounds for A, B, C and D are 90, 80, 70 and 60. Grades use the unrounded mean.

```text
java GradebookApp "Orion=90,85" "Lyra=75,60"
```

The class average should be **77.50%**. Try dropping Lyra's second score and see which validation rule catches it. Invalid input prints a short explanation and exits with status 2.

## Check your work

```text
java GradebookTest
```

Expected output is `All Gradebook checks passed.` The checks use fixed answers and throw an assertion error if a result changes.

Follow a score from `GradebookApp.parseStudent` through the array stored by `Student`, then compare the row and column loops in `Student.average` and `Gradebook.assignmentAverage`.

**Stretch exercise.** Add a method that returns the assignment number with the lowest mean. Return the earliest number on ties. Write checks for a tie and a single assignment before making the demo display the result.

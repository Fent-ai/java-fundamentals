# Java fundamentals

**20 runnable lessons · 1 gradebook project · JDK 21 · No external dependencies**

Start with two lines of output. Finish with a command-line application that checks student scores, calculates averages and reports ties. Each example uses fictional data and includes a check you can run and a small change to try.

[First lesson](lessons/HelloWorld.java) · [Track your progress](PROGRESS.md) · [Gradebook project](capstone/README.md)

## Your first five minutes

Open a terminal in the repository folder. Run `java -version` and `javac -version` to check that you have JDK 21. To start with a single file, run

```sh
java lessons/HelloWorld.java
```

You should see

```text
Hello, World!
Quiz gradebook
```

Open [HelloWorld.java](lessons/HelloWorld.java). Add `System.out.println("Three quizzes");` just after the line that prints the title. Save the file and run it again. Try replacing `title` with `"title"`. What changed?

Each lesson stands on its own. Read it, predict the output, run it, then try the exercise at the bottom. Check off a lesson in [your practice log](PROGRESS.md) once you can explain what you changed.

## Learning path

### 01–05 · Start with a quiz

| Lesson | What to learn |
| --- | --- |
| [01 · HelloWorld](lessons/HelloWorld.java) | Read the entry point and print text |
| [02 · WholeNumbers](lessons/WholeNumbers.java) | Use `int`, arithmetic and remainders |
| [03 · TypesAndText](lessons/TypesAndText.java) | Combine `double`, `boolean`, `char` and `String` |
| [04 · Decisions](lessons/Decisions.java) | Choose a grade with `if` and `else` |
| [05 · Loops](lessons/Loops.java) | Repeat a calculation until a target is met |

### 06–11 · Turn scores into algorithms

| Lesson | What to learn |
| --- | --- |
| [06 · Methods](lessons/Methods.java) | Pass arguments and return a value |
| [07 · Arrays](lessons/Arrays.java) | Index and traverse a row of scores |
| [08 · Matrices](lessons/Matrices.java) | Work with rows and columns |
| [09 · Input](lessons/Input.java) | Read whole numbers with `Scanner` |
| [10 · Search](lessons/Search.java) | Find, copy and sort scores |
| [11 · Recursion](lessons/Recursion.java) | Split a calculation into smaller calls |

### 12–17 · Give the gradebook a design

| Lesson | What to learn |
| --- | --- |
| [12 · Classes](lessons/Classes.java) | Bundle data and behavior in an object |
| [13 · Collections](lessons/Collections.java) | Group attempts with lists and maps |
| [14 · Exceptions](lessons/Exceptions.java) | Handle malformed and out-of-range scores |
| [15 · Interfaces](lessons/Interfaces.java) | Swap grading rules behind one method |
| [16 · Records](lessons/Records.java) | Model values with a record, enum and switch |
| [17 · Generics](lessons/Generics.java) | Write reusable code with type parameters |

### 18–20 · Work with batches of data

| Lesson | What to learn |
| --- | --- |
| [18 · Streams](lessons/Streams.java) | Filter, transform and summarize data |
| [19 · TextFiles](lessons/TextFiles.java) | Parse CSV-like text using a `Reader` |
| [20 · Concurrency](lessons/Concurrency.java) | Combine independent results with virtual threads |

### 21 · Bring it together

Open the [gradebook guide](capstone/README.md). Compare the class averages before and after editing a score. Read the [tests](capstone/GradebookTest.java) to see how the program treats empty inputs, a tie and a score at a grade boundary. Then add the lowest-scoring assignment to the report.

## Check the whole workshop

Run these commands from the repository root. The first command compiles the workshop, lesson sources and capstone into a separate output directory.

```sh
javac --release 21 -encoding UTF-8 -d out Workshop.java lessons/*.java capstone/*.java
java -cp out Workshop
```

The last line should say `Passed 21 workshop checks.` You can also run one lesson by number or use the gradebook with a different set of scores.

```sh
java -cp out Workshop 7
java -cp out GradebookApp "Orion=90,85" "Lyra=75,60"
```

If a check fails, use the file name and line number in the first relevant stack trace entry. Compare the observed value with the expected one. After editing a compiled example, run the compile command again before rerunning the check.

## Build a record of your work

Keep each exercise in a small commit. Include your prediction, what happened and the test that caught a mistake. The [practice log](PROGRESS.md) starts empty. Example checks demonstrate that the supplied programs run. Personal progress comes from your own changes and explanations.

This is an AI-assisted learning kit. All sample names and scores are fictional. Use invented records in public commits.

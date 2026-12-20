// Compile with the lessons and capstone as shown in README.md.
// This runner calls real main methods. A failing check stops the run at the lesson in question.
public final class Workshop {
    @FunctionalInterface
    interface Example {
        void run(String[] arguments) throws Exception;
    }

    record Lesson(String name, Example example) {}

    private static final Lesson[] LESSONS = {
        new Lesson("HelloWorld", HelloWorld::main),
        new Lesson("WholeNumbers", WholeNumbers::main),
        new Lesson("TypesAndText", TypesAndText::main),
        new Lesson("Decisions", Decisions::main),
        new Lesson("Loops", Loops::main),
        new Lesson("Methods", Methods::main),
        new Lesson("Arrays", Arrays::main),
        new Lesson("Matrices", Matrices::main),
        new Lesson("Input", Input::main),
        new Lesson("Search", Search::main),
        new Lesson("Recursion", Recursion::main),
        new Lesson("Classes", Classes::main),
        new Lesson("Collections", Collections::main),
        new Lesson("Exceptions", Exceptions::main),
        new Lesson("Interfaces", Interfaces::main),
        new Lesson("Records", Records::main),
        new Lesson("Generics", Generics::main),
        new Lesson("Streams", Streams::main),
        new Lesson("TextFiles", TextFiles::main),
        new Lesson("Concurrency", Concurrency::main),
        new Lesson("GradebookTest", GradebookTest::main)
    };

    public static void main(String[] args) throws Exception {
        int first = 1;
        int last = LESSONS.length;
        if (args.length != 0) {
            if (args.length != 1 || !args[0].matches("0?[1-9]|1[0-9]|2[01]")) {
                throw new IllegalArgumentException("Choose one lesson number from 1 to 21.");
            }
            first = Integer.parseInt(args[0]);
            last = first;
        }
        for (int number = first; number <= last; number++) {
            Lesson lesson = LESSONS[number - 1];
            System.out.printf("%n[%02d] %s%n", number, lesson.name());
            lesson.example().run(new String[0]);
        }
        System.out.println("\nPassed " + (last - first + 1) + " workshop checks.");
    }
}

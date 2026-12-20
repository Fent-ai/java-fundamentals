/** Small, dependency-free checks. Run with java GradebookTest. */
public final class GradebookTest {
    private GradebookTest() {}

    public static void main(String[] args) {
        checkAveragesAndTies();
        checkGradeBoundaries();
        checkDefensiveCopies();
        checkInvalidEntries();
        checkReport();
        System.out.println("All Gradebook checks passed.");
    }

    private static void checkAveragesAndTies() {
        Gradebook book = new Gradebook(
                new Student("A", 40, 70),
                new Student("B", 100, 80),
                new Student("C", 90, 90));
        // The six scores sum to 470. Column totals are 230 and 240.
        near(book.classAverage(), 470.0 / 6, "class mean");
        near(book.assignmentAverage(0), 230.0 / 3, "first column");
        near(book.assignmentAverage(1), 80.0, "second column");
        check(book.leaders().equals("B, C"), "tie in input order");
        Gradebook solo = new Gradebook(new Student("Solo", 0));
        near(solo.classAverage(), 0, "single zero score");
        check(solo.leaders().equals("Solo"), "single student");
    }

    private static void checkGradeBoundaries() {
        int[] cutoffs = {0, 59, 60, 69, 70, 79, 80, 89, 90, 100};
        String expected = "FFDDCCBBAA";
        for (int i = 0; i < cutoffs.length; i++) {
            Student student = new Student("X", cutoffs[i]);
            check(student.letterGrade() == expected.charAt(i), "threshold " + cutoffs[i]);
        }
        Student nearA = new Student("X", 89, 90, 90, 90);
        near(nearA.average(), 89.75, "fractional mean");
        check(nearA.letterGrade() == 'B', "do not round up before grading");
    }

    private static void checkDefensiveCopies() {
        int[] scores = {20, 60};
        Student[] rows = {new Student("A", scores)};
        Gradebook book = new Gradebook(rows);
        scores[0] = 100;
        rows[0] = new Student("B", 100, 100);
        near(book.classAverage(), 40, "inputs cannot rewrite prior scores");
    }

    private static void checkInvalidEntries() {
        invalid(() -> new Gradebook());
        invalid(() -> new Student("A"));
        invalid(() -> GradebookApp.report("A=99", "a=90"));
        invalid(() -> GradebookApp.report("A=80,90", "B=100"));
        invalid(() -> GradebookApp.report(" =80"));
        invalid(() -> GradebookApp.report("A=90,"));
        invalid(() -> GradebookApp.report("A=2.5"));
        invalid(() -> GradebookApp.report("A=101"));
        invalid(() -> GradebookApp.report("A=-1"));
        invalid(() -> GradebookApp.report("A:45"));
        invalid(() -> GradebookApp.report("A=1=2"));
    }

    private static void checkReport() {
        String expected = String.join(System.lineSeparator(),
                "Student | Average | Grade",
                "Team One | 87.50% | B",
                "Team Two | 67.50% | D",
                "",
                "Class average | 77.50%",
                "Top average | Team One",
                "Assignment 1 | 82.50%",
                "Assignment 2 | 72.50%");
        check(GradebookApp.report(" Team One =90, 85", "Team Two=75,60").equals(expected),
                "custom report");
        check(GradebookApp.report().contains("Class average | 80.58%"), "demo mean");
    }

    private static void invalid(Runnable operation) {
        try {
            operation.run();
        } catch (IllegalArgumentException expected) {
            return;
        }
        throw new AssertionError("An invalid entry was accepted.");
    }

    private static void near(double actual, double expected, String label) {
        check(Math.abs(actual - expected) < 0.000001, label);
    }

    private static void check(boolean correct, String label) {
        if (!correct) throw new AssertionError("Failed check: " + label);
    }
}

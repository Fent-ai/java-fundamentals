import java.util.Locale;
import java.util.StringJoiner;

/** Run with no arguments for the demo, or pass one NAME=SCORE,SCORE argument per student. */
public final class GradebookApp {
    private GradebookApp() {}

    public static void main(String[] args) {
        try {
            System.out.println(report(args));
        } catch (IllegalArgumentException problem) {
            System.err.println(problem.getMessage());
            System.err.println("Example command: java GradebookApp Orion=90,85 Lyra=75,60");
            System.exit(2);
        }
    }

    static Student parseStudent(String entry) {
        String[] parts = entry.split("=", -1);
        if (parts.length != 2) {
            throw new IllegalArgumentException("Use one NAME=SCORE,SCORE argument per student.");
        }
        // Keep trailing empty fields so that an accidental final comma is reported.
        String[] fields = parts[1].split(",", -1);
        int[] scores = new int[fields.length];
        for (int i = 0; i < fields.length; i++) {
            try {
                scores[i] = Integer.parseInt(fields[i].strip());
            } catch (NumberFormatException problem) {
                throw new IllegalArgumentException(
                        "Score " + (i + 1) + " must be a whole number.", problem);
            }
        }
        return new Student(parts[0], scores);
    }

    private static String percent(double value) {
        return String.format(Locale.ROOT, "%.2f%%", value);
    }

    static String report(String... args) {
        String[] entries = args.length == 0
                ? new String[] {"Nova=92,88,96", "Rowan=76,82,81", "Sage=85,96,95", "Kai=52,61,63"}
                : args;
        Student[] students = new Student[entries.length];
        for (int i = 0; i < entries.length; i++) {
            students[i] = parseStudent(entries[i]);
        }
        Gradebook book = new Gradebook(students);
        StringJoiner lines = new StringJoiner(System.lineSeparator());
        lines.add("Student | Average | Grade");
        for (int i = 0; i < book.size(); i++) {
            Student student = book.studentAt(i);
            lines.add(student.name() + " | " + percent(student.average()) + " | " + student.letterGrade());
        }
        lines.add("");
        lines.add("Class average | " + percent(book.classAverage()));
        lines.add("Top average | " + book.leaders());
        for (int i = 0; i < book.assignmentCount(); i++) {
            lines.add("Assignment " + (i + 1) + " | " + percent(book.assignmentAverage(i)));
        }
        return lines.toString();
    }
}

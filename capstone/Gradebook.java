import java.util.Arrays;
import java.util.StringJoiner;

/** A rectangular table. Each row represents one student, each column one assignment. */
public final class Gradebook {
    private final Student[] students;

    public Gradebook(Student... students) {
        if (students == null || students.length == 0) {
            throw new IllegalArgumentException("A gradebook needs at least one student.");
        }
        this.students = Arrays.copyOf(students, students.length);
        for (int i = 0; i < this.students.length; i++) {
            Student current = this.students[i];
            if (current == null) {
                throw new IllegalArgumentException("Student " + (i + 1) + " is missing.");
            }
            if (current.assignmentCount() != assignmentCount()) {
                throw new IllegalArgumentException(
                        "All students must have the same number of scores.");
            }
            for (int j = 0; j < i; j++) {
                if (current.name().equalsIgnoreCase(this.students[j].name())) {
                    throw new IllegalArgumentException("Duplicate student name " + current.name() + ".");
                }
            }
        }
    }

    public int size() {
        return students.length;
    }

    public int assignmentCount() {
        return students[0].assignmentCount();
    }

    public Student studentAt(int index) {
        return students[index];
    }

    public double assignmentAverage(int index) {
        long total = 0;
        for (Student student : students) {
            total += student.scoreAt(index);
        }
        return (double) total / size();
    }

    public double classAverage() {
        double total = 0;
        for (Student student : students) {
            total += student.average();
        }
        return total / size();
    }

    public String leaders() {
        double best = students[0].average();
        for (Student student : students) {
            best = Math.max(best, student.average());
        }
        StringJoiner names = new StringJoiner(", ");
        for (Student student : students) {
            // Equal point totals share a denominator, so tied means are identical.
            if (student.average() == best) {
                names.add(student.name());
            }
        }
        return names.toString();
    }
}

import java.util.Arrays;

/** One learner's scores, in assignment order. Each assignment is worth 100 points. */
public final class Student {
    private final String name;
    private final int[] scores;

    public Student(String name, int... scores) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Each student needs a name.");
        }
        if (name.contains("|") || name.contains("=") || name.chars().anyMatch(Character::isISOControl)) {
            throw new IllegalArgumentException("Names cannot contain |, = or control characters.");
        }
        if (scores == null || scores.length == 0) {
            throw new IllegalArgumentException("Each student needs at least one score.");
        }
        this.name = name.strip();
        this.scores = Arrays.copyOf(scores, scores.length);
        for (int i = 0; i < this.scores.length; i++) {
            if (this.scores[i] < 0 || this.scores[i] > 100) {
                throw new IllegalArgumentException(
                        "Score " + (i + 1) + " for " + this.name + " must be between 0 and 100.");
            }
        }
    }

    public String name() {
        return name;
    }

    public int assignmentCount() {
        return scores.length;
    }

    public int scoreAt(int index) {
        return scores[index];
    }

    public double average() {
        long total = 0;
        for (int score : scores) {
            total += score;
        }
        return (double) total / scores.length;
    }

    public char letterGrade() {
        // Grade the original mean. Rounding is a display choice only.
        double mean = average();
        if (mean >= 90) return 'A';
        if (mean >= 80) return 'B';
        if (mean >= 70) return 'C';
        if (mean >= 60) return 'D';
        return 'F';
    }
}

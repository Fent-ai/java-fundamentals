// Lesson 4. Assign a letter grade using a sample grading policy.
public class Decisions {
    public static void main(String[] args) {
        int percent = 86;

        // Either condition is enough to reject an impossible percentage.
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("Percentage must be from 0 to 100.");
        }

        // Test the highest threshold first. An 86 also meets the threshold
        // for C, but the chain stops at the first matching branch.
        char grade;
        if (percent >= 90) {
            grade = 'A';
        } else if (percent >= 80) {
            grade = 'B';
        } else if (percent >= 70) {
            grade = 'C';
        } else if (percent >= 60) {
            grade = 'D';
        } else {
            grade = 'F';
        }

        System.out.println(percent + "% earns a " + grade);

        if (grade != 'B') {
            throw new AssertionError("An 86% score should earn a B.");
        }

        // Exercise: Try 79 and 80. Update the expected grade for each run.
        // What happens at exactly 80 if you replace >= with > in the B branch?
    }
}

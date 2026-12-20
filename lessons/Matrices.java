// Lesson 8. Expand the gradebook to several learners and compare quizzes.
public class Matrices {
    public static void main(String[] args) {
        // Each row holds one learner's scores. Each column is the same quiz
        // across learners. This example uses a nonempty rectangular table.
        int[][] scores = {
            {8, 9, 9},
            {10, 8, 9},
            {7, 10, 8}
        };
        int quizCount = scores[0].length;
        int[] learnerTotals = new int[scores.length];
        int[] quizTotals = new int[quizCount];

        // A new int array starts with zero in every position. Each score
        // contributes once to its learner's total and once to its quiz's total.
        for (int row = 0; row < scores.length; row++) {
            if (scores[row].length != quizCount) {
                throw new IllegalArgumentException("Every row needs the same quizzes.");
            }
            for (int column = 0; column < quizCount; column++) {
                int points = scores[row][column];
                learnerTotals[row] += points;
                quizTotals[column] += points;
            }
            // Display numbers start at one even though array indices start at zero.
            System.out.println("Learner " + (row + 1) + " earned " + learnerTotals[row]);
        }

        for (int column = 0; column < quizCount; column++) {
            System.out.println("Quiz " + (column + 1) + " total = " + quizTotals[column]);
        }

        if (learnerTotals[0] != 26 || learnerTotals[1] != 27 || learnerTotals[2] != 25) {
            throw new AssertionError("Check the totals across each learner's row.");
        }
        if (quizTotals[0] != 25 || quizTotals[1] != 27 || quizTotals[2] != 26) {
            throw new AssertionError("Check the totals down each quiz column.");
        }

        // Exercise: Add a fourth learner with scores 9, 8 and 7.
        // Update both checks. Which quiz now has the lowest total?
    }
}

// Lesson 5. Work out how a new quiz could affect a grade.
public class Loops {
    public static void main(String[] args) {
        int earned = 26;
        int possible = 30;
        int nextQuizMax = 10;
        int targetPercent = 80;
        int newPossible = possible + nextQuizMax;

        // Start at zero. Each pass tries one more point on the next quiz.
        // The upper bound keeps the search finite even for an unreachable goal.
        int needed = -1; // No real quiz score can be negative.
        for (int score = 0; score <= nextQuizMax; score++) {
            int newPercent = (earned + score) * 100 / newPossible;
            if (newPercent >= targetPercent) {
                needed = score;
                break; // Scores rise in order, so this match is the smallest.
            }
        }

        if (needed == -1) {
            System.out.println("The goal is out of reach on this quiz.");
        } else {
            System.out.println("Minimum score for " + targetPercent + "% = " + needed
                    + " out of " + nextQuizMax);
        }

        // Six more points make 32 out of 40. Five would give only 31.
        if (needed != 6) {
            throw new AssertionError("The first score that reaches 80% should be 6.");
        }

        // Exercise: Try a target of 90%, then 91%. Predict which case
        // needs a perfect quiz and which leaves needed at -1. Update the check.
    }
}

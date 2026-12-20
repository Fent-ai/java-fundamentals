// Lesson 7. Keep one learner's quiz scores together.
public class Arrays {
    static int totalPoints(int[] scores) {
        int total = 0;
        // The enhanced for loop visits every value, including repeated scores.
        for (int score : scores) {
            total += score; // Same effect as total = total + score.
        }
        return total;
    }

    public static void main(String[] args) {
        int[] quizzes = {8, 9, 9};
        int maxPerQuiz = 10;
        int earned = totalPoints(quizzes);
        int possible = quizzes.length * maxPerQuiz;

        // Index zero is the first quiz. The final index is length minus one.
        System.out.println("First quiz = " + quizzes[0]);
        System.out.println("Last quiz = " + quizzes[quizzes.length - 1]);
        System.out.println("Combined = " + earned + " out of " + possible);

        // An empty array has no first element, but its sum is still well defined.
        if (earned != 26 || possible != 30 || totalPoints(new int[0]) != 0) {
            throw new AssertionError("Check that every score is counted once.");
        }

        // Exercise: Add a fourth score of 6 and update the expected totals.
        // Which parts of the program already adapt to the longer array?
    }
}

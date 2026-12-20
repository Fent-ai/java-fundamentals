public class Recursion {
    // The range includes 'from' and excludes 'to'. Split until each piece is tiny.
    static int total(int[] scores, int from, int to) {
        int length = to - from;
        if (length == 0) return 0;
        if (length == 1) return scores[from];
        int middle = from + length / 2;
        return total(scores, from, middle) + total(scores, middle, to);
    }

    public static void main(String[] args) {
        int[] scores = {7, 9, 10, 6, 8};
        int points = total(scores, 0, scores.length);
        if (points != 40 || total(scores, 2, 2) != 0 || total(scores, 1, 3) != 19) {
            throw new AssertionError("Every score should appear in exactly one piece");
        }
        System.out.println("Points across five quizzes = " + points);
        // Exercise: Draw the split for five scores. Compare with a single loop.
        // Both visit every score. The loop can avoid the stack of recursive calls.
    }
}

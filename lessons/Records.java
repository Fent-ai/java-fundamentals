public class Records {
    enum Result { PASS, RETRY }

    // A record generates accessors, equality and a constructor for its components.
    record Attempt(String quiz, int percent) {
        Attempt {
            if (quiz == null || quiz.isBlank() || percent < 0 || percent > 100) {
                throw new IllegalArgumentException("Check the quiz name and percentage");
            }
        }

        Result result() {
            return percent >= 70 ? Result.PASS : Result.RETRY;
        }
    }

    public static void main(String[] args) {
        Attempt quiz = new Attempt("Arrays", 70);
        if (!quiz.equals(new Attempt("Arrays", 70))
                || quiz.result() != Result.PASS || new Attempt("Loops", 69).result() != Result.RETRY) {
            throw new AssertionError("Check the pass boundary");
        }
        String advice = switch (quiz.result()) {
            case PASS -> "Continue to the next lesson";
            case RETRY -> "Review the missed questions";
        };
        System.out.println(quiz.quiz() + " | " + advice);
        // Exercise: Add a third outcome for scores above 94. Update the switch and test 94 and 95.
    }
}

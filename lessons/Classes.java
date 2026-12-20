public class Classes {
    // Each Grade remembers one student's best score on a quiz.
    static class Grade {
        private final String student;
        private int bestScore;

        Grade(String student, int firstScore) {
            this.student = student;
            this.bestScore = firstScore;
        }

        void recordRetake(int score) {
            bestScore = Math.max(bestScore, score);
        }

        String summary() {
            return student + " earned " + bestScore;
        }
    }

    public static void main(String[] args) {
        Grade maya = new Grade("Maya", 78);
        Grade leo = new Grade("Leo", 68);
        maya.recordRetake(92);
        maya.recordRetake(85);

        // A retake changes only the object that receives the call.
        if (!maya.summary().equals("Maya earned 92") || !leo.summary().equals("Leo earned 68")) {
            throw new AssertionError("Keep each student's highest score");
        }
        System.out.println(maya.summary());
        System.out.println(leo.summary());

        // Exercise: Track the number of attempts, counting the first score as one.
    }
}

public class Interfaces {
    interface GradingPolicy {
        String label(int score);
    }

    static class PassFail implements GradingPolicy {
        @Override
        public String label(int score) {
            return score >= 70 ? "Pass" : "Retry";
        }
    }

    static class Mastery implements GradingPolicy {
        @Override
        public String label(int score) {
            if (score >= 90) {
                return "Mastered";
            }
            return score >= 70 ? "Developing" : "Needs support";
        }
    }

    // The caller chooses a policy. The report only needs its label method.
    static String report(String student, int score, GradingPolicy policy) {
        return student + " earned " + score + " (" + policy.label(score) + ")";
    }

    public static void main(String[] args) {
        GradingPolicy passFail = new PassFail();
        GradingPolicy mastery = new Mastery();
        String first = report("Ana", 84, passFail);
        String second = report("Ana", 84, mastery);

        if (!first.equals("Ana earned 84 (Pass)") || !second.equals("Ana earned 84 (Developing)")
                || !passFail.label(70).equals("Pass") || !mastery.label(90).equals("Mastered")) {
            throw new AssertionError("Check the selected policy and boundary scores");
        }
        System.out.println(first);
        System.out.println(second);

        // Exercise: Add a letter-grade policy without changing report().
    }
}

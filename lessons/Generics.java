public class Generics {
    // A record supplies a constructor and accessors. T stands for the result type.
    record Entry<T>(String student, T result) {
        String summary() {
            return student + " earned " + result;
        }
    }

    public static void main(String[] args) {
        // Generic types use Integer for whole numbers. Java boxes 92 automatically.
        Entry<Integer> quiz = new Entry<>("Maya", 92);
        Entry<String> lab = new Entry<>("Maya", "Mastered");

        // Each result keeps its own type, so the compiler checks these operations.
        int pointsToPerfect = 100 - quiz.result();
        boolean mastered = lab.result().equals("Mastered");
        if (pointsToPerfect != 8 || !mastered || !quiz.student().equals(lab.student())) {
            throw new AssertionError("Both entries should describe Maya's work");
        }
        System.out.println(quiz.summary());
        System.out.println(lab.summary());
        System.out.println("Points to perfect " + pointsToPerfect);

        // Exercise: Represent a completed assignment with an Entry<Boolean>.
    }
}

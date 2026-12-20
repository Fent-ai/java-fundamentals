import java.util.List;

public class Streams {
    record Grade(String student, int score) {}

    public static void main(String[] args) {
        List<Grade> grades = List.of(
                new Grade("Maya", 92),
                new Grade("Leo", 68),
                new Grade("Ana", 84));

        // Select passing grades, extract names, then alphabetize the report.
        List<String> passing = grades.stream()
                .filter(grade -> grade.score() >= 70)
                .map(Grade::student)
                .sorted()
                .toList();

        // Start a new stream for the whole class. An empty class has no average.
        double average = grades.stream()
                .mapToInt(Grade::score)
                .average()
                .orElseThrow();

        if (!passing.equals(List.of("Ana", "Maya")) || average != 244.0 / 3) {
            throw new AssertionError("Check who passed and whose scores were averaged");
        }
        System.out.println("Passing students " + passing);
        System.out.println("Class average rounded to " + Math.round(average));

        // Exercise: Produce a second list of names for students eligible to retry.
    }
}

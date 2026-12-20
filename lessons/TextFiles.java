import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.LinkedHashMap;
import java.util.Map;

public class TextFiles {
    // The format is one name and one score per line. Names cannot contain commas.
    static Map<String, Integer> readGrades(Reader source) throws IOException {
        Map<String, Integer> grades = new LinkedHashMap<>();
        try (BufferedReader reader = new BufferedReader(source)) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }
                String[] fields = line.split(",", -1);
                if (fields.length != 2 || fields[0].isBlank()) {
                    throw new IllegalArgumentException("Expected a name and a score");
                }
                String name = fields[0].strip();
                int score = Integer.parseInt(fields[1].strip());
                if (score < 0 || score > 100) {
                    throw new IllegalArgumentException("Score outside 0 to 100");
                }
                grades.merge(name, score, Math::max);
            }
        }
        return grades;
    }

    public static void main(String[] args) throws IOException {
        // StringReader lets us practice file-style reading entirely in memory.
        String text = "Maya,78\nLeo,68\n\nAna,84\nMaya, 92\n";
        Map<String, Integer> grades = readGrades(new StringReader(text));
        if (!grades.equals(Map.of("Maya", 92, "Leo", 68, "Ana", 84))) {
            throw new AssertionError("Skip blank lines and keep the best retake");
        }
        System.out.println("Imported grades " + grades);

        // Exercise: Report the line number when a score is missing or invalid.
    }
}

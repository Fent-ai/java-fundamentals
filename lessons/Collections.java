import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Collections {
    public static void main(String[] args) {
        // A list keeps every attempt. A map lets us find the list by student.
        Map<String, List<Integer>> attempts = new LinkedHashMap<>();
        attempts.put("Maya", List.of(78, 92, 85));
        attempts.put("Leo", List.of(68));
        attempts.put("Ana", List.of(84, 81));

        // LinkedHashMap visits students in the order they were added.
        Map<String, Integer> best = new LinkedHashMap<>();
        for (var entry : attempts.entrySet()) {
            int highest = entry.getValue().getFirst();
            for (int score : entry.getValue()) {
                highest = Math.max(highest, score);
            }
            best.put(entry.getKey(), highest);
        }

        if (!best.equals(Map.of("Maya", 92, "Leo", 68, "Ana", 84))) {
            throw new AssertionError("Each student should have one best score");
        }
        System.out.println("Best scores " + best);

        // Exercise: Decide how to represent a student who hasn't taken the quiz yet.
        // Add an empty list and handle it before calling getFirst().
    }
}

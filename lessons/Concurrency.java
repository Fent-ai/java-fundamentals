import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Concurrency {
    record Section(int points, int students) {}

    static Section summarize(List<Integer> scores) {
        int points = scores.stream().mapToInt(Integer::intValue).sum();
        return new Section(points, scores.size());
    }

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        // Tiny tasks illustrate coordination. Virtual threads suit work that spends time waiting.
        try (ExecutorService pool = Executors.newVirtualThreadPerTaskExecutor()) {
            Future<Section> morning = pool.submit(() -> summarize(List.of(92, 68, 84)));
            Future<Section> afternoon = pool.submit(() -> summarize(List.of(76, 80)));

            // Both tasks are submitted before we wait. Only the main thread prints.
            Section first = morning.get();
            Section second = afternoon.get();
            int count = first.students() + second.students();
            int total = first.points() + second.points();
            double average = (double) total / count;

            // Use totals because the sections have different numbers of students.
            if (count != 5 || total != 400 || average != 80.0) {
                throw new AssertionError("Every student should contribute once");
            }
            System.out.println("Combined students " + count);
            System.out.println("Combined average " + average);
        }

        // Exercise: Submit a third section and update the checks for the new class size.
    }
}

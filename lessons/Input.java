import java.util.Scanner;

// Pass scores on the command line, or run without arguments for a repeatable example.
public class Input {
    static int total(String line) {
        int sum = 0;
        try (Scanner in = new Scanner(line)) {
            while (in.hasNext()) {
                if (!in.hasNextInt()) {
                    throw new IllegalArgumentException("Use whole numbers separated by spaces");
                }
                int score = in.nextInt();
                if (score < 0 || score > 10) {
                    throw new IllegalArgumentException("Each score must be between 0 and 10");
                }
                sum = Math.addExact(sum, score);
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        if (total("8  9 9") != 26 || total("") != 0) {
            throw new AssertionError("Check how whitespace separates the scores");
        }
        String line = args.length == 0 ? "8 9 9" : String.join(" ", args);
        System.out.println("Total points = " + total(line));
        // Exercise: Try 7 10 10 and then 7 ten 10. Explain why the second run stops.
    }
}

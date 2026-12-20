import java.util.List;

public class Exceptions {
    static int parseScore(String text) {
        int score = Integer.parseInt(text.strip());
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("Score outside 0 to 100");
        }
        return score;
    }

    public static void main(String[] args) {
        int accepted = 0;
        int malformed = 0;
        int outOfRange = 0;
        int total = 0;

        for (String cell : List.of(" 92 ", "absent", "105", "0", "100", "-1")) {
            try {
                total += parseScore(cell);
                accepted++;
            } catch (NumberFormatException e) {
                // Catch the more specific type first. It extends IllegalArgumentException.
                malformed++;
            } catch (IllegalArgumentException e) {
                outOfRange++;
            }
        }

        if (accepted != 3 || total != 192 || malformed != 1 || outOfRange != 2) {
            throw new AssertionError("Check parsing, range limits and recovery after bad cells");
        }
        System.out.println("Accepted " + accepted + ", malformed " + malformed
                + ", outside range " + outOfRange);

        // Exercise: Count blank cells separately and add a check for that count.
    }
}

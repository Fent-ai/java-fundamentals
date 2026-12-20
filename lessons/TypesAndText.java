// Lesson 3. Describe one quiz that allows half points.
public class TypesAndText {
    public static void main(String[] args) {
        String label = "Quiz";
        char section = 'A';       // A char holds one character in this example.
        int possible = 10;
        double earned = 8.5;      // A double can represent fractional scores.
        boolean submitted = true; // A boolean answers a yes-or-no question.

        // Because earned is a double, division keeps the fractional part.
        double percent = earned / possible * 100;

        // Starting with text makes + join the values into one readable line.
        String heading = label + " " + section;
        System.out.println(heading + " earned " + earned + " out of " + possible);
        System.out.println("Percentage = " + percent + "%");
        System.out.println("Submitted = " + submitted);

        // 85.0 is exact here. Other decimal calculations can have small rounding errors.
        if (!heading.equals("Quiz A") || percent != 85.0 || !submitted) {
            throw new AssertionError("Check the quiz label, percentage and submission.");
        }

        // Exercise: Record 7.5 points for section B. Predict the output and
        // update the check. Which values need single quotes, and which need double?
    }
}

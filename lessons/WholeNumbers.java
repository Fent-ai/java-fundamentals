// Lesson 2. Combine three quiz scores into a whole-number percentage.
public class WholeNumbers {
    public static void main(String[] args) {
        // Each quiz is worth 10 points. An int stores a whole number.
        int earned = 8 + 9 + 9;
        int possible = 3 * 10;

        // Dividing two ints drops the fractional part. Here, 26 / 30 gives 0.
        // Multiply first so the division keeps the whole percentage points.
        int scaled = earned * 100;
        int wholePercent = scaled / possible;

        // The % operator gives the remainder. Here 2600 = 86 * 30 + 20.
        int remainder = scaled % possible;

        System.out.println("Points earned = " + earned + " out of " + possible);
        System.out.println("Whole percentage = " + wholePercent + "%");
        System.out.println("Division remainder = " + remainder);

        if (earned != 26 || possible != 30 || wholePercent != 86 || remainder != 20) {
            throw new AssertionError("Check the order of the percentage calculation.");
        }

        // Exercise: Predict the result if the first score changes from 8 to 9.
        // Update both the example and the check. Is there still a remainder?
    }
}

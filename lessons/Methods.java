// Lesson 6. Put a calculation in one place and use it for different quizzes.
public class Methods {
    // The parameters name the inputs. The double before percentage names
    // the type of value that the method sends back to its caller.
    static double percentage(int earned, int possible) {
        if (possible <= 0 || earned < 0 || earned > possible) {
            throw new IllegalArgumentException("Use a valid score and a positive maximum.");
        }

        // The decimal point in 100.0 makes this floating-point arithmetic.
        return 100.0 * earned / possible;
    }

    public static void main(String[] args) {
        // Each call gets its own parameter values. The method does no printing,
        // so the caller can decide how to display or use the result.
        double first = percentage(8, 10);
        double second = percentage(7, 8);
        System.out.println("First quiz = " + first + "%");
        System.out.println("Second quiz = " + second + "%");

        if (first != 80.0 || second != 87.5) {
            throw new AssertionError("Each percentage must use its own maximum.");
        }

        // Exercise: Call percentage(1, 3). Round the result for display
        // with Math.round. Why might a check against exactly 33.33 fail?
    }
}

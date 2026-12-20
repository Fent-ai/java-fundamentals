public class Search {
    // Keep the scores in their original order so that the index means quiz number minus one.
    static int firstBelow(int[] scores, int threshold) {
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] < threshold) {
                return i;
            }
        }
        return -1;  // No matching index exists.
    }

    public static void main(String[] args) {
        int[] scores = {85, 72, 65, 91, 60};
        int i = firstBelow(scores, 70);
        // Sort a copy. Sorting scores in place would erase the original quiz order.
        int[] ranked = scores.clone();
        java.util.Arrays.sort(ranked);
        if (i != 2 || ranked[0] != 60 || scores[0] != 85
                || firstBelow(scores, 60) != -1 || firstBelow(new int[0], 70) != -1) {
            throw new AssertionError("Check the comparison and the copied array");
        }
        System.out.println("First quiz below 70 = " + (i + 1));
        System.out.println("Ranked scores " + java.util.Arrays.toString(ranked));
        // Exercise: Return the last matching quiz. What changes for an empty array?
    }
}

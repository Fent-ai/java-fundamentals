// Lesson 1. Give the gradebook a title.
// The public class name matches the file name, including capital letters.
public class HelloWorld {
    // Java starts here when you run this class. The braces group the instructions.
    public static void main(String[] args) {
        System.out.println("Hello, World!");

        // A String holds text. Quotation marks identify the text in the source.
        String title = "Quiz gradebook";

        // println displays the value stored in title and starts a new line.
        System.out.println(title);

        // equals compares the characters in two strings. The ! means "not".
        // A failed check stops the program and tells us what went wrong.
        if (!title.equals("Quiz gradebook")) {
            throw new AssertionError("The gradebook needs its expected title.");
        }

        // Exercise: Add another println that displays "Three quizzes".
        // Try printing "title" and title separately. Why do the lines differ?
    }
}

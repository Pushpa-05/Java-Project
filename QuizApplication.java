import java.util.Scanner;

public class QuizApplication {

    // Question class to hold question, options, and correct answer
    static class Question {
        String question;
        String[] options;
        char correctAnswer;

        Question(String question, String[] options, char correctAnswer) {
            this.question = question;
            this.options = options;
            this.correctAnswer = correctAnswer;
        }

        boolean isCorrect(char answer) {
            return Character.toUpperCase(answer) == Character.toUpperCase(correctAnswer);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int score = 0;

        // Create questions
        Question[] quiz = {
            new Question("1. Which keyword is used to inherit a class in Java?",
                    new String[]{"A. this", "B. super", "C. extends", "D. implements"}, 'C'),
            new Question("2. Which method is the entry point of a Java program?",
                    new String[]{"A. start()", "B. main()", "C. run()", "D. execute()"}, 'B'),
            new Question("3. Which of the following is not an OOP concept?",
                    new String[]{"A. Encapsulation", "B. Inheritance", "C. Compilation", "D. Polymorphism"}, 'C'),
            new Question("4. What is the size of int in Java?",
                    new String[]{"A. 4 bytes", "B. 2 bytes", "C. 8 bytes", "D. 1 byte"}, 'A'),
            new Question("5. Which collection class allows duplicates?",
                    new String[]{"A. Set", "B. List", "C. Map", "D. Queue"}, 'B')
        };

        System.out.println("===== JAVA QUIZ APPLICATION =====");
        System.out.println("Enter the option letter (A/B/C/D) for each question.\n");

        // Loop through questions
        for (Question q : quiz) {
            System.out.println(q.question);
            for (String opt : q.options) {
                System.out.println(opt);
            }

            System.out.print("Your answer: ");
            char answer = scanner.next().charAt(0);

            if (q.isCorrect(answer)) {
                System.out.println("✅ Correct!\n");
                score++;
            } else {
                System.out.println("❌ Wrong! Correct answer: " + q.correctAnswer + "\n");
            }
        }

        // Display final score
        System.out.println("===== QUIZ COMPLETED =====");
        System.out.println("Your final score: " + score + " out of " + quiz.length);

        // Simple evaluation
        if (score == quiz.length)
            System.out.println("Excellent! 🎉");
        else if (score >= 3)
            System.out.println("Good job! 👍");
        else
            System.out.println("Keep practicing! 💪");

        scanner.close();
    }
}


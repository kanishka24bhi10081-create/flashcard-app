import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;

/**
 * QuizEngine - Runs the interactive quiz for the student.
 *
 * This class handles all the quiz logic:
 *  - Shuffling the flashcards so they appear in random order each time
 *  - Showing each question to the student
 *  - Waiting for the student's answer
 *  - Comparing the answer (case-insensitive) to the correct answer
 *  - Tracking score and showing results at the end
 *
 * Concepts used: Collections.shuffle(), for-each loop, String.equalsIgnoreCase(),
 *                int counters, formatted output, ArrayList copy
 *
 * Course: Programming in Java
 * Author: [Your Name]
 */
public class QuizEngine {

    /**
     * Starts a quiz session using all cards in the deck.
     * Cards are shown in shuffled order. After the quiz, a score summary is shown.
     *
     * @param scanner The Scanner for reading student input
     * @param deck    The FlashcardDeck containing all cards to quiz on
     */
    public static void startQuiz(Scanner scanner, FlashcardDeck deck) {
        System.out.println("\n--- Quiz Mode ---");

        // Can't quiz if there are no cards
        if (deck.isEmpty()) {
            System.out.println("No flashcards to quiz on! Please add cards first (option 1).");
            return;
        }

        System.out.println("You will be quizzed on " + deck.size() + " card(s).");
        System.out.println("Type your answer and press Enter. Answers are not case-sensitive.");
        System.out.println("Press Enter with no input to skip a question.");
        System.out.println("-----------------------------------------------");

        // Create a copy of the cards as an ArrayList so we can shuffle them
        // We don't want to modify the original deck's order
        ArrayList<Flashcard> quizCards = new ArrayList<>();
        for (int i = 0; i < deck.size(); i++) {
            quizCards.add(deck.getCard(i));
        }

        // Shuffle so the quiz feels fresh each time
        Collections.shuffle(quizCards);

        // Track how many answers were correct
        int correctCount = 0;
        int skippedCount = 0;

        // Loop through each flashcard in the shuffled order
        for (int i = 0; i < quizCards.size(); i++) {
            Flashcard card = quizCards.get(i);

            // Show the question number and question
            System.out.println("\nQuestion " + (i + 1) + " of " + quizCards.size() + ":");
            System.out.println("  " + card.getQuestion());
            System.out.print("Your answer: ");

            String userAnswer = scanner.nextLine().trim();

            // Handle skipped questions
            if (userAnswer.isEmpty()) {
                System.out.println("Skipped! The answer was: " + card.getAnswer());
                skippedCount++;
                continue;
            }

            // Compare answers ignoring case differences (e.g., "Java" == "java")
            if (userAnswer.equalsIgnoreCase(card.getAnswer())) {
                System.out.println("Correct! Well done!");
                correctCount++;
            } else {
                System.out.println("Not quite. The correct answer is: " + card.getAnswer());
            }
        }

        // Show the final score summary
        showResults(quizCards.size(), correctCount, skippedCount);
    }

    /**
     * Displays the quiz results with score and a motivational message.
     *
     * @param total        Total number of questions in the quiz
     * @param correct      Number of correct answers
     * @param skipped      Number of skipped questions
     */
    private static void showResults(int total, int correct, int skipped) {
        int attempted = total - skipped;

        System.out.println("\n=======================================");
        System.out.println("           Quiz Complete!              ");
        System.out.println("=======================================");
        System.out.println("Total questions : " + total);
        System.out.println("Attempted       : " + attempted);
        System.out.println("Correct         : " + correct);
        System.out.println("Skipped         : " + skipped);

        // Calculate percentage only if at least one question was attempted
        if (attempted > 0) {
            // Multiply by 100.0 (not 100) to get a decimal result
            double percentage = (correct * 100.0) / attempted;
            System.out.printf("Score           : %.1f%%%n", percentage);

            // Give motivational feedback based on the score
            System.out.println("\n" + getFeedback(percentage));
        }

        System.out.println("=======================================");
    }

    /**
     * Returns a motivational message based on the student's score percentage.
     *
     * @param percentage The score as a percentage (0 to 100)
     * @return A feedback message string
     */
    private static String getFeedback(double percentage) {
        if (percentage == 100.0) {
            return "Perfect score! Outstanding work!";
        } else if (percentage >= 80.0) {
            return "Great job! You really know your stuff!";
        } else if (percentage >= 60.0) {
            return "Good effort! A little more review and you'll nail it!";
        } else if (percentage >= 40.0) {
            return "Keep practicing — you're getting there!";
        } else {
            return "Don't give up! Review the cards and try again!";
        }
    }
}

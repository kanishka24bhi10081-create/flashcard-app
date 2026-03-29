/**
 * Flashcard - Represents a single question-answer flashcard.
 *
 * This is a simple class (also called a "model" or "entity") that just
 * holds data. It has two pieces of information: a question and an answer.
 *
 * Concepts used: Classes, objects, constructors, encapsulation (getters/setters)
 *
 * Course: Programming in Java
 * Author: [Your Name]
 */
public class Flashcard {

    // The question on the front of the flashcard
    private String question;

    // The answer on the back of the flashcard
    private String answer;

    /**
     * Constructor: Creates a new Flashcard with a question and answer.
     *
     * @param question The question text
     * @param answer   The answer text
     */
    public Flashcard(String question, String answer) {
        this.question = question;
        this.answer = answer;
    }

    /**
     * Returns the question stored in this flashcard.
     */
    public String getQuestion() {
        return question;
    }

    /**
     * Returns the answer stored in this flashcard.
     */
    public String getAnswer() {
        return answer;
    }

    /**
     * Updates the question of this flashcard.
     */
    public void setQuestion(String question) {
        this.question = question;
    }

    /**
     * Updates the answer of this flashcard.
     */
    public void setAnswer(String answer) {
        this.answer = answer;
    }

    /**
     * Returns a nice string representation of this flashcard.
     * Used when printing the card to the console.
     */
    @Override
    public String toString() {
        return "Q: " + question + "\nA: " + answer;
    }
}

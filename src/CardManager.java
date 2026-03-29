import java.util.Scanner;

/**
 * CardManager - Handles all card management operations.
 *
 * This class contains the logic for:
 *  - Adding new flashcards (with input validation)
 *  - Viewing all flashcards in the deck
 *  - Deleting a specific flashcard by its number
 *
 * All methods are static because we don't need to create a CardManager object —
 * these are just utility actions that work on a given deck.
 *
 * Concepts used: Static methods, Scanner input, ArrayList iteration,
 *                Input validation, String methods
 *
 * Course: Programming in Java
 * Author: [Your Name]
 */
public class CardManager {

    /**
     * Prompts the user to enter a question and answer, then adds the
     * new flashcard to the deck.
     *
     * @param scanner The Scanner object for reading keyboard input
     * @param deck    The FlashcardDeck to add the card to
     */
    public static void addCard(Scanner scanner, FlashcardDeck deck) {
        System.out.println("\n--- Add a New Flashcard ---");

        // Get the question from the user (and make sure it's not empty)
        String question = "";
        while (question.isEmpty()) {
            System.out.print("Enter the question: ");
            question = scanner.nextLine().trim();
            if (question.isEmpty()) {
                System.out.println("Question cannot be empty. Please try again.");
            }
        }

        // Get the answer from the user (and make sure it's not empty)
        String answer = "";
        while (answer.isEmpty()) {
            System.out.print("Enter the answer: ");
            answer = scanner.nextLine().trim();
            if (answer.isEmpty()) {
                System.out.println("Answer cannot be empty. Please try again.");
            }
        }

        // Create the flashcard object and add it to the deck
        Flashcard newCard = new Flashcard(question, answer);
        deck.addCard(newCard);

        System.out.println("Flashcard added successfully!");
    }

    /**
     * Displays all flashcards in the deck with their number, question, and answer.
     * If the deck is empty, shows a helpful message instead.
     *
     * @param deck The FlashcardDeck to display
     */
    public static void viewAllCards(FlashcardDeck deck) {
        System.out.println("\n--- All Flashcards ---");

        if (deck.isEmpty()) {
            System.out.println("No flashcards yet! Add some using option 1.");
            return;
        }

        // Loop through each card and print it with its number
        for (int i = 0; i < deck.size(); i++) {
            System.out.println("\nCard #" + (i + 1));
            System.out.println("------------------");
            System.out.println(deck.getCard(i)); // calls Flashcard.toString()
        }

        System.out.println("\nTotal cards: " + deck.size());
    }

    /**
     * Asks the user which card number to delete, then removes it from the deck.
     * Handles invalid input (non-numbers, out-of-range numbers) gracefully.
     *
     * @param scanner The Scanner object for reading keyboard input
     * @param deck    The FlashcardDeck to delete from
     */
    public static void deleteCard(Scanner scanner, FlashcardDeck deck) {
        System.out.println("\n--- Delete a Flashcard ---");

        if (deck.isEmpty()) {
            System.out.println("No flashcards to delete.");
            return;
        }

        // First show the user all cards so they know which number to delete
        viewAllCards(deck);

        System.out.print("\nEnter the card number to delete (or 0 to cancel): ");
        String input = scanner.nextLine().trim();

        // Try to parse the input as an integer
        int choice;
        try {
            choice = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            // User typed something that isn't a number
            System.out.println("Invalid input. Please enter a number.");
            return;
        }

        // 0 means cancel
        if (choice == 0) {
            System.out.println("Deletion cancelled.");
            return;
        }

        // Check if the number is within the valid range
        if (choice < 1 || choice > deck.size()) {
            System.out.println("Card number out of range. Please choose between 1 and " + deck.size() + ".");
            return;
        }

        // Cards are displayed as 1-based but ArrayList is 0-based, so subtract 1
        Flashcard removed = deck.getCard(choice - 1);
        deck.removeCard(choice - 1);
        System.out.println("Deleted: \"" + removed.getQuestion() + "\"");
    }
}

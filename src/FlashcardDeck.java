import java.util.ArrayList;
import java.io.*;

/**
 * FlashcardDeck - Manages a collection of Flashcard objects.
 *
 * This class is responsible for:
 *  - Storing all flashcards in a list (ArrayList)
 *  - Adding and removing cards
 *  - Saving cards to a text file so they persist between sessions
 *  - Loading cards back from the file when the app starts
 *
 * Concepts used: ArrayList, File I/O (BufferedReader, BufferedWriter),
 *                Exception handling (try-catch)
 *
 * Course: Programming in Java
 * Author: [Your Name]
 */
public class FlashcardDeck {

    // ArrayList to hold all the flashcard objects
    private ArrayList<Flashcard> cards;

    // The name of the file where flashcards are saved
    private static final String FILE_NAME = "flashcards.txt";

    // A special separator used between question and answer in the file
    // Using "|||" so it doesn't conflict with normal text
    private static final String SEPARATOR = "|||";

    /**
     * Constructor: Creates a new empty deck.
     */
    public FlashcardDeck() {
        cards = new ArrayList<>();
    }

    /**
     * Adds a new flashcard to the deck.
     *
     * @param card The Flashcard object to add
     */
    public void addCard(Flashcard card) {
        cards.add(card);
    }

    /**
     * Removes a flashcard at a specific position.
     *
     * @param index The position (0-based) of the card to remove
     */
    public void removeCard(int index) {
        cards.remove(index);
    }

    /**
     * Returns the flashcard at a specific position.
     *
     * @param index The position of the card (0-based)
     * @return The Flashcard object
     */
    public Flashcard getCard(int index) {
        return cards.get(index);
    }

    /**
     * Returns how many flashcards are currently in the deck.
     *
     * @return Number of cards
     */
    public int size() {
        return cards.size();
    }

    /**
     * Checks if the deck is empty (has no cards).
     *
     * @return true if the deck has no cards, false otherwise
     */
    public boolean isEmpty() {
        return cards.isEmpty();
    }

    /**
     * Saves all flashcards to a text file.
     * Each card is stored as one line: question|||answer
     *
     * If the file cannot be written, an error message is shown.
     */
    public void saveToFile() {
        try {
            // BufferedWriter writes text to a file efficiently
            BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME));

            for (Flashcard card : cards) {
                // Write question and answer separated by "|||"
                writer.write(card.getQuestion() + SEPARATOR + card.getAnswer());
                writer.newLine(); // Move to the next line
            }

            writer.close(); // Always close the writer to flush the data
            System.out.println("Cards saved successfully.");

        } catch (IOException e) {
            // If something goes wrong (e.g., no disk space), tell the user
            System.out.println("Error saving cards: " + e.getMessage());
        }
    }

    /**
     * Loads flashcards from the text file when the app starts.
     * If the file doesn't exist yet (first run), it silently does nothing.
     *
     * Each line in the file has the format: question|||answer
     */
    public void loadFromFile() {
        File file = new File(FILE_NAME);

        // If the file doesn't exist yet, there's nothing to load
        if (!file.exists()) {
            return;
        }

        try {
            // BufferedReader reads text from a file line by line
            BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME));
            String line;

            // Read each line until end of file (null means end)
            while ((line = reader.readLine()) != null) {
                // Split the line on our separator to get question and answer
                String[] parts = line.split("\\|\\|\\|", 2);

                // Only add the card if it has both a question and answer
                if (parts.length == 2) {
                    cards.add(new Flashcard(parts[0], parts[1]));
                }
            }

            reader.close();
            System.out.println("Loaded " + cards.size() + " card(s) from saved data.");

        } catch (IOException e) {
            System.out.println("Error loading cards: " + e.getMessage());
        }
    }
}

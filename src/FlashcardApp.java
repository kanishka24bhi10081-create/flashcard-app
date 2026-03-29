import java.util.Scanner;

/**
 * FlashcardApp - Main entry point for the Student Quiz & Flashcard Application.
 * This is the starting point of the program. It shows the main menu and
 * directs the user to different features.
 *
 * Course: Programming in Java
 * Author: [Your Name]
 */
public class FlashcardApp {

    public static void main(String[] args) {

        // Create a Scanner to read keyboard input from the user
        Scanner scanner = new Scanner(System.in);

        // Create the deck that will hold all our flashcards
        FlashcardDeck deck = new FlashcardDeck();

        // Load any previously saved flashcards from the file
        deck.loadFromFile();

        System.out.println("============================================");
        System.out.println("   Welcome to the Student Flashcard App!   ");
        System.out.println("============================================");

        // Keep showing the menu until the user chooses to exit
        boolean running = true;
        while (running) {

            // Display the main menu
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Add a new flashcard");
            System.out.println("2. Start a quiz");
            System.out.println("3. View all flashcards");
            System.out.println("4. Delete a flashcard");
            System.out.println("5. Exit");
            System.out.print("Enter your choice (1-5): ");

            String input = scanner.nextLine().trim();

            // Respond to the user's menu choice
            switch (input) {
                case "1":
                    CardManager.addCard(scanner, deck);
                    break;
                case "2":
                    QuizEngine.startQuiz(scanner, deck);
                    break;
                case "3":
                    CardManager.viewAllCards(deck);
                    break;
                case "4":
                    CardManager.deleteCard(scanner, deck);
                    break;
                case "5":
                    // Save cards before exiting so they are not lost
                    deck.saveToFile();
                    System.out.println("\nGoodbye! Keep studying! 📚");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 5.");
            }
        }

        scanner.close();
    }
}

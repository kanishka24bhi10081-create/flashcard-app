# 📚 Student Flashcard & Quiz App

A simple, console-based flashcard and quiz application built in Java.  
No internet. No login. No installation beyond Java itself — just run and study.

---

## 🧠 What Does It Do?

This app helps students revise any subject using the **active recall** technique — proven to be far more effective than passively re-reading notes.

You type in your own question-answer flashcards, and the app quizzes you on them in a randomised order, tracks your score, and saves everything so your cards are there next time you open it.

### Features

| Feature | Description |
|---|---|
| ➕ Add flashcards | Create your own Q&A cards for any subject |
| 📋 View all cards | Browse your entire deck at a glance |
| 🗑️ Delete cards | Remove cards you've fully mastered |
| 🎯 Quiz mode | Get quizzed in random order with instant feedback |
| 📊 Scored results | See your percentage score and a motivational message |
| 💾 Auto-save | Cards are saved to a file and reloaded next time |

---

## 🚀 How to Set It Up

### Prerequisites

You need **Java 8 or above** installed on your computer.  
Check by running this in your terminal:

```bash
java -version
```

If you don't have Java, download it from: https://www.java.com/en/download/

---

### Step 1 — Clone the Repository

```bash
git clone https://github.com/[your-username]/flashcard-app.git
cd flashcard-app
```

Or download the ZIP from GitHub and extract it.

---

### Step 2 — Compile the Code

Navigate into the `src` folder and compile all `.java` files:

```bash
cd src
javac *.java
```

This creates `.class` files in the same folder.

---

### Step 3 — Run the App

Still inside the `src` folder, run:

```bash
java FlashcardApp
```

You should see:

```
============================================
   Welcome to the Student Flashcard App!   
============================================

--- Main Menu ---
1. Add a new flashcard
2. Start a quiz
3. View all flashcards
4. Delete a flashcard
5. Exit
Enter your choice (1-5):
```

---

## 🎮 How to Use It

### Adding a Flashcard
Choose option **1**, then type your question and answer when prompted.

```
--- Add a New Flashcard ---
Enter the question: What is the capital of France?
Enter the answer: Paris
Flashcard added successfully!
```

### Starting a Quiz
Choose option **2**. Cards will appear in random order. Type your answer and press Enter.  
Press Enter with no input to skip a question.

```
Question 1 of 3:
  What is the capital of France?
Your answer: paris
Correct! Well done!
```

Answers are **not case-sensitive** — `paris`, `Paris`, and `PARIS` are all accepted.

### Viewing All Cards
Choose option **3** to see every card you've added.

### Deleting a Card
Choose option **4**, then enter the number of the card you want to remove.

### Exiting
Choose option **5**. Your cards are **automatically saved** before the app closes.

---

## 📁 Project Structure

```
flashcard-app/
│
├── src/
│   ├── FlashcardApp.java      ← Main entry point (menu loop)
│   ├── Flashcard.java         ← Model class (question + answer)
│   ├── FlashcardDeck.java     ← Manages the list + file save/load
│   ├── CardManager.java       ← Add / View / Delete operations
│   └── QuizEngine.java        ← Quiz logic + scoring
│
├── flashcards.txt             ← Auto-created when you save cards
├── README.md
└── Project_Report.docx
```

---

## 💡 Java Concepts Used

This project was built as a BYOP (Bring Your Own Project) capstone for the *Programming in Java* course. Concepts applied:

- **Classes & Objects** — Four well-defined classes with clear responsibilities
- **Encapsulation** — Private fields with public getters/setters in `Flashcard`
- **ArrayList** — Dynamic storage for the card collection
- **File I/O** — `BufferedReader` / `BufferedWriter` for persistent storage
- **Exception Handling** — `try-catch` for `IOException` and `NumberFormatException`
- **Collections API** — `Collections.shuffle()` for randomised quiz order
- **Scanner** — Reading all user input from the console
- **String Methods** — `trim()`, `isEmpty()`, `equalsIgnoreCase()`, `split()`

---

## 🛠️ Possible Future Improvements

- [ ] Support multiple named decks (e.g., one per subject)
- [ ] Track which cards the user gets wrong most often
- [ ] Add a "hard mode" with case-sensitive matching
- [ ] Simple GUI using Java Swing
- [ ] Import cards from a CSV file

---

## 👤 Author

**[Kanishka Patidar]**  
Course: Programming in Java  
Registration No.: [24BHI10081]  
VIT Bhopal University

---

## 📄 License

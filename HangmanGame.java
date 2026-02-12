// Hangman Game - CP472 Assignment 2
// Author: Muzzammil Khan, 169073561
// Date: February 10, 2026
// Winter 2026

import java.io.*;
import java.util.*;

public class HangmanGame {

    private static final int MAX_TRIES = 6;

    public static void main(String[] args) throws IOException {
        // I load all categories and words from the file
        Map<String, List<String>> categories = loadWords("words.txt");
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("Welcome to the Hangman Game!");
        boolean playAgain = true;

        while (playAgain) {
            // I get the list of available categories
            List<String> categoryList = new ArrayList<>(categories.keySet());

            // I show all the categories to the player
            System.out.println("Select a category:");
            for (int i = 0; i < categoryList.size(); i++) {
                System.out.println((i + 1) + ". " + categoryList.get(i));
            }

            // I keep asking until I get a valid category choice
            int choice;
            while (true) {
                System.out.print("Enter the number of your category choice: ");
                String input = scanner.nextLine();
                try {
                    choice = Integer.parseInt(input);
                    if (choice >= 1 && choice <= categoryList.size()) {
                        break;  // Valid choice, so I exit the loop
                    }
                } catch (NumberFormatException ignored) {
                    // User didn't enter a number, so I keep looping
                }
                System.out.println("Invalid choice. Please enter a valid number.");
            }

            // I select the category and pick a random word from it
            String category = categoryList.get(choice - 1);
            List<String> words = categories.get(category);
            String word = words.get(random.nextInt(words.size()));

            // I initialize the game state - using LinkedHashSet to preserve order
            Set<Character> guessedLetters = new LinkedHashSet<>();
            int triesLeft = MAX_TRIES;

            // I show the initial game info to the player
            System.out.println("\nYou selected '" + category + "'. The word is " + word.length() + " letters long.");
            printStatus(word, guessedLetters, triesLeft);

            // Main game loop - I keep going until they win or run out of tries
            while (triesLeft > 0) {
                System.out.print("Guess a letter: ");
                String guessInput = scanner.nextLine().toLowerCase();

                // I validate the input - it must be a single letter
                if (guessInput.length() != 1 || !Character.isLetter(guessInput.charAt(0))) {
                    System.out.println("Invalid input. Please enter a single alphabetical character.");
                    continue;
                }

                char guess = guessInput.charAt(0);

                // I check if this letter was already guessed
                if (guessedLetters.contains(guess)) {
                    System.out.println("You already guessed '" + guess + "'. Try another letter.");
                    continue;
                }

                // I add the guess to my set of tried letters
                guessedLetters.add(guess);

                // I check if the guess is in the word
                if (word.indexOf(guess) >= 0) {
                    System.out.println("Good guess! The letter '" + guess + "' is in the word.");
                } else {
                    System.out.println("Sorry, the letter '" + guess + "' is not in the word.");
                    triesLeft--;
                }

                // I show the updated game state after each guess
                printStatus(word, guessedLetters, triesLeft);

                // I check if the player has won (no underscores left)
                if (!getDisplayWord(word, guessedLetters).contains("_")) {
                    System.out.println("Congratulations! You've guessed the word: " + word);
                    break;
                }
            }

            // I check if the player lost (ran out of tries)
            if (triesLeft == 0) {
                System.out.println("Game Over! The correct word was: " + word);
            }

            // I ask if they want to play another round
            System.out.print("Do you want to play again? (y/n): ");
            playAgain = scanner.nextLine().equalsIgnoreCase("y");
        }

        scanner.close();
    }

    /**
     * I load categories and words from the file into a Map.
     * I use LinkedHashMap to preserve the order of categories.
     */
    private static Map<String, List<String>> loadWords(String filename) throws IOException {
        Map<String, List<String>> categories = new LinkedHashMap<>();
        BufferedReader reader = new BufferedReader(new FileReader(filename));

        String line;
        String currentCategory = null;

        while ((line = reader.readLine()) != null) {
            line = line.trim();
            
            // I skip empty lines to keep the data clean
            if (line.isEmpty()) continue;

            // I check if this line is a category name (it ends with ':')
            if (line.endsWith(":")) {
                currentCategory = line.substring(0, line.length() - 1);
                categories.put(currentCategory, new ArrayList<>());
            } else {
                // This is a word, so I add it to the current category
                categories.get(currentCategory).add(line.toLowerCase());
            }
        }

        reader.close();
        return categories;
    }

    /**
     * I print the current game status including word state, tried letters, and tries left.
     */
    private static void printStatus(String word, Set<Character> guessed, int triesLeft) {
        System.out.println("Current word: " + getDisplayWord(word, guessed));
        
        // I print the tried letters with commas between them
        System.out.print("Tried letters: ");
        if (!guessed.isEmpty()) {
            Iterator<Character> it = guessed.iterator();
            while (it.hasNext()) {
                System.out.print(it.next());
                if (it.hasNext()) System.out.print(", ");
            }
        }
        System.out.println();
        
        System.out.println("Tries left: " + triesLeft);
        System.out.println("--------------------------------------------------------------------------------");
    }

    /**
     * I generate the display version of the word with guessed letters revealed
     * and unguessed letters shown as underscores.
     */
    private static String getDisplayWord(String word, Set<Character> guessed) {
        StringBuilder sb = new StringBuilder();
        for (char c : word.toCharArray()) {
            sb.append(guessed.contains(c) ? c : "_").append(" ");
        }
        return sb.toString().trim();
    }
}
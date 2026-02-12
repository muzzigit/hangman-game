# Hangman Game - CP472 Assignment 2
# Author: Muzzammil Khan, 169073561
# Date: February 10, 2026
# Winter 2026

import random

MAX_TRIES = 6

def load_words(filename):
    """Load categories and words from the file into a dictionary."""
    categories = {}
    current_category = None
    
    with open(filename, "r") as file:
        for line in file:
            line = line.strip()
            
            # I skip empty lines to keep the data clean
            if not line:
                continue
            
            # I check if this line is a category name (it ends with ':')
            if line.endswith(":"):
                current_category = line[:-1]
                categories[current_category] = []
            else:
                # This is a word, so I add it to the current category
                categories[current_category].append(line.lower())
    
    return categories

def display_word(word, guessed_letters):
    """Show the word with guessed letters revealed and others as underscores."""
    return " ".join([c if c in guessed_letters else "_" for c in word])

def main():
    # I load all categories and words from the file
    categories = load_words("words.txt")
    
    print("Welcome to the Hangman Game!")
    play_again = True
    
    while play_again:
        # I show the player all available categories
        print("Select a category:")
        category_list = list(categories.keys())
        for i, cat in enumerate(category_list, start=1):
            print(f"{i}. {cat}")
        
        # I keep asking until I get a valid category choice
        while True:
            choice = input("Enter the number of your category choice: ").strip()
            if choice.isdigit() and 1 <= int(choice) <= len(category_list):
                break
            print("Invalid choice. Please enter a valid number.")
        
        # I select the category and pick a random word from it
        category = category_list[int(choice) - 1]
        word = random.choice(categories[category])
        
        # I initialize the game state - tracking guesses and tries
        guessed_letters = []
        tries_left = MAX_TRIES
        
        # I show the initial game state to the player
        print(f"\nYou selected '{category}'. The word is {len(word)} letters long.")
        print(f"Current word: {display_word(word, guessed_letters)}")
        print("Tried letters:")
        print(f"Tries left: {tries_left}")
        print("-" * 80)
        
        # Main game loop - I keep going until they win or run out of tries
        while tries_left > 0:
            # I get a letter guess from the player
            guess = input("Guess a letter: ").lower().strip()
            
            # I validate the input - it must be a single letter
            if len(guess) != 1 or not guess.isalpha():
                print("Invalid input. Please enter a single alphabetical character.")
                continue
            
            # I check if this letter was already guessed
            if guess in guessed_letters:
                print(f"You already guessed '{guess}'. Try another letter.")
                continue
            
            # I add the guess to my list of tried letters
            guessed_letters.append(guess)
            
            # I check if the guess is in the word
            if guess in word:
                print(f"Good guess! The letter '{guess}' is in the word.")
            else:
                print(f"Sorry, the letter '{guess}' is not in the word.")
                tries_left -= 1
            
            # I show the updated game state after each guess
            current_display = display_word(word, guessed_letters)
            print(f"Current word: {current_display}")
            print("Tried letters: " + ", ".join(guessed_letters))
            print(f"Tries left: {tries_left}")
            print("-" * 80)
            
            # I check if the player has won (no underscores left)
            if "_" not in current_display:
                print(f"Congratulations! You've guessed the word: {word}")
                break
        
        # I check if the player lost (ran out of tries)
        if tries_left == 0:
            print(f"Game Over! The correct word was: {word}")
        
        # I ask if they want to play another round
        again = input("Do you want to play again? (y/n): ").lower().strip()
        play_again = again == "y"

if __name__ == "__main__":
    main()
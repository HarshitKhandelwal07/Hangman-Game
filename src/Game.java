import java.util.HashSet;
import java.util.Scanner;

public class Game {

    private String secretWord;
    private HashSet<Character> guessedLetters;
    private int remainingAttempts;

    public Game() {
        WordRepository repository = new WordRepository();
        secretWord = repository.getRandomWord();

        guessedLetters = new HashSet<>();
        remainingAttempts = 6;
    }

    public void start() {

        Scanner sc = new Scanner(System.in);

        System.out.println("========== HANGMAN GAME ==========");

        while (remainingAttempts > 0 && !isWordGuessed()) {

            displayWord();

            System.out.println("\nRemaining Attempts: " + remainingAttempts);
            System.out.print("Enter a letter: ");

            String input = sc.next().toLowerCase();

            if (input.length() != 1 || !Character.isLetter(input.charAt(0))) {
                System.out.println("Invalid input! Enter only one alphabet.");
                continue;
            }

            char guess = input.charAt(0);

            if (guessedLetters.contains(guess)) {
                System.out.println("Letter already guessed!");
                continue;
            }

            guessedLetters.add(guess);

            if (secretWord.indexOf(guess) == -1) {
                remainingAttempts--;
                System.out.println("Wrong Guess!");
            } else {
                System.out.println("Correct Guess!");
            }
        }

        if (isWordGuessed()) {
            System.out.println("\nCongratulations! You guessed the word: " + secretWord);
        } else {
            System.out.println("\nGame Over!");
            System.out.println("Correct Word: " + secretWord);
        }

        sc.close();
    }

    private void displayWord() {

        System.out.print("\nWord: ");

        for (char c : secretWord.toCharArray()) {

            if (guessedLetters.contains(c)) {
                System.out.print(c + " ");
            } else {
                System.out.print("_ ");
            }
        }

        System.out.println();
    }

    private boolean isWordGuessed() {

        for (char c : secretWord.toCharArray()) {

            if (!guessedLetters.contains(c)) {
                return false;
            }
        }

        return true;
    }
}
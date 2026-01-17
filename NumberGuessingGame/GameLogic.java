import java.util.Random;

public class GameLogic {

    private int randomNumber;
    private int attemptsLeft;

    // start or restart game
    public void startGame(int maxAttempts) {
        Random rand = new Random();
        randomNumber = rand.nextInt(100) + 1;
        attemptsLeft = maxAttempts;
    }

    // check user's guess
    public String checkGuess(int guess) {
        attemptsLeft--;

        if (guess == randomNumber) {
            return "CORRECT";
        } else if (guess > randomNumber) {
            return "HIGH";
        } else {
            return "LOW";
        }
    }

    public int getAttemptsLeft() {
        return attemptsLeft;
    }

    public int getRandomNumber() {
        return randomNumber;
    }
}

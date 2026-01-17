import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class NumberGuessingGame extends JFrame implements ActionListener {

    private JComboBox<String> difficultyBox;
    private JTextField guessField;
    private JLabel messageLabel, attemptsLabel, scoreLabel;
    private JButton guessButton, restartButton;

    private JPanel panel; // main panel reference

    private GameLogic game;
    private int score = 0;
    private int maxAttempts = 7;

    public NumberGuessingGame() {

        game = new GameLogic();

        setTitle("Smart Number Guessing Game");
        setSize(450, 380);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(230, 240, 250)); // default color
        add(panel);

        JLabel title = new JLabel("Smart Number Guessing Game");
        title.setFont(new Font("Verdana", Font.BOLD, 18));
        title.setBounds(60, 20, 350, 30);
        panel.add(title);

        JLabel diffLabel = new JLabel("Select Difficulty:");
        diffLabel.setBounds(50, 70, 120, 25);
        panel.add(diffLabel);

        difficultyBox = new JComboBox<>(new String[]{"Easy", "Medium", "Hard"});
        difficultyBox.setBounds(180, 70, 150, 25);
        panel.add(difficultyBox);

        JLabel guessLabel = new JLabel("Enter your guess:");
        guessLabel.setBounds(50, 110, 120, 25);
        panel.add(guessLabel);

        guessField = new JTextField();
        guessField.setBounds(180, 110, 150, 25);
        panel.add(guessField);

        guessButton = new JButton("Check");
        guessButton.setBounds(120, 150, 90, 30);
        guessButton.addActionListener(this);
        panel.add(guessButton);

        restartButton = new JButton("New Round");
        restartButton.setBounds(230, 150, 120, 30);
        restartButton.addActionListener(this);
        restartButton.setEnabled(false);
        panel.add(restartButton);

        messageLabel = new JLabel("Start the game!");
        messageLabel.setBounds(140, 200, 200, 25);
        panel.add(messageLabel);

        attemptsLabel = new JLabel("Attempts Left:");
        attemptsLabel.setBounds(50, 240, 150, 25);
        panel.add(attemptsLabel);

        scoreLabel = new JLabel("Score: 0");
        scoreLabel.setBounds(300, 240, 100, 25);
        panel.add(scoreLabel);

        startNewGame();
        setVisible(true);
    }

    private void startNewGame() {
        String difficulty = (String) difficultyBox.getSelectedItem();

        if (difficulty.equals("Easy"))
            maxAttempts = 10;
        else if (difficulty.equals("Medium"))
            maxAttempts = 7;
        else
            maxAttempts = 5;

        game.startGame(maxAttempts);

        attemptsLabel.setText("Attempts Left: " + maxAttempts);
        messageLabel.setText("Guess a number (1-100)");
        guessField.setText("");

        // reset UI state
        panel.setBackground(new Color(230, 240, 250)); // neutral blue
        guessButton.setEnabled(true);
        restartButton.setEnabled(false);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == guessButton) {
            try {
                int guess = Integer.parseInt(guessField.getText());
                String result = game.checkGuess(guess);

                if (result.equals("CORRECT")) {
                    messageLabel.setText("Correct! You won 🎉");
                    panel.setBackground(new Color(180, 255, 180)); // green
                    score++;
                    scoreLabel.setText("Score: " + score);
                    guessButton.setEnabled(false);
                    restartButton.setEnabled(true);

                } else if (result.equals("HIGH")) {
                    messageLabel.setText("Too High!");
                    panel.setBackground(new Color(200, 220, 255)); // light blue

                } else {
                    messageLabel.setText("Too Low!");
                    panel.setBackground(new Color(255, 255, 180)); // yellow
                }

                attemptsLabel.setText("Attempts Left: " + game.getAttemptsLeft());

                if (game.getAttemptsLeft() == 0 && !result.equals("CORRECT")) {
                    panel.setBackground(new Color(255, 180, 180)); // red
                    JOptionPane.showMessageDialog(
                            this,
                            "Game Over! Number was: " + game.getRandomNumber()
                    );
                    guessButton.setEnabled(false);
                    restartButton.setEnabled(true);
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Enter a valid number!");
            }
        }

        if (e.getSource() == restartButton) {
            startNewGame();   // ✅ FIXED HERE
        }
    }

    public static void main(String[] args) {
        new NumberGuessingGame();
    }
}

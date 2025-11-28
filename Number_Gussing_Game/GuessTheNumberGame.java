import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class GuessTheNumberGame extends JFrame implements ActionListener {

    private int randomNumber;
    private int attemptsLeft;
    private int round = 0;
    private int score;
    private final int MAX_ATTEMPTS = 5;

    private JTextField guessField;
    private JLabel messageLabel, attemptLabel, scoreLabel, roundLabel;
    private JButton guessButton, newRoundButton;

    public GuessTheNumberGame() {

        setTitle("Guess The Number");
        setSize(400, 350);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);  // <<< SIMPLE LAYOUT (everything visible)

        // ---------- Labels ----------
        roundLabel = new JLabel("Round: 1");
        roundLabel.setBounds(20, 10, 150, 30);
        add(roundLabel);

        scoreLabel = new JLabel("Score: 0");
        scoreLabel.setBounds(150, 10, 150, 30);
        add(scoreLabel);

        attemptLabel = new JLabel("Attempts left: 5");
        attemptLabel.setBounds(250, 10, 150, 30);
        add(attemptLabel);

        messageLabel = new JLabel("Guess between 1 and 100", SwingConstants.CENTER);
        messageLabel.setBounds(20, 60, 350, 30);
        add(messageLabel);

        // ---------- Textbox ----------
        guessField = new JTextField();
        guessField.setBounds(100, 110, 200, 35);
        guessField.setFont(new Font("Arial", Font.PLAIN, 18));
        add(guessField);

        // ---------- Submit Button ----------
        guessButton = new JButton("Submit Guess");
        guessButton.setBounds(120, 160, 160, 40);
        add(guessButton);

        // ---------- New Round Button ----------
        newRoundButton = new JButton("Start New Round");
        newRoundButton.setBounds(120, 220, 160, 40);
        newRoundButton.setEnabled(false);
        add(newRoundButton);

        // Listeners
        guessButton.addActionListener(this);
        newRoundButton.addActionListener(e -> startNewRound());

        startNewRound();
        setVisible(true);
    }

    private void startNewRound() {
        Random rand = new Random();
        randomNumber = rand.nextInt(100) + 1;
        attemptsLeft = MAX_ATTEMPTS;
        round++;

        roundLabel.setText("Round: " + round);
        attemptLabel.setText("Attempts left: " + attemptsLeft);
        messageLabel.setText("Guess between 1 and 100");

        guessField.setText("");
        guessField.setEditable(true);
        guessButton.setEnabled(true);
        newRoundButton.setEnabled(false);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            int guess = Integer.parseInt(guessField.getText());
            attemptsLeft--;

            if (guess == randomNumber) {
                int points = (attemptsLeft + 1) * 10;
                score += points;

                messageLabel.setText("Correct! + " + points + " points");
                guessField.setEditable(false);
                guessButton.setEnabled(false);
                newRoundButton.setEnabled(true);

            } else if (attemptsLeft > 0) {
                messageLabel.setText(guess < randomNumber ? "Too Low" : "Too High");
                attemptLabel.setText("Attempts left: " + attemptsLeft);

            } else {
                messageLabel.setText("Out of attempts! Number: " + randomNumber);
                guessField.setEditable(false);
                guessButton.setEnabled(false);
                newRoundButton.setEnabled(true);
            }

            scoreLabel.setText("Score: " + score);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid number!");
        }
    }

    public static void main(String[] args) {
        new GuessTheNumberGame();
    }
}

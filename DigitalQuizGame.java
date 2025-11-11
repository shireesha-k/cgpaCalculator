import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.border.EmptyBorder;

public class DigitalQuizGame extends JFrame implements ActionListener {
    private static final String[] QUESTIONS = {
        "What is the capital of France?",
        "Which planet is known as the Red Planet?",
        "What is the largest ocean on Earth?",
        "Who wrote 'Hamlet'?",
        "What is the smallest prime number?"
    };

    private static final String[][] OPTIONS = {
        {"Paris", "London", "Berlin", "Madrid"},
        {"Earth", "Mars", "Jupiter", "Venus"},
        {"Indian Ocean", "Atlantic Ocean", "Arctic Ocean", "Pacific Ocean"},
        {"Shakespeare", "Hemingway", "Frost", "Austen"},
        {"0", "1", "2", "3"}
    };

    private static final int[] ANSWERS = {0, 1, 3, 0, 2};

    private JLabel questionLabel, timerLabel, scoreLabel;
    private JButton[] optionButtons;
    private Timer timer;
    private int currentQuestion = 0, score = 0, timeLeft = 10;

    public DigitalQuizGame() {
        setTitle("Digital Quiz Game");
        setSize(500, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(30, 30, 60));

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(new Color(30, 30, 60));

        questionLabel = new JLabel("Welcome to the Digital Quiz Game!", JLabel.CENTER);
        questionLabel.setFont(new Font("Arial", Font.BOLD, 18));
        questionLabel.setForeground(Color.WHITE);

        timerLabel = new JLabel("Time Left: " + timeLeft + "s", JLabel.CENTER);
        timerLabel.setForeground(Color.YELLOW);

        scoreLabel = new JLabel("Score: " + score, JLabel.CENTER);
        scoreLabel.setForeground(Color.CYAN);

        JPanel optionsPanel = new JPanel(new GridLayout(4, 1, 10, 10));
        optionsPanel.setOpaque(false);

        optionButtons = new JButton[4];
        for (int i = 0; i < 4; i++) {
            optionButtons[i] = new JButton();
            optionButtons[i].setFont(new Font("Arial", Font.PLAIN, 14));
            optionButtons[i].setFocusPainted(false);
            optionButtons[i].addActionListener(this);
            optionsPanel.add(optionButtons[i]);
        }

        mainPanel.add(questionLabel, BorderLayout.NORTH);
        mainPanel.add(optionsPanel, BorderLayout.CENTER);
        mainPanel.add(timerLabel, BorderLayout.SOUTH);

        add(mainPanel, BorderLayout.CENTER);
        add(scoreLabel, BorderLayout.NORTH);

        loadQuestion();
        startTimer();
    }

    private void loadQuestion() {
        if (currentQuestion < QUESTIONS.length) {
            questionLabel.setText(QUESTIONS[currentQuestion]);
            for (int i = 0; i < 4; i++) {
                optionButtons[i].setText(OPTIONS[currentQuestion][i]);
                optionButtons[i].setEnabled(true);
            }
            timeLeft = 10;
        } else {
            showFinalScore();
        }
    }

    private void startTimer() {
        timer = new Timer(1000, e -> {
            timeLeft--;
            timerLabel.setText("Time Left: " + timeLeft + "s");
            if (timeLeft == 0) {
                nextQuestion();
            }
        });
        timer.start();
    }

    private void nextQuestion() {
        timer.stop();
        currentQuestion++;
        loadQuestion();
        startTimer();
    }

    private void showFinalScore() {
        JOptionPane.showMessageDialog(this, "Quiz Over!\nYour final score is: " + score);
        System.exit(0);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton selectedButton = (JButton) e.getSource();
        int selectedIndex = Arrays.asList(optionButtons).indexOf(selectedButton);

        if (selectedIndex == ANSWERS[currentQuestion]) {
            score += 10;
        }

        scoreLabel.setText("Score: " + score);
        nextQuestion();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            DigitalQuizGame quizGame = new DigitalQuizGame();
            quizGame.setVisible(true);
        });
    }
}

/*
How to Setup and Run (Enhanced Java Swing GUI):
1. Save this file as DigitalQuizGame.java.
2. Make sure you have JDK installed (Java Development Kit).
3. Open a terminal/command prompt.
4. Navigate to the directory where this file is saved.
5. Compile using: javac DigitalQuizGame.java
6. Run using: java DigitalQuizGame
*/
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class QuizGame extends JFrame implements ActionListener {
    // Quiz questions, options, answers
    String questions[][] = {
        {"What is the capital of France?", "Berlin", "Madrid", "Paris", "Rome", "c"},
        {"2 + 2 = ?", "3", "4", "5", "6", "b"},
        {"Java is a ______ language?", "Programming", "Coffee", "Animal", "Game", "a"},
        {"Which company developed Java?", "Microsoft", "Sun Microsystems", "Google", "Apple", "b"},
        {"Which keyword is used to inherit a class?", "this", "super", "extends", "implements", "c"}
    };

    int currentQuestion = 0;
    int score = 0;
    int timeLeft = 15;
    Timer timer;

    JLabel questionLabel = new JLabel();
    JRadioButton options[] = new JRadioButton[4];
    ButtonGroup group = new ButtonGroup();
    JLabel timerLabel = new JLabel("Time Left: 15 sec");
    JButton nextButton = new JButton("Next");

    public QuizGame() {
        setTitle("Java Quiz Game");
        setSize(600, 400);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Top panel for question and timer
        JPanel topPanel = new JPanel(new BorderLayout());
        questionLabel.setFont(new Font("Arial", Font.BOLD, 16));
        topPanel.add(questionLabel, BorderLayout.CENTER);
        timerLabel.setFont(new Font("Arial", Font.BOLD, 14));
        topPanel.add(timerLabel, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);

        // Center panel for options
        JPanel centerPanel = new JPanel(new GridLayout(4, 1));
        for (int i = 0; i < 4; i++) {
            options[i] = new JRadioButton();
            group.add(options[i]);
            centerPanel.add(options[i]);
        }
        add(centerPanel, BorderLayout.CENTER);

        // Bottom panel for next button
        JPanel bottomPanel = new JPanel();
        nextButton.addActionListener(this);
        bottomPanel.add(nextButton);
        add(bottomPanel, BorderLayout.SOUTH);

        loadQuestion(currentQuestion);

        // Timer setup
        timer = new Timer(1000, e -> {
            timeLeft--;
            timerLabel.setText("Time Left: " + timeLeft + " sec");
            if (timeLeft <= 0) {
                nextQuestion();
            }
        });
        timer.start();

        setVisible(true);
    }

    void loadQuestion(int qIndex) {
        group.clearSelection();
        timeLeft = 15;
        timerLabel.setText("Time Left: " + timeLeft + " sec");
        questionLabel.setText("Q" + (qIndex + 1) + ": " + questions[qIndex][0]);
        for (int i = 0; i < 4; i++) {
            options[i].setText(questions[qIndex][i + 1]);
        }
    }

    void nextQuestion() {
        // Check selected answer
        char selected = ' ';
        for (int i = 0; i < 4; i++) {
            if (options[i].isSelected()) {
                selected = (char) ('a' + i);
                break;
            }
        }
        if (selected == questions[currentQuestion][5].charAt(0)) {
            score++;
        }

        currentQuestion++;
        if (currentQuestion < questions.length) {
            loadQuestion(currentQuestion);
        } else {
            timer.stop();
            showResult();
        }
    }

    void showResult() {
        JOptionPane.showMessageDialog(this,
                "Quiz Over!\n" +
                        "Total Questions: " + questions.length + "\n" +
                        "Correct Answers: " + score + "\n" +
                        "Wrong Answers: " + (questions.length - score) + "\n" +
                        "Score: " + score + "/" + questions.length + "\n" +
                        "Percentage: " + (score * 100 / questions.length) + "%",
                "Results", JOptionPane.INFORMATION_MESSAGE);
        System.exit(0);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        nextQuestion();
    }

    public static void main(String[] args) {
        new QuizGame();
    }
}

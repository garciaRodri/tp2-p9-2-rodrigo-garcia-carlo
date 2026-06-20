import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.plaf.nimbus.NimbusLookAndFeel;

import core.EmotionDetectorEngine;
import core.utils.Pair;
import domain.interfaces.IEmotionStrategy;
import domain.listener.ChangeEmotionEventListener;
import domain.model.Emotion;
import components.Button;
import components.Label;
import components.Panel;

public class Window extends JFrame implements ChangeEmotionEventListener {

    private Panel backgroundPanel;
    private Label resultLabel;
    private Label scoreLabel;
    private JTextArea textArea;
    private EmotionDetectorEngine detector;

    public Window(String title, int width, int height) {
        applyLookAndFeel();
        initializeFrame(title, width, height);
        initializeDetector();
        buildFormPanel();
    }

    private void applyLookAndFeel() {
        try {
            UIManager.setLookAndFeel(new NimbusLookAndFeel());
        } catch (UnsupportedLookAndFeelException e) {
            System.err.println("Nimbus L&F no disponible, usando predeterminado.");
        }
    }

    private void initializeFrame(String title, int width, int height) {
        this.setTitle(title);
        this.setSize(width, height);
        this.setMinimumSize(new Dimension(450, 550));
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setLayout(new BorderLayout());
    }

    private void initializeDetector() {
        List<IEmotionStrategy> strategies = List.of(
                new domain.strategies.JoyStrategy(),
                new domain.strategies.SadnessStrategy(),
                new domain.strategies.AngerStrategy());

        detector = new EmotionDetectorEngine(strategies);
        detector.addEmotionChangeListener(this);
    }

    private void buildFormPanel() {
        backgroundPanel = new Panel(
                new Color(44, 62, 80),
                new Color(127, 140, 141),
                true);
        backgroundPanel.setLayout(new BorderLayout());

        Panel formPanel = new Panel(false);
        formPanel.setOpaque(false);
        formPanel.setLayout(new BorderLayout(0, 15));
        formPanel.setBorder(BorderFactory.createEmptyBorder(25, 40, 25, 40));

        Panel headerPanel = new Panel(false);
        headerPanel.setOpaque(false);
        headerPanel.setLayout(new BorderLayout(0, 5));

        Label titleLabel = new Label("Basic Emotion Detector");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setHorizontalAlignment(Label.CENTER);
        headerPanel.add(titleLabel, BorderLayout.NORTH);

        Label subtitleLabel = new Label("Write a sentence and detect its emotion");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitleLabel.setForeground(new Color(200, 210, 220));
        subtitleLabel.setHorizontalAlignment(Label.CENTER);
        headerPanel.add(subtitleLabel, BorderLayout.CENTER);

        formPanel.add(headerPanel, BorderLayout.NORTH);

        Panel inputPanel = new Panel(false);
        inputPanel.setOpaque(false);
        inputPanel.setLayout(new BorderLayout(0, 8));

        Label inputLabel = new Label("Your text:");
        inputPanel.add(inputLabel, BorderLayout.NORTH);

        textArea = new JTextArea(4, 30);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        textArea.setForeground(new Color(33, 33, 33));
        textArea.setBackground(new Color(245, 245, 250));
        textArea.setCaretColor(new Color(60, 90, 180));
        textArea.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));
        textArea.setToolTipText("Write a sentence to analyze its emotion");

        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 200), 1, true));
        inputPanel.add(scrollPane, BorderLayout.CENTER);

        Panel buttonPanel = new Panel(false);
        buttonPanel.setOpaque(false);

        Button analyzeButton = new Button("Analyze Emotion");
        analyzeButton.setToolTipText("Detects the predominant emotion in the text");
        analyzeButton.setOnClickListener(this::handleAnalyze);

        Button clearButton = new Button("Clear");
        clearButton.setToolTipText("Clears the text and resets the result");
        clearButton.setBackground(new Color(120, 130, 145));
        clearButton.setOnClickListener(this::handleClear);

        buttonPanel.add(analyzeButton);
        buttonPanel.add(clearButton);
        inputPanel.add(buttonPanel, BorderLayout.SOUTH);

        formPanel.add(inputPanel, BorderLayout.CENTER);

        Panel resultPanel = new Panel(false);
        resultPanel.setOpaque(false);
        resultPanel.setLayout(new BorderLayout(0, 5));
        resultPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(255, 255, 255, 40), 1, true),
                BorderFactory.createEmptyBorder(15, 20, 15, 20)));

        resultLabel = new Label("No emotion detected yet");
        resultLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        resultLabel.setForeground(new Color(200, 210, 220));
        resultLabel.setHorizontalAlignment(Label.CENTER);

        scoreLabel = new Label("");
        scoreLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        scoreLabel.setForeground(new Color(180, 190, 200));
        scoreLabel.setHorizontalAlignment(Label.CENTER);

        resultPanel.add(resultLabel, BorderLayout.CENTER);
        resultPanel.add(scoreLabel, BorderLayout.SOUTH);

        formPanel.add(resultPanel, BorderLayout.SOUTH);

        backgroundPanel.add(formPanel, BorderLayout.CENTER);
        this.add(backgroundPanel, BorderLayout.CENTER);
    }

    private void handleAnalyze() {
        String text = textArea.getText().trim();

        if (text.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter some text to analyze.",
                    "Empty text",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        detector.detectEmotion(text);
    }

    private void handleClear() {
        textArea.setText("");
        resultLabel.setText("No emotion detected yet");
        resultLabel.setForeground(new Color(200, 210, 220));
        scoreLabel.setText("");


        this.backgroundPanel.setGradientColors(
                new Color(44, 62, 80),
                new Color(127, 140, 141));
        backgroundPanel.repaint();

        textArea.requestFocusInWindow();
    }

    @Override
    public void onEmotionChanged(Emotion detectedEmotion, Pair<Color, Color> colorPair) {

        backgroundPanel.setGradientColors(colorPair.getFirst(), colorPair.getSecond());
        backgroundPanel.repaint();

        String emotionEmoji = getEmotionEmoji(detectedEmotion.getName());
        resultLabel.setText(emotionEmoji + " " + detectedEmotion.getName());
        resultLabel.setForeground(Color.WHITE);

        if (detectedEmotion.getScore() > 0) {
            String confidenceStr = String.format(java.util.Locale.US,"%.1f%%", detectedEmotion.getConfidence());
            scoreLabel.setText("Score: " + detectedEmotion.getScore() + " keyword(s) matched" + confidenceStr + "confidence");
        } else {
            scoreLabel.setText("No keywords matched");
        }
        scoreLabel.setForeground(new Color(220, 230, 240));
    }

    private String getEmotionEmoji(String emotionName) {
        return switch (emotionName) {
            case "Joy" -> "😊";
            case "Sadness" -> "😔";
            case "Anger" -> "😠";
            default -> "😐";
        };
    }
}

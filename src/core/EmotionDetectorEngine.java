package core;

import java.awt.Color;
import java.util.List;

import core.utils.Pair;
import domain.interfaces.IEmotionDetector;
import domain.interfaces.IEmotionStrategy;
import domain.listener.ChangeEmotionEventListener;
import domain.model.Emotion;

public class EmotionDetectorEngine implements IEmotionDetector {

    private final List<IEmotionStrategy> strategies;
    private final ChangeEmotionEventManager eventManager;

    public EmotionDetectorEngine(List<IEmotionStrategy> strategies) {
        this.strategies = strategies;
        this.eventManager = new ChangeEmotionEventManager();
    }
    public void addEmotionChangeListener(ChangeEmotionEventListener listener) {
        eventManager.addListener(listener);
    }
    public void removeEmotionChangeListener(ChangeEmotionEventListener listener) {
        eventManager.removeListener(listener);
    }

    @Override
    public Emotion detectEmotion(String text) {
        List<Emotion> results = strategies.stream()
                .map(strategy -> strategy.analyzeEmotion(text))
                .toList();

        Emotion detectedEmotion = results.stream()
                .max((e1, e2) -> Integer.compare(e1.getScore(), e2.getScore()))
                .orElse(new Emotion("Neutral", 0, 0.0));

        Pair<Color, Color> gradientColors = getGradientColors(detectedEmotion);

        eventManager.notify(detectedEmotion, gradientColors);

        return detectedEmotion;
    }

    private Pair<Color, Color> getGradientColors(Emotion emotion) {
        return switch (emotion.getName()) {
            case "Joy" -> new Pair<Color, Color>(Color.decode("#006B5A"), Color.decode("#4ECDC4"));
            case "Sadness" -> new Pair<Color, Color>(Color.decode("#1A1A2E"), Color.decode("#6C6383"));
            case "Anger" -> new Pair<Color, Color>(Color.decode("#8B0000"), Color.decode("#FF4444"));
            default -> new Pair<Color, Color>(Color.decode("#2C3E50"), Color.decode("#7F8C8D"));
        };
    }
}

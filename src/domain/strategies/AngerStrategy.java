package domain.strategies;

import java.util.stream.Stream;

import domain.interfaces.IEmotionStrategy;
import domain.model.Emotion;

public class AngerStrategy implements IEmotionStrategy {

    private final String[] AngerKeywords = {"angry", "furious", "rage", "enojado","furioso", "molesto", "furieoso", "molesto", "rabia"};

    @Override
    public Emotion analyzeEmotion(String text) {
        int score = 0;
        String lowerText = text.toLowerCase();

        score = (int) Stream.of(AngerKeywords).filter(lowerText::contains).count();

        double confidence  = ((double) score / AngerKeywords.length) * 100.0;
        return new Emotion("Anger", score, confidence);
    }
}

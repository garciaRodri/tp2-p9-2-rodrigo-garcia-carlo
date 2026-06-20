package domain.strategies;

import java.util.stream.Stream;

import domain.interfaces.IEmotionStrategy;
import domain.model.Emotion;

public class JoyStrategy implements IEmotionStrategy {

    private final String[] joyKeywords = { "happy", "joy", "delighted", "excited", "pleased", "content", "satisfied",
            "cheerful", "elated", "ecstatic", "feliz", "contento", "alegre", "maravilloso" };

    @Override
    public Emotion analyzeEmotion(String text) {
        int score = 0;
        String lowerText = text.toLowerCase();

        score = (int) Stream.of(joyKeywords).filter(lowerText::contains).count();

        double confidence  = ((double) score / joyKeywords.length) * 100.0;
        return new Emotion("Joy", score, confidence);
    }
}

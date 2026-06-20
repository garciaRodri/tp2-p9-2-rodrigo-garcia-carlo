package domain.interfaces;

import domain.model.Emotion;

public interface IEmotionStrategy {
    Emotion analyzeEmotion(String text);
}

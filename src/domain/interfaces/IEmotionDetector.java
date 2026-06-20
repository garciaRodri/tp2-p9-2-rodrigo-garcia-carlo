package domain.interfaces;

import domain.model.Emotion;

public interface IEmotionDetector {
    Emotion detectEmotion(String text);
}

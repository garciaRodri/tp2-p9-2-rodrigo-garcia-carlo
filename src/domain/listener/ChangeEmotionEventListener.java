package domain.listener;

import java.awt.Color;
import core.utils.Pair;
import domain.model.Emotion;

public interface ChangeEmotionEventListener {
    void onEmotionChanged(Emotion detectedEmotion, Pair<Color, Color> colorPair);
}

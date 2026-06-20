package components;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JLabel;

public class Label extends JLabel {
    public Label(String text) {
        super(text);
        applyStyle();
    }

    public Label() {
        super();
        applyStyle();
    }

    private void applyStyle() {
        this.setFont(new Font("Segoe UI", Font.BOLD, 14));
        this.setForeground(Color.WHITE);
    }
}

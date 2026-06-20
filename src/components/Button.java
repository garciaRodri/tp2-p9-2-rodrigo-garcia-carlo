package components;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

public class Button extends JButton {
    public Button(String text) {
        super(text);
        applyStyle();
    }

    public Button() {
        super();
        applyStyle();
    }

    public void setOnClickListener(Runnable onClick) {
        this.addActionListener(e -> onClick.run());
    }

    private void applyStyle() {
        this.setFont(new Font("Segoe UI", Font.BOLD, 14));
        this.setForeground(Color.WHITE);
        this.setBackground(new Color(60, 90, 180));
        this.setFocusPainted(false);
        this.setCursor(new Cursor(Cursor.HAND_CURSOR));
        this.setBorder(new CompoundBorder(
                new LineBorder(new Color(45, 70, 150), 1, true),
                new EmptyBorder(8, 20, 8, 20)));
    }
}

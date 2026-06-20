package components;

import java.awt.Color;
import java.awt.Component;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;

public class Panel extends JPanel {
    private boolean isGradient;
    private Color bgOneColor;
    private Color bgTwoColor;

    public Panel(Color bgOneColor, Color bgTwoColor, boolean isGradient) {
        this.bgOneColor = bgOneColor;
        this.bgTwoColor = bgTwoColor;
        this.isGradient = isGradient;
    }

    public Panel(boolean isGradient) {
        this.bgOneColor = new Color(5, 25, 55);
        this.bgTwoColor = new Color(168, 235, 18);
        this.isGradient = isGradient;
    }

    public void addComponent(Component component) {
        this.add(component);
    }

    public void setGradientColors(Color bgOneColor, Color bgTwoColor) {
        this.bgOneColor = bgOneColor;
        this.bgTwoColor = bgTwoColor;
        this.isGradient = true;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (isGradient) {
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(
                    RenderingHints.KEY_RENDERING,
                    RenderingHints.VALUE_RENDER_QUALITY);
            GradientPaint gradient = new GradientPaint(
                    0, 0, this.bgOneColor,
                    0, getHeight(), this.bgTwoColor);
            g2d.setPaint(gradient);
            g2d.fillRect(0, 0, getWidth(), getHeight());
        }
    }
}

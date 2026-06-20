import javax.swing.SwingUtilities;

public class App{
    public static void main(String[] args){
        SwingUtilities.invokeLater(() ->{
            Window window = new Window("Basic Emotion Detector", 550, 600);
            window.setVisible(true);
        });
    }
}
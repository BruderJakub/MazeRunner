package ch.bbw.jp;
import javax.swing.JFrame;

public class Main {
    public static void main(String[] args) {
        // Create the window
        JFrame window = new JFrame("Glade Runner");

        // Create our game engine and add it to the window
        GamePanel gamePanel = new GamePanel();
        window.add(gamePanel);

        // Window settings
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(false);

        // We add a little extra height (e.g., 635 instead of 600) to account for the window's title bar
        window.setSize(800, 635);
        window.setLocationRelativeTo(null); // Centers the window on your screen
        window.setVisible(true);
    }
}
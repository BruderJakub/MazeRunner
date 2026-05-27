package ch.bbw.jp;
import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.Graphics;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

// We implement KeyListener for input, and ActionListener for the game loop timer
public class GamePanel extends JPanel implements KeyListener, ActionListener {

    private MapGenerator mapGen;
    private Player player;
    private Timer gameLoop;

    public GamePanel() {
        mapGen = new MapGenerator(800, 600);

        player = new Player(mapGen.mazeWidth/2, mapGen.mazeHeight/2-1);

        setFocusable(true);
        addKeyListener(this);

        // (16ms delay is roughly 60 Frames Per Second)
        gameLoop = new Timer(16, this);
        gameLoop.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        repaint(); // This tells Java to clear the screen and call paintComponent again
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int screenCenterX = getWidth() / 2 / MapGenerator.TILE_SIZE;
        int screenCenterY = getHeight() / 2 / MapGenerator.TILE_SIZE - 1;
        int offsetX = player.x - screenCenterX;
        int offsetY = player.y - screenCenterY;

        mapGen.draw(g, offsetX, offsetY);
        player.draw(g, offsetX, offsetY);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();

        if (key == KeyEvent.VK_W || key == KeyEvent.VK_UP) {
            player.move(0, -1, mapGen.map); // Up
        }
        if (key == KeyEvent.VK_S || key == KeyEvent.VK_DOWN) {
            player.move(0, 1, mapGen.map);  // Down
        }
        if (key == KeyEvent.VK_A || key == KeyEvent.VK_LEFT) {
            player.move(-1, 0, mapGen.map); // Left
        }
        if (key == KeyEvent.VK_D || key == KeyEvent.VK_RIGHT) {
            player.move(1, 0, mapGen.map);  // Right
        }
        if (key == KeyEvent.VK_R) {
            mapGen.openGates();
        }
        if (key == KeyEvent.VK_F) {
            mapGen.closeGates();
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {} // Not needed, but required by KeyListener
    @Override
    public void keyReleased(KeyEvent e) {}
}

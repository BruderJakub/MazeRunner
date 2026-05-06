package ch.bbw.jp;
import java.awt.Graphics;
import java.awt.Color;

public class MapGenerator {
    public static final int TILE_SIZE = 32;
    public int mazeWidth;
    public int mazeHeight;

    // 0 = path, 1 = wall
    public int[][] map;

    public MapGenerator(int screenWidth, int screenHeight) {
        this.mazeWidth = screenWidth / TILE_SIZE;
        this.mazeHeight = screenHeight / TILE_SIZE;

        map = new int[mazeWidth][mazeHeight];

        generateSimpleMap();
    }

    // A temporary method just to give us walls on the edges
    private void generateSimpleMap() {
        for (int x = 0; x < mazeWidth; x++) {
            for (int y = 0; y < mazeHeight; y++) {
                // If it's the edge of the screen, make it a wall (1)
                if (x == 0 || y == 0 || x == mazeWidth - 1 || y == mazeHeight - 1) {
                    map[x][y] = 1;
                } else {
                    map[x][y] = 0; // Otherwise, an open path (0)
                }
            }
        }
    }

    // Draw the map to the screen
    public void draw(Graphics g) {
        for (int x = 0; x < mazeWidth; x++) {
            for (int y = 0; y < mazeHeight; y++) {
                if (map[x][y] == 1) {
                    g.setColor(Color.DARK_GRAY);
                    // Draw the wall using our TILE_SIZE constant!
                    g.fillRect(x * TILE_SIZE, y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
                }
            }
        }
    }
}

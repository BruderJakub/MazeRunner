package ch.bbw.jp;
import java.awt.Graphics;
import java.awt.Color;

public class MapGenerator {
    public static final int TILE_SIZE = 5;
    public int mazeWidth;
    public int mazeHeight;
    private int gate = 3;

    public void setGate(int gate) {this.gate = gate;}

    // 0 = path, 1 = wall, 2 = maze_path, 3 = gate
    public int[][] map;

    public MapGenerator(int screenWidth, int screenHeight) {
        this.mazeWidth = 150;
        this.mazeHeight = 120;

        map = new int[mazeWidth][mazeHeight];

        generateMaze();
    }

    private void generateMaze() {
        // maze gen
        for (int x = 0; x < mazeWidth; x++) {
            for (int y = 0; y < mazeHeight; y++) {
                map[x][y] = 1;
            }
        }
        //crawler || maze path gen
        Crawler crawlUp = new Crawler(75, 50, 0);
        Crawler crawlDown = new Crawler(75, 68, 1);
        Crawler crawlLeft = new Crawler(61, 59, 2);
        Crawler crawlRight = new Crawler(88, 59, 3);

        crawlUp.crawl(map);
        crawlDown.crawl(map);
        crawlLeft.crawl(map);
        crawlRight.crawl(map);
        //glade gen
        for (int gx = mazeWidth/2-13; gx < mazeWidth/2+13; gx++) {
            for (int gy = mazeHeight/2-9; gy < mazeHeight/2+8; gy++) {
                map[gx][gy] = 0;
            }
        }
        // gates
        map[61][59] = gate;
        map[88][59] = gate;
        map[75][50] = gate;
        map[75][68] = gate;
    }

    // Draw the map to the screen
    public void draw(Graphics g) {
        for (int x = 0; x < mazeWidth; x++) {
            for (int y = 0; y < mazeHeight; y++) {
                if (map[x][y] == 1) {
                    g.setColor(Color.DARK_GRAY);
                    g.fillRect(x * TILE_SIZE, y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
                } else if (map[x][y] == 2) {
                    g.setColor(Color.GRAY);
                    g.drawRect(x * TILE_SIZE, y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
                } else if (map[x][y] == 3) {
                    g.setColor(Color.BLUE);
                    g.drawRect(x * TILE_SIZE, y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
                }
            }
        }
    }
}

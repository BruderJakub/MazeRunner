package ch.bbw.jp;
import java.awt.Graphics;
import java.awt.Color;

public class MapGenerator {
    public static final int TILE_SIZE = 32;
    public int mazeWidth;
    public int mazeHeight;
    private int gate = 3;

    public void setGate(int gate) {this.gate = gate;}

    // 0 = path, 1 = wall, 2 = maze_path, 3 = gate
    public int[][] map;

    public MapGenerator(int screenWidth, int screenHeight) {
        this.mazeWidth = 160;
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
        Crawler crawlUp = new Crawler(mazeWidth/2, mazeHeight/2-10, 0, mazeWidth, mazeHeight);
        Crawler crawlDown = new Crawler(mazeWidth/2, mazeHeight/2+8, 1, mazeWidth, mazeHeight);
        Crawler crawlLeft = new Crawler(mazeWidth/2-14, mazeHeight/2-1, 2, mazeWidth, mazeHeight);
        Crawler crawlRight = new Crawler(mazeWidth/2+13, mazeHeight/2-1, 3, mazeWidth, mazeHeight);
        Crawler crawlRand = new Crawler((int)(Math.random() * 160), (int)(Math.random() * 120), (int)(Math.random() * 4), mazeWidth, mazeHeight);

        crawlUp.crawl(map);
        crawlDown.crawl(map);
        crawlLeft.crawl(map);
        crawlRight.crawl(map);
        crawlRand.crawl(map);

        //glade gen
        for (int gx = mazeWidth/2-13; gx < mazeWidth/2+13; gx++) {
            for (int gy = mazeHeight/2-9; gy < mazeHeight/2+8; gy++) {
                map[gx][gy] = 0;
            }
        }
        // gates
        map[mazeWidth/2-14][mazeHeight/2-1] = gate;
        map[mazeWidth/2+13][mazeHeight/2-1] = gate;
        map[mazeWidth/2][mazeHeight/2-10] = gate;
        map[mazeWidth/2][mazeHeight/2+8] = gate;
    }

    // set gates to 2 to open
    public void openGates() {
        map[mazeWidth/2-14][mazeHeight/2-1] = 2;
        map[mazeWidth/2+13][mazeHeight/2-1] = 2;
        map[mazeWidth/2][mazeHeight/2-10] = 2;
        map[mazeWidth/2][mazeHeight/2+8] = 2;
    }
    // close gates
    public void closeGates() {
        map[mazeWidth/2-14][mazeHeight/2-1] = gate;
        map[mazeWidth/2+13][mazeHeight/2-1] = gate;
        map[mazeWidth/2][mazeHeight/2-10] = gate;
        map[mazeWidth/2][mazeHeight/2+8] = gate;
    }

    // Draw the map to the screen
    public void draw(Graphics g, int offsetX, int offsetY) {
        for (int x = 0; x < mazeWidth; x++) {
            for (int y = 0; y < mazeHeight; y++) {
                if (map[x][y] == 1) {
                    g.setColor(Color.DARK_GRAY);
                    g.fillRect((x - offsetX) * TILE_SIZE, (y - offsetY) * TILE_SIZE, TILE_SIZE, TILE_SIZE);
                }
                else if (map[x][y] == 2) {
                    g.setColor(Color.GRAY);
                    g.fillRect((x - offsetX) * TILE_SIZE, (y - offsetY) * TILE_SIZE, TILE_SIZE, TILE_SIZE);
                }
                else if (map[x][y] == 3) {
                    g.setColor(Color.BLUE);
                    g.fillRect((x - offsetX) * TILE_SIZE, (y - offsetY) * TILE_SIZE, TILE_SIZE, TILE_SIZE);
                }
                else if (map[x][y] == 0) {
                    g.setColor(Color.GREEN);
                    g.fillRect((x - offsetX) * TILE_SIZE, (y - offsetY) * TILE_SIZE, TILE_SIZE, TILE_SIZE);
                }
            }
        }
    }
}

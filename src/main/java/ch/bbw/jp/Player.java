package ch.bbw.jp;
import java.awt.*;

public class Player {
    int x;
    int y;

    public Player(int startX, int startY) {
        this.x = startX;
        this.y = startY;
    }

    public void move(int dx, int dy, int[][] map) {
        int nextX = this.x + dx;
        int nextY = this.y + dy;

        if (nextX >= 0 && nextX < map.length && nextY >= 0 && nextY < map[0].length) {
            // 0 = Tile, 1 = Wall
            if (map[nextX][nextY] == 0 || map[nextX][nextY] == 2) {
                this.x = nextX;
                this.y = nextY;
            }
        }
    }

    public void draw(Graphics g, int offsetX, int offsetY) {
        g.setColor(Color.LIGHT_GRAY);
        int size = MapGenerator.TILE_SIZE;
        g.fillRect((x - offsetX) * size, (y - offsetY) * size, size, size);
    }
}

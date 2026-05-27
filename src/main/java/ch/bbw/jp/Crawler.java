package ch.bbw.jp;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Crawler {
    int x;
    int y;
    int direction;
    int mazeWidth;
    int mazeHeight;

    public Crawler(int startX, int startY, int startDirection, int gX, int gY) {
        this.x = startX;
        this.y = startY;
        this.direction = startDirection;
        this.mazeWidth = gX;
        this.mazeHeight = gY;
    }

    private boolean hasTooManyOpenNeighbors(int[][] map, int x, int y) {
        int openCount = 0;
        if (map[x+1][y] == 2) openCount++;
        if (map[x-1][y] == 2) openCount++;
        if (map[x][y+1] == 2) openCount++;
        if (map[x][y-1] == 2) openCount++;
        return openCount > 1;
    }

    public void crawl(int[][] map) {
        Random random = new Random(); // Tip: Use a seeded Random for "Daily" maps

        int currentX = this.x;
        int currentY = this.y;
        int currentDir = this.direction;

        for (int s = 0; s < 8000; s++) {
            int hallwayLength = random.nextInt(6) + 3;

            for (int i = 0; i < hallwayLength; i++) {
                int nextX = currentX;
                int nextY = currentY;

                // Move based on the current direction
                if (currentDir == 0) nextY--;      // Up
                else if (currentDir == 1) nextY++; // Down
                else if (currentDir == 2) nextX--; // Left
                else if (currentDir == 3) nextX++; // Right

                boolean inBounds = nextX > 0 && nextX < map.length - 1 &&
                        nextY > 0 && nextY < map[0].length - 1;

                boolean outsideGlade = !(nextX >= mazeWidth/2-14
                        && nextX <= mazeWidth/2+13
                        && nextY >= mazeHeight/2-10
                        && nextY <= mazeHeight/2+8);


                if (inBounds && outsideGlade) {
                    if (hasTooManyOpenNeighbors(map, nextX, nextY)) {
                        break;
                    }
                    currentX = nextX;
                    currentY = nextY;
                    map[currentX][currentY] = 2; // Set to Path
                } else {
                    // If we hit a wall or the Glade, stop this hallway and force a turn
                    break;
                }
            }

            // collect all existing path tiles
            List<int[]> pathTiles = new ArrayList<>();
            for (int px = 1; px < map.length - 1; px++) {
                for (int py = 1; py < map[0].length - 1; py++) {
                    if (map[px][py] == 2) pathTiles.add(new int[]{px, py});
                }
            }
            // jump to a random one
            if (!pathTiles.isEmpty()) {
                int[] tile = pathTiles.get(random.nextInt(pathTiles.size()));
                currentX = tile[0];
                currentY = tile[1];
            }

            currentDir = random.nextInt(4);
        }
    }
}

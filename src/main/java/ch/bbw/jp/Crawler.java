package ch.bbw.jp;

import java.util.Random;

public class Crawler {
    int x;
    int y;
    int direction;

    public Crawler(int startX, int startY, int startDirection) {
        this.x = startX;
        this.y = startY;
        this.direction = startDirection;
    }

    public void crawl(int[][] map) {
        Random random = new Random(); // Tip: Use a seeded Random for "Daily" maps

        int currentX = this.x;
        int currentY = this.y;
        int currentDir = this.direction;

        for (int s = 0; s < 1000; s++) {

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

                boolean outsideGlade = !(nextX >= 61 && nextX <= 88 && nextY >= 50 && nextY <= 68);

                if (inBounds && outsideGlade) {
                    currentX = nextX;
                    currentY = nextY;
                    map[currentX][currentY] = 2; // Set to Path
                } else {
                    // If we hit a wall or the Glade, stop this hallway and force a turn
                    break;
                }
            }
            currentDir = random.nextInt(4);
        }
    }
}

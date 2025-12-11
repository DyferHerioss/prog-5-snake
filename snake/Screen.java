package snake;

import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

import static snake.GameConstants.BORDER_CHAR;
import static snake.GameConstants.EMPTY_CHAR;
import static snake.GameConstants.FOOD_CHAR;
import static snake.GameConstants.SNAKE_CHAR;

public class Screen {
    private final int height;
    private final int width;
    private final Set<DirectionObserver> observers = new HashSet<>();

    public Screen(int height, int width) {
        this.height = height;
        this.width = width;
    }

    public void addObserver(DirectionObserver observer) {
        observers.add(observer);
    }

    public void processInput() throws IOException {
        if (System.in.available() > 0) {
            char input = (char) System.in.read();
            Direction newDirection = Direction.fromChar(input);
            if (newDirection != null) {
                notifyObservers(newDirection);
            }
        }
    }

    private void notifyObservers(Direction direction) {
        for (DirectionObserver observer : observers) {
            observer.onDirectionChange(direction);
        }
    }

    public void render(Snake snake, Food food, int score) {
        clearScreen();

        char[][] grid = new char[height][width];

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                if (i == 0 || j == 0 || i == height - 1 || j == width - 1) {
                    grid[i][j] = BORDER_CHAR;
                } else {
                    grid[i][j] = EMPTY_CHAR;
                }
            }
        }

        // Draw food
        if (!food.isEaten()) {
            Position foodPos = food.getPosition();
            grid[foodPos.row][foodPos.col] = FOOD_CHAR;
        }

        for (Position segment : snake.getBody()) {
            grid[segment.row][segment.col] = SNAKE_CHAR;
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                sb.append(grid[i][j]);
            }
            sb.append("\n");
        }

        System.out.println(sb.toString());
        System.out.println("Score: " + score);
    }

    private void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}

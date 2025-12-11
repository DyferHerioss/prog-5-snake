package snake;

import static snake.GameConstants.INITIAL_COL;
import static snake.GameConstants.SCREEN_HEIGHT;
import static snake.GameConstants.SCREEN_WIDTH;
import static snake.GameConstants.STICK_DELAY;

public class Game {
    private enum GameState {
        PLAYING,
        GAME_OVER
    }

    private Screen screen;
    private Snake snake;
    private Food food;
    private GameState state;
    private int score;

    public Game() {
        screen = new Screen(SCREEN_HEIGHT, SCREEN_WIDTH);
        snake = new Snake(new Position(GameConstants.INITIAL_ROW,INITIAL_COL));
        food = FoodFactory.createRandomFoodAvoiding(
                SCREEN_HEIGHT,
                SCREEN_WIDTH,
                snake.getBody()
        );
        screen.addObserver(snake);
        state = GameState.PLAYING;
        score = 0;
    }

    public void run() throws Exception {
        while (state == GameState.PLAYING) {
            screen.processInput();
            update();
            screen.render(snake, food, score);
            Thread.sleep(STICK_DELAY);
        }

        System.out.println("GAME OVER - SCORE = " + score);
    }

    private void update() {
        Position oldTail = snake.move();

        Position head = snake.getHead();
        if (head.row <= 0 || head.row >= SCREEN_HEIGHT - 1 ||
                head.col <= 0 || head.col >= SCREEN_WIDTH - 1) {
            state = GameState.GAME_OVER;
            return;
        }

        for (int i = 1; i < snake.getBody().size(); i++) {
            if (head.equals(snake.getBody().get(i))) {
                state = GameState.GAME_OVER;
                return;
            }
        }

        if (head.equals(food.getPosition())) {
            score++;
            snake.grow();
            food = FoodFactory.createRandomFoodAvoiding(
                    SCREEN_HEIGHT,
                    SCREEN_WIDTH,
                    snake.getBody()
            );
        }
    }
}
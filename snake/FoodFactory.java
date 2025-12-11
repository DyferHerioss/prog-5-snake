package snake;

import java.util.List;
import java.util.Random;

public class FoodFactory {
    private static final Random random = new Random();

    public static Food createRandomFood(int maxRow, int maxCol) {
        int row = random.nextInt(maxRow - 2) + 1;
        int col = random.nextInt(maxCol - 2) + 1;
        return new Food(new Position(row, col));
    }

    public static Food createRandomFoodAvoiding(int maxRow, int maxCol, List<Position> occupied) {
        Food food;
        do {
            food = createRandomFood(maxRow, maxCol);
        } while (occupied.contains(food.getPosition()));
        return food;
    }
}

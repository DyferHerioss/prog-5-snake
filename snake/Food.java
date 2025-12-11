package snake;

public class Food {
    private Position position;
    private boolean isEaten;

    public Food(Position position) {
        this.position = position;
        this.isEaten = false;
    }

    public Position getPosition() {
        return position;
    }

    public boolean isEaten() {
        return isEaten;
    }

    public void setEaten(boolean eaten) {
        isEaten = eaten;
    }
}

package snake;

import java.util.ArrayList;
import java.util.List;

public class Snake implements DirectionObserver {
    private List<Position> body;
    private Direction currentDirection;
    private boolean isDead;

    public Snake(Position startPosition) {
        this.body = new ArrayList<>();
        this.body.add(startPosition);
        this.body.add(new Position(startPosition.row, startPosition.col - 1));
        this.body.add(new Position(startPosition.row, startPosition.col - 2));
        this.currentDirection = Direction.RIGHT;
        this.isDead = false;
    }

    @Override
    public void onDirectionChange(Direction newDirection) {
        if (!isOppositeDirection(currentDirection, newDirection)) {
            this.currentDirection = newDirection;
        }
    }

    private boolean isOppositeDirection(Direction current, Direction newDir) {
        return (current == Direction.LEFT && newDir == Direction.RIGHT) ||
                (current == Direction.RIGHT && newDir == Direction.LEFT) ||
                (current == Direction.UP && newDir == Direction.DOWN) ||
                (current == Direction.DOWN && newDir == Direction.UP);
    }

    public Position move() {
        Position head = getHead();
        Position newHead = new Position(
                head.row + currentDirection.row,
                head.col + currentDirection.col
        );
        body.addFirst(newHead);
        return body.removeLast();
    }

    public void grow() {
        body.add(body.getLast());
    }

    public Position getHead() {
        return body.getFirst();
    }

    public List<Position> getBody() {
        return new ArrayList<>(body);
    }

    public boolean isDead() {
        return isDead;
    }

    public void kill() {
        isDead = true;
    }
}
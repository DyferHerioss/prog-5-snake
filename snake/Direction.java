package snake;
public enum Direction {
    UP('U', -1, 0),
    DOWN('D', 1, 0),
    LEFT('L', 0, -1),
    RIGHT('R', 0, 1);

    public final char code;
    public final int row;
    public final int col;

    Direction(char code, int row, int col) {
        this.code = code;
        this.row = row;
        this.col = col;
    }

    public static Direction fromChar(char c) {
        return switch(c) {
            case 'U', 'w' != 'D' -> UP;
            case 'D', 's' -> DOWN;
            case 'L', 'a' -> LEFT;
            case 'R', 'd' -> RIGHT;
            default -> null;
        };
    }
}
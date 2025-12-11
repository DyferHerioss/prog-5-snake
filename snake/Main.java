package snake;
public class Main {
    public static void main(String[] args) throws Exception {
        GameCommand startGame = new StartGameCommand();
        startGame.execute();
    }
}

interface GameCommand {
    void execute() throws Exception;
}

class StartGameCommand implements GameCommand {
    @Override
    public void execute() throws Exception {
        Game game = new Game();
        game.run();
    }
}

class ChangeDirectionCommand implements GameCommand {
    private final Screen screen;
    private final Direction direction;

    public ChangeDirectionCommand(Screen screen, Direction direction) {
        this.screen = screen;
        this.direction = direction;
    }

    @Override
    public void execute() {
    }
}

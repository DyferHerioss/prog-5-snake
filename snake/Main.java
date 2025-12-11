package snake;
public class Main {
    public static void main(String[] args) throws Exception {
        GameCommand startGame = new StartGameCommand();
        startGame.execute();
    }

}

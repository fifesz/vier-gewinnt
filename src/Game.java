public abstract class Game {
    protected Player player1;
    protected Player player2;
    protected GameBoard board;

    public Game(String name1, String name2) {
        player1 = new Player(name1, new Token(Token.RED));
        player2 = new Player(name2, new Token(Token.YELLOW));
        board = new GameBoard();
    }

    public abstract void play();

    public abstract void printBoard() throws GameException;

    public abstract void printWinner(Player winner);
}

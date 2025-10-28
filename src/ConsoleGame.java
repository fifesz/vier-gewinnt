import java.util.Scanner;
public class ConsoleGame extends Game {
    public ConsoleGame(String name1, String name2)
    {
        super (name1,name2);
    }
    public void play ()
    {
        Scanner sc = new Scanner(System.in);
        Player current = player1;
        for (int zug = 0; zug < GameBoard.ROWS * GameBoard.COLS; zug++)
        {boolean validMove = false;
            while (!validMove)
            { try
            {System.out.print(current.getName() + ", wähle eine Spalte (1–" + GameBoard.COLS + "): ");
                int spalte = sc.nextInt();
                board.drop(spalte, current);
                validMove = true;
                printBoard();
                if (board.finished()) {
                    printWinner(current);
                    return;
                }
            } catch (GameException e) {
                System.out.println("Fehler: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Ungültig");
                sc.next();
    }
}
            current = (current == player1) ? player2 : player1;
        }
        printWinner(null);
    }
    public void printBoard() throws GameException {
        for (int i = 1; i <= GameBoard.COLS; i++) System.out.print(" " + i);
        System.out.println();

        for (int row = 0; row < GameBoard.ROWS; row++) {
            for (int col = 0; col < GameBoard.COLS; col++) {
                Token t = board.getToken(row + 1, col + 1);
                if (t == null)
                    System.out.print(" ");
                else if (t.getFarbe() == Token.RED)
                    System.out.print(" o");
                else
                    System.out.print(" x");
            }
            System.out.println();
        }
        for (int i = 1; i <= GameBoard.COLS; i++) System.out.print(" " + i);
        System.out.println("\n");
    }
    public void printWinner(Player winner) {
        if (winner == null)
            System.out.println("Unentschieden");
        else
            System.out.println(" " + winner.getName() + " ist Gewinner!");
    }
}

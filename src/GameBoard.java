public class GameBoard {
    public static final int ROWS = 6;
            public static final int COLS = 7;
            private Token [][] feld;
            public GameBoard()
            {
                feld= new Token[ROWS][COLS];
            }
            public Token getToken (int row, int col) throws GameException
            {
                if ( row < 1 || row > ROWS || col < 1 || col > COLS)
                { throw new GameException("Ungültig: ("+row+" , "+col+")");
            }
                return feld[row-1][col-1];
}
public void drop (int spalte, Player spieler) throws GameException
{
if (spalte < 1 || spalte > COLS)
{
throw new GameException("Ungültige Spalte :" + spalte);
}
for (int i = ROWS - 1; i >= 0; i --)
{ if (feld[i][spalte-1] == null) {
    feld[i][spalte-1] = spieler.getToken();
    return;
}
}
throw new GameException("Spalte"+ spalte + "besetzt");
}
    public boolean finished()
    {
        for (int row = 0; row < ROWS; row++)
        {
            for (int col = 0; col < COLS; col++)
            {
                Token t = feld[row][col];
                if (t == null) continue;
                int f = t.getFarbe();
                if (col + 3 < COLS &&
                        f == farbe(row, col + 1) &&
                        f == farbe(row, col + 2) &&
                        f == farbe(row, col + 3))
                    return true;

                if (row + 3 < ROWS &&
                        f == farbe(row + 1, col) &&
                        f == farbe(row + 2, col) &&
                        f == farbe(row + 3, col))
                    return true;

                if (row + 3 < ROWS && col + 3 < COLS &&
                        f == farbe(row + 1, col + 1) &&
                        f == farbe(row + 2, col + 2) &&
                        f == farbe(row + 3, col + 3))
                    return true;

                if (row + 3 < ROWS && col - 3 >= 0 &&
                        f == farbe(row + 1, col - 1) &&
                        f == farbe(row + 2, col - 2) &&
                        f == farbe(row + 3, col - 3))
                    return true;
            }
        }
        return false;
    }

    // Hilfsmethode – holt die Farbe oder -1, wenn kein Stein
    private int farbe(int row, int col) {
        return (feld[row][col] != null) ? feld[row][col].getFarbe() : -1;
    }
}
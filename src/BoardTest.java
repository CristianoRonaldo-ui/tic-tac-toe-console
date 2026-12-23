public class BoardTest {
    public static void main(String[] args) {
        check("Row win", boardFrom("XXX", "OO ", "   ").hasWon('X'));
        check("Column win", boardFrom("XO ", "XO ", " OX").hasWon('O'));
        check("Main diagonal win", boardFrom("XO ", "OX ", "  X").hasWon('X'));
        check("Anti diagonal win", boardFrom("XXO", "XO ", "O  ").hasWon('O'));

        Board draw = boardFrom("XOX", "XOO", "OXX");
        check("Draw: board is full", draw.isFull());
        check("Draw: nobody won", !draw.hasWon('X') && !draw.hasWon('O'));

        Board board = boardFrom("X  ", "   ", "   ");
        check("Reject occupied cell", !board.placeMove(0, 0, 'O'));
        check("Reject out of bounds", !board.placeMove(3, 0, 'O') && !board.placeMove(0, -1, 'O'));
    }

    private static Board boardFrom(String... rows) {
        Board board = new Board();
        for (int row = 0; row < rows.length; row++) {
            for (int col = 0; col < rows[row].length(); col++) {
                board.placeMove(row, col, rows[row].charAt(col));
            }
        }
        return board;
    }

    private static void check(String name, boolean passed) {
        System.out.println((passed ? "PASS" : "FAIL") + ": " + name);
    }
}

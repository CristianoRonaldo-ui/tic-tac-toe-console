public class Board {
    private static final int SIZE = 3;
    private static final char EMPTY = ' ';

    private char[][] grid;

    public Board() {
        grid = new char[SIZE][SIZE];
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                grid[row][col] = EMPTY;
            }
        }
    }

    public boolean placeMove(int row, int col, char player) {
        if (row < 0 || row >= SIZE || col < 0 || col >= SIZE) {
            return false;
        }
        if (grid[row][col] != EMPTY) {
            return false;
        }
        grid[row][col] = player;
        return true;
    }

    public void print() {
        System.out.println("  0   1   2");
        for (int row = 0; row < SIZE; row++) {
            System.out.print(row);
            for (int col = 0; col < SIZE; col++) {
                System.out.print(" " + grid[row][col] + " ");
                if (col < SIZE - 1) {
                    System.out.print("|");
                }
            }
            System.out.println();
            if (row < SIZE - 1) {
                System.out.println(" ---+---+---");
            }
        }
    }
}

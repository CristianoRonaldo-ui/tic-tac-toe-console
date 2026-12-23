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

    public boolean hasWon(char player) {
        return checkRows(player) || checkColumns(player) || checkDiagonals(player);
    }

    private boolean checkRows(char player) {
        for (int row = 0; row < SIZE; row++) {
            int count = 0;
            for (int col = 0; col < SIZE; col++) {
                if (grid[row][col] == player) {
                    count++;
                }
            }
            if (count == SIZE) {
                return true;
            }
        }
        return false;
    }

    private boolean checkColumns(char player) {
        for (int col = 0; col < SIZE; col++) {
            int count = 0;
            for (int row = 0; row < SIZE; row++) {
                if (grid[row][col] == player) {
                    count++;
                }
            }
            if (count == SIZE) {
                return true;
            }
        }
        return false;
    }

    private boolean checkDiagonals(char player) {
        int mainCount = 0;
        int antiCount = 0;
        for (int i = 0; i < SIZE; i++) {
            if (grid[i][i] == player) {
                mainCount++;
            }
            if (grid[i][SIZE - 1 - i] == player) {
                antiCount++;
            }
        }
        return mainCount == SIZE || antiCount == SIZE;
    }

    public boolean isFull() {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                if (grid[row][col] == EMPTY) {
                    return false;
                }
            }
        }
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

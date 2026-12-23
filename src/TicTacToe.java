import java.util.Scanner;

public class TicTacToe {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Board board = new Board();
        char currentPlayer = 'X';

        while (true) {
            board.print();
            System.out.print("Player " + currentPlayer + ", enter row and column (0-2): ");
            int row = scanner.nextInt();
            int col = scanner.nextInt();

            if (!board.placeMove(row, col, currentPlayer)) {
                System.out.println("Invalid move, try again.");
                continue;
            }
            if (board.hasWon(currentPlayer)) {
                board.print();
                System.out.println("Player " + currentPlayer + " wins!");
                break;
            }
            if (board.isFull()) {
                board.print();
                System.out.println("It's a draw!");
                break;
            }
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }
        scanner.close();
    }
}

import java.util.Random;

public class tictactoeapp {

    static char[][] board = {
        {'1', '2', '3'},
        {'4', '5', '6'},
        {'7', '8', '9'}
    };

    public static void main(String[] args) {
        computerMove();   // Computer makes random valid move
        printBoard();
    }

    // Method for computer random valid move
    public static void computerMove() {
        Random random = new Random();
        int row, col;

        while (true) {
            int move = random.nextInt(9) + 1; // Random number 1 to 9

            row = (move - 1) / 3; // Convert to row
            col = (move - 1) % 3; // Convert to column

            // Check if cell is empty
            if (board[row][col] != 'X' && board[row][col] != 'O') {
                board[row][col] = 'O'; // Computer symbol
                System.out.println("Computer chose position: " + move);
                break;
            }
        }
    }

    // Display board
    public static void printBoard() {
        for (int i = 0; i < 3; i++) {
            System.out.println(board[i][0] + " | " + board[i][1] + " | " + board[i][2]);
            if (i < 2) {
                System.out.println("--+---+--");
            }
        }
    }
}
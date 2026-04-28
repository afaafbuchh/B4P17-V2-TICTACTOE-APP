import java.util.Random;
import java.util.Scanner;

public class tictactoeapp {

    static char[][] board = {
        {'1', '2', '3'},
        {'4', '5', '6'},
        {'7', '8', '9'}
    };

    static Scanner sc = new Scanner(System.in);
    static Random random = new Random();

    public static void main(String[] args) {

        while (true) {
            printBoard();

            // Player move
            playerMove();
            if (checkWin('X')) {
                printBoard();
                System.out.println("Player Wins!");
                break;
            }
            if (checkDraw()) {
                printBoard();
                System.out.println("Match Draw!");
                break;
            }

            // Computer move
            computerMove();
            if (checkWin('O')) {
                printBoard();
                System.out.println("Computer Wins!");
                break;
            }
            if (checkDraw()) {
                printBoard();
                System.out.println("Match Draw!");
                break;
            }
        }
    }

    // Player move
    public static void playerMove() {
        int move, row, col;

        while (true) {
            System.out.print("Enter position (1-9): ");
            move = sc.nextInt();

            row = (move - 1) / 3;
            col = (move - 1) % 3;

            if (move >= 1 && move <= 9 &&
                board[row][col] != 'X' &&
                board[row][col] != 'O') {

                board[row][col] = 'X';
                break;
            } else {
                System.out.println("Invalid Move! Try again.");
            }
        }
    }

    // Computer move
    public static void computerMove() {
        int row, col;

        while (true) {
            int move = random.nextInt(9) + 1;

            row = (move - 1) / 3;
            col = (move - 1) % 3;

            if (board[row][col] != 'X' &&
                board[row][col] != 'O') {

                board[row][col] = 'O';
                System.out.println("Computer chose: " + move);
                break;
            }
        }
    }

    // Check win
    public static boolean checkWin(char symbol) {

        for (int i = 0; i < 3; i++) {
            if (board[i][0] == symbol &&
                board[i][1] == symbol &&
                board[i][2] == symbol)
                return true;

            if (board[0][i] == symbol &&
                board[1][i] == symbol &&
                board[2][i] == symbol)
                return true;
        }

        if (board[0][0] == symbol &&
            board[1][1] == symbol &&
            board[2][2] == symbol)
            return true;

        if (board[0][2] == symbol &&
            board[1][1] == symbol &&
            board[2][0] == symbol)
            return true;

        return false;
    }

    // Check draw
    public static boolean checkDraw() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] != 'X' &&
                    board[i][j] != 'O') {
                    return false;
                }
            }
        }
        return true;
    }

    // Print board
    public static void printBoard() {
        System.out.println();
        for (int i = 0; i < 3; i++) {
            System.out.println(board[i][0] + " | " + board[i][1] + " | " + board[i][2]);
            if (i < 2)
                System.out.println("--+---+--");
        }
        System.out.println();
    }
}

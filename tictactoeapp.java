import java.util.*;

public class tictactoeapp {
    static char[][] board = {
        {' ', ' ', ' '},
        {' ', ' ', ' '},
        {' ', ' ', ' '}
    };

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            printBoard();
            playerMove();

            if (checkWin('X')) {
                printBoard();
                System.out.println("You Win!");
                break;
            }

            if (isDraw()) {
                printBoard();
                System.out.println("Match Draw!");
                break;
            }

            computerMove();

            if (checkWin('O')) {
                printBoard();
                System.out.println("Computer Wins!");
                break;
            }

            if (isDraw()) {
                printBoard();
                System.out.println("Match Draw!");
                break;
            }
        }
    }

    static void printBoard() {
        System.out.println("-------------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println();
            System.out.println("-------------");
        }
    }

    static void playerMove() {
        int row, col;

        while (true) {
            System.out.print("Enter row (0-2): ");
            row = sc.nextInt();

            System.out.print("Enter col (0-2): ");
            col = sc.nextInt();

            if (board[row][col] == ' ') {
                board[row][col] = 'X';
                break;
            } else {
                System.out.println("Cell already filled!");
            }
        }
    }

    static void computerMove() {
        Random rand = new Random();
        int row, col;

        while (true) {
            row = rand.nextInt(3);
            col = rand.nextInt(3);

            if (board[row][col] == ' ') {
                board[row][col] = 'O';
                break;
            }
        }

        System.out.println("Computer played.");
    }

    static boolean checkWin(char symbol) {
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

    static boolean isDraw() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (board[i][j] == ' ')
                    return false;

        return true;
    } }
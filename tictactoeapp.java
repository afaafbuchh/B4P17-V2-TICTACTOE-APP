import java.util.Scanner;

public class tictactoeapp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char[][] board = {
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
        };

        char symbol = 'X';
        int slot;

        System.out.print("Enter slot number (1 to 9): ");
        slot = sc.nextInt();

        if (slot >= 1 && slot <= 9) {
            int row = (slot - 1) / 3;
            int col = (slot - 1) % 3;

            if (board[row][col] == ' ') {
                board[row][col] = symbol;   // Update board
                System.out.println("Board updated!");

                // Display board
                for (int i = 0; i < 3; i++) {
                    for (int j = 0; j < 3; j++) {
                        System.out.print(board[i][j] + " ");
                    }
                    System.out.println();
                }

            } else {
                System.out.println("Cell already occupied!");
            }

        } else {
            System.out.println("Invalid move!");
        }

        sc.close();
    }
}
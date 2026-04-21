import java.util.Scanner;

public class tictactoeapp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char[][] board = {
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
        };

        int slot;

        System.out.print("Enter slot number (1 to 9): ");
        slot = sc.nextInt();

        if (slot >= 1 && slot <= 9) {
            int row = (slot - 1) / 3;
            int col = (slot - 1) % 3;

            if (board[row][col] == ' ') {
                System.out.println("Valid move! Cell is empty.");
            } else {
                System.out.println("Cell already occupied!");
            }

        } else {
            System.out.println("Invalid move! Enter number between 1 and 9.");
        }

        sc.close();
    }
}
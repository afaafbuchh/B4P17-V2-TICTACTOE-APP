import java.util.Scanner;

public class tictactoeapp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int slot;

        System.out.print("Enter slot number (1 to 9): ");
        slot = sc.nextInt();

        if (slot >= 1 && slot <= 9) {
            int row = (slot - 1) / 3;
            int col = (slot - 1) % 3;

            System.out.println("Row Index: " + row);
            System.out.println("Column Index: " + col);
        } else {
            System.out.println("Invalid slot number!");
        }

        sc.close();
    }
}
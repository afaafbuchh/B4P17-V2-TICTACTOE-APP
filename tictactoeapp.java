import java.util.Scanner;

public class tictactoeapp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int slot;

        System.out.print("Enter a slot number (1 to 9): ");
        slot = sc.nextInt();

        if (slot >= 1 && slot <= 9) {
            System.out.println("You selected slot number: " + slot);
        } else {
            System.out.println("Invalid slot number! Please enter between 1 and 9.");
        }

        sc.close();
    }
}
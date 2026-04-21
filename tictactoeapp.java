import java.util.Random;

public class tictactoeapp {
    public static void main(String[] args) {
        Random random = new Random();

        String player1 = "Player";
        String player2 = "Computer";

        // Randomly decide who plays first
        boolean player1First = random.nextBoolean();

        // Randomly assign symbols
        boolean player1X = random.nextBoolean();

        String player1Symbol = player1X ? "X" : "O";
        String player2Symbol = player1X ? "O" : "X";

        if (player1First) {
            System.out.println(player1 + " plays first.");
        } else {
            System.out.println(player2 + " plays first.");
        }

        System.out.println(player1 + " symbol: " + player1Symbol);
        System.out.println(player2 + " symbol: " + player2Symbol);
    }
}
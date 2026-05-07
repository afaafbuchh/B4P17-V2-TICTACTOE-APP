public static boolean tictactoeapp(char[][] board) {

    // Check if any empty cell exists
    for (int i = 0; i < 3; i++) {
        for (int j = 0; j < 3; j++) {
            if (board[i][j] == ' ') {
                return false; // Move still possible
            }
        }
    }

    // If board is full and no winner
    if (!checkWinner(board, 'X') && !checkWinner(board, 'O')) {
        return true;
    }

    return false;
}
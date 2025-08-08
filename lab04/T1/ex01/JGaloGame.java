class JGaloGame implements JGaloInterface{

    char currentPlayer;
    char[][] board;
    int moves;

    public JGaloGame(){
        board = new char[3][3];
        currentPlayer = 'O';
        moves = 0;
    }

    @Override
    public char currentPlayer() {
        return currentPlayer;
    }

    @Override
    public boolean play(int lin, int col) {
        if (board[lin-1][col-1] == '\0') {
            board[lin-1][col-1] = currentPlayer;
            moves++;
            if (currentPlayer == 'O') {
                currentPlayer = 'X';
            } else {
                currentPlayer = 'O';
            }
            return true;
        }
        return false;
        
    }

    @Override
    public boolean finished() {
        if (moves == 9 || result() != ' ') {
            return true;
        }
        return false;
    }

    @Override
    public char result() {
        
        for (int i = 0; i < board.length; i++) {
            if (board[i][0] != '\0' && board[i][0] == board[i][1] && board[i][1] == board[i][2]) {
                return board[i][0];
            }
            if (board[0][i] != '\0' && board[0][i] == board[1][i] && board[1][i] == board[2][i]) {
                return board[0][i];
            } 
        }
        if (board[0][0] != '\0' && board[0][0] == board[1][1] && board[1][1] == board[2][2]) {
            return board[0][0];
        }
        if (board[0][2] != '\0' && board[0][2] == board[1][1] && board[1][1] == board[2][0]) {
            return board[0][2];
        }
        return ' ';
    }
    
}

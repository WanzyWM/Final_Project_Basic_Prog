import java.util.Random;

/**
 * GameLogic
 * Handles the Tic-Tac-Toe board state, move validation,
 * win / draw detection, and the computer's move.
 *
 * Board positions:
 *   0 | 1 | 2
 *   ---------
 *   3 | 4 | 5
 *   ---------
 *   6 | 7 | 8
 */
public class GameLogic {

    private char[] board;
    private static final Random random = new Random();

    // All winning combinations
    private static final int[][] WIN_PATTERNS = {
        {0, 1, 2}, {3, 4, 5}, {6, 7, 8}, // rows
        {0, 3, 6}, {1, 4, 7}, {2, 5, 8}, // columns
        {0, 4, 8}, {2, 4, 6}              // diagonals
    };

    public GameLogic() {
        board = new char[9];
        resetBoard();
    }

    // ----------------------------------------------------------------
    // BOARD MANAGEMENT
    // ----------------------------------------------------------------

    public void resetBoard() {
        for (int i = 0; i < board.length; i++) {
            board[i] = ' ';
        }
    }

    public char[] getBoard() {
        return board;
    }

    // ----------------------------------------------------------------
    // MOVE VALIDATION & PLACEMENT
    // ----------------------------------------------------------------

    /**
     * Places 'symbol' at index if the cell is empty and index is valid.
     * Returns true if the move was accepted, false otherwise.
     */
    public boolean makeMove(int index, char symbol) {
        if (index < 0 || index >= 9) return false;
        if (board[index] != ' ')    return false;
        board[index] = symbol;
        return true;
    }

    // ----------------------------------------------------------------
    // WIN / DRAW DETECTION
    // ----------------------------------------------------------------

    /** Returns true if 'symbol' has three in a row. */
    public boolean checkWinner(char symbol) {
        for (int[] pattern : WIN_PATTERNS) {
            if (board[pattern[0]] == symbol &&
                board[pattern[1]] == symbol &&
                board[pattern[2]] == symbol) {
                return true;
            }
        }
        return false;
    }

    /** Returns true if the board is full and there is no winner. */
    public boolean isDraw() {
        for (char cell : board) {
            if (cell == ' ') return false;
        }
        return true;
    }

    // ----------------------------------------------------------------
    // COMPUTER MOVE (smart: win > block > center > random)
    // ----------------------------------------------------------------

    /**
     * Computes and applies the computer's move (symbol 'O').
     * Strategy:
     *   1. Win immediately if possible.
     *   2. Block the player (X) from winning.
     *   3. Take the center if free.
     *   4. Take a random empty corner.
     *   5. Take any random empty cell.
     * Returns the index where the computer played, or -1 if no move.
     */
    public int computerMove() {
        // 1. Try to win
        int win = findBestMove('O');
        if (win != -1) { board[win] = 'O'; return win; }

        // 2. Block player
        int block = findBestMove('X');
        if (block != -1) { board[block] = 'O'; return block; }

        // 3. Center
        if (board[4] == ' ') { board[4] = 'O'; return 4; }

        // 4. Random corner
        int[] corners = {0, 2, 6, 8};
        shuffleArray(corners);
        for (int c : corners) {
            if (board[c] == ' ') { board[c] = 'O'; return c; }
        }

        // 5. Any empty cell
        for (int i = 0; i < 9; i++) {
            if (board[i] == ' ') { board[i] = 'O'; return i; }
        }

        return -1; // board full
    }

    /** Returns the index that would complete a winning line for 'symbol', or -1. */
    private int findBestMove(char symbol) {
        for (int[] pattern : WIN_PATTERNS) {
            int a = pattern[0], b = pattern[1], c = pattern[2];
            if (board[a] == symbol && board[b] == symbol && board[c] == ' ') return c;
            if (board[a] == symbol && board[c] == symbol && board[b] == ' ') return b;
            if (board[b] == symbol && board[c] == symbol && board[a] == ' ') return a;
        }
        return -1;
    }

    private void shuffleArray(int[] arr) {
        for (int i = arr.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            int tmp = arr[i]; arr[i] = arr[j]; arr[j] = tmp;
        }
    }
}

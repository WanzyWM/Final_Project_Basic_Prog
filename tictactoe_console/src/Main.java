/**
 * Main
 * Entry point for the Tic-Tac-Toe console application.
 *
 * Program flow:
 *   1. Show Login Window  →  authenticate via database
 *   2. Show Main Menu
 *   3. User chooses: Start Game / Statistics / Top 5 / Exit
 *   4. After each game, statistics are updated in the database
 */
public class Main {

    private static final PlayerService playerService = new PlayerService();

    public static void main(String[] args) {

        // ---- LOGIN LOOP ----
        Player currentPlayer = null;
        while (currentPlayer == null) {
            String[] credentials = ConsoleUI.showLoginWindow();
            String username = credentials[0];
            String password = credentials[1];

            currentPlayer = playerService.login(username, password);
            if (currentPlayer == null) {
                ConsoleUI.showLoginError();
            } else {
                ConsoleUI.showLoginSuccess(currentPlayer.getUsername());
            }
        }

        // ---- MAIN MENU LOOP ----
        boolean running = true;
        while (running) {
            int choice = ConsoleUI.showMainMenu(currentPlayer);

            switch (choice) {
                case 1:
                    playGame(currentPlayer);
                    // Refresh player data from DB after game
                    Player refreshed = playerService.refreshPlayer(currentPlayer.getId());
                    if (refreshed != null) currentPlayer = refreshed;
                    break;

                case 2:
                    ConsoleUI.showStatistics(currentPlayer);
                    break;

                case 3:
                    ConsoleUI.showTopScorers(playerService.getTopFiveScorers());
                    break;

                case 4:
                    running = false;
                    System.out.println("\n  Goodbye, " + currentPlayer.getUsername() + "!\n");
                    break;
            }
        }
    }

    // ================================================================
    // GAME SESSION
    // ================================================================

    private static void playGame(Player player) {
        GameLogic gameLogic = new GameLogic();
        String result = null;

        while (result == null) {
            ConsoleUI.showGameHeader(player.getUsername());
            ConsoleUI.showBoard(gameLogic.getBoard());

            // --- Player's turn ---
            boolean validMove = false;
            while (!validMove) {
                int index = ConsoleUI.askPlayerMove();
                if (index == -1) {
                    ConsoleUI.showInvalidMove();
                    continue;
                }
                validMove = gameLogic.makeMove(index, 'X');
                if (!validMove) {
                    ConsoleUI.showInvalidMove();
                }
            }

            // Check player win
            if (gameLogic.checkWinner('X')) {
                ConsoleUI.showGameHeader(player.getUsername());
                ConsoleUI.showBoard(gameLogic.getBoard());
                result = "WIN";
                break;
            }

            // Check draw (after player move, before computer)
            if (gameLogic.isDraw()) {
                ConsoleUI.showGameHeader(player.getUsername());
                ConsoleUI.showBoard(gameLogic.getBoard());
                result = "DRAW";
                break;
            }

            // --- Computer's turn ---
            int compIndex = gameLogic.computerMove();
            ConsoleUI.showComputerMove(compIndex);

            // Check computer win
            if (gameLogic.checkWinner('O')) {
                ConsoleUI.showGameHeader(player.getUsername());
                ConsoleUI.showBoard(gameLogic.getBoard());
                result = "LOSE";
                break;
            }

            // Check draw (after computer move)
            if (gameLogic.isDraw()) {
                ConsoleUI.showGameHeader(player.getUsername());
                ConsoleUI.showBoard(gameLogic.getBoard());
                result = "DRAW";
                break;
            }
        }

        // --- Game over ---
        ConsoleUI.showGameResult(result);
        playerService.updateStatistics(player, result);
        System.out.println("  Statistics saved to database.");
        ConsoleUI.pressEnterToContinue();
    }
}

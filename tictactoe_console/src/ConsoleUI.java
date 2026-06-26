import java.util.List;
import java.util.Scanner;

/**
 * ConsoleUI
 * Handles all console input/output for the application.
 * Replaces Java Swing frames with text-based equivalents.
 */
public class ConsoleUI {

    private static final Scanner scanner = new Scanner(System.in);

    // ================================================================
    // HELPERS
    // ================================================================

    private static void printSeparator() {
        System.out.println("============================================================");
    }

    private static void printTitle(String title) {
        printSeparator();
        System.out.println("  " + title);
        printSeparator();
    }

    public static void clearScreen() {
        // Works on most terminals; harmless on others
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    public static void pressEnterToContinue() {
        System.out.print("\nPress ENTER to continue...");
        scanner.nextLine();
    }

    // ================================================================
    // LOGIN WINDOW
    // ================================================================

    /**
     * Displays the login prompt and returns a String[2] {username, password}.
     */
    public static String[] showLoginWindow() {
        clearScreen();
        printTitle("LOGIN  –  Tic-Tac-Toe Game");
        System.out.print("  Username : ");
        String username = scanner.nextLine().trim();
        System.out.print("  Password : ");
        String password = scanner.nextLine().trim();
        return new String[]{username, password};
    }

    public static void showLoginError() {
        System.out.println("\n  [!] Invalid username or password. Please try again.");
        pressEnterToContinue();
    }

    public static void showLoginSuccess(String username) {
        System.out.println("\n  Welcome, " + username + "!");
        pressEnterToContinue();
    }

    // ================================================================
    // MAIN MENU WINDOW
    // ================================================================

    /**
     * Displays the main menu and returns the user's choice (1-4).
     */
    public static int showMainMenu(Player player) {
        while (true) {
            clearScreen();
            printTitle("MAIN MENU  –  Hello, " + player.getUsername() + "!");
            System.out.println("  1. Start Game");
            System.out.println("  2. My Statistics");
            System.out.println("  3. Top 5 Scorers");
            System.out.println("  4. Exit");
            printSeparator();
            System.out.print("  Your choice: ");
            String input = scanner.nextLine().trim();
            try {
                int choice = Integer.parseInt(input);
                if (choice >= 1 && choice <= 4) return choice;
            } catch (NumberFormatException ignored) {}
            System.out.println("  [!] Please enter a number between 1 and 4.");
        }
    }

    // ================================================================
    // GAME WINDOW
    // ================================================================

    /**
     * Displays the Tic-Tac-Toe board.
     * board[0..8] contains ' ', 'X', or 'O'.
     */
    public static void showBoard(char[] board) {
        System.out.println();
        System.out.println("   Pos: 1 | 2 | 3");
        System.out.println("       -----------");
        System.out.printf ("        %c | %c | %c%n", board[0], board[1], board[2]);
        System.out.println("       -----------");
        System.out.printf ("        %c | %c | %c%n", board[3], board[4], board[5]);
        System.out.println("       -----------");
        System.out.printf ("        %c | %c | %c%n", board[6], board[7], board[8]);
        System.out.println("       -----------");
        System.out.println("   Pos: 7 | 8 | 9");
        System.out.println();
    }

    /**
     * Asks the player to choose a cell (1-9).
     * Returns the 0-based index, or -1 if input is invalid.
     */
    public static int askPlayerMove() {
        System.out.print("  Your move (1-9): ");
        String input = scanner.nextLine().trim();
        try {
            int pos = Integer.parseInt(input);
            if (pos >= 1 && pos <= 9) return pos - 1; // convert to 0-based
        } catch (NumberFormatException ignored) {}
        return -1;
    }

    public static void showInvalidMove() {
        System.out.println("  [!] Invalid move. Cell is already taken or out of range.");
    }

    public static void showComputerMove(int index) {
        System.out.println("  Computer plays at position " + (index + 1) + ".");
    }

    public static void showGameResult(String result) {
        System.out.println();
        printSeparator();
        if (result.equals("WIN")) {
            System.out.println("  *** YOU WIN! Congratulations! (+10 points) ***");
        } else if (result.equals("LOSE")) {
            System.out.println("  *** YOU LOSE! Better luck next time. (+0 points) ***");
        } else {
            System.out.println("  *** IT'S A DRAW! Well played. (+3 points) ***");
        }
        printSeparator();
    }

    public static void showGameHeader(String playerName) {
        clearScreen();
        printTitle("TIC-TAC-TOE  –  You are X  |  Computer is O");
        System.out.println("  Player: " + playerName);
    }

    // ================================================================
    // STATISTICS WINDOW
    // ================================================================

    public static void showStatistics(Player player) {
        clearScreen();
        printTitle("MY STATISTICS  –  " + player.getUsername());
        System.out.printf ("  Wins   : %d%n", player.getWins());
        System.out.printf ("  Losses : %d%n", player.getLosses());
        System.out.printf ("  Draws  : %d%n", player.getDraws());
        System.out.printf ("  Score  : %d%n", player.getScore());
        printSeparator();
        pressEnterToContinue();
    }

    // ================================================================
    // TOP 5 SCORERS WINDOW
    // ================================================================

    public static void showTopScorers(List<Player> topList) {
        clearScreen();
        printTitle("TOP 5 SCORERS");
        System.out.printf("  %-4s %-15s %6s %8s %7s %7s%n",
                "Rank", "Username", "Wins", "Losses", "Draws", "Score");
        System.out.println("  " + "-".repeat(52));
        if (topList.isEmpty()) {
            System.out.println("  No data available.");
        } else {
            int rank = 1;
            for (Player p : topList) {
                System.out.printf("  %-4d %-15s %6d %8d %7d %7d%n",
                        rank++, p.getUsername(), p.getWins(),
                        p.getLosses(), p.getDraws(), p.getScore());
            }
        }
        printSeparator();
        pressEnterToContinue();
    }
}

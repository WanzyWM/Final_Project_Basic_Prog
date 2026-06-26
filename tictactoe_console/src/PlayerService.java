import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 * PlayerService
 * Handles all database operations related to players:
 * login, statistics update, personal stats refresh, and top 5 scorers.
 */
public class PlayerService {

    // ----------------------------------------------------------------
    // LOGIN
    // ----------------------------------------------------------------

    /**
     * Checks username and password against the database.
     * Returns the Player object if found, or null if login fails.
     */
    public Player login(String username, String password) {
        String sql = "SELECT * FROM players WHERE username = ? AND password = ?";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Player(
                    rs.getInt("id"),
                    rs.getString("username"),
                    rs.getInt("wins"),
                    rs.getInt("losses"),
                    rs.getInt("draws"),
                    rs.getInt("score")
                );
            }
        } catch (Exception e) {
            System.out.println("[ERROR] Login failed: " + e.getMessage());
        }
        return null;
    }

    // ----------------------------------------------------------------
    // UPDATE STATISTICS
    // ----------------------------------------------------------------

    /**
     * Updates wins/losses/draws and score after a game ends.
     * result must be "WIN", "LOSE", or "DRAW".
     * Score rules: WIN = +10, DRAW = +3, LOSE = +0.
     */
    public void updateStatistics(Player player, String result) {
        int additionalScore = 0;
        String sql = "";

        if (result.equalsIgnoreCase("WIN")) {
            additionalScore = 10;
            sql = "UPDATE players SET wins = wins + 1, score = score + ? WHERE id = ?";
        } else if (result.equalsIgnoreCase("LOSE")) {
            additionalScore = 0;
            sql = "UPDATE players SET losses = losses + 1, score = score + ? WHERE id = ?";
        } else if (result.equalsIgnoreCase("DRAW")) {
            additionalScore = 3;
            sql = "UPDATE players SET draws = draws + 1, score = score + ? WHERE id = ?";
        } else {
            System.out.println("[ERROR] Unknown result: " + result);
            return;
        }

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, additionalScore);
            stmt.setInt(2, player.getId());
            stmt.executeUpdate();

            // Keep local Player object in sync
            if (result.equalsIgnoreCase("WIN")) {
                player.setWins(player.getWins() + 1);
                player.setScore(player.getScore() + 10);
            } else if (result.equalsIgnoreCase("LOSE")) {
                player.setLosses(player.getLosses() + 1);
            } else {
                player.setDraws(player.getDraws() + 1);
                player.setScore(player.getScore() + 3);
            }

        } catch (Exception e) {
            System.out.println("[ERROR] Update statistics failed: " + e.getMessage());
        }
    }

    // ----------------------------------------------------------------
    // REFRESH PLAYER (reload from DB after games)
    // ----------------------------------------------------------------

    /**
     * Reloads the player's stats from the database (fresh data).
     */
    public Player refreshPlayer(int playerId) {
        String sql = "SELECT * FROM players WHERE id = ?";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, playerId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Player(
                    rs.getInt("id"),
                    rs.getString("username"),
                    rs.getInt("wins"),
                    rs.getInt("losses"),
                    rs.getInt("draws"),
                    rs.getInt("score")
                );
            }
        } catch (Exception e) {
            System.out.println("[ERROR] Refresh player failed: " + e.getMessage());
        }
        return null;
    }

    // ----------------------------------------------------------------
    // TOP 5 SCORERS
    // ----------------------------------------------------------------

    /**
     * Retrieves the top 5 players ordered by score DESC, then wins DESC.
     * Works for MySQL and PostgreSQL (uses LIMIT 5).
     * For SQL Server, replace "LIMIT 5" with "TOP 5" in the SELECT.
     */
    public List<Player> getTopFiveScorers() {
        // For SQL Server: change to "SELECT TOP 5 * FROM players ORDER BY score DESC, wins DESC"
        String sql = "SELECT * FROM players ORDER BY score DESC, wins DESC LIMIT 5";
        List<Player> topList = new ArrayList<>();

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                topList.add(new Player(
                    rs.getInt("id"),
                    rs.getString("username"),
                    rs.getInt("wins"),
                    rs.getInt("losses"),
                    rs.getInt("draws"),
                    rs.getInt("score")
                ));
            }
        } catch (Exception e) {
            System.out.println("[ERROR] Get top scorers failed: " + e.getMessage());
        }
        return topList;
    }
}

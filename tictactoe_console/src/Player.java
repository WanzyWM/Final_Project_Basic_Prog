/**
 * Player
 * Model class that stores player data retrieved from the database.
 */
public class Player {

    private int    id;
    private String username;
    private int    wins;
    private int    losses;
    private int    draws;
    private int    score;

    public Player(int id, String username, int wins, int losses, int draws, int score) {
        this.id       = id;
        this.username = username;
        this.wins     = wins;
        this.losses   = losses;
        this.draws    = draws;
        this.score    = score;
    }

    // --- Getters ---

    public int    getId()       { return id;       }
    public String getUsername() { return username; }
    public int    getWins()     { return wins;     }
    public int    getLosses()   { return losses;   }
    public int    getDraws()    { return draws;    }
    public int    getScore()    { return score;    }

    // --- Setters (used to refresh local data after a game) ---

    public void setWins(int wins)     { this.wins   = wins;   }
    public void setLosses(int losses) { this.losses = losses; }
    public void setDraws(int draws)   { this.draws  = draws;  }
    public void setScore(int score)   { this.score  = score;  }

    @Override
    public String toString() {
        return String.format("%-15s | Wins: %3d | Losses: %3d | Draws: %3d | Score: %4d",
                username, wins, losses, draws, score);
    }
}

package kata;

public class MatchScore {
    private final Player player1;
    private final Player player2;

    public MatchScore(Player player1, Player player2) {
        this.player1 = player1;
        this.player2 = player2;
    }

    public void increaseScoreOf(String playerName) {
        Player player = this.player1.equals(new Player(playerName))
                ? player1
                : player2;

        player.increaseScore();
    }

    public boolean isTie() {
        return player1.getScoreValue() == player2.getScoreValue();
    }

    public boolean isAdvantageStage() {
        return player1.getScoreValue() >= 4 || player2.getScoreValue() >= 4;
    }

    public boolean isRegular() {
        return !isTie() && !isAdvantageStage();
    }

    public boolean isAdvantagePlayer2() {
        return player1.getScoreValue() - player2.getScoreValue() == -1;
    }

    public boolean isAdvantagePlayer1() {
        return player1.getScoreValue() - player2.getScoreValue() == 1;
    }

    public boolean isWonPointPlayer1() {
        return player1.getScoreValue() - player2.getScoreValue() >= 2;
    }

    public Player getPlayer1() {
        return player1;
    }

    public Player getPlayer2() {
        return player2;
    }
}

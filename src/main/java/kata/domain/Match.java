package kata.domain;

public class Match {
    private final Player player1;
    private final Player player2;
    private final Score score;

    public Match(Player player1, Player player2, Score score) {
        this.player1 = player1;
        this.player2 = player2;
        this.score = score;
    }

    public void increaseScoreOf(String playerName) {
        Player player = this.player1.equals(new Player(playerName))
                ? player1
                : player2;

        player.increasePoint();
    }

    public boolean isTie() {
        return score.isTie(player1.getPoints(), player2.getPoints());
    }

    public boolean isAdvantageStage() {
        return score.isAdvantage(player1.getPoints(), player2.getPoints());
    }

    public boolean isRegular() {
        return score.isRegular(player1.getPoints(), player2.getPoints());
    }

    public boolean isAdvantagePlayer2() {
        return player1.getPoints() - player2.getPoints() == -1;
    }

    public boolean isAdvantagePlayer1() {
        return player1.getPoints() - player2.getPoints() == 1;
    }

    public boolean isWonPointPlayer1() {
        return player1.getPoints() - player2.getPoints() >= 2;
    }

    public Player getPlayer1() {
        return player1;
    }

    public Player getPlayer2() {
        return player2;
    }
}

package kata.domain;

import kata.infrastructure.ScoreFormatter;

public class Match {
    private final Player player1;
    private final Player player2;
    private final Score score;

    public Match(Player player1, Player player2) {
        this.player1 = player1;
        this.player2 = player2;
        this.score = new Score();
    }

    public String getPointPlayer1() {
        int points = player1.getPoints();

        return TennisPoint.getTextByNumberOfPoints(points);
    }

    public String getPointPlayer2() {
        int points = player2.getPoints();

        return TennisPoint.getTextByNumberOfPoints(points);
    }

    public String getPlayer1Name() {
        return player1.getName();
    }

    public String getPlayer2Name() {
        return player2.getName();
    }

    public void increasePointsOf(String playerName) {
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

    public int getPointsDifference() {
        return player1.getPoints() - player2.getPoints();
    }

    public String getScore(ScoreFormatter scoreFormatter, String... values) {
        return scoreFormatter.apply(values);
    }

}

package kata.domain;

import java.util.List;

public class Match {
    private final Players players;
    private Score score;

    public Match(Players players) {
        this.players = players;
        this.score = Score.initializeMatchScore();
    }

    public boolean isTieScore() {
        return score.isTie();
    }

    public boolean isAdvantageStage() {
        return score.isAdvantage();
    }

    public boolean isRegularScore() {
        return score.isRegular();
    }

    public void updateScore(String playerName) {
        Player currentPlayer = new Player(new Name(playerName));
        Player pointWinner = players.getPointWinner(currentPlayer);
        Player player = players.getNotPointWinner(currentPlayer);
        Point point1 = pointWinner.increasePoint();
        Point point2 = player.getPoint();

        List<Point> points = pointWinner.equals(new Player(new Name("player1")))
                ? List.of(point1, point2)
                : List.of(point2, point1);

        score = new Score(new Points(points));
    }

    public List<String> getScorePoints() {
        return score.getCurrentPoints();
    }

    public String getSetWinningPlayer() {
        Player player = players.getSetWinningPlayer();

        return player.getNameToString();
    }

    public String getPlayerInAdvantage() {
        Player player = players.getPlayerInAdvantage();

        return player.getNameToString();
    }

    public boolean isAdvantage() {
        return players.haveOnePointDifference();
    }

}

package kata;

import java.util.List;

public class MatchScore {
    private final Player player1;
    private final Player player2;

    private static final List<ScoreCalculator> calculateScoreSteps = List.of(new TieScoreCalculator(),
            new AdvantageScoreCalculator(),
            new RegularScoreCalculator()
    );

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
        return player1.getScore() == player2.getScore();
    }

    public boolean isAdvantage() {
        return player1.getScore() >= 4 || player2.getScore() >= 4;
    }

    public boolean isRegular() {
        return !isTie() && !isAdvantage();
    }

    public int getAdvantageScore() {
        return player1.getScore() - player2.getScore();
    }

    public String getCurrentScore() {
        return calculateScoreSteps.stream()
                .filter(scoreCalculator -> scoreCalculator.when(this))
                .map(scoreCalculator -> scoreCalculator.apply(this))
                .findFirst()
                .orElseThrow();
    }

    public Player getPlayer1() {
        return player1;
    }

    public Player getPlayer2() {
        return player2;
    }
}

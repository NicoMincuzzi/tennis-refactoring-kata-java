package kata;

import java.util.List;

public class TennisGame {

    private final Match match;
    private static final List<ScoreCalculator> calculateScoreSteps = List.of(new TieScoreCalculator(),
            new AdvantageScoreCalculator(),
            new RegularScoreCalculator()
    );

    public TennisGame(String player1Name, String player2Name) {
        Player player1 = new Player(player1Name);
        Player player2 = new Player(player2Name);

        this.match = new Match(player1, player2, new Score());
    }

    public void wonPoint(String playerName) {
        this.match.increaseScoreOf(playerName);
    }

    public String getScore() {
        return calculateScoreSteps.stream()
                .filter(scoreCalculator -> scoreCalculator.when(match))
                .map(scoreCalculator -> scoreCalculator.apply(match))
                .findFirst()
                .orElseThrow();
    }
}

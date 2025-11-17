package kata;

import java.util.List;

public class TennisGame {

    private final MatchScore matchScore;
    private static final List<ScoreCalculator> calculateScoreSteps = List.of(new TieScoreCalculator(),
            new AdvantageScoreCalculator(),
            new RegularScoreCalculator()
    );

    public TennisGame(String player1Name, String player2Name) {
        Player player1 = new Player(player1Name);
        Player player2 = new Player(player2Name);

        this.matchScore = new MatchScore(player1, player2);
    }

    public void wonPoint(String playerName) {
        this.matchScore.increaseScoreOf(playerName);
    }

    public String getScore() {
        return calculateScoreSteps.stream()
                .filter(scoreCalculator -> scoreCalculator.when(matchScore))
                .map(scoreCalculator -> scoreCalculator.apply(matchScore))
                .findFirst()
                .orElseThrow();
    }
}

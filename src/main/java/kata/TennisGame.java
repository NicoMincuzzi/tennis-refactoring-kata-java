package kata;

import kata.domain.Match;
import kata.domain.Name;
import kata.domain.Player;
import kata.domain.Players;
import kata.domain_service.AdvantageScoreCalculator;
import kata.domain_service.RegularScoreCalculator;
import kata.domain_service.ScoreCalculator;
import kata.domain_service.TieScoreCalculator;

import java.util.List;

public class TennisGame {

    private static final List<ScoreCalculator> calculateScoreSteps = List.of(new TieScoreCalculator(),
            new AdvantageScoreCalculator(),
            new RegularScoreCalculator()
    );

    private final Match match;

    public TennisGame(String player1Name, String player2Name) {
        Player player1 = new Player(new Name(player1Name));
        Player player2 = new Player(new Name(player2Name));

        Players players = new Players(List.of(player1, player2));

        match = new Match(players);
    }

    public void wonPoint(String playerName) {
        match.updateScore(playerName);
    }

    public String getScore() {
        return calculateScoreSteps.stream()
                .filter(scoreCalculator -> scoreCalculator.when(match))
                .map(scoreCalculator -> scoreCalculator.apply(match))
                .findFirst()
                .orElseThrow();
    }
}

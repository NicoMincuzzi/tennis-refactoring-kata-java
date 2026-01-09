package kata;

import kata.domain.Match;
import kata.domain.Name;
import kata.domain.Player;
import kata.domain.Players;
import kata.domainService.AdvantageScoreCalculator;
import kata.domainService.RegularScoreCalculator;
import kata.domainService.ScoreCalculator;
import kata.domainService.TieScoreCalculator;
import kata.infrastructure.AdvantageScoreFormatter;
import kata.infrastructure.RegularScoreFormatter;
import kata.infrastructure.TieScoreFormatter;
import kata.infrastructure.WinScoreFormatter;

import java.util.List;

public class TennisGame {

    private final Match match;

    private static final List<ScoreCalculator> scoreCalculatorFlow = List.of(
            new TieScoreCalculator(new TieScoreFormatter()),
            new AdvantageScoreCalculator(new AdvantageScoreFormatter(), new WinScoreFormatter()),
            new RegularScoreCalculator(new RegularScoreFormatter()));

    public TennisGame(String player1Name, String player2Name) {
        Player player1 = new Player(new Name(player1Name));
        Player player2 = new Player(new Name(player2Name));

        Players players = new Players(player1, player2);

        match = new Match(players);
    }

    public void wonPoint(String playerName) {
        match.addWonPointTo(new Player(new Name(playerName)));
    }

    public String getScore() {
        return scoreCalculatorFlow.stream()
                .filter(scoreCalculator -> scoreCalculator.when(match))
                .map(scoreCalculator -> scoreCalculator.calculate(match))
                .findFirst()
                .orElseThrow();

    }
}

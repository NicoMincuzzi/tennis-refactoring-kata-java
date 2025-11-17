package kata.domain_service;

import kata.infrastructure.AdvantageScoreFormatter;
import kata.infrastructure.WinScoreFormatter;
import kata.domain.Match;

public class AdvantageScoreCalculator implements ScoreCalculator {
    @Override
    public boolean when(Match match) {
        return match.isAdvantageStage();
    }

    @Override
    public String apply(Match match) {

        if (match.isAdvantagePlayer1())
            return new AdvantageScoreFormatter().apply(match.getPlayer1().getName());
        if (match.isAdvantagePlayer2())
            return new AdvantageScoreFormatter().apply(match.getPlayer2().getName());
        if (match.isWonPointPlayer1())
            return new WinScoreFormatter().apply(match.getPlayer1().getName());
        return new WinScoreFormatter().apply(match.getPlayer2().getName());
    }
}

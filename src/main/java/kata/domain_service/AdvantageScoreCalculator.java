package kata.domain_service;

import kata.domain.Match;
import kata.infrastructure.AdvantageScoreFormatter;
import kata.infrastructure.WinScoreFormatter;

public class AdvantageScoreCalculator implements ScoreCalculator {
    @Override
    public boolean when(Match match) {
        return match.isAdvantageStage();
    }

    @Override
    public String apply(Match match) {

        if (match.isAdvantage()) {
            return new AdvantageScoreFormatter().apply(match);
        }
        return new WinScoreFormatter().apply(match);
    }
}

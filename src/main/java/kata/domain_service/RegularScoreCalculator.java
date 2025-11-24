package kata.domain_service;

import kata.infrastructure.RegularScoreFormatter;
import kata.domain.Match;
import kata.domain.TennisPoint;

public class RegularScoreCalculator implements ScoreCalculator {
    @Override
    public boolean when(Match match) {
        return match.isRegularScore();
    }

    @Override
    public String apply(Match match) {
        return new RegularScoreFormatter().apply(match);
    }
}

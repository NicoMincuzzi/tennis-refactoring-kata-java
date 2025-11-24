package kata.domain_service;

import kata.domain.Match;
import kata.infrastructure.TieScoreFormatter;

public class TieScoreCalculator implements ScoreCalculator {

    @Override
    public boolean when(Match match) {
        return match.isTieScore();
    }

    @Override
    public String apply(Match match) {
        return new TieScoreFormatter().apply(match);
    }

}

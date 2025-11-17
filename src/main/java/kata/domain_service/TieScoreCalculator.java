package kata.domain_service;

import kata.infrastructure.TieScoreFormatter;
import kata.domain.Match;
import kata.domain.TennisPoint;

public class TieScoreCalculator implements ScoreCalculator {
    @Override
    public boolean when(Match match) {
        return match.isTie();
    }

    @Override
    public String apply(Match match) {
        String points = match.getPointPlayer1();

        return match.getScore(new TieScoreFormatter(), points);
    }

}

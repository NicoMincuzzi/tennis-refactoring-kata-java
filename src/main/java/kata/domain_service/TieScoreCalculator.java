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
        int points = match.getPlayer1().getPoints();

        String numberOfPointsValue = TennisPoint.getTextByNumberOfPoints(points);

        return new TieScoreFormatter().apply(numberOfPointsValue);
    }

}

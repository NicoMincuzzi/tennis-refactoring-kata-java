package kata.domain_service;

import kata.infrastructure.RegularScoreFormatter;
import kata.domain.Match;
import kata.domain.TennisPoint;

public class RegularScoreCalculator implements ScoreCalculator {
    @Override
    public boolean when(Match match) {
        return match.isRegular();
    }

    @Override
    public String apply(Match match) {
        int i1 = match.getPlayer1().getPoints();
        int i2 = match.getPlayer2().getPoints();


        String pointPlayer1 = TennisPoint.getTextByNumberOfPoints(i1);
        String pointPlayer2 = TennisPoint.getTextByNumberOfPoints(i2);

        return new RegularScoreFormatter().apply(pointPlayer1, pointPlayer2);
    }
}

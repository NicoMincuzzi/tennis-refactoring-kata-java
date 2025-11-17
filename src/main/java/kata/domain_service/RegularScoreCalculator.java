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
        String player1Points = match.getPointPlayer1();
        String player2Points = match.getPointPlayer2();

        return match.getScore(new RegularScoreFormatter(), player1Points, player2Points);
    }
}

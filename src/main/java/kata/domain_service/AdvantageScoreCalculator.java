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

        if (isAdvantagePlayer1(match)){
            return match.getScore(new AdvantageScoreFormatter(), match.getPlayer1Name());
        }
        if (isAdvantagePlayer2(match)){
            return match.getScore(new AdvantageScoreFormatter(), match.getPlayer2Name());
        }
        if (isWonPointPlayer1(match)){
            return match.getScore(new WinScoreFormatter(), match.getPlayer1Name());
        }
        return match.getScore(new WinScoreFormatter(), match.getPlayer2Name());
    }

    private boolean isAdvantagePlayer1(Match match) {
        return match.getPointsDifference() == 1;
    }

    private boolean isAdvantagePlayer2(Match match) {
        return match.getPointsDifference() == -1;
    }

    private boolean isWonPointPlayer1(Match match) {
        return match.getPointsDifference() >= 2;
    }
}

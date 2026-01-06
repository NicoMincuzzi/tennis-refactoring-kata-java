package kata.domainService;

import kata.domain.Match;

public class AdvantageScoreCalculator implements ScoreCalculator {
    @Override
    public boolean when(Match match) {
        return match.isAdvantageStage();
    }

    @Override
    public String calculate(Match match) {
        int minusResult = match.getPointMargin();

        if (minusResult == 1)
            return "Advantage player1";
        if (minusResult == -1)
            return "Advantage player2";
        if (minusResult >= 2)
            return "Win for player1";
        return "Win for player2";
    }
}

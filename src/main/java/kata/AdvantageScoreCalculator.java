package kata;

public class AdvantageScoreCalculator implements ScoreCalculator {
    @Override
    public boolean when(MatchScore matchScore) {
        return matchScore.isAdvantageStage();
    }

    @Override
    public String apply(MatchScore matchScore) {

        if (matchScore.isAdvantagePlayer1())
            return new AdvantageScoreFormatter().apply(matchScore.getPlayer1().getName());
        if (matchScore.isAdvantagePlayer2())
            return new AdvantageScoreFormatter().apply(matchScore.getPlayer2().getName());
        if (matchScore.isWonPointPlayer1())
            return new WinScoreFormatter().apply(matchScore.getPlayer1().getName());
        return new WinScoreFormatter().apply(matchScore.getPlayer2().getName());
    }
}

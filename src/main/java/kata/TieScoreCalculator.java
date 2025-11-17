package kata;

public class TieScoreCalculator implements ScoreCalculator {
    @Override
    public boolean when(MatchScore matchScore) {
        return matchScore.isTie();
    }

    @Override
    public String apply(MatchScore matchScore) {
        Score score = matchScore.getPlayer1().getScore();

        String numberOfPointsValue = Point.getTextByNumberOfPoints(score.getValue());

        return new TieScoreFormatter().apply(numberOfPointsValue);
    }

}

package kata;

public class RegularScoreCalculator implements ScoreCalculator {
    @Override
    public boolean when(MatchScore matchScore) {
        return matchScore.isRegular();
    }

    @Override
    public String apply(MatchScore matchScore) {
        int i1 = matchScore.getPlayer1().getScoreValue();
        int i2 = matchScore.getPlayer2().getScoreValue();


        String pointPlayer1 = Point.getTextByNumberOfPoints(i1);
        String pointPlayer2 = Point.getTextByNumberOfPoints(i2);

        return new RegularScoreFormatter().apply(pointPlayer1, pointPlayer2);
    }
}

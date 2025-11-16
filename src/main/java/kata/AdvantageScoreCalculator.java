package kata;

public class AdvantageScoreCalculator implements ScoreCalculator {
    @Override
    public boolean when(MatchScore matchScore) {
        return matchScore.isAdvantage();
    }

    @Override
    public String apply(MatchScore matchScore) {
        String score;
        int minusResult = matchScore.getAdvantageScore();
        if (minusResult == 1) score = "Advantage player1";
        else if (minusResult == -1) score = "Advantage player2";
        else if (minusResult >= 2) score = "Win for player1";
        else score = "Win for player2";
        return score;
    }
}

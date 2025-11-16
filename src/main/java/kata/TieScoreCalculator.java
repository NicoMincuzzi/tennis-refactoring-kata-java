package kata;

public class TieScoreCalculator implements ScoreCalculator{
    @Override
    public boolean when(MatchScore matchScore) {
        return matchScore.isTie();
    }

    @Override
    public String apply(MatchScore matchScore) {
        String score;
        switch (matchScore.getPlayer1().getScore()) {
            case 0:
                score = "Love-All";
                break;
            case 1:
                score = "Fifteen-All";
                break;
            case 2:
                score = "Thirty-All";
                break;
            default:
                score = "Deuce";
                break;

        }
        return score;
    }

}

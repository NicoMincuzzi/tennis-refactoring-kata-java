package kata;

public class RegularScoreCalculator implements ScoreCalculator{
    @Override
    public boolean when(MatchScore matchScore) {
        return matchScore.isRegular() ;
    }

    @Override
    public String apply(MatchScore matchScore) {
        String score = "";
        int tempScore;
        for (int i = 1; i < 3; i++) {
            if (i == 1) tempScore = matchScore.getPlayer1().getScore();
            else {
                score += "-";
                tempScore = matchScore.getPlayer2().getScore();
            }
            switch (tempScore) {
                case 0:
                    score += "Love";
                    break;
                case 1:
                    score += "Fifteen";
                    break;
                case 2:
                    score += "Thirty";
                    break;
                case 3:
                    score += "Forty";
                    break;
            }
        }
        return score;
    }
}

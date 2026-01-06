package kata.domainService;

import kata.domain.Match;

public class TieScoreCalculator implements ScoreCalculator{
    @Override
    public boolean when(Match match) {
        return match.isTie();
    }

    @Override
    public String calculate(Match match) {
        String score;
        switch (match.getTiePoints()) {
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

package kata.domainService;

import kata.domain.Match;
import kata.domain.Score;

public class RegularScoreCalculator implements ScoreCalculator {
    @Override
    public boolean when(Match match) {
        return match.isRegularStage();
    }

    @Override
    public String calculate(Match match) {
        Score currentScore = match.getCurrentScore();

        String score1 = currentScore.getScoreToText().get(0);
        String score2 = currentScore.getScoreToText().get(1);

        return String.format("%s-%s", score1, score2);
    }
}

package kata.domainService;

import kata.domain.Match;
import kata.domain.Score;
import kata.infrastructure.ScoreFormatter;

public class RegularScoreCalculator implements ScoreCalculator {
    private final ScoreFormatter scoreFormatter;

    public RegularScoreCalculator(ScoreFormatter scoreFormatter) {
        this.scoreFormatter = scoreFormatter;
    }

    @Override
    public boolean when(Match match) {
        return match.isRegularStage();
    }

    @Override
    public String calculate(Match match) {
        Score currentScore = match.getCurrentScore();

        String score1 = currentScore.getScorePlayer1();
        String score2 = currentScore.getScorePlayer2();

        return scoreFormatter.apply(score1, score2);
    }
}

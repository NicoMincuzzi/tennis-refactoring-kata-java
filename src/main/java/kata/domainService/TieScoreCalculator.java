package kata.domainService;

import kata.domain.Match;
import kata.domain.TennisPoint;
import kata.infrastructure.TieScoreFormatter;

public class TieScoreCalculator implements ScoreCalculator {
    private final TieScoreFormatter tieScoreFormatter;

    public TieScoreCalculator(TieScoreFormatter tieScoreFormatter) {
        this.tieScoreFormatter = tieScoreFormatter;
    }

    @Override
    public boolean when(Match match) {
        return match.isTie();
    }

    @Override
    public String calculate(Match match) {
        String pointToText = TennisPoint.toText(match.getTiePoints());

        return tieScoreFormatter.apply(pointToText);
    }
}

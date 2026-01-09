package kata.domainService;

import kata.domain.Match;
import kata.domain.Name;
import kata.domain.Player;
import kata.infrastructure.AdvantageScoreFormatter;
import kata.infrastructure.ScoreFormatter;
import kata.infrastructure.WinScoreFormatter;

public class AdvantageScoreCalculator implements ScoreCalculator {
    public static final int PLAYER_1_ADVANTAGE_POINT_MARGIN = 1;
    public static final int PLAYER_2_ADVANTAGE_POINT_MARGIN = -1;
    public static final int PLAYER_1_WIN_POINT_MARGIN = 2;
    private final AdvantageScoreFormatter advantageScoreFormatter;
    private final WinScoreFormatter winScoreFormatter;

    public AdvantageScoreCalculator(ScoreFormatter... scoreFormatter) {
        this.advantageScoreFormatter = (AdvantageScoreFormatter) scoreFormatter[0];
        this.winScoreFormatter = (WinScoreFormatter) scoreFormatter[1];
    }

    @Override
    public boolean when(Match match) {
        return match.isAdvantageStage();
    }

    @Override
    public String calculate(Match match) {
        int minusResult = match.getPointMargin();

        Player player1Name = match.getPlayerByName(new Name("player1"));
        Player player2Name = match.getPlayerByName(new Name("player2"));

        if (minusResult == PLAYER_1_ADVANTAGE_POINT_MARGIN) {
            return player1Name.decorateNameBy(advantageScoreFormatter);
        }

        if (minusResult == PLAYER_2_ADVANTAGE_POINT_MARGIN) {
            return player2Name.decorateNameBy(advantageScoreFormatter);
        }

        if (minusResult >= PLAYER_1_WIN_POINT_MARGIN) {
            return player1Name.decorateNameBy(winScoreFormatter);
        }

        return player2Name.decorateNameBy(winScoreFormatter);
    }
}

package kata;

import kata.domain.Player;
import kata.domain.Score;

import java.util.List;

import static java.util.Arrays.asList;
import static kata.domain.Player.newPlayer;

public class TennisGame {

    private int m_score1 = 0;
    private int m_score2 = 0;
    private final Player player1;
    private final Player player2;
    private final List<Result> results;
    private final MatchResult matchResult;

    public TennisGame(String player1Name, String player2Name) {
        this.player1 = new Player(player1Name, new Score(0));
        this.player2 = new Player(player2Name, new Score(0));
        this.results = asList(new TieResult(player1, player2),
                new AdvantageResult(player1, player2));
        matchResult = new MatchResult(player1, player2);
    }

    public void wonPoint(String playerName) {
        if (this.player1.equals(newPlayer(playerName))) {
            this.player1.point();
            return;
        }
        this.player2.point();
    }

    public String getScore() {
        for (Result result : results) {
            if (result.canApply()) {
                return result.execute();
            }
        }

        return defaultResult();
    }

    private String defaultResult() {
        return matchResult.show();
    }

}

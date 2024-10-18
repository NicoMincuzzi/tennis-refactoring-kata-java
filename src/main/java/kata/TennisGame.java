package kata;

import kata.domain.Player;

import java.util.List;

import static java.util.Arrays.asList;
import static kata.domain.Player.newPlayer;

public class TennisGame {

    private final Player player1;
    private final Player player2;
    private final List<Result> results;
    private final MatchResult matchResult;

    public TennisGame(String player1Name, String player2Name) {
        this.player1 = newPlayer(player1Name);
        this.player2 = newPlayer(player2Name);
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

        return matchResult.show();
    }

}

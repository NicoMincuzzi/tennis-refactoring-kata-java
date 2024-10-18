package kata;

import kata.domain.Players;

import java.util.List;

import static java.util.Arrays.asList;
import static kata.domain.Player.newPlayer;

public class TennisGame {

    private final Players players;
    private final List<Result> results;
    private final MatchResult matchResult;

    public TennisGame(String player1Name, String player2Name) {
        players = new Players(asList(newPlayer(player1Name), newPlayer(player2Name)));
        results = asList(new TieResult(players), new AdvantageResult(players));
        matchResult = new MatchResult(players);
    }

    public void wonPoint(String playerName) {
        players.assignPointToPlayer(newPlayer(playerName));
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

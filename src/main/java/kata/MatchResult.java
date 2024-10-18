package kata;

import kata.domain.Players;
import kata.infrastructure.MatchResultFormatter;

public class MatchResult {
    private final Players players;

    public MatchResult(Players players) {
        this.players = players;
    }

    public String show() {
        String[] formattedScores = players.formatPlayersScore();

        return new MatchResultFormatter().format(formattedScores);
    }
}

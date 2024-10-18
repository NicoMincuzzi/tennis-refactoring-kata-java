package kata;

import kata.domain.Player;
import kata.infrastructure.MatchResultFormatter;

public class MatchResult {
    private final Player player1;
    private final Player player2;

    public MatchResult(Player player1, Player player2) {
        this.player1 = player1;
        this.player2 = player2;
    }

    public String show() {
        String player1Score = player1.formattedScore();
        String player2Score = player2.formattedScore();

        return new MatchResultFormatter().format(player1Score, player2Score);
    }
}

package kata;

import kata.domain.Players;

public class TieResult implements Result {
    private final Players players;

    public TieResult(Players players) {
        this.players = players;
    }

    @Override
    public boolean canApply() {
        return players.areTie();
    }

    @Override
    public String execute() {
        return players.showTieResult();
    }
}

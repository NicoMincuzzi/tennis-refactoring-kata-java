package kata;

import kata.domain.Players;

public class AdvantageResult implements Result {
    private final Players players;

    public AdvantageResult(Players players) {
        this.players = players;
    }

    @Override
    public boolean canApply() {
        return players.areAdvantage();
    }

    @Override
    public String execute() {
        if (players.advantageIsPlusOne()) {
            return players.advantageResultWhenPlusOne();
        }

        if (players.advantageIsMinusOne()) {
            return players.advantageResultWhenMinusOne();
        }

        if (players.advantageIsMoreOne()) {
            return players.advantageResultWhenMoreOne();
        }

        return players.advantageResultWhenLessMinusOne();
    }
}

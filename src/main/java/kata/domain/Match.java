package kata.domain;

import java.util.List;

public class Match {
    private final Players players;

    public Match(Players players) {
        this.players = players;
    }

    public void addWonPointTo(Player player) {
        players.getWonPointPlayer(player)
                .orElseThrow()
                .increaseScore();
    }

    public boolean isAdvantageStage() {
        return players.areOverFourPoints();
    }

    public boolean isTie() {
        return players.hasSamePoints();
    }

    public boolean isRegularStage() {
        return !isAdvantageStage() && !isTie();
    }

    public int getTiePoints() {
        return players.getTiePoints();
    }

    public int getPointMargin() {
        return players.getPointMargin();
    }

    public Score getCurrentScore() {
        List<Points> currentPoints = players.getCurrentPoints();

        return new Score(currentPoints);
    }

    public Player getPlayerByName(Name name) {
        return players.getPlayerByName(new Player(name));
    }
}

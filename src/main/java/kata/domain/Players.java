package kata.domain;

import java.util.List;

public class Players {
    private final List<Player> playerList;

    public Players(List<Player> playerList) {
        this.playerList = playerList;
    }

    public Player getPointWinner(Player pointWinner) {
        // Added it as a sort of validation of Player

        return playerList.stream()
                .filter(player -> player.equals(pointWinner))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Cannot find any player"));
    }

    public Player getNotPointWinner(Player pointWinner) {
        return playerList.stream()
                .filter(player -> !player.equals(pointWinner))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Cannot find any player"));
    }

    public boolean haveOnePointDifference() {
        Player player1 = playerList.get(0);
        Player player2 = playerList.get(1);

        return player1.hasOnePointDifferenceWith(player2);
    }

    public Player getPlayerInAdvantage() {
        Player player1 = playerList.get(0);
        Player player2 = playerList.get(1);

        return player1.isAheadByOnePointThan(player2)
                ? player1
                : player2;
    }

    public Player getSetWinningPlayer() {
        Player player1 = playerList.get(0);
        Player player2 = playerList.get(1);

        return player1.isAheadByTwoPointThan(player2)
                ? player1
                : player2;
    }
}

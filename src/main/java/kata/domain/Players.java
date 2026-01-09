package kata.domain;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Players {

    private final List<Player> playerList;

    public Players(Player... player) {
        playerList = Arrays.stream(player).collect(Collectors.toList());
    }

    public Optional<Player> getWonPointPlayer(Player wonPointPlayer) {
        return playerList.stream()
                .filter(player -> player.equals(wonPointPlayer))
                .collect(Collectors.toList())
                .stream()
                .findFirst();
    }

    public boolean hasSamePoints() {
        return playerList.stream()
                .map(Player::currentPoints)
                .distinct()
                .count() == 1;
    }

    public boolean areOverFourPoints() {
        return getCurrentPoints().stream()
                .anyMatch(Points::isGreaterThanFour);
    }

    public int getTiePoints() {
        return playerList.stream()
                .map(Player::currentPoints)
                .distinct()
                .findFirst()
                .orElseThrow();
    }

    public List<Points> getCurrentPoints() {
        return playerList.stream()
                .map(Player::currentPoints)
                .map(Points::new)
                .collect(Collectors.toList());
    }

    public int getPointMargin() {
        List<Integer> currentPoints = playerList.stream()
                .map(Player::currentPoints)
                .collect(Collectors.toList());

        return currentPoints.get(0) - currentPoints.get(1);
    }

    public Player getPlayerByName(Player player) {
        return playerList.stream()
                .filter(p -> p.equals(player))
                .findFirst()
                .orElseThrow();
    }
}

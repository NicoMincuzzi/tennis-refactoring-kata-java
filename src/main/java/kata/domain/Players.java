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

    public Optional<Player> getWonPointPayers(Player wonPointPlayer) {
        return playerList.stream()
                .filter(player -> player.equals(wonPointPlayer))
                .collect(Collectors.toList())
                .stream()
                .findFirst();
    }
}
